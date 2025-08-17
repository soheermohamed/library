public class Book extends LibraryItem{
    private String author;
    private String isbn;

    public Book(String title, String author, String isbn) {
        super(title);
        this.author = author;
        this.isbn = isbn;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    @Override
    public void displayDetails() { //إعادة تعريف الميثود لعرض تفاصيل الكتاب
        super.displayDetails();
        System.out.println("The author: "+author);
        System.out.println("The international standard book number (ISBN): "+isbn);
    }
}
