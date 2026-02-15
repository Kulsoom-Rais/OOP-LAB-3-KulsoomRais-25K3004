import java.util.Scanner;
public class Mobile {
    String brand;
    String model;
    double price;

    public Mobile(){
        brand= "iphone";
        model= "A3456";
        price= 200000;
    }
    public Mobile(String b, String m, double p){
        this.brand= b;
        this.model= m;
        this.price= p;
    }

    void display(){
        System.out.println("Brand Name is " +brand);
        System.out.println("Model Number is " +model);
        System.out.println("Price is " +price);
        System.out.println("\n");
    }
}
class Main {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the brand name: ");
        String b= sc.next();
        System.out.println("Enter the model number: ");
        String m= sc.next();
        System.out.println("Enter the price: ");
        double p= sc.nextDouble();
        Mobile m1 = new Mobile();
        Mobile m2 = new Mobile(b,m,p);
        System.out.println("default values set by constructor: ");
        m1.display();
        System.out.println("Entered data: ");
        m2.display();
        sc.close();
    }

}
