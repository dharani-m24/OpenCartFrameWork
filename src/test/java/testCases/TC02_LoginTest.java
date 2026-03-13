package testCases;

import baseClass.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObject.HomePage;
import pageObject.LoginPage;
import pageObject.MyAccountPage;

public class TC02_LoginTest extends BaseClass {


    @Test
    public void verify_Login(){

        try {
            HomePage hp = new HomePage(driver);
            hp.clickMyAccount();
            hp.clickLogin();

            LoginPage lp = new LoginPage(driver);
            lp.login(prop.getProperty("email"), prop.getProperty("password"));

            MyAccountPage ap = new MyAccountPage(driver);
            boolean status = ap.isMyAccountPageExists();

            Assert.assertTrue(status);
        }catch (Exception e){
            Assert.fail();
        }
    }
}
