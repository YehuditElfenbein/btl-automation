package btl.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/** דף דמי ביטוח לאומי. */
public class NationalInsurancePage extends BtlBasePage {

    @FindBy(linkText = "מחשבון לחישוב דמי הביטוח")
    private WebElement calculatorLink;

    public NationalInsurancePage(WebDriver driver) {
        super(driver);
    }

    /** נכנסת למחשבון דמי הביטוח. */
    public InsuranceCalculatorPage openCalculator() {
        clickAndWaitForNewPage(calculatorLink);
        return new InsuranceCalculatorPage(driver);
    }
}
