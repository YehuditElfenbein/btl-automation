package btl.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import btl.base.BaseTest;
import btl.enums.MainMenu;
import btl.pages.InsuranceCalculatorPage;
import btl.pages.NationalInsurancePage;
import btl.utils.RandomDates;

/** סעיף 6: חישוב דמי ביטוח לאומי לבחור ישיבה. */
public class InsuranceCalculatorTest extends BaseTest {

    // הסכומים לפי האתר בדצמבר 2026. בקובץ הדרישות: 43, 120.00, 163
    private static final String NATIONAL_INSURANCE = "48";
    private static final String HEALTH_INSURANCE = "123.00";
    private static final String TOTAL = "171";

    @Test
    public void yeshivaStudentInsurance() {
        LocalDate birthDate = RandomDates.birthDate();
        String birthDateMessage = "תאריך לידה: " + birthDate;

        homePage.openMenu(MainMenu.INSURANCE, "דמי ביטוח לאומי");
        NationalInsurancePage insurancePage = new NationalInsurancePage(driver);
        assertEquals("דמי ביטוח לאומי", insurancePage.getTitle());

        InsuranceCalculatorPage calculator = insurancePage.openCalculator();
        assertEquals("חישוב דמי ביטוח עבור עצמאי, תלמיד, שוהה בחוץ לארץ ומי שלא עובד", calculator.getTitle());

        calculator.fillFirstStep(birthDate);
        assertTrue(calculator.isStepDisplayed("צעד שני"), "לא הגענו לצעד שני. " + birthDateMessage);

        calculator.fillSecondStep();
        assertTrue(calculator.isStepDisplayed("סיום"), "לא הגענו לשלב סיום. " + birthDateMessage);

        assertEquals(NATIONAL_INSURANCE, calculator.getNationalInsurance(), birthDateMessage);
        assertEquals(HEALTH_INSURANCE, calculator.getHealthInsurance(), birthDateMessage);
        assertEquals(TOTAL, calculator.getTotal(), birthDateMessage);
    }
}
