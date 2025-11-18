package intructorUI;

import adminUI.*;
import database.Notification;
import database.students;
import studentUI.Sprofile;
import ui.Login_panel;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class Iframe {
        protected static JPanel cards;
        protected static JFrame fm;
        protected static String user_id;

        public void set_user_id(String id){
            user_id=id;
        }

        public static JFrame giveFrame() {
            fm = new JFrame(user_id);
            cards = new JPanel(new CardLayout());
            fm.setSize(900, 550);
            fm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            ImageIcon icon = new ImageIcon("untitled/Icons/inst.png");
            fm.setIconImage(icon.getImage());

            // Add sample content
//        cards.add(new JLabel("Welcome, " + user_id, SwingConstants.CENTER), "home");\
//            try {
                  My_sections.mysec();
                  Allot_grades.grades();
                  Add_Compo.compo();
                  Dasboard.statsPanel();
                  Profile.profilePanel();
                  IE.IE();
//                Add_option.add();
//                Add_Stud.addStudentPanel();
//                Add_Admin.addAdminPanel();
//                Add_Inst.addInstPanel();
//                Acad_option.add();
//                Set_date.addDrop();
//                Add_course.add();
//                Add_Section.add();
//                Edit.edit();
//                Maintenance_mode.MM();
//                Profile.profile();
//            } catch (ClassNotFoundException e) {
//                throw new RuntimeException(e);
//            }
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
            homePanel.setLayout(new BorderLayout());
            JLabel welcome = new JLabel("Welcome, " + user_id, SwingConstants.CENTER);
            welcome.setFont(new Font("Arial", Font.BOLD, 20));
            homePanel.add(welcome, BorderLayout.CENTER);
            cards.add(homePanel, "home");

            // Show home panel by default
            showPanel("home");
        }


        public static void leftPanel() {
            ImageIcon icon = new ImageIcon("untitled/Images/back.jpg"); // replace with your path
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
            overlayPanel.setBackground(new Color(255, 255, 255, 100)); // white with light transparency
            overlayPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); // padding
            overlayPanel.setMaximumSize(new Dimension(250, Integer.MAX_VALUE)); // width slightly smaller than background
            JButton btnDashboard = new JButton("Dashboard");
            JButton btnmysections = new JButton("My Sections");
            JButton btncsv = new JButton("Import Grades");
            JButton btngrades = new JButton("Allot Grades");
//            JButton btnviewprofile = new JButton("Profile");
            JButton btnLogout = new JButton("Logout");

            JButton[] buttons = {btnDashboard, btnmysections, btngrades,btncsv, btnLogout};
            for (JButton btn : buttons) {
                btn.setAlignmentX(Component.CENTER_ALIGNMENT);
                btn.setMaximumSize(new Dimension(150, 30)); // fixed size for consistency
                overlayPanel.add(btn);
                overlayPanel.add(Box.createVerticalStrut(20)); // spacing between buttons
            }

            overlayPanel.add(Box.createVerticalGlue());
            overlayPanel.add(btnLogout);

            backgroundPanel.add(overlayPanel);

            fm.add(backgroundPanel, BorderLayout.WEST);
            fm.add(cards, BorderLayout.CENTER);

            btnmysections.addActionListener(e -> {
                My_sections.mysec();
                showPanel("mysections");
            });
//            btnAddUser.addActionListener(e -> showPanel("add_option"));
//            btnAddCourse.addActionListener(e -> showPanel("acad_option"));
//            btnMaintenance.addActionListener(e -> {
//                Maintenance_mode.MM();
//                showPanel("maintenancemode");
//            });
//            btnViewStudents.addActionListener(e->showPanel("profile"));
            btnLogout.addActionListener(e->{
                fm.dispose();
                Login_panel lp=new Login_panel();
                lp.add_login_panel();

            });
            btngrades.addActionListener(e->showPanel("allotgrades"));
            btnDashboard.addActionListener(e->{
                Dasboard.statsPanel();
                showPanel("stats");
            });
//            btnviewprofile.addActionListener(e->showPanel("profile"));
            btncsv.addActionListener(e->showPanel("IE"));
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
                Profile.profilePanel();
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
        dialog.setSize(300, 300);
        dialog.setLocationRelativeTo(fm);
        ImageIcon icon = new ImageIcon("untitled/Icons/inst.png");
        Image bgImage = icon.getImage();
        dialog.setIconImage(bgImage);
        JPanel box = new JPanel();
        box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));
        Notification ntf=new Notification();
        students std= new students();
        String uid=user_id;
        List<String> notif = ntf.getNotificationsByID(uid);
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
