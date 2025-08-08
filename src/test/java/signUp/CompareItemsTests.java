package signUp;

import base.BaseTests;
import org.testng.annotations.Test;
import pages.HomePage;

public class CompareItemsTests extends BaseTests {

    @Test
    public void successfulCompareTwoItems(){
        homePage.addItemToCompareList(2).addItemToCompareList(3);
    }
}
