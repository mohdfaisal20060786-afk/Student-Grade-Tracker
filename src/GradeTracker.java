
package src;

import java.util.ArrayList;

public class GradeTracker {

    private ArrayList<Student> students = new ArrayList<>();

    // Add student
    public void addStudent(Student student) {
        students.add(student);
    }

    // Get all students
    public ArrayList<Student> getAllStudents() {
        return students;
    }

    // Search student by name
    public ArrayList<Student> searchStudent(String name) {

        ArrayList<Student> result = new ArrayList<>();

        for (Student student : students) {

            if (student.getName().toLowerCase()
                    .contains(name.toLowerCase())) {

                result.add(student);
            }
        }

        return result;
    }

    // Update student
    public void updateStudent(Student student,
                              String name,
                              double marks) {

        student.setName(name);
        student.setMarks(marks);
    }

    // Delete student
    public void deleteStudent(Student student) {
        students.remove(student);
    }

    // Generate summary report
    public String getSummaryReport() {

        if (students.isEmpty()) {
            return "No student records available!";
        }

        double total = 0;
        double highest = students.get(0).getMarks();
        double lowest = students.get(0).getMarks();

        Student topper = students.get(0);

        for (Student student : students) {

            double marks = student.getMarks();

            total += marks;

            if (marks > highest) {
                highest = marks;
                topper = student;
            }

            if (marks < lowest) {
                lowest = marks;
            }
        }

        double average = total / students.size();

        return String.format(
            "========== SUMMARY REPORT ==========\n\n" +
            "Total Students : %d\n" +
            "Average Marks  : %.2f\n" +
            "Highest Marks  : %.2f\n" +
            "Lowest Marks   : %.2f\n" +
            "Topper         : %s\n" +
            "====================================",
            students.size(),
            average,
            highest,
            lowest,
            topper.getName()
        );
    }
}
