import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class Register implements ActionListener
{
    JFrame f=new JFrame();
    JLabel Title;
    JLabel Name;
    JLabel DOB;
    JLabel Gender;
    JLabel Email;
    JLabel Mobile;
    JLabel Password;
    JLabel R_password;
    JLabel Course;
    JLabel Branch;
    JLabel Semester;
    JLabel see;

    JTextField name;
    JComboBox Date;
    JComboBox Month;
    JComboBox Year;
    JRadioButton Male;
    JRadioButton Female;
    JTextField email;
    JTextField mobile;
    JPasswordField password;
    JPasswordField r_password;
    JComboBox course;
    JComboBox branch;
    JComboBox semester;

    JButton Submit;
    JButton Back;
    ButtonGroup bg;

    private String dates[]
            = { "1", "2", "3", "4", "5",
            "6", "7", "8", "9", "10",
            "11", "12", "13", "14", "15",
            "16", "17", "18", "19", "20",
            "21", "22", "23", "24", "25",
            "26", "27", "28", "29", "30",
            "31" };
    private String months[]
            = { "Jan", "feb", "Mar", "Apr",
            "May", "Jun", "July", "Aug",
            "Sup", "Oct", "Nov", "Dec" };
    private String years[]
            = { "1995", "1996", "1997", "1998",
            "1999", "2000", "2001", "2002",
            "2003", "2004", "2005", "2006",
            "2007", "2008", "2009", "2010",
            "2011", "2012", "2013", "2014",
            "2015", "2016", "2017", "2018",
            "2019" };
    private String cc[]={"BCA","B.Tech","BSC", "MCA"};
    private String bb[]={"Computer Application","Computer Science","Mechanical","Civil","Electrical"};
    private String ss[]={"1","2","3","4","5","6","7","8"};
    Register()
    {
        Title=new JLabel("Register");
        Title.setBounds(50,20,300,50);
        Title.setFont(new Font("Times New Roman",Font.BOLD,40));

        Name=new JLabel("Name");
        Name.setBounds(50,100,80,25);
        Name.setFont(new Font("Times New Roman",Font.PLAIN,20));
        name=new JTextField();
        name.setBounds(170,100,280,25);
        name.setFont(new Font("Times New Roman",Font.PLAIN,20));

        DOB=new JLabel("DOB");
        DOB.setBounds(50,140,80,25);
        DOB.setFont(new Font("Times New Roman",Font.PLAIN,20));
        Date=new JComboBox<>(dates);
        Date.setBounds(170,140,93,25);
        Date.setFont(new Font("Times New Roman",Font.PLAIN,20));
        Month=new JComboBox<>(months);
        Month.setBounds(263,140,93,25);
        Month.setFont(new Font("Times New Roman",Font.PLAIN,20));
        Year=new JComboBox<>(years);
        Year.setBounds(356,140,93,25);
        Year.setFont(new Font("Times New Roman",Font.PLAIN,20));

        Gender=new JLabel("Gender");
        Gender.setBounds(50,180,80,25);
        Gender.setFont(new Font("Times New Roman",Font.PLAIN,20));
        Male=new JRadioButton("Male");
        Male.setBounds(170,180,140,25);
        Male.setSelected(true);
        Male.setFont(new Font("Times New Roman",Font.PLAIN,20));
        Female=new JRadioButton("Female");
        Female.setBounds(310,180,140,25);
        Female.setSelected(false);
        Female.setFont(new Font("Times New Roman",Font.PLAIN,20));

        bg=new ButtonGroup();
        bg.add(Male);
        bg.add(Female);

        Email=new JLabel("Email");
        Email.setBounds(50,220,80,25);
        Email.setFont(new Font("Times New Roman",Font.PLAIN,20));
        email=new JTextField();
        email.setBounds(170,220,280,25);
        email.setFont(new Font("Times New Roman",Font.PLAIN,20));

        Mobile=new JLabel("Mobile");
        Mobile.setBounds(50,260,80,25);
        Mobile.setFont(new Font("Times New Roman",Font.PLAIN,20));
        mobile=new JTextField();
        mobile.setBounds(170,260,280,25);
        mobile.setFont(new Font("Times New Roman",Font.PLAIN,20));

        Password =new JLabel("Password");
        Password.setBounds(50,300,80,25);
        Password.setFont(new Font("Times New Roman",Font.PLAIN,20));
        password=new JPasswordField();
        password.setBounds(170,300,280,25);
        password.setFont(new Font("Times New Roman",Font.PLAIN,20));

        R_password=new JLabel("Re Password");
        R_password.setBounds(50,340,120,25);
        R_password.setFont(new Font("Times New Roman",Font.PLAIN,20));
        r_password=new JPasswordField();
        r_password.setBounds(170,340,280,25);
        r_password.setFont(new Font("Times New Roman",Font.PLAIN,20));


        Course=new JLabel("Course");
        Course.setBounds(50,380,80,25);
        Course.setFont(new Font("Times New Roman",Font.PLAIN,20));
        course=new JComboBox<>(cc);
        course.setBounds(170,380,280,25);
        course.setFont(new Font("Times New Roman",Font.PLAIN,20));

        Branch=new JLabel("Branch");
        Branch.setBounds(50,420,80,25);
        Branch.setFont(new Font("Times New Roman",Font.PLAIN,20));
        branch=new JComboBox<>(bb);
        branch.setBounds(170,420,280,25);
        branch.setFont(new Font("Times New Roman",Font.PLAIN,20));

        Semester=new JLabel("Semester");
        Semester.setBounds(50,460,80,25);
        Semester.setFont(new Font("Times New Roman",Font.PLAIN,20));
        semester=new JComboBox<>(ss);
        semester.setBounds(170,460,280,25);
        semester.setFont(new Font("Times New Roman",Font.PLAIN,20));

        Submit=new JButton("Submit");
        Submit.setBounds(50,500,120,25);
        Submit.setFont(new Font("Times New Roman",Font.PLAIN,20));

        Back=new JButton("Back");
        Back.setBounds(200,500,120,25);
        Back.setFont(new Font("Times New Roman",Font.PLAIN,20));

        see=new JLabel();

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
        f.add(Course);
        f.add(course);
        f.add(Branch);
        f.add(branch);
        f.add(Semester);
        f.add(semester);
        f.add(Submit);
        f.add(Back);
        f.add(see);

        Submit.addActionListener(this);
        Back.addActionListener(this);

        f.setSize(500,600);
        f.setVisible(true);
        f.setTitle("Register");
        f.setLayout(null);
        f.setResizable(false);
    }
    public void actionPerformed(ActionEvent ae)
    {
        String s1=name.getText();
        String s2= (String) Date.getSelectedItem()+"/"+(String) Month.getSelectedItem()+"/"+(String) Year.getSelectedItem();
        String s3;
        if(Male.isSelected()) {
            s3 ="Male";
        }
        else{
            s3="Female";
        }
        String s4=email.getText();
        String s5=mobile.getText();
        char []c1= password.getPassword();
        String s6=new String(c1);
        char []c2=r_password.getPassword();
        String s7=new String(c2);
        String s8=(String) course.getSelectedItem();
        String s9=(String) branch.getSelectedItem();
        String s10=(String) semester.getSelectedItem();

        if (ae.getSource() == Submit) {
            if (s6.equals(s7)) {
                try {
                    Connection Connect = DriverManager.getConnection("jdbc:mysql://localhost:3306/grading", "root", "CyberDemon_01");
                    Statement st = Connect.createStatement();
                    String sql = "insert into register(Name,DOB,Gender,Email,Mobile,Password,Re_password,Course,Branch,Semester) values('" + s1 + "','" + s2 + "','" + s3 + "','" + s4 + "','" + s5 + "','" + s6 + "','" + s7 + "','" + s8 + "','" + s9 + "','" + s10 + "')";
                    st.executeUpdate(sql);
                } catch (Exception e) {
                    System.out.println(e);
                }
                f.dispose();
                new First();
            } else {
                JOptionPane.showMessageDialog(Submit, "Email or Password Incorrect");
            }
        }
            if(ae.getSource()==Back)
            {
                f.dispose();
                new First();
            }
        }
    }