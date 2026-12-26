class Book {
    private String isbn,title,author; private static int totalBooks=0;
    static {System.out.println("Library Book Management System is ready.");}
    Book(String i,String t,String a){isbn=i;title=t;author=a;totalBooks++;}
    void display(){System.out.println(isbn+" | "+title+" | "+author);}
    static int getTotalBooks(){return totalBooks;}
}
public class Q8_LibraryManagementSystem {
    public static void main(String[] args){
        Book a=new Book("ISBN101","Java Basics","James"),
        b=new Book("ISBN102","OOP Concepts","Martin"),c=new Book("ISBN103","Data Structures","Anita");
        a.display();b.display();c.display();
        System.out.println("Total books: "+Book.getTotalBooks());
    }
}
