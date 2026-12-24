# Changelog

## 0.2.23 (2026-12-24)
- Status: nowa karta „Przebiegi miesięczne” pod „Kosztami miesięcznymi” – słupki km z ostatnich 12 miesięcy, średnia z pełnych miesięcy, suma z całego archiwum i lista miesięcy z liczbą tras (F63, SPEC §24)

## 0.2.22 (2026-12-24)
- Synchronizacja z Toyotą znów działa: od 16.12.2026 serwer Toyoty odrzucał każde zapytanie o dane (403), bo wymaga nagłówka `x-osname` i wersji aplikacji co najmniej 2.26.1; aplikacja wysyła teraz oba (za pytoyoda v7.0.4)

## 0.2.21 (2026-11-24)
- Rekordy osobiste (F62, SPEC §62): nowy ekran „Rekordy” z kafelkiem na statusie obok „Statystyki” — sześć rekordów z lokalnego archiwum: najdłuższa trasa, najdłuższa trasa na prądzie, najwyższy udział prądu w trasie (od 20 km), najniższe spalanie trasy (od 50 km), najwięcej km w miesiącu, najniższe spalanie miesiąca (od 500 km); tylko lokalne dane, bez Room

## 0.2.20 (2026-11-24)
- Lista tras: cena za litr stoi przy **każdej** trasie z ceną (do tej pory tylko przy najnowszej trasie serii o tej samej cenie); dopisek „cena domyślna” także przy każdym takim wierszu (SPEC §10.2)

## 0.2.19 (2026-11-13)
- Status: po późniejszej udanej synchronizacji w tle znika stary błąd z poprzedniej synchronizacji w aplikacji

## 0.2.18 (2026-11-13)
- Dziennik tankowań: „Dodaj tankowanie" wpisuje z paragonu tankowanie, którego czujnik nie wykrył (litry, cena albo kwota, „do pełna", stacja); odrzuca tankowanie w ±12 h i brak odczytu auta w ciągu 30 dni (F61, SPEC §61)

## 0.2.17 (2026-11-13)
- Wydatki: otwarcie ekranu bez żadnego wydatku i bez wycenionego paliwa nie wywraca aplikacji; nieudany zapis pokazuje komunikat nad listą zamiast chować całą historię
- Wydatki: wydatek można edytować (zachowuje identyfikator; zmiana albo usunięcie zdjęcia paragonu kasuje stary plik); usunięcie wymaga potwierdzenia
- Status: błąd synchronizacji w tle (SyncWorker) jest widoczny na ekranie statusu, dopóki nie zastąpi go późniejszy sukces
- Lista tras: filtr „Bez ceny” i skok do miesiąca (chipy)
- Powiadomienie o wykrytym tankowaniu przychodzi także wtedy, gdy zgodę na powiadomienia dano dopiero po wykryciu
- Licznik „Podaj cenę tankowania” nie liczy już wpisów, gdy nie ma wybranego auta (np. po imporcie przed pierwszą synchronizacją)
- Prognoza tankowania: nowa informacja „do pełna ok. X l” – ile paliwa zmieści się teraz w baku (pojemność minus paliwo w baku); także w widżecie i Android Auto, bo pokazują tę samą linię (F14)
- Usunięte: karta „Cel miesiąca” z celami eco, seriami i rekordami (F39, F58) oraz czwarta linia widżetu
- Usunięte: karta „Budżet miesiąca”, powiadomienia o budżecie i ich przełącznik w „Opcjach” (F48, F49)

## 0.2.16 (2026-11-12)
- Automatyczna kopia (F60): obsługa folderu wydzielona do osobnej klasy z testami (14 testów: podfolder o nazwie kopii, zapis przerwany w połowie, odmowa zmiany nazwy, brak uprawnienia); zachowanie bez zmian
- Zdjęcie paragonu (F59): plik źródłowy jest czytany tylko raz (kopia robocza w prywatnym katalogu, zawsze usuwana), więc działa też z dostawcą, który pozwala otworzyć zdjęcie jeden raz
- Stacja przy tankowaniu (F57): skrócenie nazwy do 60 znaków nie rozcina już znaku zapisanego parą (np. emoji)

## 0.2.15 (2026-11-12)
- Automatyczna kopia (F60), poprawki z przeglądu C43: zapis przerwany w połowie nie zostawia w folderze pustego lub uciętego pliku, który następnego dnia liczyłby się jako kopia; plik, któremu dostawca dopisał „ (1)” i nie pozwolił zmienić nazwy z powrotem, nadal podlega rotacji
- Zdjęcie paragonu (F59): uszkodzony nagłówek EXIF nie przerywa już zapisu zdjęcia, zdjęcie jest wtedy po prostu nieobrócone
- Testy maskowania sekretów (`ToyotaSecrets.sanitize`, `maskVin`) i zwalniania trwałego uprawnienia do folderu kopii
- Wydania: po opublikowaniu klucz podpisu jest usuwany z runnera także po błędzie

## 0.2.14 (2026-11-11)
- Automatyczna kopia (F60), poprawki z przeglądu agenta 3: kopia zapisana przed chwilą nigdy nie jest kasowana przez rotację (dotąd mogła, gdy w folderze leżało 10 plików z późniejszą datą); podfolder o nazwie kopii nie jest brany do rotacji; plik zapisany przez dostawcę pod inną nazwą dostaje z powrotem nazwę z datą, jeśli dostawca na to pozwala; zmiana albo wyłączenie folderu oddaje uprawnienie do poprzedniego; odmowa trwałego dostępu do folderu jest pokazana na karcie

## 0.2.13 (2026-11-11)
- Automatyczna kopia archiwum do folderu (F60, SPEC §60, plan C42): w „Kopia i eksport” wybierasz raz folder, a aplikacja po pierwszej udanej synchronizacji dnia zapisuje tam kopię archiwum (`toyota-companion-RRRR-MM-DD.json`, ten sam plik co ręczny eksport) i trzyma 10 ostatnich; kasuje tylko własne starsze kopie, inne pliki w folderze zostają; kopia liczy się dla przypomnienia o kopii; bez nowych uprawnień i bez sieci; plik nie jest szyfrowany i zawiera trasy z położeniem oraz VIN

## 0.2.12 (2026-11-11)
- Okna „Cele eco”, „Budżet miesiąca” i „Spalanie deklarowane” przewijają się z otwartą klawiaturą, więc „Zapisz” jest zawsze osiągalny na małym ekranie
- Korekta tankowania: dopóki zdjęcie paragonu się wczytuje, widać wskaźnik zamiast przycisku „Dodaj zdjęcie paragonu”, więc nie da się przypadkiem podmienić istniejącego zdjęcia
- Formularz wydatku zamknięty w trakcie importu zdjęcia nie zostawia kopii bez wpisu (pliki-sieroty i tak sprząta start aplikacji)
- Testy: reguła obrotu zdjęcia z EXIF (jednostkowo i na prawdziwym pliku), kontroler opon (7 przypadków: dodanie, odmowy, usunięcie ostatniej zmiany z zapomnieniem przypomnień, progi, błąd odczytu, wylogowanie), odnośnik zdjęcia w wierszu wydatku
- Dokumentacja: nazwa stacji jest kolumną bazy, więc trafia do Auto Backup tak jak trasy i tankowania (SECURITY, SPEC §57); README podaje zakres F1–F59 i §1–§59; kolejność wierszy PRD

## 0.2.11 (2026-11-11)
- Zdjęcie paragonu przy tankowaniu lub wydatku (F59, SPEC §59, plan C40, wariant a): systemowy wybór zdjęcia bez uprawnień i bez aparatu w aplikacji; zdjęcie skalowane do 1600 px i zapisane jako JPEG bez metadanych w prywatnym katalogu; ikona i podgląd w aplikacji; usunięcie wpisu kasuje zdjęcie; przy starcie sprzątanie osieroconych plików i odnośników; zdjęć nie ma w kopii Auto Backup, archiwum JSON ani CSV; baza Room v9 (migracja 8→9)
- Serie i rekordy przy celach eco (F58, SPEC §58, plan C39): w karcie „Cel miesiąca” liczba kolejnych pełnych miesięcy z osiągniętym celem spalania i jazdy na prądzie (najdłuższa w nawiasie), a od trzech pełnych miesięcy z jazdą najniższe spalanie i najwyższy udział prądu; miesiąc poniżej 50 km pomijany; zmiana celu zaczyna serię od jego miesiąca

## 0.2.10 (2026-11-11)
- Stacja przy tankowaniu (F57, SPEC §57, plan C38): opcjonalne pole „Stacja” przy tankowaniu (okno „Wykryto tankowanie”, formularz, korekta) z podpowiedziami ostatnich stacji; w „Dzienniku tankowań” wiersz na stację z liczbą tankowań, średnią ceną i orientacyjnym spalaniem od 3 interwałów; nazwa w CSV (ostatnia kolumna, z ochroną przed formułą) i w archiwum (stare pliki czytane bez błędu); baza Room v8 (migracja 7→8)
- Opony (F56): można usunąć błędnie wpisaną ostatnią zmianę kompletu (po potwierdzeniu; zapomina wysłane dla niej przypomnienia); linia „trasy sprzed pierwszej zmiany” podaje liczbę tras z odmianą; literówka „komplektu” poprawiona na „kompletu”
- Opony: dwa komplety, przebieg i przypomnienie (F56, SPEC §56, plan C37): w „Wydatkach” karta z datami zmian letniego i zimowego kompletu (opcjonalny przebieg z licznika), przebiegiem każdego kompletu z archiwum tras od daty zmiany i progami miesięcznymi oraz kilometrowymi (domyślnie puste); przypomnienie po synchronizacji raz na komplet i próg; ustawienia telefonu, bez bazy i bez eksportu JSON; wariant wg temperatur odłożony do LATER

## 0.2.9 (2026-11-11)
- „Opcje” przewijają się: po dodaniu kart „Wartość auta” i „Podsumowanie okresu” ekran nie mieścił się już na jednej stronie
- Podsumowanie okresu w powiadomieniu (F54, SPEC §54, plan C35): domyślnie wyłączone; po wyborze tygodnia albo miesiąca jedno powiadomienie za ostatni zakończony okres, przy pierwszej synchronizacji po jego końcu, między 8:00 a 22:00 (km, koszt paliwa i wydatków, l/100 km, udział prądu, w rozwinięciu rozbicie i porównanie z poprzednim okresem); pierwszy start i zmiana okresu tylko zapamiętują okres; kanał niskiego priorytetu; tylko lokalne archiwum
- Utrata wartości auta w koszcie całkowitym (F55, SPEC §55, plan C36): w „Opcjach” cena zakupu, data zakupu, szacowana wartość i data wyceny (ustawienie telefonu, bez VIN); w „Podsumowaniu roku” osobne wiersze „Utrata wartości (szacunek)” i „Z utratą wartości” obok gotówki F38; strata liniowo w dniach, po dacie wyceny nie rośnie, wartość ≥ cena daje 0 zł; starsza wycena niż 12 miesięcy dostaje podpowiedź; tylko lokalne dane i plik `settings`
- Najlepsza godzina wyjazdu (F53, SPEC §53, plan C34): w „Stylu jazdy” pod „Ten sam odcinek” do 5 najczęstszych odcinków z co najmniej 5 przejazdami: mediana czasu przejazdu i l/100 km wg pasma godziny startu (5–7 … 18–21, noc 21–5) i dnia (robocze, weekend); wniosek „najszybciej / najwolniej” od 2 komórek; tylko lokalne archiwum

## 0.2.8 (2026-11-10)
- Status: menu kafelków wraca na dół pierwszej strony, pod karty (jak przed v0.2.7) – decyzja właściciela po wypróbowaniu układu z kafelkami u góry; przewinięcie nadal jest zapamiętywane po powrocie z podstrony
- Kalkulator kosztu planowanej trasy (F52, SPEC §52, plan C33): na górze „Statystyk” wpisujesz kilometry i wybierasz rodzaj jazdy (cztery pasma tempa), a aplikacja pokazuje przedział litrów i zł z własnych tras tego rodzaju (kwartyle P25–P75 l/100 km; populacja: trasy o długości 0,5–2× wpisanych km, gdy ich co najmniej 10); cena z ostatniej wycenionej trasy albo ceny domyślnej; tylko lokalne archiwum

## 0.2.7 (2026-11-10)
- Maskowanie sekretów w komunikatach i diagnostyce (`ToyotaSecrets.sanitize`): zasłaniane są też goły `token=`, klucze kończące się na `token`, `password`, `secret` (`accessToken`, `refreshToken`, `client_secret`, `sessiontoken`) i poświadczenie po schemacie w nagłówku (`Authorization: Bearer …` → `Authorization: REDACTED`, samo `Bearer …` → `Bearer REDACTED`); zwykłe słowo „token” w zdaniu zostaje
- Powiadomienia Toyoty i diagnostyka (przegląd C32, U18 i U20): w powiadomieniach zdjęty zamaskowany prefiks VIN przed treścią, polskie nazwy dla znanych kategorii i typu, nieprzeczytane wyróżnione etykietą i pogrubioną datą; diagnostyka pokazuje wiersze etykieta–wartość z krótkim formatem dat, bez powtórzonego tytułu, z ikoną kopiowania; „Ostatnia synchronizacja” na statusie w tym samym krótkim formacie. Raport do schowka bez zmian
- Kategoria serwisowa i przyciski kopii (przegląd C32, U9 i U19): „Historia serwisowa” pokazuje potwierdzone przez właściciela 2026-11-10 znaczenia kodów Toyoty z kodem w nawiasie – `MNT` → „Przegląd okresowy (MNT)”, `VDE` → „Wydanie auta (VDE)” (EN: „Scheduled maintenance”, „Vehicle delivery”); etykieta wiersza to „Kategoria”/„Category”, a nieznany kod zostaje bez zmian; „Kopia i eksport” – kafelek daty ma podpis „Ostatnia kopia”/„Last backup”, a pełnym przyciskiem zostaje tylko „Eksportuj archiwum”; eksporty CSV i kopia w chmurze są obrysowane jak „Importuj archiwum” (logika, stany `enabled` i ikony bez zmian)
- Krótkie trasy i zimny silnik (F50, SPEC §50, plan C30): karta w „Statystykach” z trasami w pasmach długości (poniżej 2, 2–5, 5–10, 10–25, od 25 km): udział tras i km, l/100 km pasma jako Σ litrów / Σ km, nadwyżka krótkich tras wobec tras od 10 km (l/100 km, w archiwum litry i zł) i porównanie zimnego startu (co najmniej 3 h od poprzedniej trasy) z ciepłym; liczby dopiero od progu liczności (5 tras na pasmo, 10 po każdej stronie porównania); czysta logika w Pythonie (wzorzec) i `core/domain`, tylko lokalne archiwum, bez sieci i bez nowego przechowywania
- Czytelność podstron, druga część (przegląd C32, U8–U9, U11–U14, U16–U17): kafelki menu na statusie zaraz pod przyciskami, karty pod nimi; „Lokalizacja” – „Last Parked” po polsku („Ostatnie parkowanie”), jedna linia czasu (druga data tylko przy różnicy ≥ 1 h) i nazwa „Dom”/„Praca”, gdy pozycja leży do 150 m od znanego miejsca (porównanie tylko w pamięci); „Historia serwisowa” jako wiersze etykieta–wartość (kod kategorii Toyoty bez tłumaczenia); „Pogoda i spalanie” – kafelki „Trasy / km” raz na górze, wiersz koszyka bez łamania na wąskim ekranie; lista tras – cena za litr tylko tam, gdzie się zmienia (przy najnowszej trasie każdej serii o tej samej cenie), i przy najnowszej trasie miesiąca; „Stan techniczny” jako karta „Stanu pojazdu” (osobny odczyt i błąd, bez słowa „backend”), kafelek znika; tygodnie na prądzie – jeden wiersz na tydzień z procentem i paskiem, bez minut; „Stan pojazdu” – zdanie na górze („Wszystko zamknięte i zablokowane” albo liczba odstępstw) i odstępstwa pogrubione w kolorze ostrzeżenia
- Ślad CO₂ (F51, SPEC §51, plan C31): szacunek z przepalonych litrów (2,3 kg CO₂/l benzyny, źródło Natural Resources Canada) w osobnej linii nagłówka miesiąca na liście tras i w „Podsumowaniu roku” (ekran, z podpowiedzią o zakresie, i tekst do udostępnienia); kg poniżej 1000 kg, tony „2,05 t” od 1000 kg, jednostka przy liczbie twardą spacją; bez prądu, produkcji i utylizacji auta; liczone lokalnie, bez sieci i bez nowego przechowywania
- Pogoda i spalanie (przegląd C32, U15): stopka z atrybucją Open-Meteo ma własne tło i odstęp od paska nawigacji systemu, więc nie nachodzi na przewijaną treść; atrybucja nadal jest stale widoczna (CC BY 4.0)
- Czytelność podstron (przegląd C32, U1–U7, U10): jeden format liczb w całej aplikacji (`TripsFormatting.number`: twarda spacja między tysiącami – „4 887 km”, „1 115,0 km”, także przebieg na liście tankowań i liczniki tras/postojów); podpisy słupków nie są już ucinane (tygodnie na prądzie „24.08” w całości, miesiące wyniku eco jako skróty „kwi”, „cze”; przy 12 słupkach na wąskim ekranie co drugi podpis); kafelki liczb trzymają „1 263,84 zł” w jednej linii; „Ten sam odcinek” ma tekst na całą szerokość i przycisk pod nim; trend spalania w pigułce bez podwójnej strzałki; „Postoje” bez powtórzonych liczb; ekran statusu zachowuje przewinięcie po powrocie z podstrony (po wylogowaniu zaczyna od góry)
- Budżet miesięczny (F48, SPEC §49, plan C28): karta „Budżet miesiąca” na ekranie statusu z jednym opcjonalnym limitem na telefon na paliwo i wydatki poza paliwem; postęp liczony tylko z lokalnego archiwum (koszt jazdy z tras, wydatki wg daty poniesienia), limit w ustawieniach telefonu przeżywa wylogowanie; karta niezależna od statusu Toyoty, bez sieci i bez budzenia auta; ostatnie dobre dane zostają przy błędzie odczytu
- Powiadomienie o budżecie (F49, SPEC §49, plan C29): kanał „Budżet”, jedno ostrzeżenie od 80% (cały procent HALF_UP, treść z kwotą „Zostało”) i jedno przy faktycznym przekroczeniu limitu (wydano > limit), raz na miesiąc i próg; kontrole serializowane, publikacja poza wątkiem UI (80 po 100 ciszą, 100 po 80 powiadomieniem); trigger po udanej synchronizacji i po zmianie wydatków; przełącznik w „Opcjach” domyślnie włączony; reuse `POST_NOTIFICATIONS` i jednej prośby z §13.2, treść tylko miesiąc/kwoty/procent bez VIN i GPS

## 0.2.6 (2026-11-09)
- Eksport CSV tankowań i wydatków (F47, SPEC §48, plan C27): dwa nowe arkusze w sekcji „Arkusz kalkulacyjny” obok tras – potwierdzone tankowania (data, licznik, poziomy, litry, cena, koszt, źródło litrów, „do pełna”) i wydatki poza paliwem (data, kategoria, kwota, notatka); ten sam format polskiego arkusza, bez VIN, GPS i `id`; przy pustej liście aplikacja nic nie zapisuje (systemowy wybór pliku może wcześniej utworzyć pusty plik), a eksport nie zmienia daty kopii archiwum
- CSV injection: komórka tekstowa z pierwszym nie-białym znakiem `= + - @` dostaje `'` na samym początku, liczby (`-1`) pozostają liczbami, a komórki z wiodącym/końcowym białym znakiem lub tabulatorem są w cudzysłowie

## 0.2.5 (2026-11-09)
- Historia serwisowa Toyoty jako kafelek „Historia serwisowa” (F44, SPEC §45, plan C25): data, przebieg z jednostką, kategoria, czynności i dealer pod jedną etykietą „Dealer” (`servicingDealer`, fallback `serviceProvider`, oba puste = „brak danych”); bez numeru RO, notatek, identyfikatora wpisu i flagi wpisu właściciela
- Powiadomienia Toyoty jako kafelek „Powiadomienia” (F45, SPEC §46, plan C25): data, stan przeczytania, kategoria i typ, treść; wszystkie wpisy od najnowszego, VIN w treści maskowany do czterech znaków, konto bez powiadomień to „brak danych”, nie błąd
- Oba ekrany tylko do odczytu z chmury Toyoty, bez `refresh_status()` i bez zapisu na telefonie; kształt pól do potwierdzenia sondą `TOYOTA_PROBE=structure`
- Diagnostyka synchronizacji jako kafelek „Diagnostyka” (F46, SPEC §47, plan C26): czasy ostatniego udanego pobrania pojazdów/konta, telemetrii i tras, czas stanu auta z Toyoty, czas i kod ostatniego błędu (np. 429, 403), liczniki archiwum; raport do schowka i do udostępnienia bez VIN, GPS i tokenów; odczyt lokalny, bez budzenia auta
- Po chwilowym błędzie lub 403/404 ekrany Toyoty zachowują ostatnie dobre dane i pokazują komunikat błędu nad nimi, zamiast czyścić ekran (SPEC §47, dotyczy §42–§46)
- Baza Room 7: nowe kolumny diagnostyczne `sync_state` (czasy kroków i kod HTTP ostatniego błędu), migracja automatyczna 6→7, stary wiersz bez zmian
- Poprawki z przeglądu C26 (F44–F46, SPEC §45–§47): raport diagnostyki maskuje też goły VIN w komunikacie (ostatnie cztery znaki, także dla krótkich wartości) i pokazuje komunikat tylko razem z rodzajem błędu; kod HTTP tylko z zakresu 100–599 (`-1` = brak odpowiedzi → brak kodu); czas telemetrii liczony po zapisach, jak trasy; świeższy odczyt wygrywa przy dwóch `load()`; linia „Dane poniżej pochodzą z ostatniego udanego odczytu”; wersja aplikacji nigdy nie jest pusta; pusty VIN strony powiadomień traktowany jak brak

## 0.2.4 (2026-11-08)
- Koszt tras po pierwszym potwierdzonym tankowaniu: paliwo, które zostało w baku, ma cenę domyślną, więc cena w baku to średnia ważona z nią (np. 6,175 zamiast 5,92 zł/l), a nie sama cena tankowania (poprawka ADR-005, SPEC §4, §6)

## 0.2.3 (2026-11-08)
- Stan pojazdu, lokalizacja i stan techniczny z chmury Toyoty, tylko do odczytu i bez budzenia auta (F41–F43, SPEC §42–§44); dokładna pozycja auta tylko w pamięci, na mapie i w linku `geo:` po dotknięciu (ADR-022)
- Archiwum tras zapisuje jazdę autostradą i ponad dozwoloną prędkością podawaną przez Toyotę (F40, baza Room v6)
- Przebieg auta na ekranie statusu; wykres poziomu paliwa z osią, datami i znacznikami tankowań
- Wydatki pokazują też koszt paliwa z tras (wiersz i słupki miesięcy); cena domyślna paliwa przeniesiona z menu do „Opcji”
- Jeden odczyt archiwum tras po synchronizacji zamiast kilku – wspólna kopia listy dla widżetu, prognozy, kart i ekranów (SPEC §10.1)
- Porządki z przeglądu C22: nowszy odczyt ekranu zawsze wygrywa ze starszym (pogoda, statystyki, podsumowanie roku, styl jazdy, postoje, karta spalania, prognoza), wydatki zapisywane po kolei bez zgubionych zmian, strona cen czytana do 2 MB, data ostatniej synchronizacji bez `String.format`
- Cele eco: miesięczny cel spalania i jazdy na prądzie, karta „Cel miesiąca” na ekranie statusu, wynik poprzedniego miesiąca i linia w widżecie (F39, SPEC §40)
- Koszt całkowity auta w „Podsumowaniu roku”: paliwo i wydatki, zł/km, średnio na miesiąc, udział paliwa, największe kategorie i zmiana rok do roku (F38, SPEC §39, ADR-020)

## 0.2.2 (2026-11-08)
- Wydatki poza paliwem opisane w PRD (F37), SPEC §38 i ADR-018, z testami; kwota przyjmuje też twardą spację między tysiącami
- Konto Toyoty z kilkoma autami: komunikat mówi wprost, że aplikacja obsługuje jedno konto z jednym autem (ADR-019), zamiast obiecywać wybór
- Token Toyoty odnawiany raz, gdy synchronizacja, mapa trasy i zapis przebiegów pytają równocześnie (jedno logowanie zamiast kilku na to samo konto)
- Poprawna odmiana liczebników: „1 dzień”, „minęły 3 dni”, „1 trasa”, „3 trasy”, „1 przebieg” zamiast „1 dni”, „1 tras”
- Ekran statusu odświeża liczniki i czas ostatniej synchronizacji po synchronizacji w tle i po powrocie do aplikacji (SPEC §9.3)

## 0.2.1 (2026-11-08)
- Ikony Material Symbols zamiast emoji na kartach, kafelkach, przyciskach i w wierszach (SPEC §10.4); emoji zostają tylko przy symbolach pogody
- Jasny motyw: czerwień Toyoty przyciemniona do `#C8001A` dla tekstów i przycisków, żeby kontrast wynosił co najmniej 4,5:1 (SPEC §10.4)
- Build release zmniejszany przez R8 i bez nieużywanych zasobów (ADR-017): APK spadł z 30,9 MB do 4,3 MB, reguły w `proguard-rules.pro`; `mapping.txt` wydania zostaje jako artefakt workflow `Release`
- Aktualizacja: gdy wydań nie ma, aplikacja sprawdza też samo repozytorium; brak repozytorium to błąd „Nie znaleziono repozytorium wydań”, a nie „masz najnowszą wersję” (SPEC §37)
- Android Auto w wersji wydanej: własna lista hostów Google (`car_hosts_allowlist`) zamiast prywatnego zasobu przykładowego biblioteki, który mógł zniknąć przy aktualizacji (SPEC §35)
- Czytelność: kolorowe teksty (kafelki, pigułki, wartości pasków, wiersze list) mają kontrast co najmniej 4,5:1 w jasnym i ciemnym motywie; miesiąc bez kosztu nie ma słupka; czytnik ekranu pomija ozdobne emoji, czyta słupek z miesiącem razem i opisuje wykres poziomu paliwa (SPEC §10.4)
- Wydanie: workflow `Release` publikuje tylko APK podpisane kluczem wydań (odcisk SHA-256 przypięty w `release.yml`); aktualizacja: błąd zapisu pliku w telefonie ma własny komunikat zamiast „Brak internetu”

## 0.2.0 (2026-11-06)
- Aktualizacja aplikacji z GitHub Releases w „Opcjach” (F36, SPEC §37, ADR-016): sprawdzenie i pobranie tylko po dotknięciu, kontrola rozmiaru, SHA-256, pakietu, wersji i podpisu przed instalatorem systemu; workflow `Release` (tag `v*`) buduje podpisane APK i sprawdza w nim wersję z tagu
- Synchronizacja i ekran pogody liczą datę przez `atZone().toLocalDate()` zamiast `LocalDate.ofInstant` (metoda z API 34): na Androidzie 10–13 dawało to `NoSuchMethodError`, którego `catch (Exception)` nie łapie, więc synchronizacja kończyła się po cichu, a ekran pogody zostawał na „Ładowanie” (SPEC §8, §23)
- 401 z API Toyoty → jednorazowe odnowienie tokenu i powtórzenie żądania, nieudane odnowienie = prośba o ponowne logowanie
- Wylogowanie czyści też listę wydatków
- Odświeżanie widżetu poza wątkiem UI
- Lint Androida (`:app:lintDebug`) w CI: brak sprawdzenia uprawnienia `POST_NOTIFICATIONS` przy powiadomieniu i użycie metody spoza API 29 blokują build; test `ApiLevelGuardTest` pilnuje, żeby klasy `core` i `app` nie nazywały metod `java.time` z API 34 (bez desugaringu)
- Backend: zawinięty zbyt długi wiersz dokumentacji `temperature_bucket` (E501 w `app/domain/weather.py`)
- Karta kosztów: nagłówek to średnia na miesiąc, suma całego archiwum podpisana okresem (SPEC §24)
- Czytelniejszy ekran statusu: karty, duże liczby, kolorowy trend, kafelki menu, grupowanie tysięcy (SPEC §10.4)
- Jazda na prądzie w tygodniach w „Statystykach” (F35, SPEC §36)
- Android Auto (F34): ekran szablonowy IoT tylko do odczytu, Car App Library 1.7.0 (SPEC §35, ADR-014)
- Mapa ciepła powtarzanych odcinków: przejazdy pokolorowane spalaniem (F33, SPEC §34)
- Zapis przebiegów starszych tras przyciskiem na ekranie „Trasy” (F32, SPEC §33)
- Widżet na ekran główny: spalanie, trend, cena i prognoza (F31, SPEC §32)
- Alert o rosnącym spalaniu trzy miesiące z rzędu poza zimą (F30, SPEC §31)
- Spalanie deklarowane wpisywane przez właściciela i porównanie ze średnią (F29, SPEC §30)
- Podsumowanie roku (F28) z udostępnieniem tekstu (SPEC §29)
- Rodzaj jazdy (wolna jazda, miasto, płynnie, trasa) przy każdej trasie na liście (F27)
- Pogoda dla tras z dzisiaj z usługi prognoz Open-Meteo (archiwum kończy się na wczoraj)
- Koszty miesięczne i suma całego okresu na ekranie statusu (F26, SPEC §24)
- Pogoda na liście tras (F25): symbol, słowo i temperatura dnia przy każdej trasie; kod pogody w pamięci (Room v4)
- Pogoda pobierana automatycznie po synchronizacji i przy otwarciu ekranu, z przełącznikiem (SPEC §23, ADR-013)
- Prędkość i temperatura (F24): tabela pasm tempa × temperatura dnia z różnicą zimą (SPEC §28)
- Przebieg trasy na mapie (F23): GPS z Toyoty dociągany przy otwarciu mapy, zielony na prądzie, zapis w Room v3 (SPEC §27, ADR-012)
- Cena ze stacji (F22): wybór źródła ceny – ręcznie, Auchan Szczęśliwa albo WATIS z trojmiasto.pl (SPEC §25, ADR-011)
- Mapa w aplikacji (F21): dotknięcie trasy lub miejsca od razu pokazuje mapę OpenStreetMap (SPEC §26, ADR-010)
- Spalanie na ekranie statusu (F20): średnia z całego okresu, słupki miesięczne i trend (SPEC §24)
- Pogoda i spalanie (F15): trasy wg temperatury i opadów dnia, Open-Meteo pobierane po dotknięciu, cache w Room v2 (SPEC §23, ADR-009)
- Dotknięcie trasy na liście otwiera jej start lub koniec w aplikacji z mapą (SPEC §10.3)
- Tempo jazdy a spalanie (F19): pasma średniej prędkości w „Statystykach” z dopłatą za wolną jazdę; przycisk „Otwórz w mapie” w „Postojach”
- Szkielet repozytorium i specyfikacja domeny (docs/SPEC.md)
- Logika domeny: wykrywanie tankowań, potwierdzanie ceny, koszt tras (76 testów)
- Dokumentacja procesu: PRD, ARCHITECTURE, DECISIONS, ROADMAP, SECURITY, DOD, AGENTS.md
- Narzędzia jakości backend: ruff (format+lint) + mypy strict dla app/domain, requirements-dev.txt z wersjami, CI GitHub Actions (ruff/mypy/pytest, akcje na SHA) + skan sekretów gitleaks
- Decyzja ADR-006: aplikacja tylko na telefonie, klient Toyoty w Kotlinie
- Projekt Android (AGP 9.4.1, Kotlin 2.4.21, Compose): moduł `core` z portem domeny (76 testów) + szkielet `app`
- CI: build i testy Androida
- Klient Toyoty w Kotlinie (`core/toyota`): logowanie OAuth, odświeżanie tokenu, ponowienia 429/5xx, pojazdy, telemetria, trasy z paginacją, mapowanie na domenę (33 testy, bez sieci)
- NOTICE (MIT pytoyoda), THIRD_PARTY_LICENSES.md, wyjątki gitleaks dla fikcyjnych JWT i publicznego klucza aplikacji
- ADR-005: koszt trasy = średnia ważona ceny paliwa w baku (43 l); `tank_price_after_refuel`/`tankPriceAfterRefuel`
- Domenowe pochodzenie litrów: `liters_source` (receipt/estimate/derived) i `filled_to_full`
- ADR-005 poprawka: średnia ważona liczona względem sumy wymieszanego paliwa (wynik zawsze między cenami); szacunek z czujnika i tankowanie z samą ceną aktualizują cenę w baku
- Kanoniczne `id` tankowania: UTC ISO-8601 z `Z` (Python = Kotlin `Instant.toString()`)
- Telemetria: poziom baterii i zasięg elektryczny; daty bez strefy interpretowane jako UTC
- Archiwum tras: DTO zachowuje współrzędne start/koniec, `scores`, `hdc`, `durationIdle`, `maxSpeed`, `nightTrip`; paginacja wykrywa pętlę i ujemny offset
- Synchronizacja w `core` (SPEC §8): interfejsy repozytoriów z testem kontraktowym, `TripRecord` z polami archiwum, `ToyotaGateway`, `SyncEngine` (okno 365 dni, zakładka 2 dni, deduplikacja, wykrywanie tankowań, przeliczenie kosztów, błędy bez utraty danych, jedna synchronizacja naraz)
- Android: uprawnienie `INTERNET`; `backend/pyproject.toml` bez nieużywanych zależności (pytoyoda, FastAPI, uvicorn)
- `:core:liveCheck` – ręczny test klienta na prawdziwym koncie MyToyota (dane logowania ze zmiennych środowiskowych, tylko odczyt, poza CI)
- Baza Room 3 w `app/data/db` (v1, schemat w `app/schemas`): trasy, tankowania, odczyty paliwa, koszty, pojazdy, stan synchronizacji; `Room*Repository`; `RepositoryContract` przeniesiony do `core/testFixtures` i uruchamiany na pamięci (core, 163 testy bez zmian) oraz na Room (app, Robolectric, 15 scenariuszy + 6 testów konwerterów/schematu)
- Bezpieczne przechowywanie sekretów (ADR-007): `SecretCipher`/`AndroidKeystoreCipher` (AES-256-GCM, Keystore), `EncryptedSecretStore`, `CredentialStore`, `KeystoreTokenStore`; synchronizacja w tle: `SyncWorker`, `SyncScheduler` (`toyota-sync` co 30 min, sieć, backoff 30 s), `AppContainer`/`ToyotaApp` z ręcznie wyłączonym inicjalizatorem WorkManagera; `ToyotaGatewayFactory` w core (app: 40 testów, core: 163)
- Weryfikacja loginu w `core`: `LoginCheck`/`LoginFailure`/`classifyLoginFailure` i `ToyotaGatewayFactory.verifyLogin` (tylko logowanie, świeży `InMemoryTokenStore`, bez `refresh_status`; 8 testów klasyfikacji błędów)
- Pierwszy UI (`app/ui`, SPEC §9): ekran logowania MyToyota i ekran statusu synchronizacji (`SessionController` ze `StateFlow` zamiast ViewModela, `LoginScreen`, `StatusScreen`, `AppRoot`, `Texts`); po sukcesie zapis danych i tokenu oraz `SyncScheduler.onLogin`; „Synchronizuj teraz” w procesie, „Wyloguj” czyści token i dane oraz anuluje `toyota-sync` i `toyota-sync-now`, archiwum Room zostaje; `AppContainer.onLoggedIn` usuwany (zastępuje go `SessionController`) (app: 64 testy, core: 171)
- Odświeżenie wyglądu UI (C1b): `ToyotaTheme` w Material 3 (jasny/ciemny wg systemu, dynamiczny kolor na Android 12+, poniżej paleta z czerwienią Toyoty), edge-to-edge (`enableEdgeToEdge`, przezroczyste paski w `themes.xml` + wariant nocny, paddingi z `Scaffold`, `imePadding`), ekran logowania jako wyśrodkowany formularz (max 480 dp, `OutlinedTextField`, autouzupełnianie przez `contentType`, przyciski tekstowe „Pokaż”/„Ukryj”, karta błędu w `errorContainer`), ekran statusu z `TopAppBar`, `PullToRefreshBox` (powtarza tylko odczyt lokalnej bazy – `SessionController.reload`, bez API Toyoty), karta liczników, chip stanu, `HorizontalDivider` i `AlertDialog` potwierdzającym „Wyloguj”; testy: `SessionControllerTest` +2 scenariusze odświeżania (app: 66 testów, core: 171)
- Lista tras z kosztem (SPEC §10): `SyncEngine.trips()` – trasy bieżącego VIN od najnowszej, koszty jednym odczytem `costs.all()` (bez zapytania na trasę), brak VIN = pusta lista, bez sieci i bez blokady synchronizacji; w `app` czyste funkcje `groupTripsByMonth` (miesiąc z `trip.start` w przekazanej strefie, sumy km/l/zł, licznik tras bez ceny, `totalCost = null` gdy brak ceny) i `TripsFormatting` (przecinek, `HALF_UP`, własna tablica 12 nazw miesięcy, start `29.10 14:05`, niezależne od `Locale`); ekran `TripsScreen` (`Scaffold` + `TopAppBar` z `TextButton` „Wstecz”, `BackHandler`, `LazyColumn` z kluczami `month-*`/`trip.id`, `contentPadding` z `innerPadding`, wiersz trasy pokazuje pod kosztem cenę za litr · a przy cenie domyślnej także „cena domyślna” · bez ceny tylko „brak ceny”, stany ładowanie/pusto/błąd bez treści wyjątku, odczyt na `Dispatchers.IO` z `produceState`, `CancellationException` przepuszczana), wejście przez przycisk „Trasy” na ekranie statusu, przełączanie ekranów enumem `Screen` w `rememberSaveable` (`LaunchedEffect` resetuje po wylogowaniu), `AppContainer.tripsLoader` jako jedyne wejście do bazy; brak GPS i VIN na ekranie; testy: core +7 (`trips_*`, w tym licznik zapytań kosztów na 500 trasach), app +23 (`TripsGroupingTest`, `TripsFormattingTest`, `TextsTest` objęło nowe teksty) (app: 89 testów, core: 178)
- Formularz ceny tankowania (SPEC §11): w `core` `pendingRefuels()`, `confirmRefuel(...)` i `dismissRefuel(id)`
  zwracają `RefuelChange` (`Done`, `NotFound`, `NotPending`, `Invalid`, `NoVehicle`); zapis i przeliczenie kosztów
  idą pod tym samym `mutex` co synchronizacja, ale przez `withLock`, więc potwierdzenie ceny czeka na pracującą
  synchronizację zamiast zostać pominięte (inaczej niż `fullSync` z `tryLock`); walidacja i wyliczenia wyłącznie
  przez domenowe `confirmRefuel`/`dismissRefuel` (§2, §3), `litersSource` nadal wyborem domeny; w `app` czyste
  `parseRefuelAmount` (przecinek albo kropka, puste = wielkość do wyliczenia) i `checkRefuelForm` (kombinacje z §2
  i znak wartości po polsku) oraz `RefuelFormatting` (czas ze strefą, `20% → 80%`, przebieg `12 345 km` ze spacją
  i `HALF_UP`, bez `Locale`); stan trzyma `RefuelController` na scope'ie aplikacji, żeby zapis przeżył wyjście z
  ekranu, z `reset()` i licznikiem generacji (późny wynik po wylogowaniu nie przywraca listy); ekrany „Tankowania”
  i „Cena tankowania” (`KeyboardType.Decimal`, wartości w `rememberSaveable`, „Do pełna” tylko przy litrach,
  `AlertDialog` przy odrzucaniu, błąd w karcie `errorContainer`); wejście z ekranu statusu przyciskiem „Podaj cenę
  tankowania (N)”, powrót z listy na status odświeża liczniki (`session.reload()` w callbacku nawigacji, nie w
  `LaunchedEffect`); enum `Screen` o `Refuels` i `RefuelForm`, id edytowanego wpisu w `rememberSaveable`;
  `Texts.TRIPS_BACK` zastąpione przez `Texts.BACK`; testy: core +14 (m.in. potwierdzenie samą ceną, litry i kwota,
  zła kombinacja, wpis innego VIN-u i czekanie na trwającą synchronizację), app +27 (`RefuelFormTest`,
  `RefuelFormattingTest`, `RefuelControllerTest`, `TextsTest`) (app: 116 testów, core: 192)
- `openForm(id)` czyta listę, gdy jej jeszcze nie ma albo odczyt był błędny – bez tego formularz po śmierci procesu czekałby w nieskończoność na „Ładowanie…”.
  `NotFound`, `NotPending` i `NoVehicle` przeładowują listę obok komunikatu, a wyjątek bazy ma własną treść (`Texts.REFUEL_SAVE_FAILED`). Przycisk „Podaj cenę tankowania (N)” nie jest blokowany na czas synchronizacji, bo potwierdzenie ceny czeka na `mutex` (SPEC §11.1).
- Domyślna cena paliwa jako ustawienie telefonu (SPEC §12, PRD F2b): `SyncEngine` dostaje
  `defaultPriceProvider: suspend () -> BigDecimal?` (domyślnie `config.defaultPrice`) i czyta go przy każdym
  `recomputeAndSave`, więc zmiana ceny jest widoczna także w synchronizacji w tle bez restartu aplikacji; nowa
  operacja `recomputeCostsNow(): CostRecompute` (`Done(tripsCosted)` / `NoVehicle`) liczy pod `mutex.withLock`, czyli
  czeka na trwającą synchronizację zamiast być pominięta — bez sieci i bez zmian w `SyncState`; `core/domain`,
  schemat Room i interfejsy repozytoriów bez zmian. W `app`: `settings/SettingsStore` (SharedPreferences `settings`,
  nie `secrets` — cena nie jest sekretem; tekst `toPlainString`, śmieci czytane jak brak ceny), `parseDefaultPrice`
  (przecinek albo kropka, puste pole to błąd, zaokrąglenie do 0,001 ROUND_HALF_UP jak ceny z §2 i dopiero potem sprawdzenie `<= 0` (wartość zaokrąglająca się do zera jest odrzucana),
  `DefaultPriceController` na scope'ie aplikacji (`reset()` i licznik generacji; wylogowanie nie czyści ceny, bo to
  ustawienie telefonu) oraz ekran „Cena domyślna” z jednym polem, „Zapisz”, „Usuń cenę domyślną” z `AlertDialog` i
  wejściem z ekranu statusu (`Texts.defaultPricePrompt` pokazuje zapisaną cenę); enum `Screen` o `DefaultPrice`;
  `NoVehicle` i samo nieudane przeliczenie nie cofają zapisanej ceny — przeliczy ją najbliższa synchronizacja.
  Testy: core +6 (cena z dostawcy czytana przy każdym przeliczeniu i raz na przeliczenie, potwierdzone tankowanie
  wygrywa z ceną domyślną, `fullSync` zna aktualną cenę, `recomputeCostsNow` czeka na trwającą synchronizację i
  zgłasza brak pojazdu), app +24 (`SettingsStoreTest`, `DefaultPriceFormTest`, `DefaultPriceControllerTest`,
  `TextsTest`) (app: 140 testów, core: 198)
- UI: pytanie o cenę zaraz po tankowaniu (`RefuelNotifier`, `RefuelPromptController`, SPEC §13): kanał
  „Tankowania” (`IMPORTANCE_HIGH`) melduje każde nowe tankowanie bez ceny — hak w dekoratorze `SyncRunner` w
  `AppContainer`, więc działa i w `SyncWorker`, i w „Synchronizuj teraz”. `PendingIntent` (`FLAG_IMMUTABLE`,
  `requestCode` = id powiadomienia `NOTIFICATION_ID_BASE + Math.floorMod(id.hashCode(), 100000)`) otwiera
  `MainActivity` (`launchMode="singleTop"`, `onNewIntent`) z extra `refuel_id`, a `AppRoot` idzie od razu na
  pełny formularz ceny z fokusem w polu (`showKeyboardOnFocus`). Zbiór powiadomionych id i flaga „pytaliśmy już o
  uprawnienie” trafia do `SettingsStore` (`refuel_notified_ids`, `notifications_asked`), a `cancel` kasuje
  powiadomienie, gdy wpis przestaje czekać (`RefuelController.onResolved` albo `RefuelPromptController`).
  W aplikacji okno `RefuelPromptDialog` dla najnowszego tankowania bez ceny: „Zapisz” przez
  `SyncEngine.confirmRefuel` (§11.2) i `session.reload()`, „Później” wycisza tylko ten wpis do końca procesu,
  „Więcej” otwiera formularz C3. Decyzję podejmuje czysta funkcja `refuelPromptTarget` (`RefuelPromptTest`), a
  stan trzyma `RefuelPromptController`: `priceText` przeżywa obrót ekranu, `reset()` przy wylogowaniu kasuje
  wyciszenie. Okno anuluje powiadomienie tego tankowania i nie pojawia się na liście tankowań ani na żadnym
  formularzu; `NotFound`/`NotPending` przechodzi do następnego wpisu bez błędu, błąd zapisu zostaje w oknie.
  Uprawnienie `POST_NOTIFICATIONS` (API 33+) pytane raz po zalogowaniu na ekranie statusu
  (`shouldAskNotificationPermission`, `rememberLauncherForActivityResult`), decyzja bez wartości
  domyślnej — `MainActivity` podaje `container.askNotificationPermission` przez `AppRoot` do `StatusScreen`;
  odmowa nic nie blokuje, a powiadomienie przyjdzie, gdy uprawnienie zostanie przyznane. Dodana ikona
  `res/drawable/ic_stat_refuel.xml` — aplikacja nadal nie ma ikony launchera (poza zakresem C5).
  Po przeglądzie: zimny start z powiadomienia czeka na wczytanie logowania (`LaunchedEffect(deepLinkRefuelId,
  loggedIn)`), `post()` zwraca `Boolean`, więc cofnięte w trakcie uprawnienie nie oznacza wpisu, `cancel` jest
  `suspend` i dotyka `SettingsStore` na `io`, zmiana ekranu decyduje z ostatniego odczytu (`screenChanged()`,
  `resolvedElsewhere(id)`) bez czytania bazy, a `NoVehicle` w formularzu C3 nie anuluje powiadomienia.
  Po teście na emulatorze: fokus i klawiatura formularza otwartego z powiadomienia przy zimnym starcie (efekt
  w gałęzi z polem, nie przed „Ładowanie…”), flaga wejścia z powiadomienia w `remember` (obrót nie ściąga kursora
  z powrotem do ceny), marginesy linii z datą i karty błędu w formularzu C3.
  `core` bez zmian; testy: app +41 (`RefuelNotifierTest` z Robolectric, `NotificationPermissionTest`,
  `RefuelPromptTest`, `RefuelPromptControllerTest`, `SettingsStoreTest`, `TextsTest`, `RefuelControllerTest`)
  (app: 181 testów, core: 198)
- Domena: szacunek litrów z czujnika (PRD F2a, SPEC §2a) — `estimate_refuel_liters` / `estimateRefuelLiters`
  (`(poziom po − poziom przed) % × 43 l`, 0,001 l `HALF_UP`, `None` bez skoku, przy poziomach poza zakresem albo
  wyniku zaokrąglonym do 0); §6 liczy szacunek tą samą funkcją, więc przyjęty szacunek daje tę samą cenę w baku co
  sama cena. `SyncEngine.confirmRefuel` przyjmuje opcjonalne `litersSource` (UI poda `ESTIMATE` tylko po jawnym
  przyjęciu szacunku); walidacja nadal wyłącznie w domenie. SPEC §2: kwota przy `ESTIMATE` jest szacunkowa, a F9
  bierze tylko `RECEIPT`. Testy: Python +8, core +10 (8 w `RefuelOpsTest` o nazwach jak w Pythonie, 2 w
  `SyncEngineTest`) (Python: 84, core: 208)
- UI: szacunek litrów w formularzu ceny (PRD F2a, SPEC §11.2, §11.3): wiersz „Szacunek z czujnika: ok. N l” z „Użyj
  szacunku”, po przyjęciu „Litry z szacunku czujnika” i „Z paragonu”; litry w pełnej precyzji domeny
  (`RefuelFormatting.litersInput`); `checkRefuelForm(..., litersFromEstimate)` daje `ESTIMATE` tylko dla pary cena +
  litry, a szacunek z kwotą bez ceny to błąd pola „Cena”. Okno „Wykryto tankowanie” bez zmian. Testy: app +12
  (`RefuelFormTest`, `RefuelFormattingTest`, `TextsTest`, `RefuelControllerTest`) (app: 193 testy, core: 208, Python: 84)
- Odporność na błędy lokalnego archiwum (SPEC §8.4, §8.5, §9.3): nowy rodzaj błędu `STORAGE` (ponawiany);
  `SyncEngine.fullSync`/`recomputeCosts` zamieniają każdy wyjątek bazy na `Failed(STORAGE)` z samą nazwą klasy
  w komunikacie, zapis błędu w stanie jest odporny na zepsutą bazę, a błąd zapisu odczytu albo wykrytego tankowania
  nie udaje już „telemetria niedostępna” (tankowanie nie przepada za wynikiem `Ok`). „Synchronizuj teraz” nie
  zostaje w stanie „synchronizuję”, „Wyloguj” zawsze kończy na logowaniu, `uiScope` ma `CoroutineExceptionHandler`
  (log tylko z nazwą klasy), nieznany rodzaj błędu w bazie czyta się jako brak. Testy: core +8, app +3
  (app: 196 testów, core: 216, Python: 84)
- Kopia archiwum (PRD F7, F8, SPEC §14): eksport całego archiwum (pojazdy, trasy z GPS, tankowania, odczyty paliwa)
  do pliku JSON przez systemowy wybór pliku, po ostrzeżeniu o GPS i VIN; import bez duplikatów (trasy i tankowania po
  `id`, odczyty po `(vin, ts)`, pojazdy po VIN), tankowanie oczekujące w telefonie przejmuje cenę z pliku, odrzucone
  zostaje odrzucone i jest liczone jako pominięte; koszty przeliczane po imporcie. Format w `core/data/ArchiveFile.kt`
  (koperta z `format`/`version`, własne serializery `Instant`/`BigDecimal`, `Unsupported`/`Corrupt` zamiast wyjątków),
  limit importu 20 MB. Na statusie przycisk „Kopia archiwum”, data ostatniej kopii i przypomnienie, gdy kopii nie było
  albo minęło > 30 dni (`backupReminder`, `SettingsStore.lastArchiveExport`). Testy: core +23 (`ArchiveFileTest`,
  `SyncEngineArchiveTest`), app +30 (`BackupControllerTest` bez Robolectric, `BackupRulesTest`, `SettingsStoreTest`,
  `TextsTest`) (app: 226 testów, core: 239, Python: 84)
- Arkusz tras w CSV (PRD F6, SPEC §14.4): trasy wybranego pojazdu z kosztem dla polskiego arkusza – `;`, przecinek,
  UTF-8 z BOM, CRLF, od najstarszej; kolumny bez jednostek (Start, Koniec, Dystans, Paliwo, Dystans EV, Cena z 3
  miejscami, Koszt, Źródło ceny), puste komórki ceny dokładnie przy „brak ceny” na liście tras, zaokrąglenie wspólne
  z listą (`TripsFormatting.plain`), cytowanie RFC 4180 i ochrona przed CSV injection; bez GPS, VIN i sum. Ekran
  i przycisk na statusie nazywają się „Kopia i eksport”; przycisk CSV nieaktywny bez tras; eksport CSV nie zmienia
  daty kopii archiwum. Testy: app +24 (`TripsCsvTest`, `BackupControllerTest`, `TripsFormattingTest`, `TextsTest`)
  (app: 250 testów, core: 239, Python: 84)
- Dziennik tankowań i spalanie „komputer vs faktyczne” (PRD F9, SPEC §15): domena `fuel_economy_intervals` w Pythonie
  i Kotlinie (te same 26 testów) – odcinki od tankowania do pełna do tankowania do pełna, paliwo faktyczne z litrów
  z paragonu (`receipt` albo `derived` – decyzja właściciela), dystans i paliwo komputera z tych samych tras, statusy
  braku porównania (czeka na cenę, odrzucone, brak paragonu, brak tras, odcinek < 100 km), nowe zaokrąglenia
  `round_consumption`/`round_percent`/`round_distance`. `SyncEngine.refuelLog()`, ekran „Dziennik tankowań” ze statusu
  (karta spalania pod tankowaniem kończącym odcinek, bieżący odcinek, licznik informacyjnie, „w tym EV”). Testy:
  Python +26, core +31, app +20 (app: 270 testów, core: 270, Python: 110)
- Domknięcie MVP: ikona aplikacji (adaptacyjna, wektorowa, czerwień Toyoty z białą kroplą, wersja monochrome) oraz
  poprawka potwierdzonego tankowania z paragonu (SPEC §15.3): „Popraw litry” w dzienniku – litry z paragonu (pole
  startuje puste), opcjonalna kwota z paragonu (wtedy cena liczy się z paragonu), „Do pełna”; `SyncEngine.amendRefuel`
  tylko dla potwierdzonych (`RefuelChange.NotConfirmed`), przynależność do pojazdu przez `refuels.all(vin)`, koszty
  przeliczane. Testy: core +13, app +7 (app: 277 testów, core: 283, Python: 110)
- Statystyki i postoje (PRD F10, F11, F17, SPEC §16–§18, ADR-008): domena `tripstats.py` / `TripStatsOps.kt` (udział km
  na prądzie – brak danych ≠ 0 %, ranking tras od 1 km, lata i pory roku meteorologiczne, rok do roku na tym samym
  zakresie dni; te same 22 testy w Pythonie i Kotlinie), ekran „Statystyki”; ekran „Postoje” – miejsca, do których
  auto wraca, i ostatnie postoje z tras w archiwum (≤ 150 m, 30 min – 21 dni), położenie zaokrąglone do ok. 100 m tylko
  na ekranie. Testy: Python +22, core +22, app +46 (app: 323 testy, core: 305, Python: 132)
- Styl jazdy i anomalie spalania (PRD F12, F13, SPEC §19): ekran „Styl jazdy” – wynik eco Toyoty po miesiącach (ważony
  dystansem), odcinki jeżdżone co najmniej 3 razy (start i koniec ≤ 300 m, kierunek ma znaczenie) opisane bez położenia
  (typowa długość, godzina, eco, spalanie), przejazdy ze spalaniem ≥ 25 % powyżej mediany odcinka z podpowiedzią
  możliwych przyczyn. Testy: app +29 (app: 352 testy, core: 305, Python: 132)
- Prognoza tankowania i typy tras (PRD F14, F16, SPEC §20–§21): `refuel_forecast` / `refuelForecast` w Pythonie i Kotlinie
  (paliwo w baku z poziomu czujnika minus trasy od odczytu, spalanie i dzienny dystans z 28 dni, rezerwa 10 %; zasięg
  Toyoty pominięty jako niewiarygodny) i linia na ekranie statusu odświeżana po synchronizacji; Dom i Praca rozpoznane
  automatycznie z postojów, trasy podzielone na dojazdy, sprawy, weekend i inne w „Statystykach”. Testy: Python +9,
  core +9, app +25 (app: 377 testów, core: 314, Python: 141)
- Poprawki prognozy i typów tras po przeglądzie agenta 1: trasy z uszkodzonym dystansem pomijane w prognozie (Python
  i Kotlin), „Tankowanie jutro”, „za ponad 90 dni”, rok przy dacie w następnym roku, dni liczone od chwili prognozy;
  przy nierozpoznanym domu i pracy uczciwa podpowiedź zamiast „rozpoznane”; testy brzegów okna 28 dni i dosłownych
  napisów (app: 380 testów, core: 316, Python: 143)
