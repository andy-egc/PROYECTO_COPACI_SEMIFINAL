package util;

import org.mindrot.jbcrypt.BCrypt;


public class PasswordUtil {
    public static String hashPassword(String password_plaintext) {
        return BCrypt.hashpw(password_plaintext, BCrypt.gensalt(12));
    }

    public static boolean verificarPassword(String password_plaintext, String stored_hash) {

        if (password_plaintext == null || stored_hash == null) {
            return false;
        }
        return BCrypt.checkpw(password_plaintext, stored_hash);
    }
}
