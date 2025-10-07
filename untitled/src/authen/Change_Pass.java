package authen;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Change_Pass {

    private String new_pass;
    private String email_id;
    //   private String who;
    public Change_Pass(String email_id,String new_pass){
        this.new_pass=new_pass;
        this.email_id=email_id;
//        this.who=who;
    }
    public boolean ch_pass() throws SQLException {
        try{
            Connection conect=Conector.getConnection();
            String q1="UPDATE login SET password=? WHERE email_id=?;";
            PreparedStatement pstmt= conect.prepareStatement(q1);
            pstmt.setString(1,this.new_pass);
            pstmt.setString(2,this.email_id);
            int rq=pstmt.executeUpdate();
            if(rq>0){
                System.out.println("cahnges done");
                return true;
            }else{
                return false;
            }

        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        return false;
    }





}

