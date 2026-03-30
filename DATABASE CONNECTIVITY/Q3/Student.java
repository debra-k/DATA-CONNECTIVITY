public class Student {
    private String studentId;
    private String name;
    private int[] marks;

    public Student(String studentId, String name, int[] marks) {
        this.studentId = studentId;
        this.name = name;
        if (marks == null || marks.length != 5) {
            throw new IllegalArgumentException("Marks array must have exactly 5 values.");
        }
        this.marks = marks.clone();
    }

    public int calculateTotal() {
        int total = 0;
        for (int mark : marks) {
            total += mark;
        }
        return total;
    }

    public double calculateAverage() {
        return calculateTotal() / 5.0;
    }

    public char findGrade() {
        double average = calculateAverage();
        if (average >= 80) {
            return 'A';
        } else if (average >= 60) {
            return 'B';
        } else if (average >= 50) {
            return 'C';
        } else {
            return 'F';
        }
    }

    public void displayStudentReport() {
        System.out.println("Student ID : " + studentId);
        System.out.println("Name       : " + name);
        System.out.println("Total      : " + calculateTotal());
        System.out.printf("Average    : %.2f%n", calculateAverage());
        System.out.println("Grade      : " + findGrade());
        System.out.println("---------------------------");
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }
}
