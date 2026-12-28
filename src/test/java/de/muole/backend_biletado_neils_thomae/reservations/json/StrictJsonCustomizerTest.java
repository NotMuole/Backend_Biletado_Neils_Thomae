package de.muole.backend_biletado_neils_thomae.reservations.json;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import de.muole.backend_biletado_neils_thomae.reservations.reservation.ReservationReplacement;
import de.muole.backend_biletado_neils_thomae.reservations.reservation.ReservationRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import tools.jackson.databind.exc.MismatchedInputException;
import tools.jackson.databind.json.JsonMapper;

class StrictJsonCustomizerTest {

    private JsonMapper mapper;

    @BeforeEach
    void createMapper() {
        JsonMapper.Builder builder = JsonMapper.builder();
        new StrictJsonCustomizer().customize(builder);
        mapper = builder.build();
    }

    @ParameterizedTest
    @ValueSource(strings = {
        "{\"name\": \"Max\", \"from\": \"2030-01-01\", \"to\": \"2030-01-02\"}",
        "{\"name\": \"Max\", \"comment\": \"\", \"from\": \"2030-01-01\"}",
        "{\"name\": \"Max\", \"comment\": \"late check-in\"}"
    })
    void acceptsValuesOfTheRightType(String json) {
        assertDoesNotThrow(() -> mapper.readValue(json, ReservationRequest.class));
        assertDoesNotThrow(() -> mapper.readValue(json, ReservationReplacement.class));
    }

    @ParameterizedTest
    @ValueSource(strings = {
        "{\"name\": 42}",
        "{\"name\": 4.2}",
        "{\"name\": true}",
        "{\"comment\": 42}",
        "{\"comment\": null}",
        "{\"from\": 20300101}",
        "{\"from\": \"2030-01-01T10:00:00Z\"}",
        "{\"from\": \"2030-01-01T10:00:00\"}",
        "{\"from\": \"2030-02-30\"}",
        "{\"to\": [2030, 1, 1]}"
    })
    void rejectsValuesOfTheWrongType(String json) {
        assertThrows(MismatchedInputException.class, () -> mapper.readValue(json, ReservationRequest.class));
        assertThrows(MismatchedInputException.class, () -> mapper.readValue(json, ReservationReplacement.class));
    }
}
