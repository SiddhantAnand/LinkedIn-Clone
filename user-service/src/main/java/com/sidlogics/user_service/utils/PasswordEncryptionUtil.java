package com.sidlogics.user_service.utils;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordEncryptionUtil {

    public static String getHashedPassword(String password){
        return BCrypt.hashpw(password, BCrypt.gensalt());
    }

    public static boolean checkPassword(String password, String hashedPassword){
        return BCrypt.checkpw(password, hashedPassword);
    }
}
