package adminUI;
import database.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.SQLException;
public class Set_date extends Aframe{
    public static void addDrop() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Add / Drop Period Settings", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.anchor = GridBagConstraints.WEST;

        JLabel lblAddDate = new JLabel("Add Start Date (YYYY-MM-DD):");
        JTextField txtAddDate = new JTextField(15);

        JLabel lblDropDate = new JLabel("Drop End Date (YYYY-MM-DD):");
        JTextField txtDropDate = new JTextField(15);

        JLabel lblAddTime = new JLabel("Add Start Time (HH:MM:SS):");
        JTextField txtAddTime = new JTextField(15);

        JLabel lblDropTime = new JLabel("Drop End Time (HH:MM:SS):");
        JTextField txtDropTime = new JTextField(15);

        gbc.gridx = 0; gbc.gridy = 0; form.add(lblAddDate, gbc);
        gbc.gridx = 1; form.add(txtAddDate, gbc);

        gbc.gridx = 0; gbc.gridy = 1; form.add(lblDropDate, gbc);
        gbc.gridx = 1; form.add(txtDropDate, gbc);

        gbc.gridx = 0; gbc.gridy = 2; form.add(lblAddTime, gbc);
        gbc.gridx = 1; form.add(txtAddTime, gbc);

        gbc.gridx = 0; gbc.gridy = 3; form.add(lblDropTime, gbc);
        gbc.gridx = 1; form.add(txtDropTime, gbc);

        panel.add(form, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnBack = new JButton("Back");
        JButton btnSave = new JButton("Save Settings");

        bottomPanel.add(btnBack);
        bottomPanel.add(btnSave);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        // Save button event
        btnSave.addActionListener(e -> {
            String addDate = txtAddDate.getText().trim();
            String dropDate = txtDropDate.getText().trim();
            String addTime = txtAddTime.getText().trim();
            String dropTime = txtDropTime.getText().trim();

            if (addDate.isEmpty() || dropDate.isEmpty() || addTime.isEmpty() || dropTime.isEmpty()) {
                JOptionPane.showMessageDialog(fm, "All fields are required.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            set_date_time sdt=new set_date_time();
            boolean ch=sdt.set_add_date_time(addDate,addTime);
            boolean ch2=sdt.set_drop_date_time(dropDate,dropTime);
            if(ch && ch2) {
                JOptionPane.showMessageDialog(fm,
                        "Add/Drop period updated successfully.",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
            }
            else{
                JOptionPane.showMessageDialog(fm,
                        "Error",
                        "Error", JOptionPane.INFORMATION_MESSAGE);
            }
            txtAddDate.setText("");
            txtDropDate.setText("");
            txtAddTime.setText("");
            txtDropTime.setText("");
        });

        btnBack.addActionListener(e -> showPanel("acad_option"));

        cards.add(panel, "setdate");
    }

}
