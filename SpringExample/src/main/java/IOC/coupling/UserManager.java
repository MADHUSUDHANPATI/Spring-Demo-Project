package IOC.coupling;

public class UserManager {

    private UserDataProvider userDataProvider;
    public UserManager(UserDataProvider userDataProvider) {

        this.userDataProvider = userDataProvider;
    }

    public String GetUserInfo() {

        return userDataProvider.getUserDetails();
    }
}
