package intructorUI;
import database.*;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class Add_Compo extends Iframe{

    public static void compo(){
     JPanel component= new JPanel(new BorderLayout());
     component.setBorder(BorderFactory.createLineBorder(Color.BLACK,2));
     JLabel title=new JLabel("Add Component",SwingConstants.CENTER);
     title.setFont(new Font("Arial",Font.BOLD,20));
     component.add(title,BorderLayout.NORTH);

     JPanel set_component=new JPanel(new GridBagLayout());
     GridBagConstraints gbc=new GridBagConstraints();
     gbc.insets= new Insets(20,20,20,20);
     gbc.anchor=GridBagConstraints.CENTER;

     Instructor inst=new Instructor();
        List<String>  getsections=inst.getSection(Iframe.user_id);
        JComboBox sections=new JComboBox<>(getsections.toArray(new String[0]));
     JLabel SECTION= new JLabel("Sections:");
     gbc.gridx=0;
     gbc.gridy=0;
     set_component.add(SECTION,gbc);
     gbc.gridx=1;
     set_component.add(sections,gbc);

     JTextField component_set=new JTextField(15);
     JLabel comm=new JLabel("Component:");
     gbc.gridx=0;
     gbc.gridy=1;
     set_component.add(comm,gbc);
     gbc.gridx=1;
     set_component.add(component_set,gbc);

        JTextField max_marks=new JTextField(15);
        JLabel mm=new JLabel("Max_Marks");
        gbc.gridx=0;
        gbc.gridy=2;
        set_component.add(mm,gbc);
        gbc.gridx=1;
        set_component.add(max_marks,gbc);

        JTextField weightage=new JTextField(15);
        JLabel wt=new JLabel("Weightage:");
        gbc.gridx=0;
        gbc.gridy=3;
        set_component.add(wt,gbc);
        gbc.gridx=1;
        set_component.add(weightage,gbc);


        JPanel Bottom=new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton back=new JButton("Back");
        JButton set_compo=new JButton("Set Component");
        Bottom.add(back);
        Bottom.add(set_compo);


        back.addActionListener(e->showPanel("allotgrades"));
        set_compo.addActionListener(e->{
            Setting stg=new Setting();
            boolean maintain= stg.isMaintenanceOn();
            if(!maintain){
            String section_id=(String) sections.getSelectedItem();
            String get_component=(String) component_set.getText().trim();
            String max_mark_str=(String)max_marks.getText().trim();
            String weightage_str=(String)weightage.getText().trim();

            if(section_id.isEmpty() || get_component.isEmpty() || max_mark_str.isEmpty() || weightage_str.isEmpty()){
                JOptionPane.showMessageDialog(fm,"Please enter all the details","Incomplete details",JOptionPane.ERROR_MESSAGE);
                return;
            }

            int max_mark=Integer.parseInt(max_mark_str);
            int weight=Integer.parseInt(weightage_str);
            Grades gds=new Grades();
            boolean ch=gds.addComponent(section_id,get_component,max_mark,weight,Iframe.user_id);
            if (ch) {
                JOptionPane.showMessageDialog(fm, "Component added successfully", "Success", JOptionPane.INFORMATION_MESSAGE);
            }
            else{
                JOptionPane.showMessageDialog(fm, "Error in adding the component", "Fail", JOptionPane.INFORMATION_MESSAGE);
            }
            }else{
                JOptionPane.showMessageDialog(fm,"Under Maintenance","Maintenance",JOptionPane.INFORMATION_MESSAGE);
            }

        });
        component.add(set_component,BorderLayout.CENTER);
        component.add(Bottom,BorderLayout.SOUTH);

        cards.add(component,"addcompo");


    }
}
