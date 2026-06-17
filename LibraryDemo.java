
package com.librarysystem.librarysystemmanager;

public class LibraryDemo {

    public static void main(String[] args) {

        Library library = new Library();

        Book b1 = new Book("101", "Java Programming", "James");
        Book b2 = new Book("102", "Database Systems", "Smith");
        Book b3 = new Book("103", "Networking", "John");

        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b3);

        Member m1 = new Member("M001", "Timothy");
        Member m2 = new Member("M002", "Grace");

        library.registerMember(m1);
        library.registerMember(m2);

        System.out.println("Before transactions");
        System.out.println(library);

        library.lendBook("101", "M001");

        // rejected operation
        library.lendBook("101", "M002");

        library.returnBook("101");

        library.lendBook("101", "M002");

        System.out.println("\nAfter transactions");
        System.out.println(library);
    }
}