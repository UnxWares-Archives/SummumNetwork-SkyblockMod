package fr.summumnetwork.skyblockmod.client.ui.shaders;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

import org.lwjgl.opengl.GL20;

public abstract class GlShader {

    protected int id;

    public void setUniform1i(String name, int value1) {
        GL20.glUniform1i(GL20.glGetUniformLocation(this.id, name), value1);
    }

    public void setUniform1f(String name, float value1) {
        GL20.glUniform1f(GL20.glGetUniformLocation(this.id, name), value1);
    }

    public void setUniform2f(String name, float value1, float value2) {
        GL20.glUniform2f(GL20.glGetUniformLocation(this.id, name), value1, value2);
    }

    public void setUniform4f(String name, float value1, float value2, float value3, float value4) {
        GL20.glUniform4f(GL20.glGetUniformLocation(this.id, name), value1, value2, value3, value4);
    }
}
