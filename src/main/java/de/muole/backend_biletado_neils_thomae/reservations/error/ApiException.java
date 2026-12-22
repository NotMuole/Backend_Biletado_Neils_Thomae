package de.muole.backend_biletado_neils_thomae.reservations.error;

import jakarta.ws.rs.core.Response;

public class ApiException extends RuntimeException {

    private final Response.Status status;
    private final ErrorCode code;

    public ApiException(Response.Status status, ErrorCode code, String message) {
        super(message);
        this.status = status;
        this.code = code;
    }

    public Response.Status getStatus() {
        return status;
    }

    public ErrorCode getCode() {
        return code;
    }
}