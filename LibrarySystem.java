import java.util.ArrayList;
import java.util.List;

public class LibrarySystem {
    public static void main(String[] args) {
        List<LibraryItem> library = new ArrayList<>();

        library.add(new Book("Things Fall Apart", "Chinua Achebe"));
        library.add(new Magazine("National Geographic", "National Geographic Society"));
        library.add(new DVD("Inception", 148));

        for (LibraryItem item : library) {
            item.displayTitle();
            item.describe();
            System.out.println("---");
        }

    
       


        
    }
}

abstract class LibraryItem {
    String title;

    LibraryItem(String title) {
        this.title = title;
    }

    void displayTitle() {
        System.out.println("Title: " + title);
    }

    abstract void describe();
}

class Book extends LibraryItem {
    String author;

    Book(String title, String author) {
        super(title);
        this.author = author;
    }

    void describe() {
        System.out.println("Book: " + title + " by " + author);
    }
}

class Magazine extends LibraryItem {
    String publisher;

    Magazine(String title, String publisher) {
        super(title);
        this.publisher = publisher;

    }
    void describe() {
        System.out.println("Magazine: " + title + " published by " + publisher);
    }
}

class DVD extends LibraryItem {
    int duration;

    DVD(String title, int duration) {
        super(title);
        this.duration = duration;
    }
    void describe() {
        System.out.println("DVD: " + title + " | Duration: " + duration + "mins");
    }


}