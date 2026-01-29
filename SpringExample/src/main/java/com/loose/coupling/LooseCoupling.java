package com.loose.coupling;

public class LooseCoupling {
    public static void main(String[] args) {

//        UserDataProvider userdatabase = new UserDatabaseProvider();
//        UserManager userManager= new UserManager(userdatabase);
//        System.out.println(userManager.GetUserInfo());

        UserDataProvider webServiceDB = new WebseriveDB();
        UserManager userManager= new UserManager(webServiceDB);
        System.out.println(userManager.GetUserInfo());
    }
}
