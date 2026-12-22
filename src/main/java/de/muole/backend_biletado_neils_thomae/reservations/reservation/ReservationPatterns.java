package de.muole.backend_biletado_neils_thomae.reservations.reservation;

final class ReservationPatterns {

    private static final String WORD = "[a-zA-ZäöüÄÖÜßĉĝĥĵŝŭĈĜĤIĴŜŬ0-9.-]+";

    static final String SINGLE_LINE = WORD + "( " + WORD + ")*";

    static final String MULTI_LINE = "(" + SINGLE_LINE + "(\n" + SINGLE_LINE + ")*\n?)?";

    private ReservationPatterns() {}
}