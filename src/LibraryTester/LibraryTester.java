package LibraryTester;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;
import java.util.stream.Collectors;

class LibrarySystem {

    private String name;
    private Map<String, Member> membersById;
    private Map<String, Book> booksByIsbn;

    public LibrarySystem(String name) {
        this.name = name;
        this.membersById = new HashMap<>();
        this.booksByIsbn = new HashMap<>();
    }

    void registerMember(String id, String fullName) {
        if (!membersById.containsKey(id)) {
            membersById.put(id, new Member(id, fullName));
        }
    }

    void addBook(String isbn, String title, String author, int year) {
        Book book = booksByIsbn.get(isbn);
        if (book == null) {
            book = new Book(isbn, title, author, year);
            booksByIsbn.put(isbn, book);
        } else {
            book.addCopy();
        }
    }

    void borrowBook(String memberId, String isbn) {
        Book book = booksByIsbn.get(isbn);
        Member member = membersById.get(memberId);

        if (book == null || member == null) {
            return;
        }

        if (member.hasBorrowed(isbn)) {
            return;
        }

        if (book.getAvailableCopies() > 0) {
            book.borrowCopy(memberId);
            member.borrow(isbn);
        } else {
            book.addToWaitingList(memberId);
        }
    }

    void returnBook(String memberId, String isbn) {
        Book book = booksByIsbn.get(isbn);
        Member member = membersById.get(memberId);

        if (book == null || member == null) {
            return;
        }

        if (!member.hasBorrowed(isbn)) {
            return;
        }

        member.returnBook(isbn);
        book.returnCopy(memberId);

        String nextMemberId = book.pollFromWaitingList();
        if (nextMemberId != null) {
            Member nextMember = membersById.get(nextMemberId);
            if (nextMember != null) {
                book.borrowCopy(nextMemberId);
                nextMember.borrow(isbn);
            }
        }
    }

    void printMembers() {
        List<Member> members = new ArrayList<>(membersById.values());

        members.sort(
                Comparator.comparingInt(Member::getCurrentBorrowed).reversed()
                        .thenComparing(Member::getFullName)
        );

        for (Member m : members) {
            System.out.printf("%s (%s) - borrowed now: %d, total borrows: %d%n",
                    m.getFullName(), m.getId(), m.getCurrentBorrowed(), m.getTotalBorrows());
        }
    }

    void printBooks() {
        List<Book> books = new ArrayList<>(booksByIsbn.values());

        books.sort(
                Comparator.comparingInt(Book::getTotalBorrows).reversed()
                        .thenComparingInt(Book::getYear)
        );

        for (Book b : books) {
            System.out.printf("%s - \"%s\" by %s (%d), available: %d, total borrows: %d%n",
                    b.getIsbn(), b.getTitle(), b.getAuthor(), b.getYear(),
                    b.getAvailableCopies(), b.getTotalBorrows());
        }
    }

    void printBookCurrentBorrowers(String isbn) {
        Book book = booksByIsbn.get(isbn);
        if (book == null) {
            System.out.println();
            return;
        }

        List<String> borrowers = new ArrayList<>(book.getCurrentBorrowerIds());
        Collections.sort(borrowers);

        System.out.println(String.join(", ", borrowers));
    }

    void printTopAuthors() {
        Map<String, Integer> authorBorrows = new HashMap<>();

        for (Book b : booksByIsbn.values()) {
            authorBorrows.merge(b.getAuthor(), b.getTotalBorrows(), Integer::sum);
        }

        List<Map.Entry<String, Integer>> list = new ArrayList<>(authorBorrows.entrySet());

        list.sort((e1, e2) -> {
            int cmp = Integer.compare(e2.getValue(), e1.getValue()); // по број на позајмувања опаѓачки
            if (cmp != 0) return cmp;
            return e1.getKey().compareTo(e2.getKey()); // по име растечки
        });

        for (Map.Entry<String, Integer> e : list) {
            System.out.printf("%s - %d%n", e.getKey(), e.getValue());
        }
    }
}


class Member {
    private String id;
    private String fullName;
    private int currentBorrowed;
    private int totalBorrows;
    private Set<String> borrowedIsbns;

    public Member(String id, String fullName) {
        this.id = id;
        this.fullName = fullName;
        this.currentBorrowed = 0;
        this.totalBorrows = 0;
        this.borrowedIsbns = new HashSet<>();
    }

    public String getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public int getCurrentBorrowed() {
        return currentBorrowed;
    }

    public int getTotalBorrows() {
        return totalBorrows;
    }

    public boolean hasBorrowed(String isbn) {
        return borrowedIsbns.contains(isbn);
    }

    public void borrow(String isbn) {
        if (borrowedIsbns.add(isbn)) { // ако досега не ја имал
            currentBorrowed++;
            totalBorrows++;
        }
    }

    public void returnBook(String isbn) {
        if (borrowedIsbns.remove(isbn)) {
            currentBorrowed--;
        }
    }
}


class Book {
    private String isbn;
    private String title;
    private String author;
    private int year;

    private int totalCopies;
    private int availableCopies;
    private int totalBorrows;

    private Set<String> currentBorrowerIds;
    private Queue<String> waitingList;

    public Book(String isbn, String title, String author, int year) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.year = year;
        this.totalCopies = 1;
        this.availableCopies = 1;
        this.totalBorrows = 0;
        this.currentBorrowerIds = new HashSet<>();
        this.waitingList = new LinkedList<>();
    }

    public void addCopy() {
        totalCopies++;
        availableCopies++;
    }

    public void borrowCopy(String memberId) {
        if (availableCopies <= 0) return;
        availableCopies--;
        totalBorrows++;
        currentBorrowerIds.add(memberId);
    }

    public void returnCopy(String memberId) {
        if (currentBorrowerIds.remove(memberId)) {
            availableCopies++;
        }
    }

    public void addToWaitingList(String memberId) {
        if (!waitingList.contains(memberId)) {
            waitingList.add(memberId);
        }
    }

    public String pollFromWaitingList() {
        return waitingList.poll();
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    public int getTotalBorrows() {
        return totalBorrows;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public Set<String> getCurrentBorrowerIds() {
        return currentBorrowerIds;
    }
}

public class LibraryTester {
    public static void main(String[] args) {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        try {
            String libraryName = br.readLine();
            //   System.out.println(libraryName); //test
            if (libraryName == null) return;

            libraryName = libraryName.trim();
            LibrarySystem lib = new LibrarySystem(libraryName);

            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.equals("END")) break;
                if (line.isEmpty()) continue;

                String[] parts = line.split(" ");

                switch (parts[0]) {

                    case "registerMember": {
                        lib.registerMember(parts[1], parts[2]);
                        break;
                    }

                    case "addBook": {
                        String isbn = parts[1];
                        String title = parts[2];
                        String author = parts[3];
                        int year = Integer.parseInt(parts[4]);
                        lib.addBook(isbn, title, author, year);
                        break;
                    }

                    case "borrowBook": {
                        lib.borrowBook(parts[1], parts[2]);
                        break;
                    }

                    case "returnBook": {
                        lib.returnBook(parts[1], parts[2]);
                        break;
                    }

                    case "printMembers": {
                        lib.printMembers();
                        break;
                    }

                    case "printBooks": {
                        lib.printBooks();
                        break;
                    }

                    case "printBookCurrentBorrowers": {
                        lib.printBookCurrentBorrowers(parts[1]);
                        break;
                    }

                    case "printTopAuthors": {
                        lib.printTopAuthors();
                        break;
                    }

                    default:
                        break;
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}