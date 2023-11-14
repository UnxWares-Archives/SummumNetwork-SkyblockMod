package fr.summumnetwork.skyblockmod.client.ui.shaders;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import org.lwjgl.opengl.GL20;

import java.util.Arrays;

public class ShaderEffect extends GlShader {

    public ShaderEffect(Shader... shaders) {
        this.id = this.createShaderProgram(shaders);
    }

    private int createShaderProgram(Shader... shaders) {
        final int program = GL20.glCreateProgram();

        Arrays.stream(shaders).forEach(shader -> GL20.glAttachShader(program, shader.getId()));
        GL20.glLinkProgram(program);
        GL20.glValidateProgram(program);

        return program;
    }

    public void use() {
        GL20.glUseProgram(this.id);
    }

    public void release() {
        GL20.glUseProgram(0);
    }
}
