import java.util.Scanner;

public class AssignmentTracker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("1. Add assignment");
            System.out.println("2. View assignment");
            System.out.println("3. Mark assignment");
            System.out.println("4. Exit");

            String choice = scanner.nextLine();
            if (choice.equals("4")) {
                System.out.println("Bye");
                return;
            }
        }
    }
    
}