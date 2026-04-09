public class library {
    private String isbn;
    private String title;
    private boolean isAvailable;

    public library(String isbn, String title) {
        this.isbn = isbn;
        this.title = title;
        this.isAvailable = true;
    }

    public void checkOut() {
        if (this.isAvailable) {
            this.isAvailable = false;
            System.out.println("Book issued successfully.");
        } else {
            System.out.println("Book is already issued.");
        }
    }

    public void checkIn() {
        if (!this.isAvailable) {
            this.isAvailable = true;
            System.out.println("Book returned successfully.");
        } else {
            System.out.println("Book was not issued.");
        }
    }
    public void getDetails() {
        System.out.println("ISBN: " + isbn);
        System.out.println("Title: " + title);
        System.out.println("Available: " + isAvailable);
    }
    public static void main(String[] args) {
        library b1 = new library("9780135166307", "Java Programming");

        b1.getDetails();
        System.out.println();

        b1.checkOut();
        b1.getDetails();
        System.out.println();

        b1.checkOut();
        System.out.println();

        b1.checkIn();
        b1.getDetails();
    }
}