package btl.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import btl.base.BaseTest;
import btl.pages.BranchPage;
import btl.pages.BranchesPage;

/** סעיפים 4 ו-5: דף הסניפים ופרטי סניף. */
public class BranchesTest extends BaseTest {

    @Test
    public void branchesPageOpens() {
        BranchesPage branchesPage = homePage.clickBranches();

        assertEquals("סניפים וערוצי שירות", branchesPage.getTitle());
    }

    @Test
    public void branchShowsDetails() {
        BranchPage branchPage = homePage.clickBranches().openBranch("אשדוד");

        assertTrue(branchPage.getTitle().contains("אשדוד"), "דף הסניף לא עלה");
        assertTrue(branchPage.isDetailDisplayed("כתובת"), "כתובת לא מוצגת");
        assertTrue(branchPage.isDetailDisplayed("קבלת קהל"), "קבלת קהל לא מוצגת");
        assertTrue(branchPage.isDetailDisplayed("מענה טלפוני"), "מענה טלפוני לא מוצג");
    }
}
