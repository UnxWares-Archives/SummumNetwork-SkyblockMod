package fr.summumnetwork.skyblockmod.client.ui.gui.components.areas;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.mojang.blaze3d.matrix.MatrixStack;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.gameplay.areas.AreaManager;
import fr.summumnetwork.skyblockmod.client.ui.UIComponent;
import fr.summumnetwork.skyblockmod.client.ui.UINode;
import fr.summumnetwork.skyblockmod.client.ui.UITexture;
import fr.summumnetwork.skyblockmod.client.ui.UIUtils;
import fr.summumnetwork.skyblockmod.client.ui.gui.components.misc.TexturedButtonComponent;
import fr.summumnetwork.skyblockmod.common.objects.areas.Area;
import fr.summumnetwork.skyblockmod.core.network.data.AreaPacketData;
import fr.summumnetwork.skyblockmod.core.network.impl.c2s.C2SAreaDeletePacket;

import java.util.Comparator;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class AreaDeleteComponent extends UIComponent {

    private final UITexture texture;
    private final AreaManager areaManager;
    private final Area area;

    public AreaDeleteComponent(UINode parentNode, double x, double y, UITexture texture, AreaManager areaManager, Area area) {
        super(parentNode,
                x,
                y,
                343,
                120);
        this.texture = texture;
        this.areaManager = areaManager;
        this.area = area;
    }

    @Override
    protected void initComponent() {
        final TexturedButtonComponent deleteButton = new TexturedButtonComponent(this, 0, 14, 140.5, 32, this.texture, 637, 409, 140.5f, 32f);

        deleteButton.addMouseClickListeners((mouseX, mouseY, id) -> {
            if (area.equals(this.areaManager.getAreas().stream().min(Comparator.comparingInt(Area::getId)).orElse(null))) return;

            new C2SAreaDeletePacket(new AreaPacketData(area)).sendToServer();
            SkyblockMod.getClientManager().getGameplayManager().getMinecraft().setScreen(null);
        });

        this.addChildren(deleteButton.centerX().centerY());
    }

    @Override
    protected void renderComponent(MatrixStack matrixStack, double x, double y, double width, double height, int mouseX, int mouseY, float partialTicks) {
        UIUtils.renderTexturedRect(this.texture, x, y, width, height, 700, 260, 343, 120);
    }
}
