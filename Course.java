import java.util.Scanner;
public class Course {
    private String code;
    private String name;
    private int creditHours;

    public Course(){

    }
    public Course(String n, String c, int hrs){
        this.name=n;
        this.code=c;
        this.creditHours=hrs;

    }
    void display(){
        System.out.println("Course Name : " +name);
        System.out.println("Course code : " +code);
        System.out.println("Course credit Hours : " +creditHours);
        System.out.println("\n");

    }


    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the course 1 detail:");
        System.out.println("Enter the Course 1 Name:");
        String n1= sc.next();
        System.out.println("Enter the Course 1 code:");
        String cd1= sc.next();
        System.out.println("Enter the Course 1 credit hours:");
        int hrs1= sc.nextInt();
        sc.nextLine();
        Course c1= new Course(n1,cd1,hrs1);

        System.out.println("Enter the course 2 detail:");
        System.out.println("Enter the Course 2 Name:");
        String n2= sc.next();
        System.out.println("Enter the Course 2 code:");
        String cd2= sc.next();
        System.out.println("Enter the Course 2 credit hours:");
        int hrs2= sc.nextInt();
        Course c2= new Course(n2,cd2,hrs2);

        System.out.println("Data Entered: ");
        c1.display();
        c2.display();
        sc.close();

    }
}
