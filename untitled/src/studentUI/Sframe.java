package studentUI;
import adminUI.*;
import database.Notification;
import database.students;
import ui.Login_panel;
import java.util.List;
import java.util.ArrayList;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class Sframe {
    protected static JPanel cards;
    protected static JFrame fm;
    protected static String user_id;
    private static JLabel notifCountLabel;

    public void set_user_id(String id){
        user_id=id;
    }
    public static JFrame giveFrame() {
        fm = new JFrame(user_id);
        cards = new JPanel(new CardLayout());
        fm.setSize(900, 550);
        fm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ImageIcon icon = new ImageIcon("untitled/Icons/student.png");
        fm.setIconImage(icon.getImage());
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
        JPanel topBar = createTopBar();
        fm.add(topBar, BorderLayout.NORTH);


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
        homePanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        homePanel.setLayout(new BorderLayout());
        JLabel welcome = new JLabel("Welcome, " + user_id, SwingConstants.CENTER);
        welcome.setFont(new Font("Arial", Font.BOLD, 20));
        homePanel.add(welcome, BorderLayout.CENTER);
        cards.add(homePanel, "home");
        showPanel("home");
    }
    public static void leftPanel() {

        ImageIcon icon = new ImageIcon("untitled/Images/back.jpg");
        Image bgImage = icon.getImage();

        JPanel backgroundPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(bgImage, 0, 0, getWidth(), getHeight(), this);
            }
        };
        backgroundPanel.setLayout(new GridBagLayout()); // To center overlay panel
        backgroundPanel.setPreferredSize(new Dimension(250, 450));

        JPanel overlayPanel = new JPanel();
        overlayPanel.setLayout(new BoxLayout(overlayPanel, BoxLayout.Y_AXIS));
        overlayPanel.setOpaque(true);
        overlayPanel.setBackground(new Color(255, 255, 255, 100));
        overlayPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        overlayPanel.setMaximumSize(new Dimension(250, Integer.MAX_VALUE));

        JButton btncourses = new JButton("Courses");
        JButton btnmysection = new JButton("My Section");
        JButton btntt = new JButton("Time Table");
        JButton btngrade = new JButton("Grades");
//        JButton btnprofile = new JButton("Profile");
        JButton btnLogout = new JButton("Logout");

        JButton[] buttons = { btncourses, btnmysection, btntt, btngrade, btnLogout};
        for (JButton btn : buttons) {
            btn.setAlignmentX(Component.CENTER_ALIGNMENT);
            btn.setMaximumSize(new Dimension(225, 50));
            overlayPanel.add(btn);
            overlayPanel.add(Box.createVerticalStrut(20));
        }

        overlayPanel.add(Box.createVerticalGlue());
        overlayPanel.add(btnLogout);

        backgroundPanel.add(overlayPanel);

        fm.add(backgroundPanel, BorderLayout.WEST);
        fm.add(cards, BorderLayout.CENTER);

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
//        btnprofile.addActionListener(e->{
//            Sprofile.profileUI();
//            showPanel("profile");
//        });
    }
    private static JPanel createTopBar() {
        JPanel top = new JPanel(new BorderLayout());
        top.setPreferredSize(new Dimension(900, 50));
        top.setBackground(new Color(195, 175, 145));

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JPanel left=new JPanel(new FlowLayout(FlowLayout.LEFT));

        right.setOpaque(false);
        left.setOpaque(false);
        ImageIcon rawIcon = new ImageIcon("untitled/Icons/notification.png");
        Image scaled = rawIcon.getImage().getScaledInstance(27, 27, Image.SCALE_SMOOTH);
        ImageIcon bellIcon = new ImageIcon(scaled);

        ImageIcon rawIcon2 = new ImageIcon("untitled/Icons/account.png");
        Image scaled2 = rawIcon2.getImage().getScaledInstance(27, 27, Image.SCALE_SMOOTH);
        ImageIcon bellIcon2 = new ImageIcon(scaled2);
        JLabel bell2=new JLabel(bellIcon2);
        left.add(bell2);

        bell2.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        bell2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Sprofile.profileUI();
                showPanel("profile");
            }
        });
        JLabel bell = new JLabel(bellIcon);
        right.add(bell);
        bell.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        bell.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                openNotificationPopup();
            }
        });
        top.add(left,BorderLayout.WEST);
        top.add(right, BorderLayout.EAST);
        return top;
    }
    private static void openNotificationPopup() {

        JDialog dialog = new JDialog(fm, "Notifications", true);
        ImageIcon icon = new ImageIcon("untitled/Icons/student.png");
        fm.setIconImage(icon.getImage());
        dialog.setSize(300, 300);
        dialog.setLocationRelativeTo(fm);

        JPanel box = new JPanel();
        box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));
        Notification ntf=new Notification();
        students std= new students();
        int roll_no=std.getRoll_no(user_id);
        List<String> notif = ntf.getNotificationsByRoll(roll_no);
        for (String s : notif) {
            box.add(notificationLabel("• " + s));
        }
        dialog.add(new JScrollPane(box));
        dialog.setVisible(true);
    }
    private static JLabel notificationLabel(String text) {
        JLabel l = new JLabel(text);
        l.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        return l;
    }



}