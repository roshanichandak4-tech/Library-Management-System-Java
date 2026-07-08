import java.util.*;
import java.io.*;
class StudentRegistration{
    int StudentID;
    String StudentName,Branch;
int borrowedCount = 0;
    String borrowedBooks = "";
StudentRegistration(int StudentID,String StudentName,String Branch){
        this.StudentID= StudentID;
        this.StudentName= StudentName;
        this.Branch= Branch;
    }void addBorrowedBook(String bookName){
        borrowedCount++;
        borrowedBooks += bookName + ", ";
    } void printData(){
        System.out.println("\nRegistration Successful");
        System.out.println("*StudentID: "+StudentID);
        System.out.println("*StudentName: "+StudentName);
        System.out.println("*Branch: "+Branch);
        System.out.println("*Books Borrowed: " + borrowedCount);
        System.out.println("*Book Names: " + borrowedBooks);
    }}
class BookRegistration{
    int bookid;               
    String bookname,author;   
    int quantity;
 void addBook(int BookId,String BookName,String Author,int Quantity){
        bookid=BookId;
        bookname=BookName;
        author=Author;
        quantity=Quantity;
    }void printBook(){
        System.out.println("\nBook Details");
        System.out.println("Book ID: "+bookid);
        System.out.println("BookName: "+bookname);
        System.out.println("Author: "+author);
        System.out.println("Quantity: "+quantity+"\n");
    }}class BookBorrow {
    void borrow(BookRegistration br, int id, StudentRegistration sr){

        if(sr == null){
            System.out.println("No student registered!");
            return;
        } if(id == br.bookid){
            if(br.quantity > 0){
                br.quantity--;
                sr.addBorrowedBook(br.bookname);
                System.out.println("Book Borrowed!");
            } else {
                System.out.println("No copies available!");
            }
        } else {
            System.out.println("Book not found!");
        }}}
class BookReturn {
    void returnBook(BookRegistration br, int id){
        if(id == br.bookid){
            br.quantity++;
            System.out.println("Book Returned!");
        } else {
            System.out.println("Invalid Book ID!");
        }}}
class StudentStatus {
    void check(StudentRegistration sr, String name){
        if(sr != null && sr.StudentName.equals(name)){
            sr.printData();
try{
                FileWriter fw = new FileWriter("student_status.txt", true);
                fw.write("ID=" + sr.StudentID + ", Name=" + sr.StudentName + ", Branch=" + sr.Branch + "\n");
                fw.close();
                System.out.println("Student status saved to file!");
            } catch(Exception e){
                System.out.println("File Error: " + e);
            }

        } else {
            System.out.println("Student not found!");
        }}}class BookStatus extends BookRegistration {
void showStatus(BookRegistration br, int id){
 if(this.bookid == id){
 printBook();
if(quantity > 0){
                System.out.println("Available: " + quantity);
            } else {
                System.out.println("Not Available");
            }try{
                FileWriter fw = new FileWriter("book_status.txt", true);
                fw.write("BookID=" + this.bookid +
                        ", Name=" + this.bookname +
                        ", Author=" + this.author +
                        ", Quantity=" + this.quantity + "\n");
                fw.close();
             System.out.println("Book status saved to file!");
            } catch(Exception e){
                System.out.println("File Error: " + e);
            } } else {
            System.out.println("Book not found!");
        }}}
//Main Clas
class Oop{
    public static void main(String[] args) {
        Scanner Sc=new Scanner(System.in);
 StudentRegistration sr=null;
        BookRegistration br = new BookRegistration();
 while(true){
 System.out.println("-_-_-_-_-_-_-Library Management-_-_-_-_-_-_-");
            System.out.println("                  a.Student registration");
            System.out.println("                  b.Books registration");
            System.out.println("                  c.Books Borrow");
            System.out.println("                  d.Book Return");
            System.out.println("                  e.Student Status");
            System.out.println("                  f.Books Status");
            System.out.println("                  g.Exit");
  System.out.println("Enter Preference");
            String preference=Sc.nextLine();
 switch(preference){
case "a":
                    System.out.println("Enter ID:");
                    int id=Sc.nextInt();
                    Sc.nextLine();
  System.out.println("Enter Name and Branch");
                    String name=Sc.nextLine();
                    String branch=Sc.nextLine();
  sr=new StudentRegistration(id,name,branch);
                    sr.printData();
 try {
                        FileWriter fw = new FileWriter("students.txt", true); 
                        fw.write("Id="+sr.StudentID + ",name=" + sr.StudentName + ",branch=" + sr.Branch + "\n");
                        fw.close();
                    } catch (Exception e) {
                        System.out.println("File Error: " + e);
                    }
                    break;
  case "b":
                    System.out.println("\nEnter book ID");
                    int bookid=Sc.nextInt();
 System.out.println("Enter quantity");
                    int quantity=Sc.nextInt();
                    Sc.nextLine();
 System.out.println("Enter book name");
                    String bookname=Sc.nextLine();
 System.out.println("enter book author");
                    String author=Sc.nextLine();
 br.addBook(bookid,bookname,author,quantity);
                    br.printBook();
                    break;
  case "c":
                    System.out.println("\nEnter Book ID to Borrow:");
                    int borrowId = Sc.nextInt();
                    Sc.nextLine();
                  BookBorrow bb = new BookBorrow();
                    bb.borrow(br, borrowId, sr);
                    break;
            case "d":
                    System.out.println("\nEnter Book ID to Return:");
                    int returnId = Sc.nextInt();
                    Sc.nextLine();
                  BookReturn brt = new BookReturn();
                    brt.returnBook(br, returnId);
                    break;
                case "e":
                    System.out.println("\nEnter Student Name:");
                    String Name = Sc.nextLine();
                  StudentStatus ss = new StudentStatus();
                    ss.check(sr, Name);
                    break;
               case "f":
                    System.out.println("\nEnter book id to check status:");
                    int checkId = Sc.nextInt();
                    Sc.nextLine();
                    BookStatus bs = new BookStatus();
                    bs.bookid = br.bookid;
                    bs.bookname = br.bookname;
                    bs.author = br.author;
                    bs.quantity = br.quantity;
                    bs.showStatus(br,checkId);
                    break;
                case "g":
                    System.out.println("Exiting program.!");
                    System.exit(0);
                    break;
  default:
                    System.out.println("Invalid choice");
            }}}}