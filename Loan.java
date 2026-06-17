
package com.librarysystem.librarysystemmanager;

    import java.time.LocalDate;

public class Loan {
    private Member member;
    private Book book;
    private LocalDate borrowDate;
    private LocalDate dueDate;

    public Loan(Member member, Book book) {
        this.member = member;
        this.book = book;
        borrowDate = LocalDate.now();
        dueDate = borrowDate.plusDays(14);
    }

    public Member getMember() {
        return member;
    }

    public Book getBook() {
        return book;
    }

    @Override
    public String toString() {
        return "Loan [Book=" + book.getTitle() +
                ", Member=" + member.getName() +
                ", BorrowDate=" + borrowDate +
                ", DueDate=" + dueDate + "]";
    }
}
    

