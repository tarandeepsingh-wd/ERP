package authen;
import java.sql.*;
//Ch_login is used to check login  weather it exist or not
public class Ch_Login {
    private String email;
   private  String pass;
    private String who;


    public Ch_Login(String  email,String pass,String who){
        this.email=email;
        this.pass=pass;
        this.who=who;
    }

    public Ch_Login(){
    }

    public boolean email_exist (String email_id) throws SQLException{
        try {
            Connection conect = Conector.getConnection();
            String q1 = "SELECT * FROM login WHERE email_id=?;";
            PreparedStatement pstmt = conect.prepareStatement(q1);
            pstmt.setString(1,email_id);
            ResultSet rs=pstmt.executeQuery();
            if(rs.next()){
                rs.close();
                pstmt.close();
                return true;
            }
            rs.close();
            pstmt.close();
            return false;

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return false;
    }

    public  boolean chl() throws SQLException {
        try {
            Password_Encryption enc=new Password_Encryption();
            String q1 = "SELECT * FROM login WHERE who=? AND email_id=?";
            Connection conect=Conector.getConnection();
            PreparedStatement pstmt = conect.prepareStatement(q1);
            pstmt.setString(1, this.who);
            pstmt.setString(2, this.email);

            ResultSet rs = pstmt.executeQuery();
            if(rs.next()){
                String pass_check=rs.getString("password");
                boolean found=enc.check_pass(this.pass,pass_check);
                rs.close();
                pstmt.close();
                if(found){
                    System.out.println("success login");
                    return true;
                }
                System.out.println("invalid password");
                return false;
            }

            if(!rs.next()){
                System.out.println("No such entry exist");
                rs.close();
                pstmt.close();
                return false;
            }

            boolean found = rs.next();
            rs.close();
            pstmt.close();
            return false;
        } catch (Exception e) {
            System.out.println("Error in check: " + e.getMessage());
        }
        return false;
    }

}

