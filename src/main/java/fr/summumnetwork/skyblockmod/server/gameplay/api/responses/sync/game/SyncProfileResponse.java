package fr.summumnetwork.skyblockmod.server.gameplay.api.responses.sync.game;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.skyblockmod.server.gameplay.api.responses.GameApiResponse;

public class SyncProfileResponse extends GameApiResponse {

    private String id;
    private String applicationId;

    public String getId() {
        return id;
    }

    public String getApplicationId() {
        return applicationId;
    }
}
