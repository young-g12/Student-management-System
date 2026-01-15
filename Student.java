import java.util.Scanner;
import java.util.ArrayList;
import java.util.HashMap;

public class Student {
    Scanner scanner = new Scanner(System.in);
    
    private ArrayList<Double> grades = new ArrayList<>();

    private String name;
    private double grade;

    public Student() {
        this.name = name;
        this.grades = new ArrayList<>();
    }

    double input;
    public void assignGrade() {

        while(grade != -1) {
           System.out.print("Enter a grade: ");
            input = scanner.nextDouble();
            grade = input;
           if(input == -1) {
            break;
           }
           grade = input;
           grades.add(grade);
        }
        
        for (int i = 0; i < grades.size(); i++) {
            System.out.println(grades.get(i));
        }
    }

    int sum = 0;
    double avg;
    public void calculateGPA() {
        System.out.println(avg);
    }


}
