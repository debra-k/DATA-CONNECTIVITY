public class Library {
    private Book[] books;
    private int count;

    public Library() {
        books = new Book[10];
        count = 0;
    }

    public void addBook(Book b) {
        if (count < books.length) {
            books[count++] = b;
            System.out.println("Book added: " + b.getIsbn());
        } else {
            System.out.println("Library is full. Cannot add more books.");
        }
    }

    public void issueBook(String isbn) {
        Book book = findBookByIsbn(isbn);
        if (book != null) {
            book.issueBook();
        } else {
            System.out.println("Book with ISBN " + isbn + " not found.");
        }
    }

    public void returnBook(String isbn) {
        Book book = findBookByIsbn(isbn);
        if (book != null) {
            book.returnBook();
        } else {
            System.out.println("Book with ISBN " + isbn + " not found.");
        }
    }

    public void listAvailableBooks() {
        System.out.println("Available books:");
        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (!books[i].isIssued()) {
                books[i].displayBookInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No available books.");
        }
    }

    private Book findBookByIsbn(String isbn) {
        for (int i = 0; i < count; i++) {
            if (books[i].getIsbn().equals(isbn)) {
                return books[i];
            }
        }
        return null;
    }
}
