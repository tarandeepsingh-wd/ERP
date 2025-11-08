package adminUI;
import database.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.SQLException;
public class Acad_option extends Aframe{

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

            JButton add_course = new JButton("Course");
            add_course.setPreferredSize(new Dimension(125,25));
            gbc.gridy = 0;
            buttonsPanel.add(add_course, gbc);

            JButton add_sec = new JButton("Sections");
            add_sec.setPreferredSize(new Dimension(125,25));
            gbc.gridy = 1;
            buttonsPanel.add(add_sec, gbc);

            JButton add_change = new JButton("Edit Section");
            add_change.setPreferredSize(new Dimension(125,25));
            gbc.gridy = 2;
            buttonsPanel.add(add_change, gbc);

            JButton add_date = new JButton("Set ADD/DROP");
            add_date.setPreferredSize(new Dimension(125,25));
            gbc.gridy = 3;
            buttonsPanel.add(add_date, gbc);

            adder.add(buttonsPanel, BorderLayout.CENTER);

            // Bottom panel for Back button
            JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            JButton btnBack = new JButton("Back");
            bottomPanel.add(btnBack);
            adder.add(bottomPanel, BorderLayout.SOUTH);

            // Button actions
            btnBack.addActionListener(e -> Aframe.showPanel("home"));
            add_course.addActionListener(e -> Aframe.showPanel("add_course"));
            add_sec.addActionListener(e ->{
                Add_Section.add();
                showPanel("addsection");
            });
            add_change.addActionListener(e -> {
                Edit.edit();
                showPanel("edit");
            });
            add_date.addActionListener(e -> {
                Set_date.addDrop();
                showPanel("setdate");
            });

            // Add to cards layout
            cards.add(adder, "acad_option");
        }

    }




