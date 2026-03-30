public class Main {
    public static void main(String[] args) {
        Student student1 = new Student("S101", "Alice", new int[]{85, 78, 92, 74, 88});
        Student student2 = new Student("S102", "Bob", new int[]{66, 59, 72, 61, 64});
        Student student3 = new Student("S103", "Carol", new int[]{48, 52, 55, 50, 47});

        Student[] students = {student1, student2, student3};
        Student topStudent = students[0];

        System.out.println("Student Reports:\n");
        for (Student student : students) {
            student.displayStudentReport();
            if (student.calculateAverage() > topStudent.calculateAverage()) {
                topStudent = student;
            }
        }

        System.out.println("Student with the highest average:");
        System.out.println("ID   : " + topStudent.getStudentId());
        System.out.println("Name : " + topStudent.getName());
        System.out.printf("Average : %.2f%n", topStudent.calculateAverage());
        System.out.println("Grade   : " + topStudent.findGrade());
    }
}
