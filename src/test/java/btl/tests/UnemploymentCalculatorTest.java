package btl.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import btl.base.BaseTest;
import btl.enums.MainMenu;
import btl.pages.UnemploymentCalculatorPage;
import btl.pages.UnemploymentPage;
import btl.utils.RandomDates;

/** סעיף 7: חישוב סכום דמי אבטלה. */
public class UnemploymentCalculatorTest extends BaseTest {

    private static final int SALARY = 10000;

    @Test
    public void unemploymentResultsAreDisplayed() {
        LocalDate workStopDate = RandomDates.workStopDate();
        String dateMessage = ". תאריך הפסקת עבודה: " + workStopDate;

        homePage.openMenu(MainMenu.BENEFITS, "אבטלה");
        UnemploymentPage unemploymentPage = new UnemploymentPage(driver);
        UnemploymentCalculatorPage calculator = unemploymentPage.openCalculators().openAmountCalculator();
        assertEquals("חישוב סכום דמי אבטלה", calculator.getTitle());

        calculator.fillFirstStep(workStopDate);
        calculator.fillSalaries(SALARY);

        assertTrue(calculator.isResultsPageDisplayed(), "דף תוצאות החישוב לא הופיע" + dateMessage);
        assertTrue(calculator.isResultDisplayed("שכר יומי ממוצע לצורך חישוב דמי אבטלה"), "שכר יומי ממוצע לא מוצג" + dateMessage);
        assertTrue(calculator.isResultDisplayed("דמי אבטלה ליום"), "דמי אבטלה ליום לא מוצג" + dateMessage);
        assertTrue(calculator.isResultDisplayed("דמי אבטלה לחודש"), "דמי אבטלה לחודש לא מוצג" + dateMessage);
    }
}
