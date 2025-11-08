package adminUI;

import database.Add_users;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.SQLException;

public class Add_option extends Aframe {


        public static void add() {
            // Parent panel with BorderLayout
            JPanel adder = new JPanel(new BorderLayout());
            adder.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));

            // Center panel for main buttons
            JPanel buttonsPanel = new JPanel(new GridBagLayout());
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(20, 20, 20, 20);
            gbc.anchor = GridBagConstraints.CENTER;
            gbc.gridx = 0;

            JButton add_user = new JButton("Add Student");
            add_user.setPreferredSize(new Dimension(125,25));
            gbc.gridy = 0;
            buttonsPanel.add(add_user, gbc);

            JButton add_inst = new JButton("Add Instructor");
            add_inst.setPreferredSize(new Dimension(125,25));
            gbc.gridy = 1;
            buttonsPanel.add(add_inst, gbc);

            JButton add_admin = new JButton("Add Admin");
            add_admin.setPreferredSize(new Dimension(125,25));
            gbc.gridy = 2;
            buttonsPanel.add(add_admin, gbc);

            adder.add(buttonsPanel, BorderLayout.CENTER);

            // Bottom panel for Back button
            JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            JButton btnBack = new JButton("Back");
            bottomPanel.add(btnBack);
            adder.add(bottomPanel, BorderLayout.SOUTH);

            // Button actions
            btnBack.addActionListener(e -> Aframe.showPanel("home"));
            add_user.addActionListener(e -> Aframe.showPanel("addStudent"));
            add_inst.addActionListener(e -> Aframe.showPanel("addInstructor"));
            add_admin.addActionListener(e -> Aframe.showPanel("addAdmin"));

            // Add to cards layout
            cards.add(adder, "add_option");
        }

}
