package de.muole.backend_biletado_neils_thomae.reservations.reservation;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class ReservationPatternsTest {

    @ParameterizedTest
    @ValueSource(strings = {"Max Mustermann", "Jörg Müller", "Anna-Lena", "Dr. No"})
    void acceptsValidNames(String name) {
        assertTrue(name.matches(ReservationPatterns.SINGLE_LINE));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " Max", "Max ", "Zwei  Leerzeichen", "Max\nMustermann", "Max!"})
    void rejectsInvalidNames(String name) {
        assertFalse(name.matches(ReservationPatterns.SINGLE_LINE));
    }
}
