import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class Login implements ActionListener {
    JFrame f = new JFrame();
    JFrame ff = new JFrame();
    int flag = 0;
    String s1, s2;
    JLabel Title;
    JLabel Email;
    JTextField email;
    JLabel Password;
    JPasswordField password;
    JButton Login;
    JLabel see;
    JLabel mail1, Name, Welcome, dob, DOB, gender, Gender, mail, course, Course, branch, Branch, semester, Semester, python, Python, java, Java, php, PHP, dos, DOS, mysql, MySQL, total, Total, percentage, Percentage;

    Login() {
        Title = new JLabel("Student Login");
        Title.setBounds(50, 20, 300, 50);
        Title.setFont(new Font("Times New Roman", Font.BOLD, 25));

        Email = new JLabel("Email");
        Email.setBounds(50, 100, 80, 25);
        Email.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        email = new JTextField();
        email.setBounds(170, 100, 280, 25);
        email.setFont(new Font("Times New Roman", Font.PLAIN, 20));

        Password = new JLabel("Password");
        Password.setBounds(50, 140, 80, 25);
        Password.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        password = new JPasswordField();
        password.setBounds(170, 140, 280, 25);
        password.setFont(new Font("Times New Roman", Font.PLAIN, 20));

        Login = new JButton("Login");
        Login.setBounds(170, 220, 150, 25);
        Login.setFont(new Font("Times New Roman", Font.PLAIN, 20));

        see = new JLabel();

        f.add(Title);
        f.add(Email);
        f.add(email);
        f.add(Password);
        f.add(password);
        f.add(Login);
        f.add(see);

        Login.addActionListener(this);

        f.setSize(500, 400);
        f.setVisible(true);
        f.setLayout(null);
        f.setTitle("Login");
        f.setResizable(false);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == Login) {
            s1 = email.getText();
            char c[] = password.getPassword();
            s2 = new String(c);
            try {
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/grading", "root", "CyberDemon_01");
                Statement st = con.createStatement();
                String sql = "select Email,Password from register";
                ResultSet rs = st.executeQuery(sql);
                while (rs.next()) {
                    if (rs.getString(1).equals(s1) && rs.getString(2).equals(s2)) {
                        f.dispose();
                        flag++;
                        break;
                    }
                }
                if (flag == 0) {
                    ff.dispose();
                    JOptionPane.showMessageDialog(Login, "Email or Password Incorrect");
                }
            } catch (Exception e) {
                System.out.println(e);
            }
        }
        if (flag > 0) {
            Welcome = new JLabel("Welcome !");
            Welcome.setBounds(30, 30, 120, 40);
            Welcome.setFont(new Font("Times New Roman", Font.BOLD, 25));

            Name = new JLabel();
            Name.setBounds(90, 60, 200, 40);
            Name.setFont(new Font("Times New Roman", Font.BOLD, 25));
            Name.setForeground(Color.BLUE);

            mail1 = new JLabel("Email");
            mail1.setBounds(30, 120, 80, 30);
            mail1.setFont(new Font("Times New Roman", Font.BOLD, 20));
            mail = new JLabel();
            mail.setBounds(110, 120, 300, 30);
            mail.setFont(new Font("Times New Roman", Font.BOLD, 20));
            mail.setForeground(Color.BLUE);

            dob = new JLabel("DOB");
            dob.setBounds(30, 150, 80, 30);
            dob.setFont(new Font("Times New Roman", Font.BOLD, 20));
            DOB = new JLabel();
            DOB.setBounds(110, 150, 120, 30);
            DOB.setFont(new Font("Times New Roman", Font.BOLD, 20));
            DOB.setForeground(Color.BLUE);

            gender = new JLabel("Gender");
            gender.setBounds(320, 150, 80, 30);
            gender.setFont(new Font("Times New Roman", Font.BOLD, 20));
            Gender = new JLabel();
            Gender.setBounds(430, 150, 120, 30);
            Gender.setFont(new Font("Times New Roman", Font.BOLD, 20));
            Gender.setForeground(Color.BLUE);

            course = new JLabel("Course");
            course.setBounds(30, 180, 80, 30);
            course.setFont(new Font("Times New Roman", Font.BOLD, 20));
            Course = new JLabel();
            Course.setBounds(110, 180, 120, 30);
            Course.setFont(new Font("Times New Roman", Font.BOLD, 20));
            Course.setForeground(Color.BLUE);

            branch = new JLabel("Branch");
            branch.setBounds(30, 210, 80, 30);
            branch.setFont(new Font("Times New Roman", Font.BOLD, 20));
            Branch = new JLabel();
            Branch.setBounds(110, 210, 200, 30);
            Branch.setFont(new Font("Times New Roman", Font.BOLD, 20));
            Branch.setForeground(Color.BLUE);

            semester = new JLabel("Semester");
            semester.setBounds(320, 210, 80, 30);
            semester.setFont(new Font("Times New Roman", Font.BOLD, 20));
            Semester = new JLabel();
            Semester.setBounds(430, 210, 120, 30);
            Semester.setFont(new Font("Times New Roman", Font.BOLD, 20));
            Semester.setForeground(Color.BLUE);

            python = new JLabel("Python");
            python.setBounds(30, 270, 80, 30);
            python.setFont(new Font("Times New Roman", Font.BOLD, 20));
            Python = new JLabel();
            Python.setBounds(110, 270, 120, 30);
            Python.setFont(new Font("Times New Roman", Font.BOLD, 20));
            Python.setForeground(Color.BLUE);

            java = new JLabel("Java");
            java.setBounds(320, 270, 80, 30);
            java.setFont(new Font("Times New Roman", Font.BOLD, 20));
            Java = new JLabel();
            Java.setBounds(430, 270, 120, 30);
            Java.setFont(new Font("Times New Roman", Font.BOLD, 20));
            Java.setForeground(Color.BLUE);

            php = new JLabel("PHP");
            php.setBounds(30, 300, 80, 30);
            php.setFont(new Font("Times New Roman", Font.BOLD, 20));
            PHP = new JLabel();
            PHP.setBounds(110, 300, 120, 30);
            PHP.setFont(new Font("Times New Roman", Font.BOLD, 20));
            PHP.setForeground(Color.BLUE);

            dos = new JLabel("DOS");
            dos.setBounds(320, 300, 80, 30);
            dos.setFont(new Font("Times New Roman", Font.BOLD, 20));
            DOS = new JLabel();
            DOS.setBounds(430, 300, 120, 30);
            DOS.setFont(new Font("Times New Roman", Font.BOLD, 20));
            DOS.setForeground(Color.BLUE);

            mysql = new JLabel("MySQL");
            mysql.setBounds(30, 330, 80, 30);
            mysql.setFont(new Font("Times New Roman", Font.BOLD, 20));
            MySQL = new JLabel();
            MySQL.setBounds(110, 330, 120, 30);
            MySQL.setFont(new Font("Times New Roman", Font.BOLD, 20));
            MySQL.setForeground(Color.BLUE);

            total = new JLabel("Total");
            total.setBounds(30, 390, 80, 30);
            total.setFont(new Font("Times New Roman", Font.BOLD, 20));
            Total = new JLabel();
            Total.setBounds(110, 390, 120, 30);
            Total.setFont(new Font("Times New Roman", Font.BOLD, 20));
            Total.setForeground(Color.BLUE);

            percentage = new JLabel("Percentage");
            percentage.setBounds(320, 390, 120, 30);
            percentage.setFont(new Font("Times New Roman", Font.BOLD, 20));
            Percentage = new JLabel();
            Percentage.setBounds(430, 390, 120, 30);
            Percentage.setFont(new Font("Times New Roman", Font.BOLD, 20));
            Percentage.setForeground(Color.BLUE);

            see = new JLabel();


            ff.add(Welcome);
            ff.add(mail1);
            ff.add(mail);
            ff.add(Name);
            ff.add(gender);
            ff.add(Gender);
            ff.add(dob);
            ff.add(DOB);
            ff.add(course);
            ff.add(Course);
            ff.add(branch);
            ff.add(Branch);
            ff.add(semester);
            ff.add(Semester);
            ff.add(python);
            ff.add(Python);
            ff.add(java);
            ff.add(Java);
            ff.add(php);
            ff.add(PHP);
            ff.add(dos);
            ff.add(DOS);
            ff.add(mysql);
            ff.add(MySQL);
            ff.add(total);
            ff.add(Total);
            ff.add(percentage);
            ff.add(Percentage);
            ff.add(see);

            ff.setSize(600, 600);
            ff.setVisible(true);
            ff.setLayout(null);
            ff.setTitle("Result");
            ff.setResizable(false);

            try {
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/grading", "root", "CyberDemon_01");
                Statement st = con.createStatement();
                String sql = "select * from register where Email ='" + s1 + "'";
                ResultSet rs = st.executeQuery(sql);
                while (rs.next()) {
                    String ss1 = rs.getString(1);
                    Name.setText(ss1);
                    String ss2 = rs.getString(4);
                    mail.setText(ss2);
                    String s3 = rs.getString(2);
                    DOB.setText(s3);
                    String s4 = rs.getString(3);
                    Gender.setText(s4);
                    String s5 = rs.getString(8);
                    Course.setText(s5);
                    String s6 = rs.getString(9);
                    Branch.setText(s6);
                    String s7 = rs.getString(10);
                    Semester.setText(s7);
                }
                String sql1 = "select * from grade where Email='" + s1 + "'";
                ResultSet rrs = st.executeQuery(sql1);
                while (rrs.next()) {
                    String gs1 = rrs.getString(2);
                    Python.setText(gs1);
                    String gs2 = rrs.getString(3);
                    Java.setText(gs2);
                    String gs3 = rrs.getString(4);
                    PHP.setText(gs3);
                    String gs4 = rrs.getString(5);
                    DOS.setText(gs4);
                    String gs5 = rrs.getString(6);
                    MySQL.setText(gs5);
                    String gs6 = rrs.getString(7);
                    Total.setText(gs6);
                    String gs7 = rrs.getString(8);
                    Percentage.setText(gs7);
                }
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }
}