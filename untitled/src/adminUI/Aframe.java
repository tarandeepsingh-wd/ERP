package adminUI;

import javax.swing.*;
import java.awt.*;

public class Aframe {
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
        ImageIcon icon = new ImageIcon("admin.png");
        fm.setIconImage(icon.getImage());

        // Add sample content
//        cards.add(new JLabel("Welcome, " + user_id, SwingConstants.CENTER), "home");\
        try {
            Dashboard.addDashboardPanel();
            Add_option.add();
            Add_Stud.addStudentPanel();
            Add_Admin.addAdminPanel();
            Add_Inst.addInstPanel();
            Acad_option.add();
            Add_course.add();
            Add_Section.add();
            Edit.edit();
            Maintenance_mode.MM();
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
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


    public static void  leftPanel(){
    JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setPreferredSize(new Dimension(175, 450));
        leftPanel.setBackground(new Color(230, 230, 230)); // Light grey

        JButton btnDashboard = new JButton("Dashboard");
        JButton btnAddCourse = new JButton(" Academic Mgmt");
        JButton btnAddUser = new JButton("User Management");
        JButton btnMaintenance = new JButton("Maintenance");
        JButton btnViewStudents = new JButton("View Users");
        JButton btnLogout = new JButton("Logout");



        btnDashboard.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnDashboard.setPreferredSize(new Dimension(25,22));
        btnAddCourse.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnAddCourse.setPreferredSize(new Dimension(25,22));
        btnAddUser.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnAddUser.setSize(new Dimension(25,22));
        btnMaintenance.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnMaintenance.setPreferredSize(new Dimension(25,22));
        btnViewStudents.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnViewStudents.setPreferredSize(new Dimension(25,22));
        btnLogout.setAlignmentX(Component.CENTER_ALIGNMENT);
        // Top padding
        leftPanel.add(Box.createVerticalStrut(20));

        // Navigation section starts
        leftPanel.add(btnDashboard);
        leftPanel.add(Box.createVerticalStrut(35));
        leftPanel.add(btnAddCourse);
        leftPanel.add(Box.createVerticalStrut(35));
        leftPanel.add(btnAddUser);
        leftPanel.add(Box.createVerticalStrut(35));
        leftPanel.add(btnMaintenance);
        leftPanel.add(Box.createVerticalStrut(35));
        leftPanel.add(btnViewStudents);


//        Dashboard dashh=new Dashboard();
//        JPanel dash=dashh.Dash();
//        cards.add(dash,"dashboard");



        // Flexible space pushes Logout button down
        leftPanel.add(Box.createVerticalGlue());

        // Logout button positioned at bottom
        leftPanel.add(btnLogout);

        // Bottom padding
        leftPanel.add(Box.createVerticalStrut(20));

        btnDashboard.addActionListener(e->
                {
                    try {
                        Dashboard.addDashboardPanel();
                        showPanel("dashboard");
                    } catch (ClassNotFoundException ex) {
                        ex.printStackTrace();
                    }
                }
                );
                btnAddUser.addActionListener(e->showPanel("add_option"));
                btnAddCourse.addActionListener(e->showPanel("acad_option"));
                btnMaintenance.addActionListener(e->{
                    Maintenance_mode.MM();
                    showPanel("maintenancemode");
                });
//        cards.add(leftPanel, BorderLayout.WEST);
        fm.add(cards,BorderLayout.CENTER);
        fm.add(leftPanel,BorderLayout.WEST);

//        btnDashboard.addActionListener(e->showPanel("dashboard"));

//        btnAddUser.addActionListener(new MenuAction("AddUser"));
//        btnMaintenance.addActionListener(new MenuAction("Maintenance"));
//        btnViewStudents.addActionListener(new MenuAction("ViewStudents"));
}




}
