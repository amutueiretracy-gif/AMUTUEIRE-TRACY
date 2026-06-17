
package com.librarysystem.librarysystemmanager;


import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books;
    private ArrayList<Member> members;

    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void registerMember(Member member) {
        members.add(member);
    }

    public void lendBook(String isbn, String memberId) {

        Book foundBook = null;
        Member foundMember = null;

        for (Book b : books) {
            if (b.getIsbn().equals(isbn)) {
                foundBook = b;
            }
        }

        for (Member m : members) {
            if (m.getMemberId().equals(memberId)) {
                foundMember = m;
            }
        }

        if (foundBook == null || foundMember == null) {
            System.out.println("Book or member not found.");
            return;
        }

        if (!foundBook.isAvailable()) {
            System.out.println("Book already on loan.");
            return;
        }

        Loan loan = new Loan(foundMember, foundBook);
        foundMember.addLoan(loan);
        foundBook.setAvailable(false);

        System.out.println("Book issued successfully.");
    }

    public void returnBook(String isbn) {

        for (Member m : members) {

            ArrayList<Loan> loans = m.getLoans();

            for (Loan loan : loans) {

                if (loan.getBook().getIsbn().equals(isbn)) {

                    loan.getBook().setAvailable(true);
                    m.removeLoan(loan);

                    System.out.println("Book returned successfully.");
                    return;
                }
            }
        }

        System.out.println("Book not found among active loans.");
    }

    public void searchBookByTitle(String title) {

        for (Book b : books) {

            if (b.getTitle().equalsIgnoreCase(title)) {

                System.out.println(b);
                return;
            }
        }

        System.out.println("Book not found.");
    }

    @Override
    public String toString() {

        return "Books = " + books +
                "\nMembers = " + members;
    }

    
}