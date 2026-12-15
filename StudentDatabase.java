import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class StudentDatabase {

    static JTextField t1, t2, t6;
    static JRadioButton male, female;
    static JComboBox<String> branch, semester;

    public static void main(String[] args) {

        JFrame frame = new JFrame("Student Registration");

        JLabel l1 = new JLabel("Student ID:");
        JLabel l2 = new JLabel("Name:");
        JLabel l3 = new JLabel("Gender:");
        JLabel l4 = new JLabel("Branch:");
        JLabel l5 = new JLabel("Semester:");
        JLabel l6 = new JLabel("Email:");

        t1 = new JTextField();
        t2 = new JTextField();
        t6 = new JTextField();

        male = new JRadioButton("Male");
        female = new JRadioButton("Female");

        ButtonGroup gender = new ButtonGroup();
        gender.add(male);
        gender.add(female);

        String branches[] = {"AIML", "CSE", "CS-AI", "CS-DS"};
        branch = new JComboBox<>(branches);

        String semesters[] = {"1", "2", "3", "4", "5", "6", "7", "8"};
        semester = new JComboBox<>(semesters);

        JButton save = new JButton("Save");
        JButton view = new JButton("View");
        JButton update = new JButton("Update");
        JButton delete = new JButton("Delete");
        JButton clear = new JButton("Clear");

        l1.setBounds(30, 30, 100, 30);
        t1.setBounds(140, 30, 180, 30);

        l2.setBounds(30, 70, 100, 30);
        t2.setBounds(140, 70, 180, 30);

        l3.setBounds(30, 110, 100, 30);
        male.setBounds(140, 110, 70, 30);
        female.setBounds(220, 110, 80, 30);

        l4.setBounds(30, 150, 100, 30);
        branch.setBounds(140, 150, 180, 30);

        l5.setBounds(30, 190, 100, 30);
        semester.setBounds(140, 190, 180, 30);

        l6.setBounds(30, 230, 100, 30);
        t6.setBounds(140, 230, 180, 30);

        save.setBounds(20, 280, 90, 30);
        view.setBounds(115, 280, 90, 30);
        update.setBounds(210, 280, 90, 30);
        delete.setBounds(305, 280, 90, 30);
        clear.setBounds(160, 330, 90, 30);

        // SAVE
        save.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                try {
                    Connection con = DriverManager.getConnection(
                  "jdbc:oracle:thin:@localhost:1521:XE","system","password");

                    String genderValue;

                    if (male.isSelected())
                        genderValue = "Male";
                    else
                        genderValue = "Female";

                    String sql = "INSERT INTO STUDENT " +
                        "(ID, NAME, GENDER, BRANCH, SEMESTER, EMAIL) " +
                        "VALUES (?, ?, ?, ?, ?, ?)";

                    PreparedStatement ps = con.prepareStatement(sql);

                    ps.setInt(1, Integer.parseInt(t1.getText()));
                    ps.setString(2, t2.getText());
                    ps.setString(3, genderValue);
                    ps.setString(4, branch.getSelectedItem().toString());
                    ps.setInt(5, Integer.parseInt(
                        semester.getSelectedItem().toString()));
                    ps.setString(6, t6.getText());

                    ps.executeUpdate();

                    JOptionPane.showMessageDialog(frame,"Student record saved successfully.");
                    con.close();
                }
                catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, ex.getMessage());
                }
            }
        });

        // VIEW
        view.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                try {
                    Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:XE","system","password" );
                    Statement st = con.createStatement();

                    ResultSet rs = st.executeQuery("SELECT * FROM STUDENT");

                    String data = " ";
                    while (rs.next()) {

                        data = data +
                            "ID       : " + rs.getInt("ID") +
                            "\nName     : " + rs.getString("NAME") +
                            "\nGender   : " + rs.getString("GENDER") +
                            "\nBranch   : " + rs.getString("BRANCH") +
                            "\nSemester : " + rs.getInt("SEMESTER") +
                            "\nEmail    : " + rs.getString("EMAIL") +
                            "\n-------------------------\n";
                    }
              JOptionPane.showMessageDialog(frame, data, "Student Records",
                        JOptionPane.INFORMATION_MESSAGE);
                    con.close();
                }
                catch (Exception ex) {
                  JOptionPane.showMessageDialog(frame, ex.getMessage());
                }
            }
        });

        // UPDATE
        update.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    Connection con = DriverManager.getConnection(
                        "jdbc:oracle:thin:@localhost:1521:XE","system","password" 
                          );
                    String genderValue;

                    if (male.isSelected())
                        genderValue = "Male";
                    else
                        genderValue = "Female";
                    String sql ="UPDATE STUDENT SET NAME=?, GENDER=?, " 
                    + "BRANCH=?, SEMESTER=?, EMAIL=? WHERE ID=?";
                    PreparedStatement ps = con.prepareStatement(sql);
                    ps.setString(1, t2.getText());
                    ps.setString(2, genderValue);
                    ps.setString(3, branch.getSelectedItem().toString());
                    ps.setInt(4, Integer.parseInt(
                        semester.getSelectedItem().toString()));
                    ps.setString(5, t6.getText());
                    ps.setInt(6, Integer.parseInt(t1.getText()));

                    ps.executeUpdate();

                    JOptionPane.showMessageDialog(
                        frame,
                        "Student record updated successfully."
                    );

                    con.close();

                }
                catch (Exception ex) {

                    JOptionPane.showMessageDialog(
                        frame,
                        ex.getMessage()
                    );
                }
            }
        });

        // DELETE
        delete.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                try {
                    Connection con = DriverManager.getConnection(
                        "jdbc:oracle:thin:@localhost:1521:XE","system","password"
                    );
              String sql ="DELETE FROM STUDENT WHERE ID=?";
                    PreparedStatement ps = con.prepareStatement(sql);
                    ps.setInt(1, Integer.parseInt(t1.getText())
                    );
                    ps.executeUpdate();


        JOptionPane.showMessageDialog(frame,"Student record deleted         
        successfully.");
                    con.close();
                }
                catch (Exception ex) {
                JOptionPane.showMessageDialog(frame,ex.getMessage());
                }
            }
        });

        // CLEAR
        clear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                t1.setText("");
                t2.setText("");
                t6.setText("");

                gender.clearSelection();
                branch.setSelectedIndex(0);
                semester.setSelectedIndex(0);
            }
        });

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

        frame.add(save);
        frame.add(view);
        frame.add(update);
        frame.add(delete);
        frame.add(clear);

        frame.setSize(430, 410);
        frame.setLayout(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
