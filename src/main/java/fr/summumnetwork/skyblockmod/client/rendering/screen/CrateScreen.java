package fr.summumnetwork.skyblockmod.client.rendering.screen;

import com.google.common.collect.Lists;
import com.mojang.blaze3d.matrix.MatrixStack;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.tiles.CrateTile;
import fr.summumnetwork.skyblockmod.core.network.impl.c2s.C2SCreateRewardsPacketData;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.renderer.IRenderTypeBuffer;
import net.minecraft.client.renderer.ItemRenderer;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.AtlasTexture;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.TranslationTextComponent;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Iterator;

public class CrateScreen extends Screen {

    private final ResourceLocation GUI_TEXTURE_LOCATION = new ResourceLocation(SkyblockMod.MOD_ID, "textures/gui/crate.png");
    private final ArrayList<ItemStack> loots = Lists.newArrayList();
    private final ItemRenderer itemRenderer = Minecraft.getInstance().getItemRenderer();
    private ItemStack firstSlot;
    private ItemStack secondSlot;
    private ItemStack thirdSlot;

    private ItemStack winingItem;

    private int animationDelay = 10;
    private int currentAnimationTick;
    private int animationBeenProcess;
    private boolean isAnimationEnded;

    private int xSize = 256;
    private int ySize = 138;
    private int guiLeft;
    private int guiTop;

    public CrateScreen(String lootsJson, ItemStack winingItem) {
        super(new TranslationTextComponent("screen.summumskyblockmod.crate"));
        JSONObject json = new JSONObject(lootsJson);

        Iterator<String> keys = json.keys();

        while (keys.hasNext()) {
            String key = keys.next();
            if (json.get(key) instanceof JSONObject) {
                this.loots.add(CrateTile.getItemFromJSON(key, (JSONObject) json.get(key)));
            }
        }

        this.firstSlot = this.loots.get(0);
        this.secondSlot = this.loots.get(1);
        this.thirdSlot = this.loots.get(2);
        this.winingItem = winingItem;
    }


    protected void init() {
        this.guiLeft = (this.width - this.xSize) / 2;
        this.guiTop = (this.height - this.ySize) / 2;
    }

    @Override
    public void render(MatrixStack matrixStack, int mouseX, int mouseY, float partialsTicks) {
        drawBackground(matrixStack);
        super.render(matrixStack, mouseX, mouseY, partialsTicks);

        this.renderItem(firstSlot, this.guiLeft + 68, this.guiTop + 88, 24.0F);
        this.renderItem(secondSlot, this.guiLeft + 122, this.guiTop + 88 , 32.0F);
        this.renderItem(thirdSlot, this.guiLeft + 175, this.guiTop + 88, 24.0F);

        this.animateTick();
    }

    private void animateTick() {
        if (isAnimationEnded) {
            this.firstSlot = null;
            this.secondSlot = this.winingItem;
            this.thirdSlot = null;

            return;
        }

        currentAnimationTick++;

        if (!(currentAnimationTick == animationDelay)) return;
        currentAnimationTick = 0;
        animationBeenProcess++;

        /* ANIMATION START*/

        //First slot
        if (this.loots.indexOf(firstSlot) + 1 >= this.loots.size())
            firstSlot = this.loots.get(0);
        else
            firstSlot = this.loots.get(this.loots.indexOf(firstSlot) + 1);
        //Second slot
        if (this.loots.indexOf(secondSlot) + 1 >= this.loots.size())
            secondSlot = this.loots.get(0);
        else
        secondSlot = this.loots.get(this.loots.indexOf(secondSlot) + 1);
        //Third slot
        if (this.loots.indexOf(thirdSlot) + 1 >= this.loots.size())
            thirdSlot = this.loots.get(0);
        else
            thirdSlot = this.loots.get(this.loots.indexOf(thirdSlot) + 1);

        /* ANIMATION END*/

        if (animationBeenProcess == 35) this.setAnimationDelay(20);
        if (animationBeenProcess == 50) this.setAnimationDelay(20 * 2);
        if (animationBeenProcess == 65) this.setAnimationDelay((20 * 2) + 10);
        if (animationBeenProcess == 70) this.isAnimationEnded = true;

    }

    public void setAnimationDelay(int delay) {
        this.animationDelay = delay;
    }

    private void drawBackground(MatrixStack p_230430_1_) {
        this.minecraft.getTextureManager().bind(GUI_TEXTURE_LOCATION);
        this.blit(p_230430_1_, guiLeft, guiTop, 0, 0, this.xSize, this.ySize);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    private void renderItem(ItemStack p_191962_1_, int p_191962_2_, int p_191962_3_, float itemScale) {
        if (p_191962_1_ == null) return;

        RenderSystem.pushMatrix();
        Minecraft.getInstance().getTextureManager().bind(AtlasTexture.LOCATION_BLOCKS);
        Minecraft.getInstance().getTextureManager().getTexture(AtlasTexture.LOCATION_BLOCKS).setFilter(false, false);
        RenderSystem.enableRescaleNormal();
        RenderSystem.enableAlphaTest();
        RenderSystem.defaultAlphaFunc();
        RenderSystem.enableBlend();
        RenderSystem.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        RenderSystem.color4f(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.translatef((float)p_191962_2_, (float)p_191962_3_, 100.0F + 50.0F);
        RenderSystem.translatef(8.0F, 8.0F, 0.0F);
        RenderSystem.scalef(1.0F, -1.0F, 1.0F);
        RenderSystem.scalef(itemScale, itemScale, itemScale);
        MatrixStack matrixstack = new MatrixStack();
        IRenderTypeBuffer.Impl irendertypebuffer$impl = Minecraft.getInstance().renderBuffers().bufferSource();
        boolean flag = !this.itemRenderer.getModel(p_191962_1_, null, null).usesBlockLight();
        if (flag) {
            RenderHelper.setupForFlatItems();
        }

        Minecraft.getInstance().getItemRenderer().render(p_191962_1_, ItemCameraTransforms.TransformType.GUI, false, matrixstack, irendertypebuffer$impl, 15728880, OverlayTexture.NO_OVERLAY, this.itemRenderer.getModel(p_191962_1_, null, null));
        irendertypebuffer$impl.endBatch();
        RenderSystem.enableDepthTest();
        if (flag) {
            RenderHelper.setupFor3DItems();
        }

        RenderSystem.disableAlphaTest();
        RenderSystem.disableRescaleNormal();
        RenderSystem.popMatrix();
    }

    @Override
    public void onClose() {
        super.onClose();
        new C2SCreateRewardsPacketData(Minecraft.getInstance().getUser().getName()).sendToServer();
    }
}
