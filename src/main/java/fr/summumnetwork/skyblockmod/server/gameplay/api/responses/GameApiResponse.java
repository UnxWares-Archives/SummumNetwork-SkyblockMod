package fr.summumnetwork.skyblockmod.server.gameplay.api.responses;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class GameApiResponse {

    private String error;
    private int statusCode;

    public GameApiResponse() {

    }

    public GameApiResponse(String error, int statusCode) {
        this.error = error;
        this.statusCode = statusCode;
    }

    public String getError() {
        return error;
    }

    public int getStatusCode() {
        return statusCode;
    }
}
