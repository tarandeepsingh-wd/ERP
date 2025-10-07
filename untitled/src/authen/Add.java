package authen;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Add {
    private String email;
    private  String pass;
    private String who;
    public Add(String  email,String pass,String who){
        this.email=email;
        this.pass=pass;
        this.who=who;
    }
    public  boolean added() throws SQLException {
        try {
            Password_Encryption enc=new Password_Encryption();
            this.pass=enc.hash_pass(this.pass);
            String q1 = "INSERT login (who,email_id,password) VALUES(?,?,?)";
            Connection conect=Conector.getConnection();
            PreparedStatement pstmt = conect.prepareStatement(q1);
            pstmt.setString(1, this.who);
            pstmt.setString(2, this.email);
            pstmt.setString(3, this.pass);

            int ra=pstmt.executeUpdate();
            pstmt.close();
            boolean added=false;
            if(ra>0){
                return true;
            }
            return false;
        } catch (Exception e) {
            System.out.println("Error in check: " + e.getMessage());
        }
        return false;
    }

}

