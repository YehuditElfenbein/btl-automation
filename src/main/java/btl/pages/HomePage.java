package btl.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/** דף הבית של ביטוח לאומי. */
public class HomePage extends BtlBasePage {

    private static final String URL = "https://www.btl.gov.il/Pages/default.aspx";

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(URL);
        wait.until(ExpectedConditions.elementToBeClickable(searchField));
    }
}
