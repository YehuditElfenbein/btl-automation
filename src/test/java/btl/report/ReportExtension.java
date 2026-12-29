package btl.report;

import org.junit.jupiter.api.extension.AfterEachCallback;
import org.junit.jupiter.api.extension.BeforeEachCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.LifecycleMethodExecutionExceptionHandler;
import org.junit.jupiter.api.extension.TestExecutionExceptionHandler;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import btl.base.BaseTest;

/**
 * כותבת כל טסט לדוח ExtentReports, ומצרפת צילום מסך אם נכשל, גם אם הכישלון היה בפתיחת האתר.
 * הצילום נעשה בזמן הטיפול בחריגה, לפני @AfterEach, ולכן הדפדפן עדיין פתוח.
 */
public class ReportExtension implements BeforeEachCallback, AfterEachCallback,
        TestExecutionExceptionHandler, LifecycleMethodExecutionExceptionHandler {

    // static: דוח אחד משותף לכל מחלקות הטסט
    private static final ExtentReports report = createReport();

    private ExtentTest test;

    private static ExtentReports createReport() {
        ExtentReports extentReports = new ExtentReports();
        extentReports.attachReporter(new ExtentSparkReporter("target/report.html"));
        return extentReports;
    }

    @Override
    public void beforeEach(ExtensionContext context) {
        String className = context.getRequiredTestClass().getSimpleName();
        test = report.createTest(className + " - " + context.getDisplayName());
    }

    /** כישלון ב-@BeforeEach, למשל כשדף הבית לא נטען. */
    @Override
    public void handleBeforeEachMethodExecutionException(ExtensionContext context, Throwable error) throws Throwable {
        attachScreenshot(context);
        throw error;
    }

    /** כישלון בטסט עצמו. */
    @Override
    public void handleTestExecutionException(ExtensionContext context, Throwable error) throws Throwable {
        attachScreenshot(context);
        throw error;
    }

    @Override
    public void afterEach(ExtensionContext context) {
        if (context.getExecutionException().isPresent()) {
            test.fail(context.getExecutionException().get());
        } else {
            test.pass("הטסט עבר");
        }
        report.flush();
    }

    /** מצרפת צילום מסך. אם הצילום נכשל נרשמת אזהרה, כדי שהכישלון המקורי עדיין יופיע בדוח. */
    private void attachScreenshot(ExtensionContext context) {
        WebDriver driver = ((BaseTest) context.getRequiredTestInstance()).getDriver();
        if (driver == null) {
            test.warning("אין צילום מסך: הדפדפן לא נפתח");
            return;
        }
        try {
            test.addScreenCaptureFromBase64String(((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64));
        } catch (WebDriverException e) {
            test.warning("צילום המסך נכשל: " + e.getMessage());
        }
    }
}
