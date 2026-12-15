//A student registration form using swing components
import javax.swing.*;
public class StudentRegistration {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Student Registration Form");

        JLabel l1 = new JLabel("Student ID:");
        JLabel l2 = new JLabel("Name:");
        JLabel l3 = new JLabel("Gender:");
        JLabel l4 = new JLabel("Branch:");
        JLabel l5 = new JLabel("Semester:");
        JLabel l6 = new JLabel("Email:");

        JTextField t1 = new JTextField();
        JTextField t2 = new JTextField();
        JTextField t6 = new JTextField();

        JRadioButton male = new JRadioButton("Male");
        JRadioButton female = new JRadioButton("Female");

        ButtonGroup gender = new ButtonGroup();
        gender.add(male);
        gender.add(female);

        String branches[] = {"AIML", "CSE", "CS-AI", "CS-DS"};
        JComboBox<String> branch = new JComboBox<>(branches);

        String semesters[] = {"1", "2", "3", "4", "5", "6", "7", "8"};
        JComboBox<String> semester = new JComboBox<>(semesters);

        JButton submit = new JButton("Submit");
        JButton clear = new JButton("Clear");

        l1.setBounds(50, 40, 100, 30);
        t1.setBounds(160, 40, 200, 30);

        l2.setBounds(50, 80, 100, 30);
        t2.setBounds(160, 80, 200, 30);

        l3.setBounds(50, 120, 100, 30);
        male.setBounds(160, 120, 70, 30);
        female.setBounds(240, 120, 80, 30);

        l4.setBounds(50, 160, 100, 30);
        branch.setBounds(160, 160, 200, 30);

        l5.setBounds(50, 200, 100, 30);
        semester.setBounds(160, 200, 200, 30);

        l6.setBounds(50, 240, 100, 30);
        t6.setBounds(160, 240, 200, 30);

        submit.setBounds(120, 300, 100, 30);
        clear.setBounds(240, 300, 100, 30);

        frame.add(l1);
        frame.add(t1);
        frame.add(l2);
        frame.add(t2);
        frame.add(l3);
        frame.add(male);
        frame.add(female);
        frame.add(l4);
        frame.add(branch);
        frame.add(l5);
        frame.add(semester);
        frame.add(l6);
        frame.add(t6);
        frame.add(submit);
        frame.add(clear);

        frame.setSize(450, 400);
        frame.setLayout(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
