package org.example;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.time.LocalDate;

public class CurrentDateFormatted {

    public static void main(String[] args) {
        LocalDate today = LocalDate.now();

        java.time.format.DateTimeFormatter formatter = java.time.format.DateTimeFormatter.ofPattern("02/12/2025");


        String formattedDate = formatter.format(today);

        System.out.println("02/12/2025" );// needs completion
    }

}
   

