package Zadanie;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        BrowserSession browser = new BrowserSession();
        Scanner scanner = new Scanner(System.in);

        browser.loadSession();

        while (true) {

            System.out.println("\n1 - Otwórz stronę");
            System.out.println("2 - Cofnij");
            System.out.println("3 - Aktualna strona");
            System.out.println("4 - Zapisz sesję");
            System.out.println("0 - Wyjście");

            int option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {

                case 1:
                    System.out.print("Podaj tytuł: ");
                    String title = scanner.nextLine();

                    System.out.print("Podaj URL: ");
                    String url = scanner.nextLine();

                    browser.goToPage(title, url);
                    break;

                case 2:
                    browser.back();
                    break;

                case 3:
                    browser.showCurrentPage();
                    break;

                case 4:
                    browser.saveSession();
                    break;

                case 0:
                    browser.saveSession();
                    System.out.println("Zamknięto przeglądarkę.");
                    return;
            }
        }
    }
}