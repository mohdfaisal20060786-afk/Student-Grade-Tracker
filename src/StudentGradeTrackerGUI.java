
package src;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class StudentGradeTrackerGUI {

    private GradeTracker tracker = new GradeTracker();

    private JFrame frame;
    private JTextField nameField;
    private JTextField marksField;
    private JTextField searchField;

    private JTable studentTable;
    private DefaultTableModel tableModel;

    // Students currently displayed in the table
    private ArrayList<Student> displayedStudents = new ArrayList<>();

    public StudentGradeTrackerGUI() {
        createAndShowGUI();
    }

    private void createAndShowGUI() {

        frame = new JFrame("Student Grade Tracker");

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(850, 600);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout(10, 10));

        // Heading
        JLabel heading = new JLabel(
            "STUDENT GRADE TRACKER",
            SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setForeground(new Color(35, 75, 130));

        frame.add(heading, BorderLayout.NORTH);

        // Input Panel
        JPanel inputPanel = new JPanel(new GridLayout(2, 2, 10, 10));

        inputPanel.setBorder(
            BorderFactory.createTitledBorder("Student Details")
        );

        nameField = new JTextField();
        marksField = new JTextField();

        inputPanel.add(new JLabel("Student Name:"));
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Marks (0-100):"));
        inputPanel.add(marksField);

        // Search Panel
        searchField = new JTextField(15);

        JButton searchButton = new JButton("Search");
        JButton showAllButton = new JButton("Show All");

        JPanel searchPanel = new JPanel();

        searchPanel.add(new JLabel("Search Name:"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(showAllButton);

        JPanel topPanel = new JPanel(new BorderLayout(5, 5));

        topPanel.add(inputPanel, BorderLayout.CENTER);
        topPanel.add(searchPanel, BorderLayout.SOUTH);

        frame.add(topPanel, BorderLayout.NORTH);

        // Student Table
        String[] columns = {
            "Student Name",
            "Marks",
            "Grade"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        studentTable = new JTable(tableModel);

        studentTable.setRowHeight(25);
        studentTable.setFont(new Font("Arial", Font.PLAIN, 14));

        studentTable.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        JScrollPane scrollPane = new JScrollPane(studentTable);

        scrollPane.setBorder(
            BorderFactory.createTitledBorder("Student Records")
        );

        frame.add(scrollPane, BorderLayout.CENTER);

        // Buttons
        JButton addButton = new JButton("Add Student");
        JButton updateButton = new JButton("Update Student");
        JButton deleteButton = new JButton("Delete Student");
        JButton clearButton = new JButton("Clear Fields");
        JButton reportButton = new JButton("Summary Report");

        JPanel buttonPanel = new JPanel(new FlowLayout());

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(reportButton);

        frame.add(buttonPanel, BorderLayout.SOUTH);

        // Add Student Action
        addButton.addActionListener(e -> addStudent());

        // Update Student Action
        updateButton.addActionListener(e -> updateStudent());

        // Delete Student Action
        deleteButton.addActionListener(e -> deleteStudent());

        // Clear Fields Action
        clearButton.addActionListener(e -> clearFields());

        // Summary Report Action
        reportButton.addActionListener(e -> showReport());

        // Search Action
        searchButton.addActionListener(e -> searchStudent());

        // Show All Action
        showAllButton.addActionListener(e -> refreshTable());

        // Select table row to fill input fields
        studentTable.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                int row = studentTable.getSelectedRow();

                if (row >= 0 && row < displayedStudents.size()) {

                    Student student = displayedStudents.get(row);

                    nameField.setText(student.getName());

                    marksField.setText(
                        String.valueOf(student.getMarks())
                    );
                }
            }
        });

        refreshTable();

        frame.setVisible(true);
    }

    // Validate marks
    private double getValidMarks() {

        String text = marksField.getText().trim();

        if (text.isEmpty()) {
            throw new IllegalArgumentException("Please enter marks.");
        }

        double marks;

        try {
            marks = Double.parseDouble(text);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(
                "Please enter valid numeric marks."
            );
        }

        if (!Double.isFinite(marks) || marks < 0 || marks > 100) {
            throw new IllegalArgumentException(
                "Marks must be between 0 and 100."
            );
        }

        return marks;
    }

    // Add Student
    private void addStudent() {

        String name = nameField.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(
                frame,
                "Please enter student name."
            );
            return;
        }

        try {

            double marks = getValidMarks();

            Student student = new Student(name, marks);

            tracker.addStudent(student);

            refreshTable();
            clearFields();

            JOptionPane.showMessageDialog(
                frame,
                "Student added successfully!"
            );

        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(
                frame,
                ex.getMessage(),
                "Input Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Update Student
    private void updateStudent() {

        int row = studentTable.getSelectedRow();

        if (row < 0 || row >= displayedStudents.size()) {

            JOptionPane.showMessageDialog(
                frame,
                "Please select a student to update."
            );

            return;
        }

        String name = nameField.getText().trim();

        if (name.isEmpty()) {

            JOptionPane.showMessageDialog(
                frame,
                "Please enter student name."
            );

            return;
        }

        try {

            double marks = getValidMarks();

            Student student = displayedStudents.get(row);

            tracker.updateStudent(student, name, marks);

            refreshTable();
            clearFields();

            JOptionPane.showMessageDialog(
                frame,
                "Student updated successfully!"
            );

        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(
                frame,
                ex.getMessage(),
                "Input Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Delete Student
    private void deleteStudent() {

        int row = studentTable.getSelectedRow();

        if (row < 0 || row >= displayedStudents.size()) {

            JOptionPane.showMessageDialog(
                frame,
                "Please select a student to delete."
            );

            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
            frame,
            "Are you sure you want to delete this student?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            Student student = displayedStudents.get(row);

            tracker.deleteStudent(student);

            refreshTable();
            clearFields();

            JOptionPane.showMessageDialog(
                frame,
                "Student deleted successfully!"
            );
        }
    }

    // Search Student
    private void searchStudent() {

        String name = searchField.getText().trim();

        if (name.isEmpty()) {

            refreshTable();

            return;
        }

        ArrayList<Student> results = tracker.searchStudent(name);

        refreshTable(results);

        if (results.isEmpty()) {

            JOptionPane.showMessageDialog(
                frame,
                "No matching student found."
            );
        }
    }

    // Refresh complete table
    private void refreshTable() {

        refreshTable(tracker.getAllStudents());
    }

    // Refresh table with selected records
    private void refreshTable(ArrayList<Student> students) {

        tableModel.setRowCount(0);

        displayedStudents = new ArrayList<>(students);

        for (Student student : displayedStudents) {

            Object[] row = {
                student.getName(),
                String.format("%.2f", student.getMarks()),
                student.getGrade()
            };

            tableModel.addRow(row);
        }
    }

    // Clear input fields
    private void clearFields() {

        nameField.setText("");
        marksField.setText("");
        searchField.setText("");

        studentTable.clearSelection();

        nameField.requestFocus();
    }

    // Show Summary Report
    private void showReport() {

        String report = tracker.getSummaryReport();

        JOptionPane.showMessageDialog(
            frame,
            report,
            "Student Summary Report",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
}
