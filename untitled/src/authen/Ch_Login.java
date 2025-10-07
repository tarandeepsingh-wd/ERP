package authen;
import java.sql.*;
//Ch_login is used to check login  wtheather it exist or not
public class Ch_Login {
    private String email;
   private  String pass;
    private String who;
    public Ch_Login(String  email,String pass,String who){
        this.email=email;
        this.pass=pass;
        this.who=who;
    }

    public  boolean chl() throws SQLException {
        try {
            String q1 = "SELECT * FROM login WHERE who=? AND email_id=? AND password=?";
            Connection conect=Conector.getConnection();
            PreparedStatement pstmt = conect.prepareStatement(q1);
            pstmt.setString(1, this.who);
            pstmt.setString(2, this.email);
            pstmt.setString(3, this.pass);

            ResultSet rs = pstmt.executeQuery();
            boolean found = rs.next();
            rs.close();
            pstmt.close();
            return found;
        } catch (Exception e) {
            System.out.println("Error in check: " + e.getMessage());
        }
        return false;
    }

}

