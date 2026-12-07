package org.example.prodesk.auth;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordHasher {
    public String hashPassword(String inputPassword) {
        return BCrypt.hashpw(inputPassword, BCrypt.gensalt());
    }

    public boolean checkPassword(String inputPassword, String hashPassword) {
        if (hashPassword == null || hashPassword.isEmpty()) {
            return false;
        }

        return BCrypt.checkpw(inputPassword, hashPassword);
    }
}
