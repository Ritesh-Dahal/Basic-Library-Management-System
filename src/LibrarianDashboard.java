import java.time.LocalDate;
import java.time.Period;
import java.util.*;


public class LibrarianDashboard {

    WritingAndReadingFromFile file = new WritingAndReadingFromFile();

    Map<Integer, UserDetails> userDataMap = file.readingFromFile();

    Scanner sc = new Scanner(System.in);


    BookOperations bookOperations = new BookOperations();

    public void librarianValidation() {

        LibrarianDashboard librarianDashboard = new LibrarianDashboard();

        Scanner sc = new Scanner(System.in);
        String validUsername = "admin";
        String validPassword = "admin";

        System.out.println("Enter your username:");
        String userName = sc.nextLine();
        System.out.println("Enter your password:");
        String userpassword = sc.nextLine();

        if (userName.equalsIgnoreCase(validUsername) && userpassword.equals(validPassword)) {
            System.out.println(" == Login Success == ");
            System.out.println();
            System.out.println();
            librarianDashboard.librarianDashboardView();

        } else {
            System.out.println(" !! Invalid Username or Password !! ");
        }


    }


    public void librarianDashboardView() {

        LibrarianDashboard librarianDashboard = new LibrarianDashboard();
        Integer userChoice = 0;

        Boolean isValid = true;
        while (isValid) {

            try {
                do {

                    System.out.println("Rebooted Library System");
                    System.out.println();
                    System.out.println("1.User Creation");
                    System.out.println("2.User Details");
                    System.out.println("3.Book Operations");
                    System.out.println("4.Pending Book Request");
                    System.out.println("5.Borrowed Book Details");
                    System.out.println("6.Exit");


                    try {

                        System.out.println("Enter your choice:");
                        userChoice = sc.nextInt();
                        isValid = false;
                        sc.nextLine();

                    } catch (InputMismatchException e) {
                        throw new CustomException(" !! Only Numbers Are Allowed !! ,", " AT Class LibrarianDashBoard,", " At Method librarianDashboardView");
                    }


                    switch (userChoice) {

                        case 1:
                            librarianDashboard.userCreation();
                            break;
                        case 2:
                            librarianDashboard.userDetailsView();
                            break;
                        case 3:
                            bookOperations.bookDashboard();
                            break;
                        case 4:
                            librarianDashboard.pendingBookRequest();
                            break;
                        case 5:
                            librarianDashboard.borrowedBookDetails();
                            break;
                        case 6:
                            System.out.println(" == Exiting Successfully == ");
                            System.out.println();
                            break;

                        default:
                            System.out.println(" !! Invalid Choice !!");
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


    public void userCreation() {

        Integer userId = (int) (Math.random() * 10000);


        System.out.println("Enter your full name:");
        String fullName = sc.nextLine();

        System.out.println("Enter your address:");
        String address = sc.nextLine();

        Long phone = 0L;

        Boolean isValid = true;

        while (isValid) {

            try {
                System.out.println("Enter your phone:");
                phone = sc.nextLong();
                sc.nextLine();
                isValid = false;

                if (phone.toString().length() < 10 || phone.toString().length() > 10) {
                    System.out.println(" !! Invalid  Phone Number The number Must be 10 Digits !!");
                    isValid = true;
                }

            } catch (InputMismatchException e) {
                System.out.println(" !! only numbers are allowed !!");
                isValid = true;
                sc.nextLine();
            }

        }

        System.out.println("Enter your email:");
        String email = sc.nextLine();


        UserDetails userDetails = new UserDetails(userId, fullName, address, phone, email);

        System.out.println("User created Successfully,your userId, " + userId + " with name " + fullName);

        userDataMap.put(userId, userDetails);
        file.writingOnFile(userDataMap);

    }

    public void userDetailsView() {

        Map<Integer, UserDetails> newMap = file.readingFromFile();

        Set<Map.Entry<Integer, UserDetails>> setMap = newMap.entrySet();
        for (Map.Entry<Integer, UserDetails> data : setMap) {

            System.out.println("UserId: " + data.getKey() + " <============> " + "Name: " + data.getValue().getFullName());

        }
        System.out.println();
        System.out.println();

    }


    public void pendingBookRequest() {


        List<BookDetails> bookDetailsList = file.readingBookFromFile();
        Map<UserDetails, BookDetails> pendingRequest = file.readingBookRequest();
        Map<Integer, Map<DateManagement, List<BookDetails>>> borrowedBookMap = file.readingborrowedBookDeatils();

        Set<Map.Entry<UserDetails, BookDetails>> setMap = pendingRequest.entrySet();


        for (Map.Entry<UserDetails, BookDetails> data : setMap) {
            System.out.println("UserId: " + data.getKey().getUserId() + " <============> "
                    + "Name: " + data.getKey().getFullName() +
                    " <============> " + "Book Name: " + data.getValue().getBookName() + " <============> " +
                    "Quantity: " + data.getValue().getQuantity());
        }
        System.out.println();

        if (pendingRequest.size() != 0) {
            System.out.println("Do you wanna proceed for the approval? (Y/N) ");
            Character choice = sc.nextLine().toLowerCase().charAt(0);

            if (choice.equals('y')) {
                System.out.println("Enter the user name whose book you wanna approve:");
                String approveUserName = sc.nextLine();
                System.out.println("Enter the request book name:");
                String bookName = sc.nextLine();

                Iterator<Map.Entry<UserDetails, BookDetails>> iterator = setMap.iterator();
                boolean bookApproved = false;

                while (iterator.hasNext()) {
                    Map.Entry<UserDetails, BookDetails> data = iterator.next();

                    if (data.getKey().getFullName().equalsIgnoreCase(approveUserName) &&
                            data.getValue().getBookName().equalsIgnoreCase(bookName)) {

                        LocalDate approvalDate = LocalDate.now();
                        LocalDate expireDate = approvalDate.plus(Period.ofDays(30));
                        DateManagement date = new DateManagement(approvalDate, expireDate);

                        Integer userId = data.getKey().getUserId();
                        BookDetails bookToAdd = data.getValue();


                        if (borrowedBookMap.containsKey(userId)) {

                            Map<DateManagement, List<BookDetails>> userBorrowedBooks = borrowedBookMap.get(userId);


                            List<BookDetails> newBookList = new ArrayList<>();
                            newBookList.add(bookToAdd);
                            userBorrowedBooks.put(date, newBookList);

                        } else {

                            Map<DateManagement, List<BookDetails>> newUserMap = new HashMap<>();
                            List<BookDetails> newBookList = new ArrayList<>();
                            newBookList.add(bookToAdd);
                            newUserMap.put(date, newBookList);
                            borrowedBookMap.put(userId, newUserMap);
                        }


                        iterator.remove();


                        bookDetailsList.stream()
                                .filter(x -> x.getBookName().equalsIgnoreCase(bookName))
                                .findFirst()
                                .ifPresent(x -> x.setQuantity(x.getQuantity() - 1));


                        file.borrowedBookDeatils(borrowedBookMap);
                        file.writingBookRequest(pendingRequest);
                        file.writingBooKOnFile(bookDetailsList);

                        System.out.println(" == Book Approved ==");
                        bookApproved = true;
                        break;
                    }
                }

                if (!bookApproved) {
                    System.out.println(" == No matching request found ==");
                }
            }
        } else {
            System.out.println(" == Pending Request Empty == ");
            System.out.println();
        }
    }


    public void borrowedBookDetails() {

        HashMap<Integer, Map<DateManagement, List<BookDetails>>> borrowedBooks = file.readingborrowedBookDeatils();

        Set<Map.Entry<Integer, Map<DateManagement, List<BookDetails>>>> borrowedDetailsList = borrowedBooks.entrySet();

        do {

            for (Map.Entry<Integer, Map<DateManagement, List<BookDetails>>> book : borrowedDetailsList) {

                UserDetails individualUser = userDataMap.get(book.getKey());

                System.out.println("User_ID: " + individualUser.getUserId() + " <=====> " + "User_Name: " + individualUser.getFullName());

                Map<DateManagement, List<BookDetails>> bookRealtedData = book.getValue();

                Set<Map.Entry<DateManagement, List<BookDetails>>> individualBookData = bookRealtedData.entrySet();

                for (Map.Entry<DateManagement, List<BookDetails>> userbookdata : individualBookData) {

//                    if(userbookdata.getValue().isEmpty()){
//                        System.out.println(" == List is Empty == ");
//                        return;
//                    }else{
                    System.out.println("Approved Date: " + userbookdata.getKey().getApprovedDate() + " <=====> " + "Expire Date: " + userbookdata.getKey().getExpireDate());


                    for (BookDetails bookList : userbookdata.getValue()) {

                        System.out.println("Book_Id: " + bookList.getBookId() + " <=====> " + " Book_Name: " + bookList.getBookName() + " <=====> " + " Author_Name: " + bookList.getAuthorName());

                    }


                }
//               }
                System.out.println();
                System.out.println("-----------------------------------------------------------------------------------------");
                System.out.println();

            }

        } while (borrowedDetailsList.isEmpty());


    }


}
