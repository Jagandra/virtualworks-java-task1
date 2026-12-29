import java.util.Scanner;

public class GradeManagerApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("How many students? ");
        int n = getNumber(sc, 1, 50);

        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {
            Student s = new Student();

            while (true) {
                System.out.print("Roll number: ");
                String r = sc.nextLine().trim();
                if (!r.isEmpty() && !isDuplicate(students, i, r)) {
                    s.roll = r;
                    break;
                }
                System.out.println("Invalid or duplicate roll.");
            }

            System.out.print("Student name: ");
            s.name = sc.nextLine().trim();

            for (int j = 0; j < 5; j++) {
                System.out.print("Mark " + (j + 1) + " (0-100): ");
                s.marks[j] = getNumber(sc, 0, 100);
            }

            students[i] = s;
        }

        System.out.println("\nRoll\tName\tTotal\tPercent\tGrade");
        Student top = students[0];
        for (int i = 0; i < n; i++) {
            Student s = students[i];
            System.out.println(s.roll + "\t" + s.name + "\t" + s.total() + "\t" + s.percent() + "\t" + s.grade());
            if (s.total() > top.total()) {
                top = s;
            }
        }
        System.out.println("Topper: " + top.name + " (" + top.roll + ")");

        System.out.print("\nSearch roll: ");
        String search = sc.nextLine().trim();
        boolean found = false;
        for (int i = 0; i < n; i++) {
            if (students[i].roll.equalsIgnoreCase(search)) {
                System.out.println("Found: " + students[i].name + " - " + students[i].grade());
                found = true;
            }
        }
        if (!found) System.out.println("Not found.");
    }

    static int getNumber(Scanner sc, int min, int max) {
        while (true) {
            String line = sc.nextLine().trim();
            try {
                int num = Integer.parseInt(line);
                if (num >= min && num <= max) return num;
            } catch (NumberFormatException e) {
                // retry
            }
            System.out.print("Enter " + min + " to " + max + ": ");
        }
    }

    static boolean isDuplicate(Student[] students, int count, String roll) {
        for (int i = 0; i < count; i++) {
            if (students[i].roll.equalsIgnoreCase(roll)) return true;
        }
        return false;
    }
}