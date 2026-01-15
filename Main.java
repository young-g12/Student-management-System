import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Student myStudent = new Student();
        StudentManager stuMan = new StudentManager();
        FinancialManager myFinance = new FinancialManager();
        boolean chooseAgain = true;

        System.out.println("1. Add students");
        System.out.println("2. Update students");
        System.out.println("3. Remove students");
        System.out.println("4. Assign grades");
        System.out.println("5. Calculate GPA");
        System.out.println("6. Display Students");
        System.out.println("7. View Finance Manager");
        System.out.println();

       while (chooseAgain) {
        System.out.println("Enter a command");
        int input = scanner.nextInt();
        
         if (input == 1) {
            stuMan.addStudent();
        } else if (input == 2) {
            stuMan.updateStudent();
        } else if (input == 3) {
            stuMan.removeStudent();
        } else if (input == 4) {
            myStudent.assignGrade();
        } else if (input == 5) {
            myStudent.calculateGPA();
        } else if (input == 6) {
            System.out.println("Wich would you like to do in the student directory: ");
            if (input == 1 ) {
                stuMan.displayStudents();
            }
            // stuMan.displayStudents();
        } else if (input == 7) {
            myFinance.displayAllFinanInfo();
        }

        System.out.println("Would you like to make another selection? ");
        String select = scanner.nextLine();

        if (select.equals("no")) {
            chooseAgain = false;
        }
       }
            
    }
}