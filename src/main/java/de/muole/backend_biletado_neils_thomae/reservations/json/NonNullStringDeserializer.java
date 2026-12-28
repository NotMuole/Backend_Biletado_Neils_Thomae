package de.muole.backend_biletado_neils_thomae.reservations.json;

import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.deser.jdk.StringDeserializer;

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