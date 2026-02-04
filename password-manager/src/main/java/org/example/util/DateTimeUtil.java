package org.example.util;

import java.sql.Timestamp;

public class DateTimeUtil {

    public static Timestamp now() {
        return new Timestamp(System.currentTimeMillis());
    }

    public static Timestamp afterMinutes(int minutes) {
        return new Timestamp(System.currentTimeMillis() + (minutes * 60 * 1000));
    }
}
