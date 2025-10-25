import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class First implements ActionListener{


    JFrame f=new JFrame();
    JButton register_Student,login,admin_login;
    JLabel see;
    First()
    {
        register_Student=new JButton("Register Student");
        register_Student.setBounds(120,50,150,40);

        login=new JButton("Student Login");
        login.setBounds(120,150,150,40);

        admin_login=new JButton("Admin Login");
        admin_login.setBounds(120,250,150,40);

        see=new JLabel();

        f.add(register_Student);
        f.add(login);
        f.add(admin_login);
        f.add(see);

        register_Student.addActionListener(this);
        login.addActionListener(this);
        admin_login.addActionListener(this);

        f.setSize(400,400);
        f.setVisible(true);
        f.setTitle("Select");
        f.setLayout(null);
        f.setResizable(false);
    }
    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource()==register_Student)
        {
            f.dispose();
            new Register();
        }
        if(e.getSource()==login)
        {
            f.dispose();
            new Login();
        }
        if(e.getSource()==admin_login)
        {
            f.dispose();
            new Admin_Login();
        }
    }

    public static void main(String[] args) {
        new First();
    }
}
