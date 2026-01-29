package IOC.coupling;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class LooseCoupling {
    public static void main(String[] args) {

        ApplicationContext context= new ClassPathXmlApplicationContext("ApplicationIOCLosseCoupling.xml");
        UserManager userDBManager= (UserManager) context.getBean("userDataBaseProviderUserManager");
        System.out.println(userDBManager.GetUserInfo());

        UserManager userWebManager= (UserManager) context.getBean("webServiceDataBaseUserManager");
        System.out.println(userWebManager.GetUserInfo());
    }
}
