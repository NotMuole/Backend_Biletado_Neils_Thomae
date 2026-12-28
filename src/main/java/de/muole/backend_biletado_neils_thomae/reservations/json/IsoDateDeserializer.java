package de.muole.backend_biletado_neils_thomae.reservations.json;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import tools.jackson.core.JsonParser;
import tools.jackson.core.JsonToken;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.deser.std.StdScalarDeserializer;

/** Accepts dates only as text in the format {@code yyyy-MM-dd}, without a time. */
public class IsoDateDeserializer extends StdScalarDeserializer<LocalDate> {

    public IsoDateDeserializer() {
        super(LocalDate.class);
    }

    @Override
    public LocalDate deserialize(JsonParser parser, DeserializationContext context) {
        if (!parser.hasToken(JsonToken.VALUE_STRING)) {
            return context.reportInputMismatch(this, "A date must be given as text.");
        }
        try {
            return LocalDate.parse(parser.getString());
        } catch (DateTimeParseException e) {
            return context.reportInputMismatch(this, "A date must have the format yyyy-MM-dd.");
        }
    }
}
