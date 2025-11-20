import database.*;
import authen.*;
import ui.Login_panel;

import java.sql.*;

public class Main {
    public static void main(String[] args) throws SQLException, ClassNotFoundException {
        Login_panel lp=new Login_panel();
        lp.add_login_panel();
    }



}