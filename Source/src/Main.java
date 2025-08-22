//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main
{
    public static void main(String[] args)
    {
        Library library = new Library();

        // Add Books
        library.addBook(new Book(1, "Effective Java", "Joshua Bloch", "Programming", 2));
        library.addBook(new Book(2, "Clean Code", "Robert C. Martin", "Programming", 1));

        // Register Members
        library.registerMember(new Member(101, "Alice"));
        library.registerMember(new Member(102, "Bob"));

        // Borrow Books
        library.borrowBook(101, 1); // Alice borrows Effective Java
        library.borrowBook(102, 1); // Bob borrows Effective Java
        library.borrowBook(102, 1); // Bob waits (no copies left)

        // Return Book
        library.returnBook(101, 1); // Alice returns Effective Java (Bob gets it)

        // Show Books
        library.showAllBooks();
    }
}