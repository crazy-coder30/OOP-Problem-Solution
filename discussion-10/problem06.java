import java.util.ArrayList;
import java.util.List;

class Books {
    private int bookId;
    private String bookName;
    private String bookAuthor;
    private String yearOfPub;
    private float price;
    private String status;   // "Available" / "Issued"

    Books(int bookId, String bookName, String bookAuthor, String yearOfPub, float price) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.bookAuthor = bookAuthor;
        this.yearOfPub = yearOfPub;
        this.price = price;
        this.status = "Available";
    }

    int getBookId() { return bookId; }
    String getBookName() { return bookName; }
    String getStatus() { return status; }
    void setStatus(String status) { this.status = status; }
    float getPrice() { return price; }

    void addNewBooks(List<Books> shelf) {
        shelf.add(this);
        System.out.println("Book added: " + bookName);
    }

    void deleteBooks(List<Books> shelf) {
        shelf.remove(this);
        System.out.println("Book deleted: " + bookName);
    }

    void displayBookDetails() {
        System.out.println("[" + bookId + "] " + bookName + " by " + bookAuthor
                + " (" + yearOfPub + ") tk " + price + " - " + status);
    }

    boolean inquiryBook() {
        return status.equals("Available");
    }
}

class Publisher {
    private int id;
    private String name;
    private String address;
    private int phoneNo;
    private List<String> orders = new ArrayList<>();

    Publisher(int id, String name, String address, int phoneNo) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.phoneNo = phoneNo;
    }

    String getName() { return name; }

    void addPub() {
        System.out.println("Publisher added: " + name);
    }
    void modifyPub(String newAddress, int newPhone) {
        this.address = newAddress;
        this.phoneNo = newPhone;
        System.out.println("Publisher updated: " + name);
    }
    void deletePub() {

        System.out.println("Publisher deleted: " + name);
    }

    void receiveOrder(String bookName) {

        orders.add(bookName);
    }

    void orderStatus() {

        System.out.println("Orders at " + name + ": " + (orders.isEmpty() ? "none" : orders));
    }
}


class User {
    private int userID;
    private String userName;
    private String userAddress;
    private int phoneNo;

    User(int userID, String userName, String userAddress, int phoneNo) {
        this.userID = userID;
        this.userName = userName;
        this.userAddress = userAddress;
        this.phoneNo = phoneNo;
    }

    int getUserID() {return userID; }
    String getUserName() { return userName; }

    void returnBooks(Books b) {
        b.setStatus("Available");
        System.out.println(userName + " returned: " + b.getBookName());
    }

    int payFine(int lateDays) {
        int fine = lateDays * 5;
        System.out.println(userName + " paid fine: " + fine);
        return fine;
    }

    void addNewUser() {

        System.out.println("User added: " + userName);
    }
    void deleteUser() {

        System.out.println("User deleted: " + userName);
    }
    void updateDetails(String address, int phone) {
        this.userAddress = address;
        this.phoneNo = phone;
        System.out.println("User details updated: " + userName);
    }
    void bookPurchase(Books b) {
        System.out.println(userName + " purchased: " + b.getBookName() + " for tk " + b.getPrice());
    }
}

class Librarian {
    private int id;
    private String name;
    private List<Books> shelf;
    private List<User> members = new ArrayList<>();

    Librarian(int id, String name, List<Books> shelf) {
        this.id = id;
        this.name = name;
        this.shelf = shelf;
    }

    void addMember(User u) {
        members.add(u);
    }

    Books searchBook(String bookName) {
        for (Books b : shelf) {
            if (b.getBookName().equals(bookName)) {
                System.out.println("Found: " + bookName);
                return b;
            }
        }
        System.out.println("Not found: " + bookName);
        return null;
    }

    boolean verifyMember(int userId) {
        for (User u : members) {
            if (u.getUserID() == userId) return true;
        }
        return false;
    }

    void orderBooks(Publisher p, String bookName) {
        p.receiveOrder(bookName);
        System.out.println(name + " ordered '" + bookName + "' from " + p.getName());
    }

    void sellBooks(User u, String bookName) {
        if (!verifyMember(u.getUserID())) {
            System.out.println("Sale denied: not a verified member.");
            return;
        }
        Books b = searchBook(bookName);
        if (b != null && b.inquiryBook()) {
            u.bookPurchase(b);
            b.deleteBooks(shelf);
        } else {
            System.out.println("Book is not available for sale.");
        }
    }

    void issueBook(User u, String bookName) {
        if (!verifyMember(u.getUserID())) {
            System.out.println("Issue denied: not a verified member.");
            return;
        }
        Books b = searchBook(bookName);
        if (b != null && b.inquiryBook()) {
            b.setStatus("Issued");
            System.out.println(bookName + " issued to " + u.getUserName());
        }
    }
}

public class problem06 {
    public static void main(String[] args) {
        List<Books> shelf = new ArrayList<>();
        Books b1 = new Books(1, "Java Basics", "James", "2015", 30.5f);
        Books b2 = new Books(2, "Data Structures", "Mark", "2012", 45.0f);
        b1.addNewBooks(shelf);
        b2.addNewBooks(shelf);

        Publisher pub = new Publisher(1, "Tech Press", "Dhaka", 12345);
        pub.addPub();

        User user = new User(101, "Aritro", "Sylhet", 98765);
        user.addNewUser();

        Librarian lib = new Librarian(1, "Abdul", shelf);
        lib.addMember(user);

        System.out.println("\n-> Search / Issue / Return");
        lib.issueBook(user, "Java Basics");
        b1.displayBookDetails();
        user.returnBooks(b1);
        b1.displayBookDetails();
        user.payFine(3);

        System.out.println("\n-> Order from publisher");
        lib.orderBooks(pub, "Algorithms");
        pub.orderStatus();

        System.out.println("\n-> Sell");
        lib.sellBooks(user, "Data Structures");
        lib.searchBook("Data Structures");
    }
}
