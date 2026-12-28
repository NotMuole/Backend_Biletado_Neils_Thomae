package de.muole.backend_biletado_neils_thomae.reservations.error;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum ErrorCode {
    @JsonProperty("invalid_json") INVALID_JSON,
    @JsonProperty("schema_violation") SCHEMA_VIOLATION,
    @JsonProperty("invalid_date_range") INVALID_DATE_RANGE,
    @JsonProperty("room_not_found") ROOM_NOT_FOUND,
    @JsonProperty("not_authorized") NOT_AUTHORIZED,
    @JsonProperty("overlapping_reservation") OVERLAPPING_RESERVATION,
    @JsonProperty("deleted_reservation") DELETED_RESERVATION,
    @JsonProperty("etag_mismatch") ETAG_MISMATCH,
    @JsonProperty("not_found") NOT_FOUND
}