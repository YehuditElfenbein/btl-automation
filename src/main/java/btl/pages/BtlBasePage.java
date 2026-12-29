package btl.pages;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import btl.enums.MainMenu;

/** החלקים המשותפים לכל הדפים באתר ביטוח לאומי. */
public abstract class BtlBasePage extends BasePage {

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @FindBy(id = "TopQuestions")
    protected WebElement searchField;

    @FindBy(css = "[id$='btnSearch']")
    private WebElement searchButton;

    @FindBy(css = "a.snifim")
    private WebElement branchesButton;

    @FindBy(tagName = "h1")
    private WebElement title;

    @FindBy(css = "li.breadcrumbs-item")
    private List<WebElement> breadcrumbs;

    public BtlBasePage(WebDriver driver) {
        super(driver);
    }

    /** פותחת תפריט ראשי ולוחצת על ערך בתפריט המשני שלו. */
    public void openMenu(MainMenu menu, String subMenu) {
        String menuXpath = "//a[contains(@class, 'topMenuItem') and normalize-space()='" + menu.getText() + "']";
        // החיפוש מוגבל ל-li של התפריט, כי אותו שם יכול להופיע גם בתפריט אחר
        String subMenuXpath = menuXpath + "/ancestor::li[1]//a[normalize-space()='" + subMenu + "']";

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(menuXpath))).click();
        WebElement subMenuLink = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(subMenuXpath)));
        clickAndWaitForNewPage(subMenuLink);
    }

    /** מחזירה את רשימת ה-breadcrumbs, מדף הבית ועד הדף הנוכחי. */
    public List<String> getBreadcrumbs() {
        wait.until(ExpectedConditions.visibilityOfAllElements(breadcrumbs));
        List<String> texts = new ArrayList<>();
        for (WebElement breadcrumb : breadcrumbs) {
            texts.add(breadcrumb.getText().trim());
        }
        return texts;
    }

    /** מקלידה טקסט בשדה החיפוש ולוחצת על זכוכית המגדלת. */
    public SearchResultsPage search(String text) {
        wait.until(ExpectedConditions.elementToBeClickable(searchField));
        searchField.clear();
        searchField.sendKeys(text);
        // Escape סוגר את ההצעות האוטומטיות, אחרת האתר עלול לפתוח הצעה במקום לחפש
        searchField.sendKeys(Keys.ESCAPE);
        clickAndWaitForNewPage(searchButton);
        return new SearchResultsPage(driver);
    }

    /** לוחצת על כפתור הסניפים שבראש הדף. */
    public BranchesPage clickBranches() {
        clickAndWaitForNewPage(branchesButton);
        return new BranchesPage(driver);
    }

    /** מחזירה את הכותרת הראשית של הדף. */
    public String getTitle() {
        return wait.until(ExpectedConditions.visibilityOf(title)).getText();
    }

    /** לוחצת על קישור וממתינה שהדף הנוכחי יתחלף. */
    protected void clickAndWaitForNewPage(WebElement link) {
        WebElement oldPage = driver.findElement(By.tagName("html"));
        safeClick(link);
        wait.until(ExpectedConditions.stalenessOf(oldPage));
    }

    /** גוללת אלמנט למרכז המסך, כדי שהכותרת הנדבקת וכפתור הצ'אט לא יסתירו אותו. */
    private void scrollToCenter(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
    }

    /**
     * לוחצת על אלמנט. אם משהו מסתיר אותו, גוללת אליו ומנסה שוב.
     * לא גוללים מראש, כי גלילה סוגרת את התפריט הראשי הפתוח.
     */
    protected void safeClick(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
        wait.until(d -> {
            try {
                element.click();
                return true;
            } catch (ElementClickInterceptedException e) {
                scrollToCenter(element);
                return false;
            }
        });
    }

    /** ממתינה ששדה תאריך יהיה זמין ומקלידה בו תאריך. */
    protected void typeDate(WebElement dateField, LocalDate date) {
        wait.until(ExpectedConditions.elementToBeClickable(dateField));
        dateField.sendKeys(date.format(DATE_FORMAT));
    }

    /** ממתינה שאלמנט יוצג. מחזירה false אם הוא לא הופיע. */
    protected boolean isDisplayed(By locator) {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }
}
