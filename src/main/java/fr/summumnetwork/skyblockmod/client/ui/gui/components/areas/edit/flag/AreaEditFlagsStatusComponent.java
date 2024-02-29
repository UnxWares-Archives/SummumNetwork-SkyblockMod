package fr.summumnetwork.skyblockmod.client.ui.gui.components.areas.edit.flag;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import com.mojang.blaze3d.matrix.MatrixStack;
import fr.summumnetwork.skyblockmod.client.ui.UIComponent;
import fr.summumnetwork.skyblockmod.client.ui.UINode;
import fr.summumnetwork.skyblockmod.client.ui.UITexture;
import fr.summumnetwork.skyblockmod.client.ui.utils.UIUtils;
import fr.summumnetwork.skyblockmod.client.ui.gui.components.areas.edit.AreaEditToggleComponent;
import fr.summumnetwork.skyblockmod.client.ui.gui.components.misc.TextComponent;
import fr.summumnetwork.skyblockmod.common.objects.areas.AreaFlag;
import fr.summumnetwork.skyblockmod.core.utils.ColorUtils;

import java.util.Map;
import java.util.Optional;

public class AreaEditFlagsStatusComponent extends UIComponent {

    private final UITexture texture;
    private final Map<AreaFlag, Boolean> flags;
    private final int id;

    public AreaEditFlagsStatusComponent(UINode parentNode, double x, double y, UITexture texture, Map<AreaFlag, Boolean> flags, int id) {
        super(parentNode,
                x,
                y,
                343,
                144);
        this.texture = texture;
        this.flags = flags;
        this.id = id;
    }

    @Override
    protected void initComponent() {
        Optional<AreaFlag> optionalAreaFlag = this.flags.keySet().stream().skip(this.id).findFirst();

        if (!optionalAreaFlag.isPresent()) return;
        final AreaFlag flag = optionalAreaFlag.get();
        final AreaEditToggleComponent toggleComponent = new AreaEditToggleComponent(this, 0, -15, this.texture, this.flags.get(flag));
        toggleComponent.addToggleListener((value) -> this.flags.replace(flag, value));

        this.addChildren(new TextComponent(this, 0, 0, flag.name(), 0.06f, ColorUtils.WHITE.getColor()).centerX().centerY(), toggleComponent.centerX().endY());
    }

    public void refresh() {
        this.init();
    }

    @Override
    protected void renderComponent(MatrixStack matrixStack, double x, double y, double width, double height, int mouseX, int mouseY, float partialTicks, float alpha) {
        UIUtils.renderTexturedRect(this.texture, x, y, width, height, 361, 447, 343, 144, alpha);
    }
}
