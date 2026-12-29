package util;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateUtil {

    // Date and Time
    private static final String DATE_TIME_FORMAT = "yyyy-MM-dd HH:mm:ss";

    // Date Only
    private static final String DATE_FORMAT = "yyyy-MM-dd";

    // Time Only
    private static final String TIME_FORMAT = "HH:mm:ss";

    private DateUtil() {
        // Prevent object creation
    }

    // Current Date & Time
    public static String getCurrentDateTime() {
        SimpleDateFormat sdf = new SimpleDateFormat(DATE_TIME_FORMAT);
        return sdf.format(new Date());
    }

    // Current Date
    public static String getCurrentDate() {
        SimpleDateFormat sdf = new SimpleDateFormat(DATE_FORMAT);
        return sdf.format(new Date());
    }

    // Current Time
    public static String getCurrentTime() {
        SimpleDateFormat sdf = new SimpleDateFormat(TIME_FORMAT);
        return sdf.format(new Date());
    }

    // Format Any Date
    public static String format(Date date) {
        if (date == null) {
            return "";
        }

        SimpleDateFormat sdf = new SimpleDateFormat(DATE_TIME_FORMAT);
        return sdf.format(date);
    }

    // Format Date with Custom Pattern
    public static String format(Date date, String pattern) {
        if (date == null || pattern == null || pattern.trim().isEmpty()) {
            return "";
        }

        SimpleDateFormat sdf = new SimpleDateFormat(pattern);
        return sdf.format(date);
    }
}