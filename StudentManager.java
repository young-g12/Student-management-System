import java.util.Scanner;
import java.util.ArrayList;
public class StudentManager {
    FinancialManager myFinance = new FinancialManager();
    Student myStudent = new Student();
    Scanner scanner = new Scanner(System.in);
    ArrayList<String> studentList = new ArrayList<>();

    String student;
    // add student 
    //removeStudent
    //updateStudent
    //assign Grade 
    //displayAll

    // optimize linking all information that needs to be linked to one student froms each class
    // before linking multiple students and displaying all the data
    // info includes student: grades->course->financeManager->subclasses
    //(possibly extend to use less memory, less data, less time wasted writting all of the same info)

    public void addStudent() {  
        int count = 0;
        String input;
        while(true) {
            System.out.println("Enter name of student for course: ");
            input = scanner.nextLine();
            if (input.equals("quit")) {
                break;
            }
            student = input;
            studentList.add(student);

            for (int i = 0; i < studentList.size(); i++) {
            
            }
            count++;
        }
        
    }

    public void displayStudents() {
        if (studentList.size() == 0) {
            System.out.println("There are no students entrys ");
        }

        for (String list : studentList) {
            System.out.println(list);
        }

    }

    public void updateStudent() {
        System.out.println("Which student would you like to update?: ");
        myStudent.assignGrade();
        // String input = scanner.nextLine();

        // studentList.get(student);
    

      
    } 

    public void removeStudent() {
        System.out.println("Enter name of student to remove from manager: ");
        studentList.remove(student);
    }
}