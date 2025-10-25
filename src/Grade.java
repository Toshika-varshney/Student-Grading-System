import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Grade implements ActionListener {
    JFrame f = new JFrame();

    JLabel Title, Email, Subject_1, Subject_2, Subject_3, Subject_4, Subject_5, Total, Percent, see;
    JTextField email, Subject1, Subject2, Subject3, Subject4, Subject5, total, percent;
    JButton Calculate, Check;

    Grade() {
        // Title
        Title = new JLabel("Student Grade");
        Title.setBounds(170, 20, 300, 40);
        Title.setFont(new Font("Times New Roman", Font.BOLD, 25));

        // Email
        Email = new JLabel("Email");
        Email.setBounds(80, 100, 70, 25);
        Email.setFont(new Font("Times New Roman", Font.PLAIN, 20));

        email = new JTextField();
        email.setBounds(160, 100, 280, 25);
        email.setFont(new Font("Times New Roman", Font.PLAIN, 20));

        Check = new JButton("Check");
        Check.setBounds(450, 100, 70, 25);
        Check.addActionListener(this);

        // Subjects
        Subject_1 = new JLabel("Python");
        Subject1 = new JTextField();
        setupSubjectField(Subject_1, Subject1, 150);

        Subject_2 = new JLabel("Java");
        Subject2 = new JTextField();
        setupSubjectField(Subject_2, Subject2, 190);

        Subject_3 = new JLabel("PHP");
        Subject3 = new JTextField();
        setupSubjectField(Subject_3, Subject3, 230);

        Subject_4 = new JLabel("IOT");
        Subject4 = new JTextField();
        setupSubjectField(Subject_4, Subject4, 270);

        Subject_5 = new JLabel("MySQL");
        Subject5 = new JTextField();
        setupSubjectField(Subject_5, Subject5, 310);

        // Total and Percentage
        Total = new JLabel("Total");
        Total.setBounds(80, 380, 70, 25);
        Total.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        total = new JTextField();
        total.setBounds(160, 380, 120, 25);
        total.setEditable(false);
        total.setFont(new Font("Times New Roman", Font.PLAIN, 20));

        Percent = new JLabel("Percent");
        Percent.setBounds(80, 430, 100, 25);
        Percent.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        percent = new JTextField();
        percent.setBounds(160, 430, 120, 25);
        percent.setEditable(false);
        percent.setFont(new Font("Times New Roman", Font.PLAIN, 20));

        // Calculate Button
        Calculate = new JButton("Add Data");
        Calculate.setBounds(380, 480, 100, 25);
        Calculate.addActionListener(this);
        Calculate.setEnabled(false);

        see = new JLabel();

        // Add components to Frame
        f.add(Title);
        f.add(Email);
        f.add(email);
        f.add(Check);
        f.add(Subject_1);
        f.add(Subject1);
        f.add(Subject_2);
        f.add(Subject2);
        f.add(Subject_3);
        f.add(Subject3);
        f.add(Subject_4);
        f.add(Subject4);
        f.add(Subject_5);
        f.add(Subject5);
        f.add(Total);
        f.add(total);
        f.add(Percent);
        f.add(percent);
        f.add(Calculate);
        f.add(see);

        f.setVisible(true);
        f.setSize(600, 600);
        f.setTitle("Grading System");
        f.setLayout(null);
        f.setResizable(false);
    }

    // Helper method for subject fields
    private void setupSubjectField(JLabel label, JTextField field, int y) {
        label.setBounds(80, y, 100, 25);
        label.setFont(new Font("Times New Roman", Font.PLAIN, 20));

        field.setBounds(160, y, 120, 25);
        field.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        field.setEnabled(false);

        f.add(label);
        f.add(field);
    }

    public void actionPerformed(ActionEvent e) {
        String s = email.getText().trim();
        String s1 = Subject1.getText().trim();
        String s2 = Subject2.getText().trim();
        String s3 = Subject3.getText().trim();
        String s4 = Subject4.getText().trim();
        String s5 = Subject5.getText().trim();

        if (e.getSource() == Check) {
            boolean found = false;
            try {
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/grading", "root", "Toshika@12");
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT email FROM register");

                while (rs.next()) {
                    if (rs.getString(1).equalsIgnoreCase(s)) {
                        JOptionPane.showMessageDialog(f, "Email found. You can now enter marks.");
                        Subject1.setEnabled(true);
                        Subject2.setEnabled(true);
                        Subject3.setEnabled(true);
                        Subject4.setEnabled(true);
                        Subject5.setEnabled(true);
                        Calculate.setEnabled(true);
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    JOptionPane.showMessageDialog(f, "Email not found in records.", "Error", JOptionPane.ERROR_MESSAGE);
                }

                rs.close();
                st.close();
                con.close();
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(f, "Database error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        if (e.getSource() == Calculate) {
            int a1, a2, a3, a4, a5, totalMarks;
            double percentage;

            // Empty field check
            if (s1.isEmpty() || s2.isEmpty() || s3.isEmpty() || s4.isEmpty() || s5.isEmpty()) {
                JOptionPane.showMessageDialog(f, "Please fill in all subject marks", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                a1 = Integer.parseInt(s1);
                a2 = Integer.parseInt(s2);
                a3 = Integer.parseInt(s3);
                a4 = Integer.parseInt(s4);
                a5 = Integer.parseInt(s5);

                // Validation: Marks should not exceed 100
                if (a1 > 100 || a2 > 100 || a3 > 100 || a4 > 100 || a5 > 100) {
                    JOptionPane.showMessageDialog(f, "Marks should not exceed 100 in any subject", "Invalid Marks", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                totalMarks = a1 + a2 + a3 + a4 + a5;
                percentage = totalMarks / 5.0;

                total.setText(String.valueOf(totalMarks));
                percent.setText(String.format("%.2f", percentage));

                // Save to database
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/grading", "root", "Toshika@12");
                Statement st = con.createStatement();
                String sql = "INSERT INTO grade(Email, Python, Java, PHP, IOT, MySQL, Total, Percentage) " +
                        "VALUES('" + s + "', '" + a1 + "', '" + a2 + "', '" + a3 + "', '" + a4 + "', '" + a5 + "', '" + totalMarks + "', '" + percentage + "')";
                st.executeUpdate(sql);

                st.close();
                con.close();

                JOptionPane.showMessageDialog(f, "Data inserted successfully!");
                f.dispose();
                new First(); // Assuming this is another screen in your app
            } catch (NumberFormatException nfe) {
                JOptionPane.showMessageDialog(f, "Please enter valid numeric marks", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(f, "Database error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        new Grade();
    }
}
