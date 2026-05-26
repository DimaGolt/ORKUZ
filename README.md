# Projekt ORKUZ - Implementacja Symulacji w CloudSim Plus (Wariant C)

## 1. Definicja Problemu Technicznego
Testowanie algorytmów przydzielania zasobów (harmonogramowania) na fizycznych klastrach jest kosztowne, a weryfikacja ekstremalnych obciążeń trudna do skalowania . Rozwiązaniem jest implementacja symulatora zdarzeń dyskretnych z wykorzystaniem frameworka **CloudSim Plus**. Głównym wyzwaniem programistycznym w tym projekcie jest zaprojektowanie wirtualnego środowiska chmurowego, oprogramowanie logiki niestandardowych algorytmów przydziału zadań (Cloudlets) do maszyn wirtualnych (Vm) oraz zautomatyzowanie procesu eksportu metryk wydajnościowych.

## 2. Cele Implementacyjne
- **Konfiguracja Środowiska:** Inicjalizacja stabilnego środowiska symulacyjnego składającego się z centrów danych (`Datacenter`), serwerów fizycznych (`Host`) i maszyn wirtualnych (`Vm`).
- **Implementacja Algorytmów:** Zaprogramowanie i porównanie dwóch strategii harmonogramowania:
* Prosta reguła wbudowana/referencyjna: **FIFO** (First Come First Served) .
* Zaawansowana heurystyka: **SJF** (Shortest Job First) lub **Min-Min** .
- **Gromadzenie Metryk:** Implementacja mechanizmów mierzących minimum dwie miary jakości: czas zakończenia wszystkich zadań (**Makespan**) oraz opcjonalnie **Zużycie zasobów/energii** .
- **Data Ingestion:** Zbudowanie parsera wczytującego realistyczne zbiory danych wejściowych (tzw. workload traces) definiujących parametry zadań .

## 3. Podział Zadań Programistycznych (Dla 2 Developerów)
> Poniższy podział zapewnia równoległą pracę bez konfliktów w repozytorium.

- **[Imię Programisty 1] (Data & Infrastructure):** * Inicjalizacja projektu (Maven/Gradle) i zarządzanie zależnościami.
* Budowa warstwy konfiguracyjnej: metody do masowego tworzenia Hostów i Maszyn Wirtualnych o zróżnicowanych (heterogenicznych) parametrach.
* Zbudowanie parsera ładującego zewnętrzne zbiory danych (pliki tekstowe/CSV) i transformującego je na listę obiektów `Cloudlet` .
- **[Imię Programisty 2] (Core Logic & Broker):** * Rozszerzenie wbudowanej klasy Brokera (np. `DatacenterBrokerSimple`) w celu nadpisania domyślnej polityki przydziału zadań.
* Implementacja algorytmów sortowania/przydzielania zadań (SJF/Min-Min) na poziomie brokera.
* Wyciąganie wyników po wywołaniu `simulation.start()` i formatowanie ich za pomocą `CloudletsTableBuilder` do postaci użytecznej dla analityka (eksport do `.csv` lub ustrukturyzowanych logów).

---

## 4. Harmonogram Wdrożenia i Milestones

### Krok 1: Proof of Concept (PoC) & Hello World
* Założenie repozytorium i konfiguracja pliku `pom.xml` / `build.gradle` (import biblioteki CloudSim Plus).
* Stworzenie prostej, uruchamialnej klasy `Main`, która buduje 1 Datacenter, 1 Host, 2 VMs i 5 prostych Cloudletów.
* Weryfikacja: Program kompiluje się, odpala, symulacja kończy się sukcesem, a w konsoli wyświetla się tabela z wynikami .

### Krok 2: Abstrakcja Architektury (Refaktoryzacja)
* Rozbicie kodu z "Hello World" na obiekty. Wyodrębnienie klas konfiguracyjnych (tzw. Fabryk) w celu szybkiego tworzenia różnych scenariuszy (np. `CloudFactory.createVms()`).
* Przeniesienie konfiguracji parametrów (ilość PEs, RAM, MIPS) do zewnętrznych zmiennych / pliku konfiguracyjnego.

### Krok 3: Implementacja Heurystyk (Serce Projektu)
- **Wariant FIFO:** Wykorzystanie standardowego zachowania brokera.
- **Wariant SJF:** Napisanie komparatora sortującego listę zadań wejściowych po długości (MI - Million Instructions) rosnąco przed przekazaniem ich do VM.
- **Wariant Min-Min (opcjonalny/ambitny):** Napisanie własnego Schedulera w oparciu o czasy ECT (Earliest Completion Time) .

### Krok 4: Integracja Danych Wejściowych (Workloads)
* Wpięcie skryptu czytającego realne logi serwerów (np. Google Cluster Data).
* Przetłumaczenie wierszy z danych wejściowych na parametry konstruktora klasy `Cloudlet` (długość zadania, rozmiar pliku wejściowego/wyjściowego).

### Krok 5: Egzekucja Scenariuszy i Eksport Danych
* Zamknięcie symulacji w pętli obsługującej minimum 2 zdefiniowane scenariusze eksperymentalne .
* Napisanie metody eksportującej zmienne wynikowe (Makespan każdego scenariusza, czas pracy procesorów) z gotowych tabel symulacyjnych do plików `.csv`, z których skorzysta osoba odpowiadająca za dokumentację.

---

## 5. Standardy Kodowania i Konwencje Repozytorium
1. **Język:** Kod, komentarze techniczne oraz nazwy zmiennych/klas piszemy w języku angielskim.
2. **Komentarze wytyczne:** Implementacja musi zawierać komentarze (JavaDoc dla głównych metod) objaśniające działanie poszczególnych sekcji kodu . Jest to wymóg z opisu projektu.
3. **Logowanie:** Zamiast używać `System.out.println()`, używamy frameworka do logowania wbudowanego w CloudSim (np. ch.qos.logback / SLF4J), co ułatwi filtrowanie danych wyjściowych.
4. **Czystość repozytorium:** Bezwzględnie dodajemy plik `.gitignore` dedykowany dla środowiska Java/Maven/IDE (wykluczamy katalogi `target/`, `.idea/`, pliki `.class` itp.).

## 6. Stos Technologiczny
- **Język:** Java 11 / Java 17
- **Build tool:** Maven lub Gradle
- **Framework symulacyjny:** CloudSim Plus (najnowsza stabilna wersja: `org.cloudsimplus:cloudsim-plus`)
- **Architektura:** Wzorzec Factory (do tworzenia infrastruktury) oraz Strategy (do podpinania odpowiednich algorytmów u brokera).