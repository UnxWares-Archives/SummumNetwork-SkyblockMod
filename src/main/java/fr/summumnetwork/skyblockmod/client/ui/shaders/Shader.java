package fr.summumnetwork.skyblockmod.client.ui.shaders;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL20;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class Shader extends GlShader {

    private final int type;
    private final ResourceLocation resource;

    public Shader(int type, ResourceLocation resource) {
        this.type = type;
        this.resource = resource;
    }

    public void compile() {
        this.id = GL20.glCreateShader(this.type);
        GL20.glShaderSource(this.id, this.getShaderSource());
        GL20.glCompileShader(this.id);

        if (GL20.glGetShaderi(this.id, GL20.GL_COMPILE_STATUS) == GL20.GL_FALSE) {
            throw new RuntimeException("[ShadersCompiler] Failed to compile shader: " + GL20.glGetShaderInfoLog(this.id));
        }
    }

    public int getId() {
        return id;
    }

    private String getShaderSource() {
        try (InputStream inputStream = Minecraft.getInstance().getResourceManager().getResource(this.resource).getInputStream()) {
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
                StringBuilder source = new StringBuilder();
                String line;

                while ((line = reader.readLine()) != null) {
                    source.append(line).append("\n");
                }

                return source.toString();
            }
        } catch (IOException e) {
            throw new RuntimeException("[ShadersLoader] Failed to load shader source: " + this.resource, e);
        }
    }
}
