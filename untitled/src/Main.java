import database.Add_users;
import ui.Login_panel;
import java.sql.*;

public class Main {
    public static void main(String[] args) throws SQLException, ClassNotFoundException {
        Add_users add_us=new Add_users();
        Login_panel lp=new Login_panel();
        lp.add_login_panel();
    }
}