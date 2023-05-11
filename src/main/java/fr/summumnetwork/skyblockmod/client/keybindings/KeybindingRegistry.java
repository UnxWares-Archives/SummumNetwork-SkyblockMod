package fr.summumnetwork.skyblockmod.client.keybindings;

import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import org.lwjgl.glfw.GLFW;

public class KeybindingRegistry {

    public static KeyBinding KAMI_MAIN_SCREEN;

    public static void registerKeybindings() {
        KAMI_MAIN_SCREEN = register("key.summumskyblockmod.kami-main-screen", GLFW.GLFW_KEY_LEFT_ALT, "key.category.summumskyblockmod.kami");
    }

    private static KeyBinding register(String keyName, int glfwKey, String categoryName) {
        KeyBinding key = new KeyBinding(keyName, glfwKey, categoryName);
        ClientRegistry.registerKeyBinding(key);
        return key;
    }
}
