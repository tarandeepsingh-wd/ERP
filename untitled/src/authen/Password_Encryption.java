package authen;
import org.mindrot.jbcrypt.BCrypt;
public class Password_Encryption {
    public  String hash_pass(String plainPassword){
        String salt = BCrypt.gensalt(12);
        return BCrypt.hashpw(plainPassword, salt);
    }

    public boolean check_pass(String pass_wo_encrypt, String hash_password){
        if (pass_wo_encrypt==null || hash_password==null) {
            return false;
        }
        return BCrypt.checkpw(pass_wo_encrypt,hash_password);
    }

}
