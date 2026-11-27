# Scenariusze przypadków użycia

## UC1 — Dodaj tytuł książki

**Aktor:** bibliotekarz  
**Scenariusz główny:**
1. Bibliotekarz wybiera „Dodaj książkę”.
2. Podaje tytuł.
3. Podaje autora.
4. System tworzy obiekt `Book` i zapisuje go w repozytorium.
5. System wyświetla identyfikator książki.

**Alternatywa:** jeśli tytuł już istnieje, system informuje o tym i nie tworzy duplikatu.

## UC2 — Dodaj egzemplarz

**Aktor:** bibliotekarz  
**Warunek początkowy:** istnieje tytuł książki.
**Scenariusz główny:**
1. Bibliotekarz wybiera „Dodaj egzemplarz”.
2. Podaje ID tytułu.
3. System odnajduje `Book`.
4. `Book` tworzy nowy `BookCopy`.
5. System zapisuje zmienioną książkę.
6. System wyświetla ID egzemplarza.

**Alternatywa:** brak książki — komunikat błędu.

## UC3 — Dodaj czytelnika

**Aktor:** bibliotekarz.
1. Bibliotekarz wybiera „Dodaj czytelnika”.
2. Podaje imię i nazwisko.
3. System tworzy `Reader`.
4. System zapisuje czytelnika.
5. System wyświetla ID.

## UC4 — Wypożycz egzemplarz

**Aktor:** bibliotekarz.
**Warunk początkowy:** istnieje czytelnik i książka z dostępnym egzemplarzem.
1. Bibliotekarz wybiera „Wypożycz”.
2. Podaje ID czytelnika.
3. Podaje ID tytułu.
4. System wyszukuje czytelnika i książkę.
5. System znajduje pierwszy dostępny egzemplarz.
6. Egzemplarz zostaje oznaczony jako wypożyczony.
7. Czytelnik otrzymuje `Loan`.
8. Wypożyczenie zostaje zapisane.
9. System pokazuje ID wypożyczenia.

**Alternatywy:** brak czytelnika, brak książki lub brak wolnego egzemplarza — operacja jest odrzucana i stan pozostaje bez zmian.

## UC5 — Wyświetl książki

1. Bibliotekarz wybiera opcję.
2. System pobiera wszystkie książki.
3. System pokazuje tytuły oraz liczbę/dostępność egzemplarzy.

## UC6 — Wyświetl czytelników

1. Bibliotekarz wybiera opcję.
2. System pobiera wszystkich czytelników.
3. System wyświetla ich ID, nazwiska i liczbę wypożyczeń.

## UC7 — Wyświetl wypożyczenia

1. Bibliotekarz wybiera opcję.
2. System pobiera wszystkie wypożyczenia.
3. System wyświetla ID wypożyczenia, czytelnika, egzemplarz i datę.
