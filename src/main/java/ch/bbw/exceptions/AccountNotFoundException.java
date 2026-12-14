package ch.bbw.exceptions;

/**
 * Wird geworfen, wenn es zu einer Kontonummer kein Konto gibt.
 *
 * <p>
 * Bewusst eine RuntimeException (unchecked): So muss nicht jede Methode der Bank
 * und jeder Test {@code throws} ergänzen. Im Backend wird sie zu HTTP 404.
 * </p>
 *
 * @author Ledion Sakaj
 * @version 1.0
 */
public class AccountNotFoundException extends RuntimeException {

    /**
     * Erzeugt die Exception mit einer Fehlermeldung.
     *
     * @param message beschreibt, welche Kontonummer nicht gefunden wurde
     */
    public AccountNotFoundException(String message) {
        super(message);
    }
}
