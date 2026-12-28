package de.muole.backend_biletado_neils_thomae.reservations.json;

import java.time.LocalDate;
import java.time.DateTimeException;
import tools.jackson.core.JsonParser;
import tools.jackson.core.JsonToken;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.deser.std.StdScalarDeserializer;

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
            return IsoDate.parse(parser.getString());
        } catch (DateTimeException e) {
            return context.reportInputMismatch(this, "A date must have the format yyyy-MM-dd.");
        }
    }
}