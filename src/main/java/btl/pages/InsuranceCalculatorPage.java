package btl.pages;

import java.time.LocalDate;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

/** מחשבון דמי ביטוח. ה-id באתר ארוך ונוצר אוטומטית, ולכן מאתרים לפי הסיומת שלו. */
public class InsuranceCalculatorPage extends BtlBasePage {

    @FindBy(css = "[id$='rdb_employeType_2']")
    private WebElement yeshivaStudentOption;

    @FindBy(css = "[id$='rdb_Gender_0']")
    private WebElement maleOption;

    @FindBy(css = "[id$='BirthDate_Date']")
    private WebElement birthDateField;

    @FindBy(css = "[id$='StartNextButton']")
    private WebElement firstStepNextButton;

    @FindBy(css = "[id$='rdb_GetNechut_1']")
    private WebElement noDisabilityOption;

    @FindBy(css = "[id$='StepNextButton']")
    private WebElement secondStepNextButton;

    public InsuranceCalculatorPage(WebDriver driver) {
        super(driver);
    }

    /** צעד ראשון: תלמיד ישיבה, זכר, תאריך לידה והמשך. */
    public void fillFirstStep(LocalDate birthDate) {
        safeClick(yeshivaStudentOption);
        safeClick(maleOption);
        typeDate(birthDateField, birthDate);
        safeClick(firstStepNextButton);
    }

    /** צעד שני: לא מקבל קצבת נכות, והמשך. */
    public void fillSecondStep() {
        safeClick(noDisabilityOption);
        safeClick(secondStepNextButton);
    }

    /** ממתינה לצעד לפי הכותרת שלו, למשל "צעד שני". מחזירה false אם הוא לא הופיע. */
    public boolean isStepDisplayed(String stepName) {
        try {
            return wait.until(ExpectedConditions.textToBePresentInElementLocated(By.id("header"), stepName));
        } catch (TimeoutException e) {
            return false;
        }
    }

    public String getNationalInsurance() {
        return getAmount("דמי ביטוח לאומי");
    }

    public String getHealthInsurance() {
        return getAmount("דמי ביטוח בריאות");
    }

    public String getTotal() {
        return getAmount("סך הכל דמי ביטוח לחודש");
    }

    /** מחזירה את הסכום מהשורה בתוצאות שמתחילה בטקסט שהתקבל. */
    private String getAmount(String rowName) {
        By amount = By.xpath("//div[contains(@id, 'div_Result')]//li[starts-with(normalize-space(), '"
                + rowName + "')]/strong");
        return wait.until(ExpectedConditions.visibilityOfElementLocated(amount)).getText().trim();
    }
}
