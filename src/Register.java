import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.util.regex.Pattern;

public class Register implements ActionListener {
    JFrame f = new JFrame();
    JLabel Title, Name, DOB, Gender, Email, Mobile, Password, R_password, Course, Branch, Semester;
    JTextField name, email, mobile;
    JComboBox<String> Date, Month, Year, course, branch, semester;
    JRadioButton Male, Female;
    JPasswordField password, r_password;
    JCheckBox showPassword;
    JButton Submit, Back, Reset;
    ButtonGroup bg;

    private final String[] dates = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31"};
    private final String[] months = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
    private final String[] years = {"1995", "1996", "1997", "1998", "1999", "2000", "2001", "2002", "2003", "2004", "2005"};
    private final String[] cc = {"BCA", "B.Tech", "BSC", "MCA"};
    private final String[] bb = {"Computer Application", "Computer Science", "Mechanical", "Civil", "Electrical"};
    private final String[] ss = {"1", "2", "3", "4", "5", "6", "7", "8"};

    Register() {
        Title = new JLabel("Register");
        Title.setBounds(50, 20, 300, 50);
        Title.setFont(new Font("Times New Roman", Font.BOLD, 40));

        Name = new JLabel("Name");
        Name.setBounds(50, 100, 80, 25);
        Name.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        name = new JTextField();
        name.setBounds(170, 100, 280, 25);
        name.setFont(new Font("Times New Roman", Font.PLAIN, 20));

        DOB = new JLabel("DOB");
        DOB.setBounds(50, 140, 80, 25);
        DOB.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        Date = new JComboBox<>(dates);
        Date.setBounds(170, 140, 93, 25);
        Month = new JComboBox<>(months);
        Month.setBounds(263, 140, 93, 25);
        Year = new JComboBox<>(years);
        Year.setBounds(356, 140, 93, 25);

        Gender = new JLabel("Gender");
        Gender.setBounds(50, 180, 80, 25);
        Gender.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        Male = new JRadioButton("Male");
        Male.setBounds(170, 180, 140, 25);
        Female = new JRadioButton("Female");
        Female.setBounds(310, 180, 140, 25);
        bg = new ButtonGroup();
        bg.add(Male);
        bg.add(Female);

        Email = new JLabel("Email");
        Email.setBounds(50, 220, 80, 25);
        email = new JTextField();
        email.setBounds(170, 220, 280, 25);

        Mobile = new JLabel("Mobile");
        Mobile.setBounds(50, 260, 80, 25);
        mobile = new JTextField();
        mobile.setBounds(170, 260, 280, 25);

        Password = new JLabel("Password");
        Password.setBounds(50, 300, 80, 25);
        password = new JPasswordField();
        password.setBounds(170, 300, 280, 25);

        R_password = new JLabel("Re-Password");
        R_password.setBounds(50, 340, 120, 25);
        r_password = new JPasswordField();
        r_password.setBounds(170, 340, 280, 25);

        showPassword = new JCheckBox("Show Password");
        showPassword.setBounds(460, 300, 150, 25);
        showPassword.addActionListener(e -> {
            if (showPassword.isSelected()) {
                password.setEchoChar((char) 0);
                r_password.setEchoChar((char) 0);
            } else {
                password.setEchoChar('*');
                r_password.setEchoChar('*');
            }
        });

        Course = new JLabel("Course");
        Course.setBounds(50, 380, 80, 25);
        course = new JComboBox<>(cc);
        course.setBounds(170, 380, 280, 25);

        Branch = new JLabel("Branch");
        Branch.setBounds(50, 420, 80, 25);
        branch = new JComboBox<>(bb);
        branch.setBounds(170, 420, 280, 25);

        Semester = new JLabel("Semester");
        Semester.setBounds(50, 460, 80, 25);
        semester = new JComboBox<>(ss);
        semester.setBounds(170, 460, 280, 25);

        Submit = new JButton("Submit");
        Submit.setBounds(50, 500, 120, 25);
        Submit.addActionListener(this);

        Back = new JButton("Back");
        Back.setBounds(200, 500, 120, 25);
        Back.addActionListener(this);

        Reset = new JButton("Reset");
        Reset.setBounds(350, 500, 120, 25);
        Reset.addActionListener(e -> {
            name.setText("");
            email.setText("");
            mobile.setText("");
            password.setText("");
            r_password.setText("");
            bg.clearSelection();
            Date.setSelectedIndex(0);
            Month.setSelectedIndex(0);
            Year.setSelectedIndex(0);
            course.setSelectedIndex(0);
            branch.setSelectedIndex(0);
            semester.setSelectedIndex(0);
        });

        f.add(Title);
        f.add(Name);
        f.add(name);
        f.add(DOB);
        f.add(Date);
        f.add(Month);
        f.add(Year);
        f.add(Gender);
        f.add(Male);
        f.add(Female);
        f.add(Email);
        f.add(email);
        f.add(Mobile);
        f.add(mobile);
        f.add(Password);
        f.add(password);
        f.add(R_password);
        f.add(r_password);
        f.add(showPassword);
        f.add(Course);
        f.add(course);
        f.add(Branch);
        f.add(branch);
        f.add(Semester);
        f.add(semester);
        f.add(Submit);
        f.add(Back);
        f.add(Reset);

        f.setSize(600, 600);
        f.setLayout(null);
        f.setVisible(true);
        f.setResizable(false);
        f.setTitle("Register");
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == Submit) {
            String s1 = name.getText();
            String s2 = Date.getSelectedItem() + "/" + Month.getSelectedItem() + "/" + Year.getSelectedItem();
            String s3 = Male.isSelected() ? "Male" : Female.isSelected() ? "Female" : "";
            String s4 = email.getText();
            String s5 = mobile.getText();
            String s6 = new String(password.getPassword());
            String s7 = new String(r_password.getPassword());
            String s8 = (String) course.getSelectedItem();
            String s9 = (String) branch.getSelectedItem();
            String s10 = (String) semester.getSelectedItem();

            // Validation checks
            if (!s1.matches("[a-zA-Z ]+")) {
                JOptionPane.showMessageDialog(f, "Name must contain only letters.", "Error", JOptionPane.ERROR_MESSAGE);
            } else if (!s5.matches("\\d{10}")) {
                JOptionPane.showMessageDialog(f, "Mobile number must be exactly 10 digits.", "Error", JOptionPane.ERROR_MESSAGE);
            } else if (!Pattern.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$", s4)) {
                JOptionPane.showMessageDialog(f, "Invalid email format.", "Error", JOptionPane.ERROR_MESSAGE);
            } else if (s1.isEmpty() || s3.isEmpty() || s4.isEmpty() || s5.isEmpty() || s6.isEmpty() || s7.isEmpty() || s8.isEmpty() || s9.isEmpty() || s10.isEmpty()) {
                JOptionPane.showMessageDialog(f, "All fields must be filled out.", "Error", JOptionPane.ERROR_MESSAGE);
            } else if (!s6.equals(s7)) {
                JOptionPane.showMessageDialog(f, "Passwords do not match.", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                try {
                    Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/grading", "root", "Toshika@12");
                    PreparedStatement ps = con.prepareStatement("insert into register values(?,?,?,?,?,?,?,?,?,?)");
                    ps.setString(1, s1);
                    ps.setString(2, s2);
                    ps.setString(3, s3);
                    ps.setString(4, s4);
                    ps.setString(5, s5);
                    ps.setString(6, s6);
                    ps.setString(7, s7);
                    ps.setString(8, s8);
                    ps.setString(9, s9);
                    ps.setString(10, s10);
                    ps.executeUpdate();
                    JOptionPane.showMessageDialog(f, "Successfully registered!", "Success", JOptionPane.INFORMATION_MESSAGE);
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(f, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else if (ae.getSource() == Back) {
            f.dispose();
        }
    }

    public static void main(String[] args) {
        new Register();
    }
}
