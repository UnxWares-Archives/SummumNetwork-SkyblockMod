package fr.summumnetwork.skyblockmod.client.debug;

import com.google.common.collect.Lists;
import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.client.gameplay.kami.KamiModulesManager;
import fr.summumnetwork.skyblockmod.client.gameplay.kami.KamiModulesRegistry;
import net.minecraftforge.client.event.InputEvent;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;

public class ClientDebugManager {

    private final ArrayList<DebugCategoryEntry> debugCategories = Lists.newArrayList();

    private KamiModulesManager kamiModulesManager;
    private DebugCategoryEntry selectedCategory = null;
    private int categoriesHeight;
    private int selectedCategoryIndex;

    private int selectedEntriesHeight;
    private int selectedEntryIndex;

    public void loadDebugManager() {
        this.kamiModulesManager = SkyblockMod.getClientManager().getGameplayManager().getKamiModulesManager();
        this.registerCategories();
        this.categoriesHeight = this.getDebugCategories().size() * this.getEntryHeight();

        SkyblockMod.getClientManager().getClientLoader().nextStage();
    }

    private void registerCategories() {

    }

    public void showDebugMenu() {
        if (!SkyblockMod.DEBUG_MODE) return;
        if (this.kamiModulesManager.isModuleEnabled(KamiModulesRegistry.DEBUG_MENU.getId()))
            this.kamiModulesManager.disableModule(KamiModulesRegistry.DEBUG_MENU.getId());
        else this.kamiModulesManager.enableModule(KamiModulesRegistry.DEBUG_MENU.getId());
    }

    public void handleKey(InputEvent.KeyInputEvent e) {
        if (!this.isModuleEnabled()) return;
        if (e.getAction() != GLFW.GLFW_PRESS) return;

        switch (e.getKey()) {
            case GLFW.GLFW_KEY_DOWN:
                if (this.selectedCategory != null) {
                    if (this.selectedEntryIndex >= this.getSelectedCategory().getEntries().size() - 1) this.selectedEntryIndex = 0;
                    else this.selectedEntryIndex++;
                    break;
                }

                if (this.selectedCategoryIndex >= this.getDebugCategories().size() - 1) this.selectedCategoryIndex = 0;
                else this.selectedCategoryIndex++;
                break;

            case GLFW.GLFW_KEY_UP:
                if (this.selectedCategory != null) {
                    if (this.selectedEntryIndex <= 0) this.selectedEntryIndex = this.selectedCategory.getEntries().size() - 1;
                    else this.selectedEntryIndex--;
                    break;
                }

                if (this.selectedCategoryIndex <= 0) this.selectedCategoryIndex = this.getDebugCategories().size() - 1;
                else this.selectedCategoryIndex--;
                break;

            case GLFW.GLFW_KEY_ENTER:
                if (this.selectedCategory == null) {
                    this.selectedCategory = this.getDebugCategories().get(this.selectedCategoryIndex);
                    this.selectedEntriesHeight = this.selectedCategory.getEntries().size() * this.getEntryHeight();
                } else
                    this.getSelectedCategory().getEntries().get(this.getSelectedEntryIndex()).getListener().execute();
                break;

            case GLFW.GLFW_KEY_BACKSPACE:
                if (this.selectedCategory == null) this.kamiModulesManager.disableModule(KamiModulesRegistry.DEBUG_MENU.getId());

                this.selectedCategory = null;
                this.selectedEntriesHeight = 0;
                break;
        }
    }

    public ArrayList<DebugCategoryEntry> getDebugCategories() {
        return debugCategories;
    }

    public int getEntryHeight() {
        return 10;
    }

    public int getCategoriesHeight() {
        return categoriesHeight;
    }

    public int getSelectedCategoryIndex() {
        return selectedCategoryIndex;
    }

    public DebugCategoryEntry getSelectedCategory() {
        return selectedCategory;
    }

    public int getSelectedEntriesHeight() {
        return selectedEntriesHeight;
    }

    public int getSelectedEntryIndex() {
        return selectedEntryIndex;
    }

    public boolean isModuleEnabled() {
        return this.kamiModulesManager.isModuleEnabled(KamiModulesRegistry.DEBUG_MENU.getId());
    }
}
