// 

import java.util.*;

class Book {
    String title, author, isbn;
    Book(String t, String a, String i) {
        title = t;
        author = a;
        isbn = i;
    }
}

class Library {
    List<Book> books = new ArrayList<>();

    void addBook(Book b) {
        books.add(b);
    }

    Book searchByTitle(String title) {
        for (Book b : books)
            if (b.title.equalsIgnoreCase(title))
                return b;
        return null;
    }

    void displayAllBooks() {
        for (Book b : books)
            System.out.println(b.title + " | " + b.author + " | " + b.isbn);
    }
}

