package ch.bbw.web.dto;

/**
 * Antwort der API mit den Eckdaten eines Kontos.
 *
 * <p>
 * Wird statt des Domänenobjekts {@link ch.bbw.accounts.Account} über HTTP
 * zurückgegeben, damit interne Details (z.B. die Buchungsliste) nicht nach
 * aussen gelangen.
 * </p>
 *
 * @param id      Kontonummer, z.B. "S-1000".
 * @param type    Kontotyp, z.B. "SAVINGS".
 * @param balance Kontostand (Millirappen, 1 CHF = 100 000).
 * @author Louis Engel
 * @version 1.0
 */
public record AccountResponse(String id, String type, long balance) {
}
