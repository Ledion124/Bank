package ch.bbw.web.dto;

/**
 * Anfrage zum Eröffnen eines Lohnkontos.
 *
 * @param creditLimit Kreditlimite (Millirappen, 1 CHF = 100 000), z.B. -50 000 000.
 * @author Louis Engel
 * @version 1.0
 */
public record CreateSalaryRequest(long creditLimit) {
}
