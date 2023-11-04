package fr.summumnetwork.skyblockmod.client.gameplay.keybindings;

import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import org.lwjgl.glfw.GLFW;

public class KeybindingRegistry {

    public static KeyBinding KAMI_MAIN_SCREEN;
    public static KeyBinding DEBUG_MENU;
    public static KeyBinding SHADER_GUI;

    public static void registerKeybindings() {
        KAMI_MAIN_SCREEN = register("key.summumskyblockmod.kami-main-screen", GLFW.GLFW_KEY_LEFT_ALT, "key.category.summumskyblockmod.kami");
        DEBUG_MENU = register("key.summumskyblockmod.debug-menu", GLFW.GLFW_KEY_F7, "key.category.summumskyblockmod.debug");
        SHADER_GUI = register("key.summumskyblockmod.shader-gui", GLFW.GLFW_KEY_F8, "key.category.summumskyblockmod.debug");
    }

    private static KeyBinding register(String keyName, int glfwKey, String categoryName) {
        KeyBinding key = new KeyBinding(keyName, glfwKey, categoryName);
        ClientRegistry.registerKeyBinding(key);
        return key;
    }
}
