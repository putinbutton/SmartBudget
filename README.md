## Status projektu

Projekt w trakcie rozwoju. Aktualnie endpointy budżetów, kategorii i transakcji są publiczne na potrzeby testowania lokalnego. Docelowo zostaną zabezpieczone autoryzacją JWT.

## Obecne funkcjonalności

- Rejestracja użytkownika
- Logowanie użytkownika
- Generowanie tokenu JWT po zalogowaniu
- Zarządzanie kategoriami transakcji
- Dodawanie transakcji typu przychód i wydatek
- Filtrowanie transakcji po typie, kategorii i zakresie dat
- Tworzenie budżetów miesięcznych dla kategorii
- Sprawdzanie statusu budżetu, w tym wykorzystanego i pozostałego limitu
- Generowanie raportu miesięcznego z podsumowaniem przychodów, wydatków i bilansu
- Migracje bazy danych z wykorzystaniem Flyway
- Podstawowe testy jednostkowe logiki biznesowej

## Planowane funkcjonalności

- Przypisanie danych do konkretnego użytkownika
- Pełna autoryzacja JWT
- Import transakcji z pliku CSV
- Eksport raportów
- Testy integracyjne
