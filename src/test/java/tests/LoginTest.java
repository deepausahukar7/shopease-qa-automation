package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void loginTest() {
        LoginPage login = new LoginPage(driver);
        login.login("Deepak", "Deep12345!");

        Assert.assertTrue(driver.getTitle().length() > 0);
    }
}
