package com.FitnessTracker.ServerSide.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Component
public class DateTimeUtils {
    private static final Logger logger = LoggerFactory.getLogger(DateTimeUtils.class);
    private static final DateTimeFormatter formatter = DateTimeFormatter.ISO_DATE_TIME;

    public static LocalDateTime parseSafe(String dateString) {
        try {
            return LocalDateTime.parse(dateString, formatter);
        } catch (Exception e) {
            logger.warn("Invalid date format: " + dateString, e);
            return null;
        }
    }

    public static boolean isToday(LocalDateTime dateTime) {
        return dateTime != null && dateTime.toLocalDate().isEqual(LocalDateTime.now().toLocalDate());
    }

    public static boolean isBeforeNow(LocalDateTime dateTime) {
        return dateTime != null && dateTime.isBefore(LocalDateTime.now());
    }

    public static int compareDescending(LocalDateTime d1, LocalDateTime d2) {
        return d2.compareTo(d1);
    }
}
