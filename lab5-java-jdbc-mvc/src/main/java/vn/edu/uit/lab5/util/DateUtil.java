package vn.edu.uit.lab5.util;

import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public final class DateUtil {
    public static final DateTimeFormatter ISO_DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private DateUtil() {
    }

    public static LocalDate parseDate(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new DateTimeParseException("Ngày rỗng", "", 0);
        }
        return LocalDate.parse(value.trim(), ISO_DATE_FORMAT);
    }

    public static Date toSqlDate(LocalDate localDate) {
        return localDate == null ? null : Date.valueOf(localDate);
    }

    public static LocalDate fromSqlDate(Date sqlDate) {
        return sqlDate == null ? null : sqlDate.toLocalDate();
    }

    public static String format(LocalDate localDate) {
        return localDate == null ? "" : localDate.format(ISO_DATE_FORMAT);
    }
}
