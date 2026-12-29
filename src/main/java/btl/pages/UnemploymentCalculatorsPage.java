package btl.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/** דף רשימת מחשבוני האבטלה. */
public class UnemploymentCalculatorsPage extends BtlBasePage {

    @FindBy(linkText = "חישוב דמי אבטלה")
    private WebElement amountCalculatorLink;

    public UnemploymentCalculatorsPage(WebDriver driver) {
        super(driver);
    }

    /** נכנסת למחשבון סכום דמי אבטלה. */
    public UnemploymentCalculatorPage openAmountCalculator() {
        clickAndWaitForNewPage(amountCalculatorLink);
        return new UnemploymentCalculatorPage(driver);
    }
}
