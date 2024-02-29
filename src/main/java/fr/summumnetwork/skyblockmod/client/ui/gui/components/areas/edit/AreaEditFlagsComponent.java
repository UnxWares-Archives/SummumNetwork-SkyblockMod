package fr.summumnetwork.skyblockmod.client.ui.gui.components.areas.edit;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.mojang.blaze3d.matrix.MatrixStack;
import fr.summumnetwork.skyblockmod.client.gameplay.areas.AreaManager;
import fr.summumnetwork.skyblockmod.client.ui.UIComponent;
import fr.summumnetwork.skyblockmod.client.ui.UINode;
import fr.summumnetwork.skyblockmod.client.ui.UITexture;
import fr.summumnetwork.skyblockmod.client.ui.utils.UIUtils;
import fr.summumnetwork.skyblockmod.client.ui.gui.components.misc.TexturedComponent;
import fr.summumnetwork.skyblockmod.client.ui.gui.containers.AreaEditFlagGui;
import fr.summumnetwork.skyblockmod.core.network.data.AreaPacketData;
import net.minecraft.client.Minecraft;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class AreaEditFlagsComponent extends UIComponent {

    private final UITexture texture;
    private final AreaManager areaManager;
    private final AreaPacketData data;

    public AreaEditFlagsComponent(UINode parentNode, double x, double y, UITexture texture, AreaManager areaManager, AreaPacketData data) {
        super(parentNode,
                x,
                y,
                343,
                120);
        this.texture = texture;
        this.areaManager = areaManager;
        this.data = data;
    }

    @Override
    protected void initComponent() {
        final TexturedComponent buttonComponent = new TexturedComponent(this, 0, 14, 140.5, 32, this.texture, 350, 409, 140.5f, 32f);

        buttonComponent.addMouseClickListeners((mouseX, mouseY, id) -> {
            Minecraft.getInstance().displayGuiScreen(new AreaEditFlagGui(this.areaManager, this.data));
        });

        this.addChildren(buttonComponent.centerX().centerY());
    }

    @Override
    protected void renderComponent(MatrixStack matrixStack, double x, double y, double width, double height, int mouseX, int mouseY, float partialTicks, float alpha) {
        UIUtils.renderTexturedRect(this.texture, x, y, width, height, 700, 0, 343, 120, alpha);
    }
}
