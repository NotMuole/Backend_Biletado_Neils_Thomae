package de.muole.backend_biletado_neils_thomae.reservations.json;

import java.time.DateTimeException;
import java.time.LocalDate;

final class IsoDate {

    private static final int MIN_YEAR = 1;
    private static final int MAX_YEAR = 9999;

    private IsoDate() {}

    static LocalDate parse(String value) {
        LocalDate date = LocalDate.parse(value);
        if (date.getYear() < MIN_YEAR || date.getYear() > MAX_YEAR) {
            throw new DateTimeException("The year must be between 0001 and 9999.");
        }
        return date;
    }
}