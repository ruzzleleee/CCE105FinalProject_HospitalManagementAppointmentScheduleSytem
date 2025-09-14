import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;




public class HospitalAppointmentSystem extends JFrame {
    
    //Variable declarations
    private static final String FILE = "appointments.txt";
    private static final String DELIM = "#";
    private Component component;

    //Panel
    JPanel dashboardPanel, mainPanel;
    
    //Label, Textfields, Buttons
    JLabel lblname, lblgender, lblage, lbldate, lbltime, lbldoctor, lbldescription;
    JTextField txtname, txtage, txtdate, txtdescription;
    JButton btnadd, btndel, btnupt, btnrefresh, btnlistPatients, btndashboard;
    
    //ComboBox
    private JComboBox<String> timeBox, genderBox, doctorBox;
    
    //Table variables declaration
    private JTable tbl;
    private DefaultTableModel mdl;
    private JScrollPane spn;


    private ArrayList<String> lines;





    HospitalAppointmentSystem() {


        //Jpanel set-up
        setTitle("Health SCHEDULER");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        //getContentPane().setBackground(new Color(0, 153, 0));
        setSize(1000, 650);
        setLocationRelativeTo(null);

        //Main Panel
        mainPanel = new JPanel(null);
        mainPanel.setBackground(new Color(0, 153, 0));
        mainPanel.setBounds(0, 0, 1000, 650);
        add(mainPanel);

        //Dashboard Panel
        dashboardPanel = new JPanel(null);
        dashboardPanel.setBackground(new Color(0, 153, 0));
        dashboardPanel.setBounds(0, 0, 1000, 650);
        dashboardPanel.setVisible(false);
        add(dashboardPanel);

        //logo
        String pngPath = "C:\\Users\\King Ruzzel Liquin\\Downloads\\Copy of Garet.png";
        ImageIcon logoIcon = new ImageIcon(pngPath); 
        JLabel logoLabel = new JLabel(logoIcon);
        Image scaledImage = logoIcon.getImage().getScaledInstance(500, 300, Image.SCALE_SMOOTH);
        logoIcon = new ImageIcon(scaledImage);

        // Get image dimensions
        int imageWidth = logoIcon.getIconWidth();
        int imageHeight = logoIcon.getIconHeight();

        // // Calculate center position
        int x = (getWidth() - imageWidth) / 2;
    
        // Set bounds and add to frame
        logoLabel.setBounds(x, 85, imageWidth, imageHeight);
        mainPanel.add(logoLabel);
        
        setVisible(true);



        //Labels
        lblname = new JLabel("Patient Name:");
        lblname.setFont(new Font("Montserrat", Font.PLAIN, 17));
        lblname.setForeground(Color.WHITE); 
        dashboardPanel.add(lblname).setBounds(50, 50, 400, 25);

        lblage = new JLabel("Age:");
        lblage.setFont(new Font("Montserrat", Font.PLAIN, 17));
        lblage.setForeground(Color.WHITE); 
        dashboardPanel.add(lblage).setBounds(50, 80, 400, 25);

        lblgender = new JLabel("Gender:");
        lblgender.setFont(new Font("Montserrat", Font.PLAIN, 17));
        lblgender.setForeground(Color.WHITE); 
        dashboardPanel.add(lblgender).setBounds(50, 115, 400, 25);

        lbldate = new JLabel("Appointment Date:");
        lbldate.setFont(new Font("Montserrat", Font.PLAIN, 17));
        lbldate.setForeground(Color.WHITE); 
        dashboardPanel.add(lbldate).setBounds(50, 150, 400, 25);

        lbltime = new JLabel("Appointment Time:");
        lbltime.setFont(new Font("Montserrat", Font.PLAIN, 17));
        lbltime.setForeground(Color.WHITE); 
        dashboardPanel.add(lbltime).setBounds(50, 185, 400, 25);

        lbldoctor = new JLabel("Doctor:");
        lbldoctor.setFont(new Font("Montserrat", Font.PLAIN, 17));
        lbldoctor.setForeground(Color.WHITE); 
        dashboardPanel.add(lbldoctor).setBounds(50, 220, 400, 25);


        //Textfields
        txtname = new JTextField();
        dashboardPanel.add(txtname).setBounds(250, 50, 200, 25);

        txtage = new JTextField();
        dashboardPanel.add(txtage).setBounds(250, 80, 200, 25);

        txtdate = new JTextField();
        dashboardPanel.add(txtdate).setBounds(250, 150, 200, 25);

        
 

        //Buttons
        //GoTo Dashboard Buttton
        btndashboard = new JButton("Go To DashBoard");
        btndashboard.setBounds((1000 - 200) / 2, 420, 200, 40);
        btndashboard.setFont(new Font("Montserrat", Font.BOLD, 16));
        btndashboard.setBackground(new Color(102, 204, 153)); 
        btndashboard.setForeground(Color.WHITE); 
        btndashboard.setFocusPainted(false);
        mainPanel.add(btndashboard);

        //ComboBox
        String[] genders = {"Male", "Female"};
        genderBox = new JComboBox<>(genders);
        dashboardPanel.add(genderBox).setBounds(250, 115, 200, 25);

        String[] times = {"8:00 AM", "9:00 AM", "10:00 AM", "1:00 PM", "2:00 PM", "3:00 PM"};
        timeBox = new JComboBox<>(times);
        dashboardPanel.add(timeBox).setBounds(250, 185, 200, 25);

        String[] doctors = {"Dr. Smith", "Dr. Johnson", "Dr. Martinez", "Dr. Reyes", "Dr. Santos"};
        doctorBox = new JComboBox<>(doctors);
        dashboardPanel.add(doctorBox).setBounds(250, 220, 200, 25);

        //Buttons ActionListener
        btndashboard.addActionListener(e -> {
            mainPanel.setVisible(false);
            dashboardPanel.setVisible(true);
        });






    }















    public static void main(String[] args) {
        new HospitalAppointmentSystem();
    }
    
}
