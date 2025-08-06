import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;


public class BookOperations {
    Scanner sc = new Scanner(System.in);
    WritingAndReadingFromFile file = new WritingAndReadingFromFile();
    List<BookDetails> bookDetailsList = file.readingBookFromFile();



    final int BOOK_ID_WIDTH = 16;
    final int NAME_WIDTH = 20;
    final int AUTHOR_NAME_WIDTH = 20;
    final int ISBN_WIDTH = 20;
    final int GENRE_WIDTH = 20;
    final int QUANTITY_WIDTH=16;


    public static  String center(String text, int width) {
        if (text.length() >= width) {
            return text.substring(0, width);
        }
        int padding = width - text.length();
        int paddingLeft = padding / 2;
        int paddingRight = padding - paddingLeft;
        return " ".repeat(paddingLeft) + text + " ".repeat(paddingRight);
    }








    public void bookDashboard(){
        BookOperations bookOperations = new BookOperations();
        Integer userChoice =0;

        Boolean isValid = true;

        while(isValid) {

            try {
                do {

                    System.out.println("Rebooted Library System");
                    System.out.println();
                    System.out.println("1.Add Book");
                    System.out.println("2.Remove Book");
                    System.out.println("3.View Book");
                    System.out.println("4.Exit");

                    try {

                        System.out.println("Enter your choice:");
                        userChoice = sc.nextInt();
                        isValid = false;
                        sc.nextLine();

                    } catch (InputMismatchException e) {
                        throw new CustomException(" !! Only Numbers Are Allowed !! ,", " AT Class BookOperations,", " At Method bookDashboard");
                    }

                    switch (userChoice) {

                        case 1:
                            bookOperations.addBook();
                            break;
                        case 2:
                            bookOperations.removeBook();
                            break;
                        case 3:
                            bookOperations.viewBook();
                            break;
                        case 4:
                            System.out.println(" == Exiting Successfully == ");
                            System.out.println();
                            break;
                        default:
                            System.out.println(" !! Invalid Choice !! ");

                    }


                } while (userChoice != 4);


            } catch (CustomException e) {
                System.out.println(e.getMessage() + e.getClassName() + e.getMethodName());
                isValid = true;
                sc.nextLine();

            }
        }

    }

    public void addBook(){

        System.out.println("Please Provide the following book Details:");
        System.out.println();
        System.out.println();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
        }

        Integer bookId = (int)(Math.random()*1000);

        System.out.println("Enter a book name:");
        String bookName = sc.nextLine();

        System.out.println("Enter an author name:");
        String authorName = sc.nextLine();

        Integer isbnNumber =0;
        Boolean isValid = true;

        while (isValid) {

            try {
                System.out.println("Enter an ISBN number");
                isbnNumber = sc.nextInt();
                isValid = false;
            } catch (InputMismatchException e) {
                System.out.println(" !! It Only Contain Numbers !! ");
                isValid = true;
                sc.nextLine();
            }
        }


        Integer quantity = 0;
            Boolean isValidQuantity = true;


            while (isValidQuantity) {
                try {

                    System.out.println("Enter the number of quantity");
                    quantity = sc.nextInt();
                    sc.nextLine();
                    isValidQuantity = false;

                } catch (InputMismatchException e) {
                    System.out.println(" !! It Only Contain Numbers !! ");
                    isValid = true;
                    sc.nextLine();
                }
            }

        Boolean isValidGenre = true;
        String bookGenre = null;

        while (isValidGenre){
        System.out.println("select the genre:");
        for(BookGenre book :BookGenre.values()){

            System.out.println("-"+ book);

        }
        bookGenre=sc.nextLine().toUpperCase();




        try{
           BookGenre genreSelected = BookGenre.valueOf(bookGenre);
           isValidGenre = false;
        }catch (IllegalArgumentException e){
            System.out.println(" !! Invalid Genre !!");
            isValidGenre = true;

        }

        }


        BookDetails bookDetails = new BookDetails(bookId,bookName,authorName,isbnNumber,quantity,BookGenre.valueOf(bookGenre));

        bookDetailsList.add(bookDetails);
        file.writingBooKOnFile(bookDetailsList);
        System.out.println(" == Book Added Successfully ==");



    }

    public void removeBook(){


        System.out.println("Enter the name of book you wanna remove:");
        String deleteBook = sc.nextLine();

       bookDetailsList.removeIf(x -> x.getBookName().equalsIgnoreCase(deleteBook));
       file.writingBooKOnFile(bookDetailsList);
        System.out.println(" == Book Deleted Successfully ==");


    }

    public void viewBook(){

        List<BookDetails> bookList = bookDetailsList;


        System.out.println(String.format("|%s|%s|%s|%s|%s|%S|",
                center("Book Id", BOOK_ID_WIDTH),
                center("Name",NAME_WIDTH),
                center("Author Name", AUTHOR_NAME_WIDTH),
                center("ISBN Number", ISBN_WIDTH),
                center("Genre", GENRE_WIDTH),
                center("Quantity",QUANTITY_WIDTH)));


        for (BookDetails book : bookList){
            System.out.println(book);
        }

        System.out.println();
        System.out.println();
    }







}
