import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter overall attendance (%): ");
        int attendance = input.nextInt();
        System.out.print("Enter number of subjects: ");
        int subjects = input.nextInt();
        boolean goodGrades = true;
        for (int i = 1; i <= subjects; i++) {
            System.out.print("Enter grade for subject " + i + ": ");
            int grade = input.nextInt();
            if (grade < 70) {
                goodGrades = false;
            }
        }
        if (attendance >= 70 && goodGrades) {
            System.out.println("Student receives a scholarship!))))))))))))))))");
        } else {
            System.out.println("Student does not receive a scholarship.(((((((((((((((((((");
        }
        input.close();
    }
}