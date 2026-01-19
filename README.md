Projekt przedstawia prostą aplikację typu klient–serwer napisaną w języku Java.
Serwer obsługuje wielu klientów jednocześnie oraz posiada limit maksymalnej liczby
aktywnych połączeń.

Klienci łączą się z serwerem, wysyłają zapytania o obiekty danej klasy,
a serwer odsyła zserializowane kolekcje obiektów.

## Wymagania
- Java JDK (np. 17)
- IntelliJ IDEA

---

## Uruchomienie projektu

### 1. Uruchomienie serwera
- Otworzyć plik `ServerMain.java`
- Uruchomić metodę `main()`

Po uruchomieniu w konsoli pojawi się informacja o starcie serwera.

---

### 2. Uruchomienie klienta
- Otworzyć plik `ClientMain.java`
- Uruchomić metodę `main()`

Klient połączy się z serwerem i odbierze dane.

---

### 3. Uruchomienie wielu klientów jednocześnie
- Otworzyć plik `MultiClientRunner.java`
- Uruchomić metodę `main()`

Program uruchomi kilku klientów równocześnie, co pokazuje obsługę wielu połączeń
oraz limit maksymalnej liczby klientów.

---

## Uwagi
- Najpierw należy uruchomić serwer
- Folder `out` zawiera pliki wynikowe kompilacji i jest generowany automatycznie