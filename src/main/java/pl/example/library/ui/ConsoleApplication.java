package pl.example.library.ui;

import java.util.Scanner;

import pl.example.library.application.LibraryService;
import pl.example.library.repository.inmemory.InMemoryBookRepository;
import pl.example.library.repository.inmemory.InMemoryLoanRepository;
import pl.example.library.repository.inmemory.InMemoryReaderRepository;

/**
 * Wysoka spójność: UI jest odpowiedzialne tylko za komunikację z użytkownikiem.
 * Niskie sprzężenie: utworzenie obiektów repozytoriów odbywa się tutaj
 */
public final class ConsoleApplication {

    private final LibraryService service;

    public ConsoleApplication(LibraryService service) {
        this.service = service;
    }

    public static void main(String[] args) {
        LibraryService service = new LibraryService(
                new InMemoryBookRepository(),
                new InMemoryReaderRepository(),
                new InMemoryLoanRepository());
        new ConsoleApplication(service).run();
    }

    public void run() {
        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                String option = scanner.nextLine().trim();
                try {
                    running = handle(option, scanner);
                } catch (IllegalArgumentException | IllegalStateException exception) {
                    System.out.println("Błąd: " + exception.getMessage());
                }
            }
        }
    }

    private boolean handle(String option, Scanner scanner) {
        return switch (option) {
            case "1" -> {
                addBook(scanner);
                yield true;
            }
            case "2" -> {
                addCopy(scanner);
                yield true;
            }
            case "3" -> {
                addReader(scanner);
                yield true;
            }
            case "4" -> {
                borrow(scanner);
                yield true;
            }
            case "5" -> {
                service.getBooks().forEach(System.out::println);
                yield true;
            }
            case "6" -> {
                service.getReaders().forEach(System.out::println);
                yield true;
            }
            case "7" -> {
                service.getLoans().forEach(System.out::println);
                yield true;
            }
            case "0" -> false;
            default -> {
                System.out.println("Nieznana opcja.");
                yield true;
            }
        };
    }

    private void printMenu() {
        System.out.println("\n=== Biblioteka ===");
        System.out.println("1. Dodaj tytuł");
        System.out.println("2. Dodaj egzemplarz");
        System.out.println("3. Dodaj czytelnika");
        System.out.println("4. Wypożycz");
        System.out.println("5. Wyświetl książki");
        System.out.println("6. Wyświetl czytelników");
        System.out.println("7. Wyświetl wypożyczenia");
        System.out.println("0. Wyjście");
        System.out.print("Wybierz: ");
    }

    private void addBook(Scanner scanner) {
        System.out.print("Tytuł: ");
        String title = scanner.nextLine();
        System.out.print("Autor: ");
        String author = scanner.nextLine();
        System.out.println("Dodano: " + service.addBook(title, author));
    }

    private void addCopy(Scanner scanner) {
        System.out.print("ID książki: ");
        int bookId = Integer.parseInt(scanner.nextLine());
        System.out.println("Dodano: " + service.addCopy(bookId));
    }

    private void addReader(Scanner scanner) {
        System.out.print("Imię i nazwisko: ");
        String name = scanner.nextLine();
        System.out.println("Dodano: " + service.addReader(name));
    }

    private void borrow(Scanner scanner) {
        System.out.print("ID czytelnika: ");
        int readerId = Integer.parseInt(scanner.nextLine());
        System.out.print("ID książki: ");
        int bookId = Integer.parseInt(scanner.nextLine());
        System.out.println("Wypożyczono: " + service.borrowBook(readerId, bookId));
    }
}
