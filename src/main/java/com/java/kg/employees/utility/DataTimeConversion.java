package com.java.kg.employees.utility;

import java.time.Duration;
import java.time.LocalDateTime;

public class DataTimeConversion {

    public static String calculateWorkingHours(LocalDateTime inTime, LocalDateTime outTime) {
        if (inTime == null || outTime == null) return "0:00";

        Duration duration = Duration.between(inTime, outTime);

        long hours = duration.toHours();
        long minutes = duration.toMinutes() % 60;

        return String.format("%d:%02d", hours, minutes);
    }

    public static Long calculateWorkingMinutes(LocalDateTime inTime, LocalDateTime outTime) {
        if (inTime == null || outTime == null) return 0L;

        return Duration.between(inTime, outTime).toMinutes();
    }
}
