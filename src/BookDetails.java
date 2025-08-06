import java.io.Serializable;

public class BookDetails implements Serializable {
    private String bookName;
    private String authorName;
    private Integer isbnNo;
    private  Integer quantity;
    private Integer bookId;
    BookGenre genre;


    public BookDetails(Integer bookId,String bookName, String authorName, Integer isbnNo, Integer quantity, BookGenre genre) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.authorName = authorName;
        this.isbnNo = isbnNo;
        this.quantity = quantity;
        this.genre = genre;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public Integer getIsbnNo() {
        return isbnNo;
    }

    public void setIsbnNo(Integer isbnNo) {
        this.isbnNo = isbnNo;
    }

    public BookGenre getGenre() {
        return genre;
    }

    public void setGenre(BookGenre genre) {
        this.genre = genre;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Integer getBookId() {
        return bookId;
    }

    public void setBookId(Integer bookId) {
        this.bookId = bookId;
    }

    @Override
    public String toString(){


        final int BOOK_ID_WIDTH = 16;
        final int NAME_WIDTH = 20;
        final int AUTHOR_NAME_WIDTH = 20;
        final int ISBN_WIDTH = 20;
        final int GENRE_WIDTH = 20;
        final int QUANTITY_WIDTH=16;

        return String.format("|%s|%s|%s|%s|%s|%S|",
            UserDashBoard.center(String.valueOf(getBookId()),BOOK_ID_WIDTH),
                UserDashBoard.center(getBookName(),NAME_WIDTH),
                UserDashBoard.center(getAuthorName(),AUTHOR_NAME_WIDTH),
                UserDashBoard.center(String.valueOf(getIsbnNo()),ISBN_WIDTH),
                UserDashBoard.center(getGenre().toString(),GENRE_WIDTH),
                UserDashBoard.center(String.valueOf(getQuantity()),QUANTITY_WIDTH));


    }
}
