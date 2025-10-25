package adminUI;
import javax.swing.*;
import java.awt.*;
import database.*;
public class Add_course extends Aframe{
    public static void add() {
        JPanel panel = new JPanel(new BorderLayout());
//        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        JLabel title = new JLabel("Add New Course", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.CENTER;

        JLabel lblCID = new JLabel("Course ID:");
        JLabel lblTitle = new JLabel("Course Title:");
        JLabel lblCredits = new JLabel("Credits:");

        JTextField txtCID = new JTextField(15);
        JTextField txtTitle = new JTextField(15);
        JTextField txtCredits = new JTextField(15);

        gbc.gridx = 0; gbc.gridy = 0;
        form.add(lblCID, gbc);
        gbc.gridx = 1;
        form.add(txtCID, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        form.add(lblTitle, gbc);
        gbc.gridx = 1;
        form.add(txtTitle, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        form.add(lblCredits, gbc);
        gbc.gridx = 1;
        form.add(txtCredits, gbc);

        panel.add(form, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnSubmit = new JButton("Add Course");
        JButton btnBack = new JButton("Back");
        bottom.add(btnBack);
        bottom.add(btnSubmit);

        panel.add(bottom, BorderLayout.SOUTH);

        // Submit logic
        btnSubmit.addActionListener(e -> {
            String cid = txtCID.getText().trim();
            String courseTitle = txtTitle.getText().trim();
            String creditsStr = txtCredits.getText().trim();

            if (cid.isEmpty() || courseTitle.isEmpty() || creditsStr.isEmpty()) {
                JOptionPane.showMessageDialog(fm, "All fields are required.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                int credits = Integer.parseInt(creditsStr);
                CourseList cs=new CourseList();
                boolean ok = cs.add(cid, courseTitle, credits);

                if (ok) {
                    JOptionPane.showMessageDialog(fm, "Course added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    txtCID.setText("");
                    txtTitle.setText("");
                    txtCredits.setText("");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(fm, "Invalid input. Credits must be a number.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnBack.addActionListener(e -> showPanel("acad_option"));

        cards.add(panel, "add_course");
    }


}
