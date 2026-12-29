# אוטומציה לאתר ביטוח לאומי

בדיקות אוטומטיות לאתר [ביטוח לאומי](https://www.btl.gov.il), הכתובות ב-Java עם Selenium במבנה Page Object Model.

## טכנולוגיות

- Java 17
- Selenium 4
- JUnit 5
- Maven
- ExtentReports

## מה נבדק

| מחלקת טסט | הבדיקה |
|---|---|
| `SearchTest` | חיפוש באתר וכותרת דף התוצאות |
| `BranchesTest` | פתיחת דף הסניפים, והצגת כתובת, קבלת קהל ומענה טלפוני בסניף אשדוד |
| `InsuranceCalculatorTest` | חישוב דמי ביטוח לאומי לבחור ישיבה, כולל הסכומים |
| `UnemploymentCalculatorTest` | חישוב דמי אבטלה והצגת התוצאות |
| `BenefitsNavigationTest` | ניווט לחמישה דפי קצבאות ובדיקת ה-breadcrumbs |

## הרצה

נדרשים JDK 17 ומעלה, Maven, דפדפן Chrome וחיבור לאינטרנט.

הרצת כל הטסטים:

```bash
mvn test
```

הרצת מחלקה אחת:

```bash
mvn test -Dtest=SearchTest
```

הרצה כשחלון הדפדפן מחוץ לגבולות המסך, כדי שאפשר יהיה להמשיך לעבוד במקביל:

```bash
mvn test -Dbackground=true
```

## דוח

בסיום ההרצה נוצר דוח HTML בקובץ `target/report.html`. לטסט שנכשל מצורף צילום מסך.

## מבנה הפרויקט

```text
src/main/java/btl/
  enums/    התפריטים הראשיים באתר
  pages/    מחלקות הדפים
  utils/    הגרלת תאריכים
src/test/java/btl/
  base/     פתיחת הדפדפן וסגירתו
  report/   יצירת הדוח
  tests/    הטסטים
```

## הערות

- הטסטים רצים מול האתר החי, ולכן שינוי באתר עלול להכשיל אותם.
- הסכומים הצפויים ב-`InsuranceCalculatorTest` נכונים לדצמבר 2026. אם התעריפים מתעדכנים, צריך לעדכן אותם בקוד.
- תאריך הלידה ותאריך הפסקת העבודה מוגרלים בכל הרצה, ומופיעים בהודעת הכישלון.
