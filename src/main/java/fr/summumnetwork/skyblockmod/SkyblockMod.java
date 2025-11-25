package fr.summumnetwork.skyblockmod;


/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.basemod.BaseMod;
import fr.summumnetwork.basemod.lib.abstracts.AbstractMod;
import fr.summumnetwork.basemod.lib.enums.GameModeType;
import fr.summumnetwork.skyblockmod.client.ClientProxy;
import fr.summumnetwork.skyblockmod.common.CommonProxy;
import fr.summumnetwork.skyblockmod.server.ServerProxy;
import net.minecraftforge.fml.common.Mod;

@Mod(SkyblockConstants.MOD_ID)
public class SkyblockMod extends AbstractMod {

    public SkyblockMod() {
        super(SkyblockConstants.MOD_ID, CommonProxy.class, ClientProxy.class, ServerProxy.class);

        BaseMod.setGameMode(GameModeType.SKYBLOCK);
    }
}
