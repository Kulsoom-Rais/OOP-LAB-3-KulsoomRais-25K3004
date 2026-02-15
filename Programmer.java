
    import java.util.Scanner;

    public class Programmer {

        private String id;
        private String name;
        private String preferredLanguage;
        private int problemsSolved;

       public Programmer (){

       }
        public Programmer(String id, String name, String language, int problemsSolved) {
            this.id = id;
            this.name = name;
            this.preferredLanguage = language;
            this.problemsSolved = problemsSolved;
        }


        public void updateProblemsSolved(int additionalProblems) {
            if (additionalProblems > 0) {
                this.problemsSolved += additionalProblems;
            }
        }


        public void display() {
            System.out.println("Programmer ID: " + id);
            System.out.println("Name: " + name);
            System.out.println("Preferred Language: " + preferredLanguage);
            System.out.println("Problems Solved: " + problemsSolved);
            System.out.println("\n");
        }


        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);


            System.out.println("Enter Programmer 1 details:");
            System.out.println("ID: ");
            String id1 = sc.next();
            System.out.println("Name: ");
            String name1 = sc.next();
            System.out.println("Preferred Language: ");
            String lang1 = sc.next();
            System.out.println("Problems Solved: ");
            int solved1 = sc.nextInt();
            sc.nextLine();
            Programmer prog1 = new Programmer(id1, name1, lang1, solved1);


            System.out.println("\nEnter Programmer 2 details:");
            System.out.println("ID: ");
            String id2 = sc.next();
            System.out.println("Name: ");
            String name2 = sc.next();
            System.out.println("Preferred Language: ");
            String lang2 = sc.next();
            System.out.println("Problems Solved: ");
            int solved2 = sc.nextInt();
            sc.nextLine();
            Programmer prog2 = new Programmer(id2, name2, lang2, solved2);

            System.out.println("\nProgrammer 1 Details entered ");
            prog1.display();
            System.out.println("\nProgrammer 2 Details entered ");
            prog2.display();

            System.out.println("\nEnter additional number of problems solved for programmer 1:");
            int addProb1= sc.nextInt();
            System.out.println("\nEnter additional number of problems solved for programmer 2:");
            int addProb2 = sc.nextInt();
            prog1.updateProblemsSolved(addProb1);
            prog2.updateProblemsSolved(addProb2);

            System.out.println("Updated details:");
            System.out.println("Programmer 1:");
            prog1.display();
            System.out.println("Programmer 2:");
            prog2.display();

            sc.close();
        }
    }


