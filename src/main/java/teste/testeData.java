package teste;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class testeData {
    public static void main(String[] args) {
        LocalDate d1 = LocalDate.now();
        LocalDate d2 = LocalDate.now();
        System.out.println(d1);
        System.out.println(d2);
        int dias = (int) ChronoUnit.DAYS.between(d1, d2);
        System.out.println(dias);
    }
}
