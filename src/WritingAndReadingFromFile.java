import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WritingAndReadingFromFile {

    public void writingOnFile(Map<Integer,UserDetails> userDataMap)
    {

        try {
            File file = new File("C:\\Users\\user\\Desktop\\RebootedLibraryDatabase\\UserData");
            file.createNewFile();

            FileOutputStream fileOutputStream = new FileOutputStream(file);
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
            objectOutputStream.writeObject(userDataMap);
            fileOutputStream.close();
            objectOutputStream.close();

        } catch (IOException e) {
            e.printStackTrace();

        }
    }

    public HashMap<Integer,UserDetails> readingFromFile() {
        try {
            FileInputStream fileInputStream = new FileInputStream("C:\\Users\\user\\Desktop\\RebootedLibraryDatabase\\UserData");
            ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
            HashMap<Integer,UserDetails> existingMap = (HashMap<Integer,UserDetails>) objectInputStream.readObject();
            return existingMap;
        } catch (Exception e) {
           e.printStackTrace();
        }
        return new HashMap<>();
    }



    public void writingBooKOnFile(List<BookDetails> bookData)
    {

        try {
            File file = new File("C:\\Users\\user\\Desktop\\RebootedLibraryDatabase\\BookData");
            file.createNewFile();

            FileOutputStream fileOutputStream = new FileOutputStream(file);
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
            objectOutputStream.writeObject(bookData);
            fileOutputStream.close();
            objectOutputStream.close();

        } catch (IOException e) {

        }
    }

    public List <BookDetails> readingBookFromFile() {
        try {
            FileInputStream fileInputStream = new FileInputStream("C:\\Users\\user\\Desktop\\RebootedLibraryDatabase\\BookData");
            ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
           List<BookDetails> existingBookData = (List<BookDetails>) objectInputStream.readObject();
            return existingBookData;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }



    public void writingBookRequest(Map<UserDetails,BookDetails> userDataMap)
    {

        try {
            File file = new File("C:\\Users\\user\\Desktop\\RebootedLibraryDatabase\\BookRequest");
            file.createNewFile();

            FileOutputStream fileOutputStream = new FileOutputStream(file);
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
            objectOutputStream.writeObject(userDataMap);
            fileOutputStream.close();
            objectOutputStream.close();

        } catch (IOException e) {
            e.printStackTrace();

        }
    }

    public HashMap<UserDetails,BookDetails> readingBookRequest() {
        try {
            FileInputStream fileInputStream = new FileInputStream("C:\\Users\\user\\Desktop\\RebootedLibraryDatabase\\BookRequest");
            ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
            HashMap<UserDetails,BookDetails> existingMap = (HashMap<UserDetails,BookDetails>) objectInputStream.readObject();
            return existingMap;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new HashMap<>();
    }


    public void borrowedBookDeatils(Map<Integer,Map<DateManagement,List<BookDetails>>> userDataMap)
    {

        try {
            File file = new File("C:\\Users\\user\\Desktop\\RebootedLibraryDatabase\\BorrowedBookDetails");
            file.createNewFile();

            FileOutputStream fileOutputStream = new FileOutputStream(file);
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
            objectOutputStream.writeObject(userDataMap);
            fileOutputStream.close();
            objectOutputStream.close();

        } catch (IOException e) {
            e.printStackTrace();

        }
    }

    public HashMap<Integer,Map<DateManagement,List<BookDetails>>> readingborrowedBookDeatils() {
        try {
            FileInputStream fileInputStream = new FileInputStream("C:\\Users\\user\\Desktop\\RebootedLibraryDatabase\\BorrowedBookDetails");
            ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
            HashMap<Integer,Map<DateManagement,List<BookDetails>>> existingMap = (HashMap<Integer,Map<DateManagement,List<BookDetails>>>) objectInputStream.readObject();
            return existingMap;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new HashMap<>();
    }



    public void approvedBookList(List<BookDetails> list){
        try {
            File file = new File("C:\\Users\\user\\Desktop\\RebootedLibraryDatabase\\ApprovedBookDetails");
            file.createNewFile();

            FileOutputStream fileOutputStream = new FileOutputStream(file);
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
            objectOutputStream.writeObject(list);
            fileOutputStream.close();
            objectOutputStream.close();

        } catch (IOException e) {
            e.printStackTrace();

        }

    }

    public List<BookDetails> readingApproveBookList() {
        try {
            FileInputStream fileInputStream = new FileInputStream("C:\\Users\\user\\Desktop\\RebootedLibraryDatabase\\ApprovedBookDetails");
            ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
            ArrayList<BookDetails> existingList = (ArrayList<BookDetails>) objectInputStream.readObject();
            return existingList;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }





}
