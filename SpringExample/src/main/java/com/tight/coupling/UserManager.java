package com.tight.coupling;

public class UserManager {

    UserDatabase userDatabase = new UserDatabase();
    public String GetUserInfo() {

        return userDatabase.GetUserDetails();
    }
}

