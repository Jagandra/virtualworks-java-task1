public class Student {
    String name;
    String roll;
    int[] marks = new int[5];

    int total() {
        int sum = 0;
        for (int i = 0; i < 5; i++) {
            sum = sum + marks[i];
        }
        return sum;
    }

    double percent() {
        return total() / 5.0;
    }

    String grade() {
        double p = percent();
        if (p >= 90) return "A";
        if (p >= 75) return "B";
        if (p >= 60) return "C";
        if (p >= 50) return "D";
        return "F";
    }
}