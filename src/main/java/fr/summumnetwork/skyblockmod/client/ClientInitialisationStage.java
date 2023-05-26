package fr.summumnetwork.skyblockmod.client;

public enum ClientInitialisationStage {

    PREPARE_CLIENT("Preparation  du  Client"),
    LOAD_DISCORD_INTEGRATION("Chargement  de  l'intégration  Discord"),
    LOAD_DEBUG_FEATURES("Chargement  des  fonctionalités  DEBUG"),
    LOAD_KAMI_MODULES("Chargement  de  KAMI"),
    STAGE4("Stage 4"),
    STAGE5("Stage 5"),
    LOAD_ASSETS("Chargement  des  assets"),
    ;

    final String message;

    ClientInitialisationStage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
