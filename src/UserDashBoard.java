import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;


public class UserDashBoard {
    BookOperations bookOperations = new BookOperations();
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







    public void userValidation (Map<Integer,UserDetails> map){
        UserDashBoard obj = new UserDashBoard();

        Integer userId =0;


        try{
        System.out.println("Enter your user id:");
         userId = sc.nextInt();
        }catch (InputMismatchException e){
            throw new CustomException(" !! Only Numbers Are Allowed !! ,", " AT Class UserDashBoard,", " At Method userDashboardView");
        }catch (CustomException e){
            System.out.println(e.getMessage()+e.getClassName()+e.getMethodName());

        }

        if(map.containsKey(userId)){

            UserDetails userDetails = map.get(userId);

            obj.userDashboardView(userDetails);

        }else {
            System.out.println(" !! Invalid User !!");
        }

    }

    public void userDashboardView(UserDetails userDetails){
        UserDashBoard obj = new UserDashBoard();
        Integer userChoice;

        Boolean isValid = true;

        while (isValid) {

            try {

                do {

                    System.out.println("Rebooted Library System");
                    System.out.println();
                    System.out.println("1.View Available Book");
                    System.out.println("2.Apply For Book");
                    System.out.println("3.Return Book");
                    System.out.println("4.Fine");
                    System.out.println("5.Burrowed Book");
                    System.out.println("6.Exit");

                    try {

                        System.out.println("Enter your choice:");
                        userChoice = sc.nextInt();
                        isValid = false;
                        sc.nextLine();

                    } catch (InputMismatchException e) {
                        throw new CustomException(" !! Only Numbers Are Allowed !! ,", " AT Class UserDashBoard,", " At Method userDashboardView");
                    }

                    switch (userChoice) {

                        case 1:
                            obj.availableBook();
                            break;
                        case 2:
                            obj.appliedBook(userDetails);
                            break;
                        case 3:
                            obj.returnBook(userDetails.getUserId());
                            break;
                        case 4:
                            obj.fineCalculation(userDetails.getUserId());
                            break;
                        case 5:
                            obj.burrowedBook(userDetails.getUserId());
                            break;
                        case 6:
                            System.out.println(" == Exiting Successfully == ");
                            break;
                        default:
                            System.out.println(" == Invalid Choice ==");
                            break;

                    }

                } while (userChoice != 6);

            } catch (CustomException e) {
                System.out.println(e.getMessage() + e.getClassName() + e.getMethodName());
                    isValid = true;
                    sc.nextLine();
            }
        }


    }


    public void availableBook(){

        List<BookDetails> bookList = bookOperations.bookDetailsList;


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


    public void appliedBook(UserDetails userDetails){



        HashMap<UserDetails,BookDetails> bookRequestMap = file.readingBookRequest();
        List<BookDetails> bookList = bookOperations.bookDetailsList;


        System.out.println("Select your book:");
        String selectedBook = sc.nextLine();


        Set<Map.Entry<UserDetails, BookDetails>> setMap = bookRequestMap.entrySet();

        Boolean requestAlreadyExist = false;

        for (Map.Entry<UserDetails, BookDetails> data : setMap){

            if (data.getKey().getFullName().equalsIgnoreCase(userDetails.getFullName()) && data.getValue().getBookName().equalsIgnoreCase(selectedBook)){

                requestAlreadyExist = true;
            }

        }



        if(requestAlreadyExist){

            System.out.println(" == Request Already Exist == ");
        }else {


            boolean isPresent = bookList.stream().anyMatch(x -> x.getBookName().equalsIgnoreCase(selectedBook));

            if (isPresent) {


                for (BookDetails book : bookList) {

                    if (book.getBookName().equalsIgnoreCase(selectedBook)) {

                        BookDetails bookData = book;
                        bookRequestMap.put(userDetails, bookData);

                    }
                }
                file.writingBookRequest(bookRequestMap);

                System.out.println(" == Request Added SuccessFully ==");

            } else {
                System.out.println(" !! Book Not Found !!");
            }
        }

    }


    public void burrowedBook(Integer userId){


        Map<Integer,Map<DateManagement,List<BookDetails>>> map = file.readingborrowedBookDeatils();


            Map<DateManagement, List<BookDetails>> userData = map.get(userId);

        if(userData == null || userData.isEmpty()){

            System.out.println(" == You haven't borrowed any book ==");
            System.out.println();
        }else {
            Set<Map.Entry<DateManagement, List<BookDetails>>> setMap = userData.entrySet();

            for (Map.Entry<DateManagement, List<BookDetails>> data : setMap) {

                if(data.getValue().size() == 0){

                    System.out.println(" == You haven't borrowed any book ==");
                    System.out.println();
                    return;
                }

               data.getValue().forEach(bookData -> System.out.println("Book Id: " + bookData.getBookId()+ " <============> "
                        + "Book Name: " + bookData.getBookName() + " <============> " + "Author Name: " + bookData.getAuthorName()+ " <============> " +
                        "Genre: " + bookData.getGenre() + " <============> " + "Approved Date: " + data.getKey().getApprovedDate() + " <============> " + "Expire Date: " + data.getKey().getExpireDate()));

            }
        }

    }


        public void returnBook(Integer userId){

            Map<Integer,Map<DateManagement,List<BookDetails>>> map = file.readingborrowedBookDeatils();



                Map<DateManagement, List<BookDetails>> userData = map.get(userId);

//                Map <Integer,Map<DateManagement,List<BookDetails>>> afterreturn = new HashMap<>();

            if(userData == null || userData.isEmpty()){

                System.out.println(" == You haven't borrowed any book ==");
                System.out.println();
            }else {

                Set<Map.Entry<DateManagement, List<BookDetails>>> setMap = userData.entrySet();



                for (Map.Entry<DateManagement, List<BookDetails>> data : setMap) {

                    if(data.getValue().size() == 0){

                        System.out.println(" == You haven't borrowed any book ==");
                        System.out.println();
                        return;
                    }


                    data.getValue().forEach(bookData -> System.out.println("Book Id: " + bookData.getBookId()+ " <============> "
                            + "Book Name: " + bookData.getBookName() + " <============> " + "Author Name: " + bookData.getAuthorName()+ " <============> " +
                            "Genre: " + bookData.getGenre() + " <============> " + "Approved Date: " + data.getKey().getApprovedDate() + " <============> " + "Expire Date: " + data.getKey().getExpireDate()));


                }


                System.out.println("Enter the name of the book you wanna return:");
                String returnBook = sc.nextLine();


                Integer bookId =0;
                Boolean isValid = true;

                while (isValid){
                try {

                    System.out.println("Enter the book id of the book you wanna return:");
                     bookId = sc.nextInt();
                     isValid = false;
                    sc.nextLine();

                }catch (InputMismatchException e) {

                    System.out.println(" !! Book Id Only Contains Numbers !!");
                    isValid = true;
                    sc.nextLine();
                }


                }

                Iterator<Map.Entry<DateManagement, List<BookDetails>>> iterator = setMap.iterator();

                Boolean isFound = false;
                BookDetails removeBook = null;
                while (iterator.hasNext()) {

                    Map.Entry<DateManagement,List<BookDetails>> data = iterator.next();
                        List<BookDetails> bookList = data.getValue();

                        for(BookDetails book : bookList){

                            if(book.getBookName().equalsIgnoreCase(returnBook) && book.getBookId().equals(bookId)){

                                removeBook = book;
                                isFound = true;
                                break;
                            }
                        }

                        data.getValue().remove(removeBook);
                        bookDetailsList.stream().filter(x -> x.getBookName().equalsIgnoreCase(returnBook))
                                .findFirst()
                                .ifPresent(x -> x.setQuantity(x.getQuantity()+1));
                        file.writingBooKOnFile(bookDetailsList);
                        break;

                }

                if (isFound) {
                    if(userData.isEmpty()){
                        map.remove(userId);
                        file.borrowedBookDeatils(map);
                        System.out.println(" == Book Returned Successfully ==");
                    }else{
                    map.put(userId, userData);
                    file.borrowedBookDeatils(map);
                    System.out.println(" == Book Returned Successfully ==");
                }}
                else {
                    System.out.println(" !! Book Not Found !!");
                }
            }


      }




    public void fineCalculation(Integer userId){

        Map<Integer,Map<DateManagement,List<BookDetails>>> map = file.readingborrowedBookDeatils();
        Map<DateManagement,List<BookDetails>> userData = map.get(userId);

        LocalDate todayDate = LocalDate.now();


        if(userData.isEmpty()){

            System.out.println(" == You haven't borrowed any book ==");

        }else{

            Set<Map.Entry<DateManagement, List<BookDetails>>> setMap = userData.entrySet();

            System.out.println(" == Date Exceeded Book Details ==");

            for (Map.Entry<DateManagement, List<BookDetails>> data : setMap) {

                if (data.getKey().getExpireDate().isBefore(LocalDate.now())){

                    data.getValue().forEach(bookData -> System.out.println("Book Id: " + bookData.getBookId()+ " <============> "
                            + "Book Name: " + bookData.getBookName() + " <============> " + "Author Name: " + bookData.getAuthorName()+ " <============> " +
                            "Genre: " + bookData.getGenre() + " <============> " + "Approved Date: " + data.getKey().getApprovedDate() + " <============> " + "Expire Date: " + data.getKey().getExpireDate()));


                    System.out.println();
                    System.out.println();

                    Long exceedDays = ChronoUnit.DAYS.between(data.getKey().getExpireDate(),todayDate);

                    if(exceedDays>0) {

                        System.out.println("Total Fine:" + (exceedDays * 50));

                        System.out.println("Note: Each day fine is 50 and Exceed days is "+exceedDays);
                    }

                }

            }


        }







    }




}
