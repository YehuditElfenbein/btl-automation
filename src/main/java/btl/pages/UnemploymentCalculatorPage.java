package btl.pages;

import java.time.LocalDate;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

/** מחשבון סכום דמי אבטלה. ה-id באתר ארוך ונוצר אוטומטית, ולכן מאתרים לפי חלק ממנו. */
public class UnemploymentCalculatorPage extends BtlBasePage {

    @FindBy(css = "[id$='PiturimDate_Date']")
    private WebElement workStopDateField;

    @FindBy(css = "[id$='rdb_age_1']")
    private WebElement above28Option;

    @FindBy(css = "[id$='StartNextButton']")
    private WebElement firstStepNextButton;

    @FindBy(css = "input[id*='Txt_Sallary']")
    private List<WebElement> salaryFields;

    @FindBy(css = "[id$='StepNextButton']")
    private WebElement secondStepNextButton;

    public UnemploymentCalculatorPage(WebDriver driver) {
        super(driver);
    }

    /** צעד ראשון: תאריך הפסקת עבודה, גיל מעל 28 והמשך. */
    public void fillFirstStep(LocalDate workStopDate) {
        typeDate(workStopDateField, workStopDate);
        safeClick(above28Option);
        safeClick(firstStepNextButton);
    }

    /** צעד שני: אותו שכר בכל אחד מהחודשים האחרונים, והמשך. */
    public void fillSalaries(int salary) {
        wait.until(ExpectedConditions.visibilityOfAllElements(salaryFields));
        for (WebElement salaryField : salaryFields) {
            salaryField.sendKeys(String.valueOf(salary));
        }
        safeClick(secondStepNextButton);
    }

    /** בודקת אם מוצג דף תוצאות החישוב. */
    public boolean isResultsPageDisplayed() {
        return isDisplayed(By.xpath("//h3[normalize-space()='תוצאות החישוב']"));
    }

    /** בודקת אם נתון מסוים מופיע בתוצאות, למשל "דמי אבטלה ליום". */
    public boolean isResultDisplayed(String resultName) {
        return isDisplayed(By.xpath("//*[contains(@class, 'CalcResult')]//label[starts-with(normalize-space(), '"
                + resultName + "')]"));
    }
}
