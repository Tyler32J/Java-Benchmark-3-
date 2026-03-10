import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Book> collection = new ArrayList<>();

        while (true) {
            System.out.print( "[book] or [done]>" );
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("done")){
                break;
            } else if (input.equalsIgnoreCase("book")){
                System.out.println("Title");
                String title = scanner.nextLine().trim();
                System.out.println("Author");
                String author = scanner.nextLine().trim();
                System.out.println("Genre");
                String genre = scanner.nextLine().trim();
                System.out.println("Read status (`read` or `unread`)");
                String status = scanner.nextLine().trim();
                boolean isRead = status.equalsIgnoreCase("read");

                collection.add(new Book(title, author, genre, isRead));
            }

        }

        if (collection.isEmpty()){
            System.out.println("No books were provided.");
            return;
        }

        while(true) {
            System.out.print("[operation] or [done]>");
            String operation = scanner.nextLine().trim().toLowerCase();

            if (operation.equals("done")) {
                break;
            }
            else if (operation.equals("list")) {
                for (Book book : collection) {
                    System.out.println(book);
                }
            }

            else if (operation.equals("mark read")) {
                System.out.print("Which book (title)?");
                String title = scanner.nextLine().trim().toLowerCase();
                for (Book book : collection) {
                    String tit = book.getTitle();
                    if (book.getTitle().trim().toLowerCase().equals((title))) {
                        book.setRead(true);
                    }
                }
            }
            else if (operation.equals("mark unread")) {
                System.out.print("Which book (title)?");
                String title = scanner.nextLine().trim().toLowerCase();
                for (Book book : collection) {
                    String bookTitle = book.getTitle();
                    if (book.getTitle().trim().toLowerCase().equals((title))) {
                        book.setRead(false);
                    }
                }
            }
        }
    }
}