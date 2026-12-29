package btl.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** דף של סניף אחד. */
public class BranchPage extends BtlBasePage {

    public BranchPage(WebDriver driver) {
        super(driver);
    }

    /** בודקת אם פרט מסוים מוצג בדף, למשל "כתובת". */
    public boolean isDetailDisplayed(String detailName) {
        return isDisplayed(By.xpath("//label[normalize-space()='" + detailName + "']"));
    }
}
