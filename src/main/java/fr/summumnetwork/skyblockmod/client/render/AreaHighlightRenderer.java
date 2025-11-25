package fr.summumnetwork.skyblockmod.client.render;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public class AreaHighlightRenderer {

    /*public static void onWorldRender(RenderWorldLastEvent e) {
        AreaManager areaManager = SkyblockMod.getClientManager().getGameplayManager().getAreaManager();
        if (areaManager == null || areaManager.getAreas().isEmpty()) return;

        MatrixStack matrixStack = e.getMatrixStack();
        Minecraft mc = Minecraft.getInstance();

        RenderSystem.depthMask(false);
        RenderSystem.lineWidth(30.0f);

        Vector3d camera = mc.gameRenderer.getActiveRenderInfo().getProjectedView();

        matrixStack.push();
        matrixStack.translate(-camera.x, -camera.y, -camera.z);

        IRenderTypeBuffer.Impl buffer = mc.getRenderTypeBuffers().getBufferSource();
        IVertexBuilder builder = buffer.getBuffer(RenderType.getLines());

        Color color = ColorUtils.SPECIAL_ORANGE.getColor();
        float r = (color.getRed() / 255f);
        float g = (color.getGreen() / 255f);
        float b = (color.getBlue() / 255f);

        areaManager.getAreas().stream().filter(Area::isHighlighted).forEach(area -> {
            Vector3d min = new Vector3d(
                    Math.min(area.getaPosition().x(), area.getbPosition().x()),
                    Math.min(area.getaPosition().y(), area.getbPosition().y()),
                    Math.min(area.getaPosition().z(), area.getbPosition().z()));
            Vector3d max = new Vector3d(
                    Math.max(area.getaPosition().x(), area.getbPosition().x()),
                    Math.max(area.getaPosition().y(), area.getbPosition().y()),
                    Math.max(area.getaPosition().z(), area.getbPosition().z()));
            WorldRenderer.drawBoundingBox(matrixStack, builder, min.x(), min.y(), min.z(), max.x(), max.y(), max.z(), r, g, b,1f);
        });

        matrixStack.pop();
        buffer.finish(RenderType.getLines());
    }*/
}
