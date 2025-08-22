import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Member
{
    private int id;
    private String name;
    private List<Book> borrowedBooks;
    private Stack<String> history;

    public Member(int id, String name) {
        this.id = id;
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
        this.history = new Stack<>();
    }

    public void borrowBook(Book book){
        borrowedBooks.add(book);
        history.push(book.getTitle());
        System.out.println("Borrowing history for " + name + ": " + history);
    }

    public void returnBook(Book book) {
        borrowedBooks.remove(book);
        System.out.println("Borrowing history for " + name + ": " + history);
    }

    public void printHistory() {
        System.out.println("Borrowing history for " + name + ": " + history);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(List<Book> borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }

    public Stack<String> getHistory() {
        return history;
    }

    public void setHistory(Stack<String> history) {
        this.history = history;
    }

    @Override
    public String toString() {
        return "Member{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", borrowedBooks=" + borrowedBooks +
                ", history=" + history +
                '}';
    }
}
