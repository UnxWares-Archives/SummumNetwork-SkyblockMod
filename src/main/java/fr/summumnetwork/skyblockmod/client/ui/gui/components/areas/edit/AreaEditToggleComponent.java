package fr.summumnetwork.skyblockmod.client.ui.gui.components.areas.edit;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.google.common.collect.Lists;
import com.mojang.blaze3d.matrix.MatrixStack;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.ui.UIComponent;
import fr.summumnetwork.skyblockmod.client.ui.UINode;
import fr.summumnetwork.skyblockmod.client.ui.UITexture;
import fr.summumnetwork.skyblockmod.client.ui.gui.components.misc.TexturedButtonComponent;
import net.minecraft.util.ResourceLocation;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class AreaEditToggleComponent extends UIComponent {

    private final UITexture texture;
    private final List<Consumer<Boolean>> toggleListeners;

    private boolean isActive;

    public AreaEditToggleComponent(UINode parentNode, double x, double y, boolean isActive) {
        super(parentNode,
                x,
                y,
                205,
                22);
        this.texture = new UITexture(new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/components/areas/edit.png"), 1043, 494);
        this.toggleListeners = Lists.newArrayList();
        this.isActive = isActive;
    }

    @Override
    protected void initComponent() {
        final TexturedButtonComponent activeToggle = new TexturedButtonComponent(this, 0, 0, 101, 22, this.texture, 708, 385, 101, 22);
        final TexturedButtonComponent disableToggle =  new TexturedButtonComponent(this, 0, 0, 101, 22, this.texture, 823, 385, 101, 22);

        if (this.isActive) {
            activeToggle.setCustomAlpha(0.5f);
            disableToggle.setCustomAlpha(1f);
        } else {
            activeToggle.setCustomAlpha(1f);
            disableToggle.setCustomAlpha(0.5f);
        }

        activeToggle.addMouseClickListeners((mouseX, mouseY, mouseButton) -> {
            this.isActive = true;
            for (Consumer<Boolean> listener : this.toggleListeners) {
                listener.accept(true);
            }
            activeToggle.setCustomAlpha(0.5f);
            disableToggle.setCustomAlpha(1f);
        });
        disableToggle.addMouseClickListeners((mouseX, mouseY, mouseButton) -> {
            this.isActive = false;
            for (Consumer<Boolean> listener : this.toggleListeners) {
                listener.accept(false);
            }
            activeToggle.setCustomAlpha(1f);
            disableToggle.setCustomAlpha(0.5f);
        });

        this.addChildren(activeToggle.centerY(), disableToggle.endX().centerY());
    }

    @SafeVarargs
    public final void addToggleListener(Consumer<Boolean>... listener) {
        this.toggleListeners.addAll(Arrays.asList(listener));
    }

    @Override
    protected void renderComponent(MatrixStack matrixStack, double x, double y, double width, double height, int mouseX, int mouseY, float partialTicks) {

    }
}
