package Session10.exericse2;

public class Book {
    private String bookName;
    private String author;
    private int realerYear;

    public Book(String bookName, String author, int realerYear) {
        this.bookName = bookName;
        this.author = author;
        this.realerYear = realerYear;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getRealerYear() {
        return realerYear;
    }

    public void setRealerYear(int realerYear) {
        this.realerYear = realerYear;
    }

    @Override
    public String toString() {
        return "bookName= '" + bookName +", author= '" + author +", realerYear= " + realerYear;
    }
}
