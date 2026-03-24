package com.airtribe.learntrack.constants;

/**
 * All menu option integer constants in one place.
 * Makes it easy to update menus without hunting through code.
 */
public class MenuOptions {

    private MenuOptions() {}

    // ── Main Menu ──────────────────────────────────────────
    public static final int MAIN_STUDENT_MANAGEMENT   = 1;
    public static final int MAIN_COURSE_MANAGEMENT    = 2;
    public static final int MAIN_ENROLLMENT_MANAGEMENT = 3;
    public static final int MAIN_EXIT                 = 4;

    // ── Student Sub-Menu ──────────────────────────────────
    public static final int STUDENT_ADD         = 1;
    public static final int STUDENT_VIEW_ALL    = 2;
    public static final int STUDENT_SEARCH_BY_ID = 3;
    public static final int STUDENT_UPDATE      = 4;
    public static final int STUDENT_DEACTIVATE  = 5;
    public static final int STUDENT_BACK        = 6;

    // ── Course Sub-Menu ───────────────────────────────────
    public static final int COURSE_ADD          = 1;
    public static final int COURSE_VIEW_ALL     = 2;
    public static final int COURSE_SEARCH_BY_ID = 3;
    public static final int COURSE_TOGGLE_STATUS = 4;
    public static final int COURSE_BACK         = 5;

    // ── Enrollment Sub-Menu ───────────────────────────────
    public static final int ENROLLMENT_ENROLL             = 1;
    public static final int ENROLLMENT_VIEW_BY_STUDENT    = 2;
    public static final int ENROLLMENT_MARK_COMPLETED     = 3;
    public static final int ENROLLMENT_MARK_CANCELLED     = 4;
    public static final int ENROLLMENT_BACK               = 5;
}
