package fr.summumnetwork.skyblockmod.client.ui.shaders;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import fr.summumnetwork.skyblockmod.SkyblockMod;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL20;

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public enum ShadersRegistry {

    V_DEFAULT(GL20.GL_VERTEX_SHADER, new ResourceLocation(SkyblockMod.MOD_ID, "shaders/default.vsh")),
    F_ROUNDED_RECT(GL20.GL_FRAGMENT_SHADER, new ResourceLocation(SkyblockMod.MOD_ID, "shaders/rounded_rect.fsh")),
    ;

    private final int type;
    private final ResourceLocation resource;
    private final Shader shader;

    ShadersRegistry(int type, ResourceLocation resource) {
        this.type = type;
        this.resource = resource;
        this.shader = new Shader(this.type, this.resource);
    }

    public Shader getShader() {
        return shader;
    }
}
