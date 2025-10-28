package studentUI;
import adminUI.*;
import ui.Login_panel;

import javax.swing.*;
import java.awt.*;
public class Sframe {
    protected static JPanel cards;
    protected static JFrame fm;
    protected static String user_id;


    public void set_user_id(String id){
        user_id=id;
    }

    public static JFrame giveFrame() {
        fm = new JFrame(user_id);
        cards = new JPanel(new CardLayout());
        fm.setSize(700, 450);
        fm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Set window icon
        ImageIcon icon = new ImageIcon("student.png");
        fm.setIconImage(icon.getImage());

        // Add sample content
//        cards.add(new JLabel("Welcome, " + user_id, SwingConstants.CENTER), "home");\
        Scourses.courses();
        Scourses.courses();
        Smysections.mySections();
        Sgrades.grades();
        Sfinal.finalGrades();
        Stt.timetableUI();
//            Dashboard.addDashboardPanel();
//            Add_option.add();
//            Add_Stud.addStudentPanel();
//            Add_Admin.addAdminPanel();
//            Add_Inst.addInstPanel();
//            Acad_option.add();
//            Set_date.addDrop();
//            Add_course.add();
//            Add_Section.add();
//            Edit.edit();
//            Maintenance_mode.MM();
//            Profile.profile();
        addHomePanel();
        leftPanel();

        cards.setVisible(true);
        fm.add(cards);
        fm.setLocationRelativeTo(null); // center on screen
        fm.setVisible(true);

        return fm;
    }
    public static void showPanel(String name) {
        CardLayout cl = (CardLayout) cards.getLayout();
        cl.show(cards, name);
        cards.revalidate();
        cards.repaint();
    }

    private static void addHomePanel() {
        JPanel homePanel = new JPanel();
        homePanel.setLayout(new BorderLayout());
        JLabel welcome = new JLabel("Welcome, " + user_id, SwingConstants.CENTER);
        welcome.setFont(new Font("Arial", Font.BOLD, 20));
        homePanel.add(welcome, BorderLayout.CENTER);
        cards.add(homePanel, "home");

        // Show home panel by default
        showPanel("home");
    }


    public static void leftPanel() {
        // Load background image
        ImageIcon icon = new ImageIcon("back.jpg"); // replace with your path
        Image bgImage = icon.getImage();

        // Background panel
        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(bgImage, 0, 0, getWidth(), getHeight(), this);
            }
        };
        backgroundPanel.setLayout(new GridBagLayout()); // To center overlay panel
        backgroundPanel.setPreferredSize(new Dimension(250, 450));

        // Transparent overlay panel for buttons
        JPanel overlayPanel = new JPanel();
        overlayPanel.setLayout(new BoxLayout(overlayPanel, BoxLayout.Y_AXIS));
        overlayPanel.setOpaque(true);
        overlayPanel.setBackground(new Color(255, 255, 255, 100)); // white with light transparency
        overlayPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); // padding
        overlayPanel.setMaximumSize(new Dimension(220, Integer.MAX_VALUE)); // width slightly smaller than background


        // Create buttons
        JButton btncourses = new JButton("Courses");
        JButton btnmysection = new JButton("My Section");
        JButton btntt = new JButton("Time Table");
        JButton btngrade = new JButton("Grades");
        JButton btnprofile = new JButton("Profile");
        JButton btnLogout = new JButton("Logout");

        JButton[] buttons = {btnprofile, btncourses, btnmysection, btntt, btngrade, btnLogout};
        for (JButton btn : buttons) {
            btn.setAlignmentX(Component.CENTER_ALIGNMENT);
            btn.setMaximumSize(new Dimension(150, 30)); // fixed size for consistency
            overlayPanel.add(btn);
            overlayPanel.add(Box.createVerticalStrut(20)); // spacing between buttons
        }

        // Flexible space before logout
        overlayPanel.add(Box.createVerticalGlue());
        overlayPanel.add(btnLogout);

        // Add overlay to background panel
        backgroundPanel.add(overlayPanel);

        // Add background panel to frame
        fm.add(backgroundPanel, BorderLayout.WEST);
        fm.add(cards, BorderLayout.CENTER);

        // Example action listeners
//        btnDashboard.addActionListener(e -> {
//            try {
//                Dashboard.addDashboardPanel();
//                showPanel("dashboard");
//            } catch (ClassNotFoundException ex) {
//                ex.printStackTrace();
//            }
//        });
//        btnAddUser.addActionListener(e -> showPanel("add_option"));
//        btnAddCourse.addActionListener(e -> showPanel("acad_option"));
//        btnMaintenance.addActionListener(e -> {
//            Maintenance_mode.MM();
//            showPanel("maintenancemode");
//        });
//        btnViewStudents.addActionListener(e->showPanel("profile"));
        btnLogout.addActionListener(e->{
            fm.dispose();
            Login_panel lp=new Login_panel();
            lp.add_login_panel();
        });

        btncourses.addActionListener(e->{
            Scourses.courses();
            showPanel("scourses");
        });

        btnmysection.addActionListener(e->{
            Smysections.mySections();
            showPanel("mysections");
        });
        btngrade.addActionListener(e->{
            Sgrades.grades();
            showPanel("sgrades");
        });

        btntt.addActionListener(e->{
            Stt.timetableUI();
            showPanel("timetable");
        });
        btnprofile.addActionListener(e->{
            Sprofile.profileUI();
            showPanel("profile");
        });



    }
}