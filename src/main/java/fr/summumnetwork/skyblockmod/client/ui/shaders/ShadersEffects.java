package fr.summumnetwork.skyblockmod.client.ui.shaders;/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

/*
 * (c) SummumNetwork 2022-2023.
 *
 * SummumNetwork All right Reserved
 */

public enum ShadersEffects {

    ROUNDED_RECT(ShadersRegistry.V_DEFAULT.getShader(), ShadersRegistry.F_ROUNDED_RECT.getShader()),
    ;

    private final Shader[] shaders;

    private ShaderEffect shaderEffect;

    ShadersEffects(Shader... shaders) {
        this.shaders = shaders;
    }

    public void load() {
        this.shaderEffect = new ShaderEffect(this.shaders);
    }

    public ShaderEffect getShaderEffect() {
        return shaderEffect;
    }
}
