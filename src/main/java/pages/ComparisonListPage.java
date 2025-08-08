package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.MethodHandles;

public class ComparisonListPage extends MethodHandles {
    public ComparisonListPage(WebDriver driver) {
        super(driver);
    }

    private final By comparisonItemsCount = By.partialLinkText("2 items");

    public String getItemCount(){
        return getText(comparisonItemsCount,5);
    }
}
