import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class Student {

    int id;
    String name;
    String course;
    int age;

    Student(int i, String n, String c, int a) {

        id = i;
        name = n;
        course = c;
        age = a;
    }

    public String toString() {

        return "ID: " + id +
                ", Name: " + name +
                ", Course: " + course +
                ", Age: " + age;
    }
}

public class studentGUI extends JFrame implements ActionListener {

    JTextField idField;
    JTextField nameField;
    JTextField courseField;
    JTextField ageField;

    JTextArea displayArea;

    JButton addButton;
    JButton updateButton;
    JButton deleteButton;
    JButton clearButton;

    ArrayList<Student> students = new ArrayList<>();

    studentGUI() {

        setTitle("Student Management System");

        setSize(500, 500);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new FlowLayout());

        JLabel idLabel = new JLabel("Student ID:");
        idField = new JTextField(20);

        JLabel nameLabel = new JLabel("Name:");
        nameField = new JTextField(20);

        JLabel courseLabel = new JLabel("Course:");
        courseField = new JTextField(20);

        JLabel ageLabel = new JLabel("Age:");
        ageField = new JTextField(20);

        addButton = new JButton("Add");
        updateButton = new JButton("Update");
        deleteButton = new JButton("Delete");
        clearButton = new JButton("Clear");

        displayArea = new JTextArea(15, 40);

        displayArea.setEditable(false);

        add(idLabel);
        add(idField);

        add(nameLabel);
        add(nameField);

        add(courseLabel);
        add(courseField);

        add(ageLabel);
        add(ageField);

        add(addButton);
        add(updateButton);
        add(deleteButton);
        add(clearButton);

        add(new JScrollPane(displayArea));

        addButton.addActionListener(this);
        updateButton.addActionListener(this);
        deleteButton.addActionListener(this);
        clearButton.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == clearButton) {

            idField.setText("");
            nameField.setText("");
            courseField.setText("");
            ageField.setText("");

            return;
        }

        int id = Integer.parseInt(idField.getText());

        String name = nameField.getText();

        String course = courseField.getText();

        int age = Integer.parseInt(ageField.getText());

        if (e.getSource() == addButton) {

            students.add(new Student(id, name, course, age));

            showStudents();
        }

        else if (e.getSource() == updateButton) {

            for (Student s : students) {

                if (s.id == id) {

                    s.name = name;
                    s.course = course;
                    s.age = age;
                }
            }

            showStudents();
        }

        else if (e.getSource() == deleteButton) {

            students.removeIf(s -> s.id == id);

            showStudents();
        }
    }

    void showStudents() {

        displayArea.setText("");

        for (Student s : students) {

            displayArea.append(s.toString() + "\n");
        }
    }

    public static void main(String[] args) {

        new studentGUI();
    }
}