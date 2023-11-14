package fr.summumnetwork.skyblockmod.server.gameplay.api.exceptions;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class GameApiException extends Exception {
    public GameApiException() {
    }

    public GameApiException(final String message) {
        super(message);
    }

    public GameApiException(final String message, final Throwable cause) {
        super(message, cause);
    }

    public GameApiException(final Throwable cause) {
        super(cause);
    }
}
