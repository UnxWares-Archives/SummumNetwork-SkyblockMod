package fr.summumnetwork.skyblockmod.mixins.client;

import com.google.common.collect.Lists;
import fr.summumnetwork.skyblockmod.client.ui.screen.KCodeEEScreen;
import net.minecraft.client.gui.screen.MainMenuScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.util.text.ITextComponent;
import org.spongepowered.asm.mixin.Mixin;

import java.util.ArrayList;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

@Mixin(MainMenuScreen.class)
public abstract class MixinMainMenuScreen extends Screen {

    private static final int[] K_CODE_SEQUENCE = {
            265, 265, 264, 264,
            263, 262, 263, 262,
            66, 65
    };
    private final ArrayList<Integer> inputSequence = Lists.newArrayList();

    protected MixinMainMenuScreen(ITextComponent pTitle) {
        super(pTitle);
    }

    @Override
    public boolean keyPressed(int pKeyCode, int pScanCode, int pModifiers) {
        boolean isKCode = false;
        this.inputSequence.add(pKeyCode);
        if (this.inputSequence.size() > K_CODE_SEQUENCE.length) this.inputSequence.remove(0);
        if (this.inputSequence.size() == K_CODE_SEQUENCE.length) {
            isKCode = true;
            for (int i = 0; i < K_CODE_SEQUENCE.length; i++) {
                if (this.inputSequence.get(i) != K_CODE_SEQUENCE[i]) {
                    isKCode = false;
                    break;
                }
            }
        }
        if (isKCode) {
            this.minecraft.setScreen(new KCodeEEScreen());
            return true;
        }

        return super.keyPressed(pKeyCode, pScanCode, pModifiers);
    }
}
