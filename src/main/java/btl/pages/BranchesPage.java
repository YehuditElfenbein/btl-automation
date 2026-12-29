package btl.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

/** דף סניפים וערוצי שירות. */
public class BranchesPage extends BtlBasePage {

    public BranchesPage(WebDriver driver) {
        super(driver);
    }

    /** נכנסת לסניף מתוך הרשימה לפי שמו. */
    public BranchPage openBranch(String branchName) {
        By branchLocator = By.xpath("//a[@class='SnifName' and normalize-space()='" + branchName + "']");
        WebElement branchLink = wait.until(ExpectedConditions.elementToBeClickable(branchLocator));
        clickAndWaitForNewPage(branchLink);
        return new BranchPage(driver);
    }
}
