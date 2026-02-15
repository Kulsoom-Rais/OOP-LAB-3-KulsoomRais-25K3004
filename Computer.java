
    import java.util.Scanner;

    public class Computer {

        private String systemID;
        private String processor;
        private int ram;
        private String operatingSystem;


        public Computer() {

        }


        public Computer(String systemID, String processor, int ram, String os) {
            this.systemID = systemID;
            this.processor = processor;
            this.ram = ram;
            this.operatingSystem = os;
        }


        public void display() {
            System.out.println("System ID: " + systemID);
            System.out.println("Processor: " + processor);
            System.out.println("RAM: " + ram + " GB");
            System.out.println("Operating System: " + operatingSystem);
            System.out.println("\n");
        }


        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);


            System.out.println("Enter details of Computer 1:");
            System.out.println("System ID: ");
            String id1 = sc.next();
            System.out.println("Processor: ");
            String proc1 = sc.next();
            System.out.println("RAM (GB): ");
            int ram1 = sc.nextInt();
            sc.nextLine();
            System.out.println("Operating System: ");
            String os1 = sc.nextLine();

            Computer comp1 = new Computer(id1, proc1, ram1, os1);


            System.out.println("\nEnter details of Computer 2:");
            System.out.println("System ID: ");
            String id2 = sc.next();
            System.out.println("Processor: ");
            String proc2 = sc.next();
            System.out.println("RAM (GB): ");
            int ram2 = sc.nextInt();
            sc.nextLine();
            System.out.print("Operating System: ");
            String os2 = sc.nextLine();

            Computer comp2 = new Computer(id2, proc2, ram2, os2);


            System.out.println("\nComputer Details:");
            comp1.display();
            comp2.display();

            sc.close();
        }
    }


