
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class Student {
    String name;
    int grade;

    public Student(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }
}

public class StudentGradeTrackerGUI {

    private JFrame frame;
    private JTextField nameField;
    private JTextField gradeField;
    private JTextArea summaryArea;
    private ArrayList<Student> students = new ArrayList<>();

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentGradeTrackerGUI().createAndShowGUI());
    }

    private void createAndShowGUI() {
        frame = new JFrame("Student Grade Tracker");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 400);
        frame.setLayout(new BorderLayout());

        // Input panel
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(3, 2, 10, 10));

        inputPanel.add(new JLabel("Student Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Grade (0-100):"));
        gradeField = new JTextField();
        inputPanel.add(gradeField);

        JButton addButton = new JButton("Add Student");
        addButton.addActionListener(e -> addStudent());
        inputPanel.add(addButton);

        JButton showSummaryButton = new JButton("Show Summary");
        showSummaryButton.addActionListener(e -> displaySummary());
        inputPanel.add(showSummaryButton);

        frame.add(inputPanel, BorderLayout.NORTH);

        // Summary area
        summaryArea = new JTextArea();
        summaryArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(summaryArea);
        frame.add(scrollPane, BorderLayout.CENTER);

        frame.setVisible(true);
    }

    private void addStudent() {
        String name = nameField.getText().trim();
        String gradeText = gradeField.getText().trim();

        if (name.isEmpty() || gradeText.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Please fill in both fields.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int grade;
        try {
            grade = Integer.parseInt(gradeText);
            if (grade < 0 || grade > 100) {
                JOptionPane.showMessageDialog(frame, "Grade must be between 0 and 100.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Please enter a valid number for grade.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        students.add(new Student(name, grade));
        JOptionPane.showMessageDialog(frame, "Student added successfully!");
        nameField.setText("");
        gradeField.setText("");
    }

    private void displaySummary() {
        if (students.isEmpty()) {
            summaryArea.setText("No students added yet.");
            return;
        }

        int sum = 0;
        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;

        StringBuilder summary = new StringBuilder();
        summary.append("=== Student Grades Summary ===\n");

        for (Student s : students) {
            summary.append("Name: ").append(s.name).append(" | Grade: ").append(s.grade).append("\n");
            sum += s.grade;
            if (s.grade > highest) highest = s.grade;
            if (s.grade < lowest) lowest = s.grade;
        }

        double average = (double) sum / students.size();
        summary.append("\nAverage Grade: ").append(String.format("%.2f", average)).append("\n");
        summary.append("Highest Grade: ").append(highest).append("\n");
        summary.append("Lowest Grade: ").append(lowest).append("\n");

        summaryArea.setText(summary.toString());
    }
}

