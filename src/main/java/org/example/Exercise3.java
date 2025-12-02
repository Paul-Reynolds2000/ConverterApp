package org.example;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Exercise3 {
    public static void main(String[] args) {
        // Exercise3:
        //Create a LocalDate of last Monday. Then print out the entire week in a loop using standard ISO format.
        LocalDate lastMonday = LocalDate.now().minusDays(1); // 2025-12-01
        System.out.println(lastMonday.format(DateTimeFormatter.ISO_DATE));
    }
}
