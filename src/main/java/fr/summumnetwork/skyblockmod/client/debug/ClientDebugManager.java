package fr.summumnetwork.skyblockmod.client.debug;

import com.google.common.collect.Lists;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.kami.KamiModulesRegistry;
import fr.summumnetwork.skyblockmod.client.kami.impl.debug.DebugMenuKamiModule;
import net.minecraftforge.client.event.InputEvent;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;

public class ClientDebugManager {

    private final ArrayList<DebugCategoryEntry> categoryEntries = Lists.newArrayList();

    private DebugMenuKamiModule debugMenuKamiModule;
    private int selectedCategory;

    public void loadDebugManager() {
        this.debugMenuKamiModule = (DebugMenuKamiModule) SkyblockMod.getClientManager().getKamiModulesManager().getRegisteredModules().get(KamiModulesRegistry.DEBUG_MENU.getId());
        this.registerCategories();
    }

    private void registerCategories() {
        categoryEntries.add(new DebugCategoryEntry("Guis", Lists.newArrayList(
                new DebugEntry("Create", () -> System.out.println("Hey !")),
                new DebugEntry("Hey", () -> System.out.println("2"))
        )));
        categoryEntries.add(new DebugCategoryEntry("Players", Lists.newArrayList(
                new DebugEntry("123", () -> System.out.println("Hey !123")),
                new DebugEntry("12322222", () -> System.out.println("2124124"))
        )));
        categoryEntries.add(new DebugCategoryEntry("asd", Lists.newArrayList(
                new DebugEntry("Create", () -> System.out.println("Hey !")),
                new DebugEntry("Hey", () -> System.out.println("2"))
        )));
        categoryEntries.add(new DebugCategoryEntry("1234", Lists.newArrayList(
                new DebugEntry("123", () -> System.out.println("Hey !123")),
                new DebugEntry("12322222", () -> System.out.println("2124124"))
        )));
        categoryEntries.add(new DebugCategoryEntry("xcb", Lists.newArrayList(
                new DebugEntry("Create", () -> System.out.println("Hey !")),
                new DebugEntry("Hey", () -> System.out.println("2"))
        )));
        categoryEntries.add(new DebugCategoryEntry("7568", Lists.newArrayList(
                new DebugEntry("123", () -> System.out.println("Hey !123")),
                new DebugEntry("12322222", () -> System.out.println("2124124"))
        )));
    }

    public void showDebugMenu() {
        if (!SkyblockMod.DEBUG_MODE) return;
        if (SkyblockMod.getClientManager().getKamiModulesManager().isModuleEnabled(KamiModulesRegistry.DEBUG_MENU.getId()))
            SkyblockMod.getClientManager().getKamiModulesManager().disableModule(KamiModulesRegistry.DEBUG_MENU.getId());
        else SkyblockMod.getClientManager().getKamiModulesManager().enableModule(KamiModulesRegistry.DEBUG_MENU.getId());
    }

    public void handleKey(InputEvent.KeyInputEvent e) {
        if (!this.isModuleEnabled()) return;

        if (e.getKey() == GLFW.GLFW_KEY_DOWN && e.getAction() == GLFW.GLFW_PRESS) {
            if (this.selectedCategory >= this.getCategoryEntries().size() - 1) this.selectedCategory = 0;
            else this.selectedCategory++;
        } else if (e.getKey() == GLFW.GLFW_KEY_UP && e.getAction() == GLFW.GLFW_PRESS) {
            if (this.selectedCategory <= 0) this.selectedCategory = this.getCategoryEntries().size() - 1;
            else this.selectedCategory--;
        }
    }

    public ArrayList<DebugCategoryEntry> getCategoryEntries() {
        return categoryEntries;
    }

    public int getSelectedCategory() {
        return selectedCategory;
    }

    public boolean isModuleEnabled() {
        return SkyblockMod.getClientManager().getKamiModulesManager().isModuleEnabled(KamiModulesRegistry.DEBUG_MENU.getId());
    }
}
