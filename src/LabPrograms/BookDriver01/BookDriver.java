package LabPrograms.BookDriver01;

class Book {
    //Instance variable
    int Bookid;
    String Bookname;
    String author;
    double price;

    //1.Default constructor
    Book(){
        Bookid = 101;
        Bookname = "Unknown";
        author = "Unknown";
        price = 0.0;
    }

    //2.Parameterized Constructor(4 parameters)
    Book(int Bookid, String Bookname, String auther, double price){
        this.Bookid = Bookid;
        this.Bookname = Bookname;
        this.author = auther;
        this.price = price;
    }

    //3.Overloaded Constructor (2 parameters)
    Book(int Bookid, String Bookname){
        this.Bookid = Bookid;
        this.Bookname = Bookname;
        this.author = "Not Assigned";
        this.price = 0.0;
    }

    //4.Overloaded Constructor (3 parameters)
    Book(int Bookid, String Bookname, String auther){
        this.Bookid = Bookid;
        this.Bookname = Bookname;
        this.author = auther;
        this.price = 0.0;
    }

    //Display Method
    void display(){
        System.out.println("Book Id    : " + Bookid);
        System.out.println("Book Name  : " + Bookname);
        System.out.println("Author     : " + author);
        System.out.println("Price      : " + price);
        System.out.println(".......................................");

    }
}

public class BookDriver {
    public static void main(String[] args) {

        Book b1 = new Book();
        Book b2 = new Book(102,"JavaProgramming", "Varshith", 550.60);
        Book b3 = new Book(103,"PythonProgramming");
        Book b4 = new Book(104,"C++Programming", "Sai");

        //Display All Objects
        b1.display();
        b2.display();
        b3.display();
        b4.display();
    }
}
