package btl.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/** דף אבטלה. */
public class UnemploymentPage extends BtlBasePage {

    @FindBy(linkText = "למחשבוני דמי אבטלה")
    private WebElement calculatorsLink;

    public UnemploymentPage(WebDriver driver) {
        super(driver);
    }

    /** נכנסת לרשימת מחשבוני האבטלה. */
    public UnemploymentCalculatorsPage openCalculators() {
        clickAndWaitForNewPage(calculatorsLink);
        return new UnemploymentCalculatorsPage(driver);
    }
}
