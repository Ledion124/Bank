package ch.bbw.web.dto;

/**
 * JSON-Fehlerantwort der API, z.B. {@code { "error": "..." }}.
 *
 * <p>
 * Ersetzt Stacktrace und Standard-Fehlerseite von Spring, damit das Frontend
 * immer dieselbe Form von Fehlermeldung bekommt.
 * </p>
 *
 * @param error Fehlermeldung für den Benutzer.
 * @author Louis Engel
 * @version 1.0
 */
public record ErrorResponse(String error) {
}
