package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsPage;

public class LoginTest extends BaseTest {

    @Test
    public void validUserCanLogin() {
        ProductsPage productsPage = new LoginPage(driver).open(). loginAs("standard_user", "secret_sauce");
        Assert.assertEquals(productsPage.getTitle(), "Products");
    }

    @Test
    public void lockedOutUserSeeError() {
        LoginPage loginPage = new LoginPage(driver).open().attemptLogin("locked_out_user", "secret_sauce");
        Assert.assertTrue(loginPage.getErrorMessage().contains("locked out"));
    }

    @Test
    public void wrongPasswordError() {
        LoginPage loginPage = new LoginPage(driver).open().attemptLogin("standard_user", "wrong_password");
        Assert.assertTrue(loginPage.getErrorMessage().contains("do not match"));
        }

    @Test
    public void emptyUserNameError(){
        LoginPage loginpage = new LoginPage(driver).open().attemptLogin("","");
        Assert.assertTrue(loginpage.getErrorMessage().contains("is required"));
    }

}
