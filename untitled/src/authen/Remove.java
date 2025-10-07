package authen;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Remove {

    private String email;
    public  Remove(String  email){
        this.email=email;
    }
    public  boolean removed() throws SQLException {
        try{
            Ch_Login chl=new Ch_Login();
            if(chl.email_exist(this.email)) {
                Connection conect=Conector.getConnection();
                String q1 = "DELETE FROM login WHERE email_id=?;";
                PreparedStatement pstmt = conect.prepareStatement(q1);
                pstmt.setString(1, this.email);
                int rq = pstmt.executeUpdate();
                if (rq > 0) {
                    System.out.println("SUCCESSFULLY DELETED");
                    return true;
                } else {
                    return false;
                }
            }
            else{
                System.out.println("no such user exist");
                return false;
            }


        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        return false;
    }


}
