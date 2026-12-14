package ch.bbw.web.dto;

/**
 * Antwort der API mit einem Kontostand.
 *
 * <p>
 * Wird für den Saldo eines Kontos, nach einer Ein- oder Auszahlung und für
 * den Gesamtsaldo der Bank verwendet.
 * </p>
 *
 * @param balance Kontostand (Millirappen, 1 CHF = 100 000).
 * @author Louis Engel
 * @version 1.0
 */
public record BalanceResponse(long balance) {
}
