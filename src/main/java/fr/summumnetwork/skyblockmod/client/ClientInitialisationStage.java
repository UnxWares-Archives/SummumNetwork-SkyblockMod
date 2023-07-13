package fr.summumnetwork.skyblockmod.client;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public enum ClientInitialisationStage {

    PREPARE_CLIENT("Preparation  du  Client"),
    LOAD_DISCORD_INTEGRATION("Chargement  de  l'intégration  Discord"),
    LOAD_DEBUG_FEATURES("Chargement  des  fonctionalités  DEBUG"),
    LOAD_KAMI_MODULES("Chargement  de  KAMI"),
    LOAD_GAMEPLAY_MODULES("Chargement  des  modules"),
    STAGE5("Stage 5"),
    LOAD_ASSETS("Chargement  des  resources"),
    ;

    final String message;

    ClientInitialisationStage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
