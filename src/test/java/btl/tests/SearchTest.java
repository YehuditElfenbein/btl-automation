package btl.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import btl.base.BaseTest;
import btl.pages.SearchResultsPage;

/** סעיף 3: חיפוש באתר ובדיקת כותרת דף התוצאות. */
public class SearchTest extends BaseTest {

    @Test
    public void searchShowsResultsPage() {
        String text = "חישוב סכום דמי לידה ליום";

        SearchResultsPage resultsPage = homePage.search(text);

        assertEquals("תוצאות חיפוש עבור " + text, resultsPage.getResultsTitle());
    }
}
