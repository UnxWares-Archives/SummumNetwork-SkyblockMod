package fr.summumnetwork.skyblockmod.server.gameplay.api.responses;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class AuthenticationResponse extends GameApiResponse {

    private String accessToken;

    public String getAccessToken() {
        return accessToken;
    }
}
