import java.util.*;

public class Library
{
    private Set<Book> books = new HashSet<>();
    private Map<Integer,Member> members = new HashMap<>();
    private Queue<Member> waitingQueue = new LinkedList<>();

    public void addBook(Book book){
        if (books.add(book)) {
            System.out.println("Book added: " + book);
        } else {
            System.out.println("Book already exists!");
        }
    }

    public void showAllBooks() {
        System.out.println("Books in library:");
        books.forEach(System.out::println);
    }

    public void registerMember(Member member){
        members.put(member.getId(),member);
        System.out.println("Member registered: " + member);
    }

    public void borrowBook(int memberId, int bookId){
        Member member= members.get(memberId);
        Optional<Book> optBook = books.stream().filter(b->b.getId()== bookId).findFirst();

        if(member == null||optBook.isEmpty()){
            System.out.println(("Invalid member or book"));
            return;
        }

        Book book = optBook.get();
        if(book.getAvailableCopies()>0){
            book.setAvailableCopies(book.getAvailableCopies()-1);
            member.borrowBook(book);
            System.out.println(member.getName() + " borrowed " + book.getTitle());
        }
        else{
            waitingQueue.add(member);
            System.out.println("No copies left. " + member.getName() + " added to waiting list.");
        }
    }

    public void returnBook(int memberId, int bookId){
        Member member = members.get(memberId);
        Optional<Book> optBook = books.stream().filter(b->b.getId()== bookId).findFirst();

        if(member == null||optBook.isEmpty()){
            System.out.println(("Invalid member or book"));
            return;
        }

        Book book = optBook.get();
        member.returnBook(book);
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        System.out.println(member.getName() + " returned " + book.getTitle());

        if(!waitingQueue.isEmpty()){
            Member nextMember = waitingQueue.poll();
            borrowBook(nextMember.getId(),bookId);
        }
    }
}
