package btl.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import btl.base.BaseTest;
import btl.enums.MainMenu;
import btl.pages.BenefitPage;

/** סעיף 8: ניווט לחמישה דפים מתוך "קצבאות והטבות" ובדיקת ה-breadcrumbs. */
public class BenefitsNavigationTest extends BaseTest {

    @ParameterizedTest
    @ValueSource(strings = {"אבטלה", "מילואים", "סיעוד", "הבטחת הכנסה", "נכות כללית"})
    public void benefitPageShowsCorrectBreadcrumbs(String pageName) {
        homePage.openMenu(MainMenu.BENEFITS, pageName);
        BenefitPage benefitPage = new BenefitPage(driver);

        List<String> expected = List.of("דף הבית", "קצבאות והטבות", pageName);
        assertEquals(expected, benefitPage.getBreadcrumbs());
    }
}
