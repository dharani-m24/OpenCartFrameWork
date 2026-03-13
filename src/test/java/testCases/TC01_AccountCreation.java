package testCases;

import baseClass.BaseClass;
import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pageObject.HomePage;
import pageObject.RegisterPage;

import java.time.Duration;

public class TC01_AccountCreation extends BaseClass {


    @Test
    public void creatAccount(){

        HomePage hp=new HomePage(driver);

        hp.clickMyAccount();
        hp.clickRegister();

        RegisterPage rp=new RegisterPage(driver);

        rp.setFirstName(randomString());
        rp.setLastName(randomString());
        rp.setEmail(randomString()+"@gmail.com");
        rp.setTelephone(RandomStringUtils.randomNumeric(10));
        rp.setPasword("xyz1234");
        rp.setConfirmPasword("xyz1234");
        rp.clicKCheckBox();
        rp.clickContinueBtn();

        String actualMessage=rp.getConfirmationMessage();

        Assert.assertEquals(actualMessage,"Your Account Has Been Created!");

    }

    public String randomString(){
        String generateString=RandomStringUtils.randomAlphabetic(5);
        return generateString;
    }



}
