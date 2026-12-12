public class StudentManager {
    private int[] studentIds;
    private String[] studentNames;
    private int studentCount;
    private int[] studentGrades;
    private Bag<Integer> bagGrades;
    private int capacity;

    public StudentManager(int capacity) {
        studentIds = new int[capacity];
        studentNames = new String[capacity];
        studentGrades = new int[capacity];
        bagGrades = new Bag<>(capacity);
        studentCount = 0;
        this.capacity = capacity;
    }

    public boolean addStudent(int id, String name, int grade) {
        if (studentCount < capacity) {
            if (!isIdAvailable(id)) {
                System.out.print("This ID already exists\n");
                return false;
            }
            if (grade > 100 || grade < 0) {
                System.out.print("Invalid grade\n");
                return false;
            }
            if (name == null || name.isBlank()) {
                System.out.print("Student name can not be empty\n");
                return false;
            }
            studentIds[studentCount] = id;
            studentNames[studentCount] = name;
            studentGrades[studentCount] = grade;
            bagGrades.add(grade);
            System.out.println("Student added successfully.");
            studentCount++;
            return true;
        } else {
            System.out.print("The student list is full.");
            return false;
        }
    }

    public boolean isIdAvailable(int id) {
        for (int i = 0; i < studentCount; i++) {
            if (studentIds[i] == id) {
                return false;
            }
        }
        return true;
    }

    public void displayStudent() {
        if (studentCount > 0) {
            for (int i = 0; i < studentCount; i++) {
                System.out.println("student " + (i + 1) + " name: " + studentNames[i] + " ID: " + studentIds[i] + " Grade: " + studentGrades[i]);
            }
        } else {
            System.out.print("No students found.");
        }
    }

    public void searchStudent(int id) {
        if (studentCount == 0) {
            System.out.print("no students available");
            return;
        } else {
            for (int i = 0; i < studentCount; i++) {
                if (studentIds[i] == id) {
                    System.out.println("Student name: " + studentNames[i] + " ID: " + studentIds[i] + " Grade: " + studentGrades[i]);
                    return;
                }
            }
            System.out.print("Student not found ");
        }
    }

    public void removeStudent(int id) {
        if (studentCount == 0) {
            System.out.print("Student is not available ");
            return;
        } else {
            int index = indexOf(id);
            if (index == -1) {
                System.out.print("Student not found ");
                return;
            }
            bagGrades.remove(studentGrades[index]);
            for (int i = index; i < studentCount - 1; i++) {
                studentNames[i] = studentNames[i + 1];
                studentIds[i] = studentIds[i + 1];
                studentGrades[i] = studentGrades[i + 1];
            }
            studentNames[--studentCount] = null;
            System.out.println("Student removed successfully ");
        }
    }

    public int indexOf(int id) {
        for (int i = 0; i < studentCount; i++) {
            if (studentIds[i] == id) {
                return i;
            }
        }
        return -1;
    }

    public int getStudentNumber() {
        return studentCount;
    }

    public void displayStatistics() {
        int sum = 0;
        double avg;
        if (studentCount == 0) {
            System.out.print("No students found.");
            return;
        }
        int max = studentGrades[0];
        int min = studentGrades[0];
        for (int i = 0; i < studentCount; i++) {
            sum = sum + studentGrades[i];
            if (max < studentGrades[i]) {
                max = studentGrades[i];
            }
            if (min > studentGrades[i]) {
                min = studentGrades[i];
            }
        }
        avg = (double) sum / studentCount;
        System.out.print("Average: " + avg + " Highest grade: " + max + " Lowest grade: " + min);
    }

    public void displayGrades() {
        int[] categories = new int[5];
        for (int i = 0; i < studentCount; i++) {
            if (studentGrades[i] < 60) {
                categories[0]++;
            } else if (studentGrades[i] < 70) {
                categories[1]++;
            } else if (studentGrades[i] < 80) {
                categories[2]++;
            } else if (studentGrades[i] < 90) {
                categories[3]++;
            } else {
                categories[4]++;
            }
        }
        System.out.println("Fail: " + categories[0]);
        System.out.println("Pass: " + categories[1]);
        System.out.println("Good: " + categories[2]);
        System.out.println("Very good: " + categories[3]);
        System.out.println("Excellent: " + categories[4]);
    }

    public void checkGrades(int grade) {
        if (grade < 0 || grade > 100) {
            System.out.println("Enter a grade from 0 to 100.");
            return;
        }
        boolean checkGrade = bagGrades.contains(grade);
        if (checkGrade) {
            System.out.println("Grade " + grade + " exists.");
        } else {
            System.out.println("Grade " + grade + " does not exist.");
        }
        int checkGradeFrequency = bagGrades.frequencyOf(grade);
        System.out.println("Grade frequency: " + checkGradeFrequency);
    }
}
