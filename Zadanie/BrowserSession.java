package Zadanie;

import java.io.*;
import java.util.Stack;

public class BrowserSession {

    private Stack<Page> history = new Stack<>();
    private static final String FILE_NAME = "session.ser";

    public void goToPage(String title, String url) {
        Page page = new Page(title, url);
        history.push(page);
        System.out.println("Otworzono stronę: " + page);
    }

    public void back() {
        if (history.size() > 1) {
            history.pop();
            System.out.println("Cofnięto do: " + history.peek());
        } else {
            System.out.println("Brak wcześniejszej strony.");
        }
    }

    public void showCurrentPage() {
        if (!history.isEmpty()) {
            System.out.println("Aktualna strona: " + history.peek());
        } else {
            System.out.println("Brak otwartych stron.");
        }
    }

    public void saveSession() {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {

            oos.writeObject(history);
            System.out.println("Sesja zapisana.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadSession() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            System.out.println("Brak zapisanej sesji.");
            return;
        }

        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(FILE_NAME))) {

            history = (Stack<Page>) ois.readObject();

            System.out.println("Sesja wczytana.");
            showCurrentPage();

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}