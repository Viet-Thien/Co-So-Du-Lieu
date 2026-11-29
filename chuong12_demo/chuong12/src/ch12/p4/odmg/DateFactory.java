package ch12.p4.odmg;

import java.time.DateTimeException;
import java.time.LocalDate;

public interface DateFactory extends ObjectFactory<LocalDate> {
    class InvalidDate extends Exception {
        private static final long serialVersionUID = 1L;
    }

    @Override
    default LocalDate newObject() { return LocalDate.EPOCH; }

    default LocalDate calendarDate(int year, int month, int day)
            throws InvalidDate {
        try {
            return LocalDate.of(year, month, day);
        } catch (DateTimeException e) {
            throw new InvalidDate();
        }
    }

    default LocalDate current() { return LocalDate.now(); }
}
