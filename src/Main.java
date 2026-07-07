import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.print("Enter mark: ");
        int mark = sc.nextInt();

        Student student = new Student(name, mark);

        String grade = GradeCalculator.calculateGrade(student.getMark());

        System.out.println("\n----- RESULT -----");
        System.out.println("Name : " + student.getName());
        System.out.println("Mark : " + student.getMark());
        System.out.println("Grade: " + grade);
        System.out.println("remark: "+GradeCalculator.getRemark(grade));


        sc.close();
    }

}