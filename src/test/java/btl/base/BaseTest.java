package btl.base;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import btl.pages.HomePage;
import btl.report.ReportExtension;

/** מחלקת הבסיס לטסטים: פותחת דפדפן לפני כל טסט וסוגרת אותו אחריו. */
@ExtendWith(ReportExtension.class)
public abstract class BaseTest {

    protected WebDriver driver;
    protected HomePage homePage;

    @BeforeEach
    public void setUp() {
        // הרצה בחלון מחוץ לגבולות המסך, כדי לעבוד במקביל: mvn test -Dbackground=true
        // לא ממזערים, כי בחלון ממוזער האנימציה של התפריט קופאת והוא לא נראה
        if (Boolean.getBoolean("background")) {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--window-position=-10000,0", "--window-size=1920,1080",
                    "--disable-backgrounding-occluded-windows");
            driver = new ChromeDriver(options);
        } else {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
        }
        homePage = new HomePage(driver);
        homePage.open();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /** נחוץ ל-ReportExtension לצורך צילום מסך. */
    public WebDriver getDriver() {
        return driver;
    }
}
