package ru.irlix.partners.util;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class DateTimeUtil {

    public static LocalDateTime strToLdt(String value) {
        return strToLd(value).atStartOfDay();
    }

    public static LocalDate strToLd(String value) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate localDate = null;
        try {
            localDate = LocalDate.parse(value, formatter);
        } catch (DateTimeParseException e) {
            throw new RuntimeException(e);
        }
        return localDate;
    }
}
