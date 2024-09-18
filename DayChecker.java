package sprint;

import java.time.DayOfWeek;
import java.time.LocalDate;

public class DayChecker {

    public static String checkDayType(LocalDate weekdayDate) {
        DayOfWeek day = DayOfWeek.from(weekdayDate);
        switch (day.getValue()) {
            case 3:
                return "Hump Day!";
            case 6:
            case 7:
                return "Weekend";
            default:
                return "Weekday";
        }
    }

}
