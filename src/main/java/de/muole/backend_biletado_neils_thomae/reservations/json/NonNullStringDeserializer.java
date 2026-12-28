package de.muole.backend_biletado_neils_thomae.reservations.json;

import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.deser.jdk.StringDeserializer;

/** For optional text properties: they may be omitted, but an explicit {@code null} is rejected. */
public class NonNullStringDeserializer extends StringDeserializer {

    @Override
    public Object getNullValue(DeserializationContext context) {
        return context.reportInputMismatch(this, "The value must not be null.");
    }

    @Override
    public Object getAbsentValue(DeserializationContext context) {
        return null;
    }
}
