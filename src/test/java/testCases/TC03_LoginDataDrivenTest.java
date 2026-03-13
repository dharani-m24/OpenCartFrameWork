package testCases;

import baseClass.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObject.HomePage;
import pageObject.LoginPage;
import pageObject.MyAccountPage;
import utilities.DataProvidersData;

public class TC03_LoginDataDrivenTest extends BaseClass {

    @Test(dataProvider = "LoginData", dataProviderClass = DataProvidersData.class)
    public void verify_Login(String email, String pwd) {
        try {
            HomePage hp = new HomePage(driver);
            hp.clickMyAccount();
            hp.clickLogin();


            LoginPage lp = new LoginPage(driver);
            lp.login(email, pwd);

            MyAccountPage ap = new MyAccountPage(driver);
            boolean status = ap.isMyAccountPageExists();
            System.out.println(status);
            if (status) {
                hp.clickMyAccount();
                ap.clickLogout();
                Assert.assertTrue(status);
            } else {
                Assert.assertFalse(status);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
            Assert.fail();
        }
    }
}
