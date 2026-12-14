package ch.bbw.web.dto;

/**
 * Anfrage für eine Ein- oder Auszahlung.
 *
 * <p>
 * Das Datum kommt als ISO-8601-Zeitstempel (z.B. "2026-12-14T10:00:00Z").
 * Fehlt es, gilt der aktuelle Zeitpunkt. Erst der Service wandelt es in
 * {@link ch.bbw.Scheduled} um, damit dessen interne Darstellung nicht Teil
 * der API wird.
 * </p>
 *
 * @param amount Betrag (Millirappen, 1 CHF = 100 000).
 * @param date   Datum als ISO-8601-String, darf {@code null} sein.
 * @param text   Buchungstext, z.B. "Lohn", darf {@code null} sein.
 * @author Louis Engel
 * @version 1.0
 */
public record TransactionRequest(long amount, String date, String text) {
}
