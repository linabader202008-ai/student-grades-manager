import java.util.Scanner;

public class StudentGradesSystem {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int studentCount;
        do {
            System.out.println("Enter class capacity from 1 to 9: ");
            while (!input.hasNextInt()) {
                System.out.println("Invalid input! Please enter the number again.");
                input.nextLine();
            }
            studentCount = input.nextInt();
        } while (studentCount <= 0 || studentCount > 9);
        input.nextLine();
        StudentManager s = new StudentManager(studentCount);
        int menuNumber = -1;
        while (menuNumber != 9) {
            System.out.println("\n===== Student Grades Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Remove Student");
            System.out.println("5. Display Total Number of Students");
            System.out.println("6. Display Average, Highest and Lowest Grades");
            System.out.println("7. Display Grade Categories");
            System.out.println("8. Check Grade Existence and Frequency");
            System.out.println("9. Exit");
            System.out.println("Select a number from the menu ");
            while (!input.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                input.nextLine();
            }
            menuNumber = input.nextInt();
            input.nextLine();
            switch (menuNumber) {
                case 1:
                    System.out.println("Enter Student ID");
                    while (!input.hasNextInt()) {
                        System.out.println("Invalid input! Please enter a number.");
                        input.nextLine();
                    }
                    int studentId = input.nextInt();
                    input.nextLine();
                    System.out.println("Enter Student name");
                    String studentName = input.nextLine();
                    System.out.println("Enter Student grade");
                    while (!input.hasNextInt()) {
                        System.out.println("Invalid input! Please enter a number.");
                        input.nextLine();
                    }
                    int studentGrade = input.nextInt();
                    s.addStudent(studentId, studentName, studentGrade);
                    break;
                case 2:
                    s.displayStudent();
                    break;
                case 3:
                    System.out.println("Enter Student ID");
                    while (!input.hasNextInt()) {
                        System.out.println("Invalid input! Please enter a number.");
                        input.nextLine();
                    }
                    int id1 = input.nextInt();
                    s.searchStudent(id1);
                    break;
                case 4:
                    System.out.println("Enter Student ID");
                    while (!input.hasNextInt()) {
                        System.out.println("Invalid input! Please enter a number.");
                        input.nextLine();
                    }
                    int id2 = input.nextInt();
                    s.removeStudent(id2);
                    break;
                case 5:
                    int totalNumber = s.getStudentNumber();
                    System.out.println("Total Number of Students: " + totalNumber);
                    break;
                case 6:
                    s.displayStatistics();
                    break;
                case 7:
                    s.displayGrades();
                    break;
                case 8:
                    System.out.println("Enter Student grade");
                    while (!input.hasNextInt()) {
                        System.out.println("Invalid input! Please enter a number.");
                        input.nextLine();
                    }
                    int grade = input.nextInt();
                    s.checkGrades(grade);
                    break;
                case 9:
                    System.out.println("Goodbye");
                    break;
                default:
                    System.out.println("Invalid choice, Please select a number from 1 to 9.");
                    break;
            }
        }
    }
}
