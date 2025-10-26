package intructorUI;
import database.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.SQLException;
public class Allot_grades extends Iframe {
    public static void grades() {

        JPanel grade = new JPanel(new BorderLayout());
        grade.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));

        JLabel title = new JLabel("Manage Grades", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        grade.add(title, BorderLayout.NORTH);

        JPanel BUTTONS = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 20, 20, 20);
        gbc.anchor = GridBagConstraints.CENTER;

        // Add Component Button
        gbc.gridx = 0;
        gbc.gridy = 0;
        JButton addcompo = new JButton("Add Component");
        addcompo.setPreferredSize(new Dimension(150, 40));
        BUTTONS.add(addcompo, gbc);

        // Allot Grades Button
        gbc.gridy = 1;
        JButton allotgrade = new JButton("Allot Grades");
        allotgrade.setPreferredSize(new Dimension(150, 40));
        BUTTONS.add(allotgrade, gbc);

        grade.add(BUTTONS, BorderLayout.CENTER);

        // Bottom back button
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton back = new JButton("Back");
        bottom.add(back);

        grade.add(bottom, BorderLayout.SOUTH);

        // Add to Card Layout
        cards.add(grade, "allotgrades");

        // Back button action
        back.addActionListener(e -> showPanel("home"));
        addcompo.addActionListener(e->{
            Add_Compo.compo();
            showPanel("addcompo");
        });

        allotgrade.addActionListener(e->{
            Compute_grades.allotGradesPanel();
            showPanel("computegrades");
        });
    }
}
