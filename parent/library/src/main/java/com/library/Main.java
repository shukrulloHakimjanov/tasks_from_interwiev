package com.library;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        // Добавляем книги (используем Lombok-конструктор)
        library.create(new Book(1, "Clean Code", "Robert C. Martin", 2008));
        library.create(new Book(2, "Effective Java", "Joshua Bloch", 2018));
        library.create(new Book(3, "Design Patterns", "GoF", 1994));

        // Список всех книг
        for (Book book : library.getBooks()) {
            System.out.println(book);
        }

        // Получить книгу по id
        Book book = library.getBookById(2);
        System.out.println(book != null ? book : "Book not found");

        boolean removed = library.deleteBook(1);
        System.out.println("Deleted: " + removed);

        for (Book b : library.getBooks()) {
            System.out.println(b);
        }
    }
}