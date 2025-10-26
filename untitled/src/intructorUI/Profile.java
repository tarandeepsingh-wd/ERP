package intructorUI;
import database.*;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Map;
public class Profile extends Iframe {
    public static void profilePanel() {

        JPanel profilePanel = new JPanel(new BorderLayout());
        profilePanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));

        JLabel title = new JLabel("Profile", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        profilePanel.add(title, BorderLayout.NORTH);


        JPanel centerPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;

        // Fetch Instructor details
        Instructor inst = new Instructor();
        Map<String, Object> data = inst.getInstructorInfo(Iframe.user_id);

        JLabel nameLbl = new JLabel("Name:");
        JLabel nameVal = new JLabel((String) data.get("name"));

        JLabel idLbl = new JLabel("Instructor ID:");
        JLabel idVal = new JLabel(Iframe.user_id);

        JLabel emailLbl = new JLabel("Designation");
        JLabel emailVal = new JLabel((String) data.get("designation"));

        JLabel deptLbl = new JLabel("Department:");
        JLabel deptVal = new JLabel((String) data.get("department"));

        gbc.gridx = 0; gbc.gridy = 0;
        centerPanel.add(nameLbl, gbc);
        gbc.gridx = 1;
        centerPanel.add(nameVal, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        centerPanel.add(idLbl, gbc);
        gbc.gridx = 1;
        centerPanel.add(idVal, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        centerPanel.add(emailLbl, gbc);
        gbc.gridx = 1;
        centerPanel.add(emailVal, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        centerPanel.add(deptLbl, gbc);
        gbc.gridx = 1;
        centerPanel.add(deptVal, gbc);

        profilePanel.add(centerPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton back = new JButton("Back");
        bottomPanel.add(back);
        profilePanel.add(bottomPanel, BorderLayout.SOUTH);

        back.addActionListener(e -> showPanel("home"));

        cards.add(profilePanel, "profile");
    }
}
