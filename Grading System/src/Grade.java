import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
public class Grade implements ActionListener
{
    JFrame f=new JFrame();

    JLabel Title;
    JLabel Email;
    JLabel Subject_1;
    JLabel Subject_2;
    JLabel Subject_3;
    JLabel Subject_4;
    JLabel Subject_5;
    JLabel Total;
    JLabel Percent;
    JLabel see;

    JTextField email;
    JTextField Subject1;
    JTextField Subject2;
    JTextField Subject3;
    JTextField Subject4;
    JTextField Subject5;
    JTextField total;
    JTextField percent;
    JButton Calculate;

    Grade()
    {
        Title =new JLabel("Student Grade");
        Title.setBounds(170,20,300,40);
        Title.setFont(new Font("Times New Roman",Font.BOLD,25));

        Email = new JLabel("Email");
        Email.setBounds(80, 100, 70, 25);
        Email.setFont(new Font("Times New Roman",Font.PLAIN,20));
        email = new JTextField();
        email.setBounds(160, 100, 280, 25);
        email.setFont(new Font("Times New Roman",Font.PLAIN,20));

        Subject_1=new JLabel("Python");
        Subject_1.setBounds(80,150,100,25);
        Subject_1.setFont(new Font("Times New Roman",Font.PLAIN,20));
        Subject1=new JTextField();
        Subject1.setBounds(160,150,120,25);
        Subject1.setFont(new Font("Times New Roman",Font.PLAIN,20));

        Subject_2=new JLabel("Java");
        Subject_2.setBounds(80,190,100,25);
        Subject_2.setFont(new Font("Times New Roman",Font.PLAIN,20));
        Subject2=new JTextField();
        Subject2.setBounds(160,190,120,25);
        Subject2.setFont(new Font("Times New Roman",Font.PLAIN,20));

        Subject_3=new JLabel("PHP");
        Subject_3.setBounds(80,230,100,25);
        Subject_3.setFont(new Font("Times New Roman",Font.PLAIN,20));
        Subject3=new JTextField();
        Subject3.setBounds(160,230,120,25);
        Subject3.setFont(new Font("Times New Roman",Font.PLAIN,20));

        Subject_4=new JLabel("DOS");
        Subject_4.setBounds(80,270,100,25);
        Subject_4.setFont(new Font("Times New Roman",Font.PLAIN,20));
        Subject4=new JTextField();
        Subject4.setBounds(160,270,120,25);
        Subject4.setFont(new Font("Times New Roman",Font.PLAIN,20));

        Subject_5=new JLabel("MySQL");
        Subject_5.setBounds(80,310,100,25);
        Subject_5.setFont(new Font("Times New Roman",Font.PLAIN,20));
        Subject5=new JTextField();
        Subject5.setBounds(160,310,120,25);
        Subject5.setFont(new Font("Times New Roman",Font.PLAIN,20));

        Total =new JLabel("Total");
        Total.setBounds(80,380,70,25);
        Total.setFont(new Font("Times New Roman",Font.PLAIN,20));
        total=new JTextField();
        total.setBounds(160,380,120,25);
        total.setEditable(false);
        total.setFont(new Font("Times New Roman",Font.PLAIN,20));

        Percent = new JLabel("Percent");
        Percent.setBounds(80,430,70,25);
        Percent.setFont(new Font("Times New Roman",Font.PLAIN,20));
        percent = new JTextField();
        percent.setBounds(160,430,120,25);
        percent.setEditable(false);
        percent.setFont(new Font("Times New Roman",Font.PLAIN,20));

        Calculate =new JButton("Add Data");
        Calculate.setBounds(380,480,100,25);

        Calculate.addActionListener(this);

        see=new JLabel();

        f.add(Title);
        f.add(Email);
        f.add(email);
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
    public void actionPerformed(ActionEvent e)
    {
        String s=email.getText();
        String s1=Subject1.getText();
        String s2=Subject2.getText();
        String s3=Subject3.getText();
        String s4=Subject4.getText();
        String s5=Subject5.getText();
        int a1=Integer.parseInt(s1);
        int a2=Integer.parseInt(s2);
        int a3=Integer.parseInt(s3);
        int a4=Integer.parseInt(s4);
        int a5=Integer.parseInt(s5);
        int b=0;
        double p;
        if(e.getSource()==Calculate)
        {
            b=a1+a2+a3+a4+a5;
        }
        p=(double) b/5;
        String result=String.valueOf(b);
        total.setText(result);
        String per=String.valueOf(p);
        percent.setText(per);
        try
        {
            Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/grading","root","CyberDemon_01");
            Statement st=con.createStatement();
            String sql="insert into grade(Email,Python,Java,PHP,DOS,MySQL,Total,Percentage) values('"+s+"','"+s1+"','"+s2+"','"+s3+"','"+s4+"','"+s5+"','"+result+"','"+per+"')";
            st.executeUpdate(sql);
        }
        catch (Exception ee)
        {
            System.out.println(ee);
        }
        f.dispose();
        new First();
    }
}
