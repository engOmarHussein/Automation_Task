package signUp;

import base.BaseTests;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ComparisonListPage;
import pages.CreateAccountPage;
import pages.HomePage;
import pages.MyAccountPage;

public class SignUpTest extends BaseTests {

    @Test
    public void successfulSignUpAndCompareTest(){
        CreateAccountPage createAccountPage = homePage.clickOnCreateAnAccount();
        createAccountPage.insertFirstName("Omar6");
        createAccountPage.insertLastName("Hussein");
        createAccountPage.insertEmail("omarhussein6@gmail.com");
        createAccountPage.insertPassword("P@ssW0rd");
        createAccountPage.insertPasswordConfirmation("P@ssW0rd");
        MyAccountPage myAccountPage = createAccountPage.clickOnCreateAnAccountButton();
        //String successMessage = myAccountPage.getWelcomeMessage();
            // Once a data provider -.Json- is available, firstname and lastname variables will be used dynamically
        //String expectedMessage = "Welcome, "+"Omar"+" "+"Hussein"+"!";
        //Assert.assertTrue(successMessage.contains(expectedMessage));
        homePage = myAccountPage.clickOnHomePageLogo();
        homePage.addItemToCompareList(1);
        homePage.addItemToCompareList(3);
        ComparisonListPage comparisonListPage = homePage.clickOnComparisonListButton();
        String actualResult = comparisonListPage.getItemCount();
        String expectedResult = "2 items";
        Assert.assertTrue(actualResult.contains(expectedResult));
    }

}
