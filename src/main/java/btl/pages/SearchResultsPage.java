package btl.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

/** דף תוצאות החיפוש. */
public class SearchResultsPage extends BtlBasePage {

    @FindBy(xpath = "//h2[contains(., 'תוצאות חיפוש')]")
    private WebElement resultsTitle;

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    public String getResultsTitle() {
        return wait.until(ExpectedConditions.visibilityOf(resultsTitle)).getText();
    }
}
