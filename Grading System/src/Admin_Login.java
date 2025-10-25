import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class Admin_Login implements ActionListener
{
    JFrame f=new JFrame();
    JLabel Title;
    JLabel Username;
    JLabel Password;
    JTextField username;
    JPasswordField password;
    JButton Login;
    JLabel see;
    Admin_Login()
    {
        Title=new JLabel("Admin Login");
        Title.setBounds(50,20,300,50);
        Title.setFont(new Font("Times New Roman",Font.BOLD,25));

        Username=new JLabel("User");
        Username.setBounds(50,100,80,25);
        Username.setFont(new Font("Times New Roman",Font.PLAIN,20));
        username=new JTextField();
        username.setBounds(170,100,280,25);
        username.setFont(new Font("Times New Roman",Font.PLAIN,20));

        Password=new JLabel("Password");
        Password.setBounds(50,140,80,25);
        Password.setFont(new Font("Times New Roman",Font.PLAIN,20));
        password=new JPasswordField();
        password.setBounds(170,140,280,25);
        password.setFont(new Font("Times New Roman",Font.PLAIN,20));

        Login=new JButton("Login");
        Login.setBounds(170,220,150,25);
        Login.setFont(new Font("Times New Roman",Font.PLAIN,20));

        Login.addActionListener(this);

        see=new JLabel();

        f.add(Title);
        f.add(Username);
        f.add(username);
        f.add(Password);
        f.add(password);
        f.add(Login);
        f.add(see);


        f.setSize(500,400);
        f.setVisible(true);
        f.setLayout(null);
        f.setTitle("Admin Login");
        f.setResizable(false);
    }
    public void actionPerformed(ActionEvent ae)
    {
        String s1=username.getText();
        char c[]=password.getPassword();
        String s2= new String(c);
        if(ae.getSource()==Login)
        {
            try
            {
                Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/grading","root","CyberDemon_01");
                Statement st=con.createStatement();
                String sql="select username,password from admin";
                ResultSet rs=st.executeQuery(sql);
                while(rs.next())
                {
                    if (rs.getString(1).equals(s1) && rs.getString(2).equals(s2))
                    {
                        f.dispose();
                        new Grade();
                        JOptionPane.showMessageDialog(Login, "You have successfully logged in");
                    }
                    else
                    {
                        JOptionPane.showMessageDialog(Login, "Wrong Username & Password");
                    }
                }
            }
            catch(Exception e)
            {
                System.out.println(e);
            }
        }
    }
}
