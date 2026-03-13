package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

    WebDriver driver;

    //constructor

    public HomePage(WebDriver driver){
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    //locators
    @FindBy(xpath = "//span[text()='My Account']")
    WebElement btn_myAccount;

    @FindBy(xpath = "//a[text()='Register']")
    WebElement btn_register;

    @FindBy(xpath="//a[text()='Login']")
    WebElement btn_login;

    //actions

    public void clickMyAccount(){
        btn_myAccount.click();
    }

    public void clickRegister(){
        btn_register.click();
    }

    public void clickLogin(){
        btn_login.click();
    }



}
