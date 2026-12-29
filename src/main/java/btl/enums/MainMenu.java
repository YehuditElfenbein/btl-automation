package btl.enums;

/** התפריטים שבתפריט הראשי של האתר. */
public enum MainMenu {

    RIGHTS("מיצוי זכויות"),
    BENEFITS("קצבאות והטבות"),
    INSURANCE("דמי ביטוח"),
    CONTACT("יצירת קשר");

    private final String text;

    MainMenu(String text) {
        this.text = text;
    }

    /** הטקסט של התפריט כפי שהוא מופיע באתר. */
    public String getText() {
        return text;
    }
}
