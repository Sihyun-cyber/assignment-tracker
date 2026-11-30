import java.util.ArrayList;
import java.util.Scanner;

public class AssignmentTracker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Assignment> assignments = new ArrayList<>();
        while (true) {
            System.out.println("1. Add assignment");
            System.out.println("2. View assignment");
            System.out.println("3. Mark assignment");
            System.out.println("4. Exit");
           
            String choice = scanner.nextLine().trim();

            if (choice.equals("4")) {
                System.out.println("Bye");
                return;
            }
            if (choice.equals("1")) {
                System.out.print("Assignment name: ");
                String name = scanner.nextLine().trim();
                if (name.isEmpty()) {
                    System.out.println("Assignment name cannot be blank.");
                    continue;
                }
                assignments.add(new Assignment(name));
                System.out.println("Assignments saved: " + assignments.size());
                continue;
            }
            if (choice.equals("2")) {
                if (assignments.isEmpty()) {
                    System.out.println("No assignments yet.");
                    continue;
                }
                for (int i = 0; i < assignments.size(); i++) {
                    Assignment assignment = assignments.get(i);
                    String status = "Incomplete";

                    if (assignment.isCompleted()) {
                        status = "Completed";
                    }
                    System.out.println((i + 1) + ". " + assignment.getName() + " [" + status + "]");
                }
                continue;
            }
            if (choice.equals("3")) {
                if (assignments.isEmpty()) {
                    System.out.println("No assignments yet.");
                    continue;
                }

                System.out.print("Assignment number: ");
                int number;

                try {
                    number = Integer.parseInt(scanner.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid assignment number.");
                    continue;
                }

                if (number < 1 || number > assignments.size()) {
                    System.out.println("Invalid assignment number.");
                    continue;
                }

                Assignment assignment = assignments.get(number - 1);
                assignment.markCompleted();
                System.out.println("Marked as completed.");
                continue;
            }
            System.out.println("Invalid option. Enter a number from 1 to 4.");
        }
    }
    
}