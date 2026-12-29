package btl.utils;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Random;

/** הגרלת תאריכים לטסטים. */
public class RandomDates {

    /** תאריך לידה אקראי: מגיל 18 ויום ועד יום לפני גיל 67, שבו מתחיל פטור מדמי ביטוח לאומי. */
    public static LocalDate birthDate() {
        LocalDate today = LocalDate.now();
        LocalDate oldest = today.minusYears(67).plusDays(1);
        LocalDate youngest = today.minusYears(18).minusDays(1);
        return between(oldest, youngest);
    }

    /** תאריך הפסקת עבודה אקראי: מלפני חודש ועד אתמול. */
    public static LocalDate workStopDate() {
        LocalDate today = LocalDate.now();
        return between(today.minusMonths(1), today.minusDays(1));
    }

    /** תאריך אקראי בין שני תאריכים, כולל שניהם. */
    private static LocalDate between(LocalDate from, LocalDate to) {
        int days = (int) ChronoUnit.DAYS.between(from, to);
        return from.plusDays(new Random().nextInt(days + 1));
    }
}
