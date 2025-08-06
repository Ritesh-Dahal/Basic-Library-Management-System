import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LibrarianDashboard librarianDashboard = new LibrarianDashboard();
       UserDashBoard userDashBoard = new UserDashBoard();

        WritingAndReadingFromFile file = new WritingAndReadingFromFile();
        Integer userChoice =0;

            Boolean isValid = true;

            while(isValid) {

                try {
                    do {
                        try {
                            System.out.println("Rebooted Library System");
                            System.out.println();
                            System.out.println("1.Librarian Login");
                            System.out.println("2.User Login");
                            System.out.println("3.Exit");

                            System.out.println("Enter your choice:");
                            userChoice = sc.nextInt();
                            isValid = false;



                        } catch (InputMismatchException e) {
                            throw new CustomException(" !! Only Numbers Are Allowed !! ,", " AT Main Class,", " At main Method");
                        }


                        switch (userChoice) {

                            case 1:
                                librarianDashboard.librarianValidation();
                                break;
                            case 2:
                                LibrarianDashboard dashboard = new LibrarianDashboard();
                                userDashBoard.userValidation(dashboard.userDataMap);
                                break;
                            case 3:
                                System.out.println(" == Exiting Successfully == ");
                                break;
                            default:
                                System.out.println(" == Invalid Choice ==");
                                break;

                        }


                    } while (userChoice != 3);
                } catch (CustomException e) {
                    System.out.println(e.getMessage() + e.getClassName() + e.getMethodName());
                    isValid = true ;
                    sc.nextLine();
                }

            }
        }
    }
