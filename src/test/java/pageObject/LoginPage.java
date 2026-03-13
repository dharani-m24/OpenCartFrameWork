package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {


        WebDriver driver;

        public LoginPage(WebDriver driver) {
            this.driver=driver;
            PageFactory.initElements(driver,this);
        }

        @FindBy(xpath = "//input[@id='input-email']")
        WebElement txtEmailAddress;

        @FindBy(xpath = "//input[@id='input-password']")
        WebElement txtPassword;

        @FindBy(xpath = "//input[@value='Login']")
        WebElement btnLogin;



        public void login(String email,String pwd) {
            txtEmailAddress.sendKeys(email);
            txtPassword.sendKeys(pwd);
            btnLogin.click();
        }
}
