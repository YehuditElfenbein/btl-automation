# תוכנית: פרויקט סיום אוטומציה, אתר ביטוח לאומי

Java 17, Selenium, Maven, JUnit 5, ExtentReports.
אושרה בתאריך 27.12.2026. ה-locators נבדקו מול האתר בדפדפן, אך טרם הורצו ב-Selenium.

## עקרונות

- נצמדים לדרישות, בלי תוספות שלא התבקשו.
- פעולות על דף נמצאות במחלקת הדף, assertions נמצאים בטסטים.
- קוד פשוט וקריא ברמת הקורס.
- אם בדיקה נכשלת, לא משנים את התוצאה הצפויה כדי שתעבור. מדווחים.

## החלטות וממצאים

- **סכומים בסעיף 6:** לפי האתר, 48 / 123.00 / 171. ב-PDF כתוב 43 / 120.00 / 163.
- **טווח גיל:** מ-18 ויום עד יום לפני גיל 67. מיום ההולדת ה-67 האתר מציג פטור מדמי ביטוח לאומי, בלי שורת סך הכל.
- **מין:** שדה חובה באתר שאינו מופיע ב-PDF. בוחרים "זכר".
- **קוד קיים:** אין. הפרויקט נבנה מההתחלה.
- **סעיף 7:** הכותרת ב-PDF היא "דמי ביטוח לאומי", אבל התוכן עוסק בדמי אבטלה, ולכן כך נקרא הטסט.

הבדלי ניסוח (הלחיצה היא לפי הטקסט שבאתר):

| ב-PDF | באתר |
|---|---|
| מחשבון לחישוב דמי ביטוח | מחשבון לחישוב דמי הביטוח |
| מחשבוני דמי אבטלה | למחשבוני דמי אבטלה |
| חישוב סכום דמי אבטלה | הקישור: "חישוב דמי אבטלה". כותרת הדף זהה ל-PDF |
| דמי אבטלה לחודש | דמי אבטלה לחודש (לפי 25 ימים) |

## 1. טבלת כיסוי

| סעיף | מחלקה / פונקציה | טסט | תוצאה צפויה |
|---|---|---|---|
| 1 | `BasePage` | דרך כל הטסטים | הדרייבר והאלמנטים מאותחלים |
| 2 | `BtlBasePage`, `MainMenu`, `HomePage` | דרך כל הטסטים | תפריט, חיפוש וסניפים עובדים |
| 3 | `search()` | `SearchTest` | "תוצאות חיפוש עבור חישוב סכום דמי לידה ליום" |
| 4 | `clickBranches()` | `BranchesTest.branchesPageOpens` | "סניפים וערוצי שירות" |
| 5 | `BranchesPage.openBranch()` | `BranchesTest.branchShowsDetails` | באשדוד מופיעים כתובת, קבלת קהל, מענה טלפוני |
| 6 | `NationalInsurancePage`, `InsuranceCalculatorPage` | `InsuranceCalculatorTest` | הכותרות "דמי ביטוח לאומי" ו"חישוב דמי ביטוח עבור עצמאי, תלמיד, שוהה בחוץ לארץ ומי שלא עובד", צעד שני, סיום, 48 / 123.00 / 171 |
| 7 | `UnemploymentPage`, `UnemploymentCalculatorsPage`, `UnemploymentCalculatorPage` | `UnemploymentCalculatorTest` | "תוצאות החישוב", ובהן: שכר יומי ממוצע לצורך חישוב דמי אבטלה, דמי אבטלה ליום, דמי אבטלה לחודש |
| 8 | `BenefitPage.getBreadcrumbs()` | `BenefitsNavigationTest` | דף הבית > קצבאות והטבות > שם הדף, ב-5 דפים |
| דוח | `ReportExtension` | כל הטסטים | דוח HTML, וצילום מסך בכישלון |

## 2. מבנה ותלויות

```text
pom.xml
src/main/java/btl/
  enums/MainMenu
  pages/BasePage, BtlBasePage, HomePage, SearchResultsPage,
        BranchesPage, BranchPage, NationalInsurancePage,
        InsuranceCalculatorPage, UnemploymentPage,
        UnemploymentCalculatorsPage, UnemploymentCalculatorPage, BenefitPage
  utils/RandomDates
src/test/java/btl/
  base/BaseTest
  report/ReportExtension
  tests/SearchTest, BranchesTest, InsuranceCalculatorTest,
        UnemploymentCalculatorTest, BenefitsNavigationTest
```

- **תלויות:** `selenium-java` 4.55.0, `junit-jupiter` 5.14.5, `extentreports` 5.1.2.
- **תוסף:** `maven-surefire-plugin` 3.7.0.
- **הגדרות:** Java 17, קידוד UTF-8.

## 3. היררכיית מחלקות

`BasePage` > `BtlBasePage` (שתיהן אבסטרקטיות) > מחלקה לכל דף.

| מחלקה | אחריות | אלמנטים | פונקציות |
|---|---|---|---|
| `BasePage` | דרייבר ואתחול | `driver`, `wait` | `BasePage(WebDriver)` כולל `initElements` |
| `BtlBasePage` | החלקים המשותפים לאתר | `#TopQuestions`, `[id$='btnSearch']`, `a.snifim`, `h1`, `li.breadcrumbs-item` | `void openMenu(MainMenu, String)`, `SearchResultsPage search(String)`, `BranchesPage clickBranches()`, `String getTitle()`, `List<String> getBreadcrumbs()` |
| `HomePage` | דף הבית | אין נוספים | `void open()` |
| `SearchResultsPage` | תוצאות חיפוש | `h2` שמכיל "תוצאות חיפוש" | `String getResultsTitle()` |
| `BranchesPage` | רשימת הסניפים | `a.SnifName` | `BranchPage openBranch(String)` |
| `BranchPage` | דף סניף | `label` לפי טקסט | `boolean isDetailDisplayed(String)` |
| `NationalInsurancePage` | דף דמי ביטוח לאומי | קישור "מחשבון לחישוב דמי הביטוח" | `InsuranceCalculatorPage openCalculator()` |
| `InsuranceCalculatorPage` | מחשבון דמי ביטוח | `rdb_employeType_2`, `rdb_Gender_0`, `BirthDate_Date`, `rdb_GetNechut_1`, `#header`, `div_Result` | `void fillFirstStep(LocalDate)`, `void fillSecondStep()`, `boolean isStepDisplayed(String)`, `String getNationalInsurance()`, `String getHealthInsurance()`, `String getTotal()` |
| `UnemploymentPage` | דף אבטלה | קישור "למחשבוני דמי אבטלה" | `UnemploymentCalculatorsPage openCalculators()` |
| `UnemploymentCalculatorsPage` | רשימת מחשבוני אבטלה | קישור "חישוב דמי אבטלה" | `UnemploymentCalculatorPage openAmountCalculator()` |
| `UnemploymentCalculatorPage` | מחשבון דמי אבטלה | `PiturimDate_Date`, `rdb_age_1`, `Txt_Sallary` (6 שדות), `.CalcResult label` | `void fillFirstStep(LocalDate)`, `void fillSalaries(int)`, `boolean isResultsPageDisplayed()`, `boolean isResultDisplayed(String)` |
| `BenefitPage` | דף מתוך קצבאות והטבות | בירושה | `BenefitPage(WebDriver)` |

ה-id במחשבונים ארוך ונוצר אוטומטית, ולכן מאתרים לפי הסיומת, למשל `[id$='rdb_Gender_0']`.

## 4. תפריט

`MainMenu`, וכל ערך מחזיק את הטקסט העברי שלו:

| ערך | טקסט |
|---|---|
| `RIGHTS` | מיצוי זכויות |
| `BENEFITS` | קצבאות והטבות |
| `INSURANCE` | דמי ביטוח |
| `CONTACT` | יצירת קשר |

`openMenu(MainMenu menu, String subMenu)` לוחצת על התפריט, ממתינה שתת-התפריט יהיה לחיץ, לוחצת וממתינה לדף הבא.
החיפוש מוגבל ל-`li` של אותו תפריט, כי "אבטלה" מופיעה גם תחת "יצירת קשר".

## 5. בסיס לטסטים

`BaseTest`:

- `@BeforeEach`: פתיחת Chrome במסך מלא ומעבר לדף הבית.
- `@AfterEach`: `quit()` אם הדרייבר נוצר.
- כל טסט עצמאי.

## 6. המתנות

`WebDriverWait` של 20 שניות, ללא implicit wait וללא `Thread.sleep`.

- **לפני לחיצה:** `elementToBeClickable`.
- **מעבר דף:** `stalenessOf` לאלמנט הישן, ואז הופעת הכותרת.
- **מעבר צעד במחשבון:** `textToBePresentInElementLocated` על `#header`, כי הדף מתעדכן בלי טעינה מלאה.

## 7. דוח

`ReportExtension` מממשת `BeforeEachCallback`, `AfterEachCallback`, `TestExecutionExceptionHandler` ו-`LifecycleMethodExecutionExceptionHandler`.

- בכישלון, בטסט או ב-`@BeforeEach`, מצלמים ומצרפים כ-Base64. זה קורה לפני `@AfterEach`, כשהדפדפן עדיין פתוח.
- הדוח נשמר ב-`target/report.html` אחרי כל טסט.
- אם אי אפשר לצלם (הדפדפן לא נפתח או קרס), נרשמת אזהרה והכישלון עדיין מופיע בדוח.

## 8. נתוני בדיקה

- **תאריך לידה:** אקראי, מ-`today.minusYears(67).plusDays(1)` עד `today.minusYears(18).minusDays(1)`.
- **הפסקת עבודה:** אקראי, מ-`today.minusMonths(1)` עד אתמול.
- **שכר:** 10,000 בכל אחד מששת החודשים.
- **סניף:** אשדוד.
- **`@ParameterizedTest` עם `@ValueSource`:** אבטלה, מילואים, סיעוד, הבטחת הכנסה, נכות כללית.

## 9. סיכונים

| סיכון | פתרון |
|---|---|
| הסכומים ישתנו, אולי כבר בינואר | קבועים בראש `InsuranceCalculatorTest`. בכישלון מדווחים ולא משנים בלי אישור |
| פער מול ה-PDF (43 / 120.00 / 163) | הערה ליד הקבועים, וכדאי ליידע את המורה |
| טעינה איטית ואנימציה בתפריט | המתנות דינמיות |
| iframe | המחשבונים אינם ב-iframe, אין צורך במעבר |
| כפתור צ'אט צף או כותרת נדבקת שמסתירים | אם הלחיצה נחסמה, גלילת האלמנט למרכז וניסיון חוזר. לא גוללים מראש, כי גלילה סוגרת את התפריט |
| חסימת אוטומציה | דפדפן גלוי, ללא ריצה במקביל. אם תהיה חסימה מדווחים ולא עוקפים |
| סינון הרשת מול Java | הכתובות נגישות מהמחשב, אך טרם נבדקו מתוך Java. אם תהיה שגיאת אישור, משתמשים במאגר האישורים של Windows |
| נתיב הפרויקט בעברית | נבדק בשלב 1. אם יפריע, שוקלים תיקייה באנגלית |

## 10. שלבי מימוש

| שלב | תוכן | הוכחה |
|---|---|---|
| 0 | התקנת JDK 17 ו-Maven, לאחר אישור | `java -version`, `mvn -version` |
| 1 | `pom.xml`, `BaseTest`, `BasePage`, `BtlBasePage` בסיסית, `HomePage` | טסט זמני פותח את דף הבית |
| 2 | `ReportExtension` | כישלון מכוון וזמני מפיק צילום בדוח |
| 3 | חיפוש | `SearchTest` עובר |
| 4 | סניפים | `BranchesTest` עובר |
| 5 | תפריט ו-breadcrumbs | 5 הריצות עוברות |
| 6 | מחשבון דמי ביטוח | הטסט עובר, וגם בשני קצות טווח הגיל |
| 7 | מחשבון אבטלה | הטסט עובר |
| 8 | הסרת הקוד הזמני וריצה מלאה | `mvn clean test` עובר פעמיים ברצף |
