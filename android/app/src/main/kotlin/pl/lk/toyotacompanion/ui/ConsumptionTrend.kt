package pl.lk.toyotacompanion.ui

import java.math.BigDecimal
import java.math.RoundingMode
import java.time.ZoneId
import pl.lk.toyotacompanion.core.data.StoredTrip
import pl.lk.toyotacompanion.core.domain.toBigDecimal

/** A month needs this many kilometres to count: a few short trips say more about the trips than about the car. */
const val CONSUMPTION_MIN_MONTH_KM = 50.0

/** The chart shows at most this many of the newest months. */
const val CONSUMPTION_CHART_MONTHS = 12

/** Fewer months than this give no trend. */
const val CONSUMPTION_MIN_TREND_MONTHS = 3

/** A change over the span below this share of the mean is "stable". */
val CONSUMPTION_STABLE_BELOW_PCT: BigDecimal = BigDecimal(5)

/**
 * A month's money (docs/SPEC.md §24): the sum of the costs of its priced trips, its kilometres, and how many trips have no price
 * ([costPln] is `null` when none has one - never 0 zł). [costPer100] is Σ cost / Σ km of the priced trips.
 */
data class MonthCost(
    val month: MonthKey,
    val trips: Int,
    val distanceKm: BigDecimal,
    val costPln: BigDecimal?,
    val tripsWithoutCost: Int,
    val costPer100: BigDecimal?,
)

enum class ConsumptionTrend { RISING, FALLING, STEADY }

/** One bar of the chart: a month's average consumption, l/100 km = Σ fuel / Σ km (0.01). */
data class MonthConsumption(val month: MonthKey, val trips: Int, val distanceKm: BigDecimal, val lPer100: BigDecimal)

/**
 * The status-screen numbers (docs/SPEC.md §24): the average of the whole archive, the bars of the newest months and
 * the direction they take. [trend] and [changePct] are `null` with fewer than [CONSUMPTION_MIN_TREND_MONTHS] months.
 */
data class ConsumptionView(
    val overall: BigDecimal?,
    val overallKm: BigDecimal,
    val months: List<MonthConsumption>,
    val trend: ConsumptionTrend?,
    val changePct: BigDecimal?,
    /** The newest [CONSUMPTION_CHART_MONTHS] months with trips, oldest first, whatever their length. */
    val monthCosts: List<MonthCost>,
    /** Σ cost of the priced trips of the whole archive, `null` without a price. */
    val totalCost: BigDecimal?,
    val totalTripsWithoutCost: Int,
    /** Average money per completed month that has a price (the month in progress is left out), `null` without one. */
    val averageMonthCost: BigDecimal? = null,
    /** How many completed priced months the average is over. */
    val averageMonths: Int = 0,
    /** First and last month with trips in the whole archive: the period the total covers. */
    val periodFrom: MonthKey? = null,
    val periodTo: MonthKey? = null,
    /** Average kilometres per completed month with trips (the month in progress is left out), `null` without one. */
    val averageMonthKm: BigDecimal? = null,
    /** How many completed months [averageMonthKm] is over. */
    val averageKmMonths: Int = 0,
)

private fun ordinal(month: MonthKey): Int = month.year * 12 + (month.month - 1)

/**
 * Whole-period and monthly average consumption of the stored trips, months in the zone of the trips list. Trips with a
 * non-finite or non-positive distance or a negative fuel reading are left out. Months under
 * [CONSUMPTION_MIN_MONTH_KM] are not bars. The trend is the least-squares line through the bars: its rise over the
 * span against the mean of the bars, [CONSUMPTION_STABLE_BELOW_PCT] percent or less being STEADY. The regression is
 * only a classifier of the picture, so it runs on doubles; every shown number is a rounded BigDecimal.
 */
fun consumptionView(trips: List<StoredTrip>, zone: ZoneId, today: java.time.LocalDate = java.time.LocalDate.now(zone)): ConsumptionView {
    val usable = trips.filter { stored ->
        val trip = stored.record.trip
        trip.distanceKm.isFinite() && trip.distanceKm > 0.0 && trip.fuelL.signum() >= 0
    }
    var totalKm = BigDecimal.ZERO
    var totalFuel = BigDecimal.ZERO
    for (stored in usable) {
        totalKm = totalKm.add(toBigDecimal(stored.record.trip.distanceKm))
        totalFuel = totalFuel.add(stored.record.trip.fuelL)
    }
    val overall = if (totalKm.signum() > 0) totalFuel.multiply(HUNDRED).divide(totalKm, 2, RoundingMode.HALF_UP) else null

    val byMonth = usable.groupBy { stored ->
        val day = stored.record.trip.start.atZone(zone)
        MonthKey(day.year, day.monthValue)
    }
    val bars = byMonth.entries.sortedBy { it.key }.mapNotNull { (month, group) ->
        var km = BigDecimal.ZERO
        var fuel = BigDecimal.ZERO
        for (stored in group) {
            km = km.add(toBigDecimal(stored.record.trip.distanceKm))
            fuel = fuel.add(stored.record.trip.fuelL)
        }
        if (km.toDouble() < CONSUMPTION_MIN_MONTH_KM) return@mapNotNull null
        MonthConsumption(month, group.size, km.setScale(1, RoundingMode.HALF_UP), fuel.multiply(HUNDRED).divide(km, 2, RoundingMode.HALF_UP))
    }.takeLast(CONSUMPTION_CHART_MONTHS)

    val costs = byMonth.entries.sortedBy { it.key }.map { (month, group) ->
        var km = BigDecimal.ZERO
        var pricedKm = BigDecimal.ZERO
        var cost: BigDecimal? = null
        var without = 0
        for (stored in group) {
            val distance = toBigDecimal(stored.record.trip.distanceKm)
            km = km.add(distance)
            val value = stored.cost?.costPln
            if (value == null || hasNoCost(stored.cost)) {
                without++
            } else {
                cost = cost?.add(value) ?: value
                pricedKm = pricedKm.add(distance)
            }
        }
        MonthCost(
            month = month,
            trips = group.size,
            distanceKm = km.setScale(1, RoundingMode.HALF_UP),
            costPln = cost?.setScale(2, RoundingMode.HALF_UP),
            tripsWithoutCost = without,
            costPer100 = if (cost != null && pricedKm.signum() > 0) cost.multiply(HUNDRED).divide(pricedKm, 2, RoundingMode.HALF_UP) else null,
        )
    }
    var total: BigDecimal? = null
    var totalWithout = 0
    for (stored in usable) {
        val value = stored.cost?.costPln
        if (value == null || hasNoCost(stored.cost)) totalWithout++ else total = total?.add(value) ?: value
    }

    // The month in progress is not a full month, so it stays out of the monthly average (docs/SPEC.md §24).
    val current = MonthKey(today.year, today.monthValue)
    val completedPriced = costs.filter { it.month < current && it.costPln != null }
    val average = if (completedPriced.isEmpty()) {
        null
    } else {
        completedPriced.fold(BigDecimal.ZERO) { acc, m -> acc.add(requireNotNull(m.costPln)) }
            .divide(BigDecimal(completedPriced.size), 2, RoundingMode.HALF_UP)
    }
    val completed = costs.filter { it.month < current }
    val averageKm = if (completed.isEmpty()) {
        null
    } else {
        completed.fold(BigDecimal.ZERO) { acc, m -> acc.add(m.distanceKm) }.divide(BigDecimal(completed.size), 1, RoundingMode.HALF_UP)
    }

    val (trend, change) = trendOf(bars)
    return ConsumptionView(
        overall,
        totalKm.setScale(1, RoundingMode.HALF_UP),
        bars,
        trend,
        change,
        costs.takeLast(CONSUMPTION_CHART_MONTHS),
        total?.setScale(2, RoundingMode.HALF_UP),
        totalWithout,
        averageMonthCost = average,
        averageMonths = completedPriced.size,
        periodFrom = costs.firstOrNull()?.month,
        periodTo = costs.lastOrNull()?.month,
        averageMonthKm = averageKm,
        averageKmMonths = completed.size,
    )
}

private fun trendOf(bars: List<MonthConsumption>): Pair<ConsumptionTrend?, BigDecimal?> {
    if (bars.size < CONSUMPTION_MIN_TREND_MONTHS) return null to null
    val xs = bars.map { ordinal(it.month).toDouble() }
    val ys = bars.map { it.lPer100.toDouble() }
    val meanX = xs.average()
    val meanY = ys.average()
    if (meanY <= 0.0) return null to null
    var num = 0.0
    var den = 0.0
    for (i in xs.indices) {
        num += (xs[i] - meanX) * (ys[i] - meanY)
        den += (xs[i] - meanX) * (xs[i] - meanX)
    }
    if (den == 0.0) return null to null
    val rise = num / den * (xs.last() - xs.first())
    val pct = BigDecimal(rise / meanY * 100.0).setScale(1, RoundingMode.HALF_UP)
    val trend = when {
        pct.abs() <= CONSUMPTION_STABLE_BELOW_PCT -> ConsumptionTrend.STEADY
        pct.signum() > 0 -> ConsumptionTrend.RISING
        else -> ConsumptionTrend.FALLING
    }
    return trend to pct
}

private val HUNDRED = BigDecimal(100)
