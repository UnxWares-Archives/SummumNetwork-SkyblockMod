package fr.summumnetwork.skyblockmod.server.gameplay.api.requests;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class AuthenticationRequest {

    private final String applicationId;
    private final String applicationSecret;

    public AuthenticationRequest(String applicationId, String applicationSecret) {
        this.applicationId = applicationId;
        this.applicationSecret = applicationSecret;
    }
}
