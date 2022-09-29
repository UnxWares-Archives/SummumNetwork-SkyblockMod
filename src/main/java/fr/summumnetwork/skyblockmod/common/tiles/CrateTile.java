package fr.summumnetwork.skyblockmod.common.tiles;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.containers.CrateContainer;
import fr.summumnetwork.skyblockmod.common.items.CrateKeyItem;
import fr.summumnetwork.skyblockmod.core.init.ModTileEntities;
import fr.summumnetwork.skyblockmod.core.network.ModNetwork;
import fr.summumnetwork.skyblockmod.core.network.server.SOpenCratePacket;
import fr.summumnetwork.skyblockmod.server.crates.CrateManager;
import fr.summumnetwork.skyblockmod.server.crates.CrateType;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.CompoundNBT;
import net.minecraft.nbt.ListNBT;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.StringTextComponent;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.network.NetworkHooks;
import net.minecraftforge.fml.network.PacketDistributor;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.ObjectOutputStream;
import java.util.*;

public class CrateTile extends TileEntity {

    private CrateType crateType;
    private String name;
    private String permission;
    private Map<String, JSONObject> loots = new HashMap<>();

    private boolean blockDisabled;

    public CrateTile() {
        super(ModTileEntities.CRATE_TILE.get());
        DistExecutor.unsafeRunWhenOn(Dist.DEDICATED_SERVER, () -> () -> {

        });
        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> {
            //blockDisabled = true;
        });

    }

    @Override
    public void load(BlockState state, CompoundNBT nbt) {
        super.load(state, nbt);

        if (isBlockDisabled()) return;

        for (CrateType type : CrateType.values()) {

            if (type.getId().equals(nbt.getString("crateType"))) crateType = type;
        }

        DistExecutor.unsafeRunWhenOn(Dist.DEDICATED_SERVER, () -> this::loadFromCfg);
    }

    @NotNull
    @Override
    public CompoundNBT save(CompoundNBT nbt) {
        super.save(nbt);

        if (isBlockDisabled()) return nbt;

        nbt.putString("crateType", crateType.getId());

        return nbt;
    }

    public void setCrate(CrateType crateType) {
        if (isBlockDisabled()) return;
        this.crateType = crateType;

        loadFromCfg();
    }

    public void openCrate(CrateTile tile, ItemStack stack, PlayerEntity player) {
        if (!(stack.getItem() instanceof CrateKeyItem)) return;

        CrateKeyItem key = (CrateKeyItem) stack.getItem();

        if (key.getType(stack) == null) return;
        if (!key.getType(stack).equals(tile.getCrateType())) return;

        //stack.setCount(stack.getCount() - 1);

        NetworkHooks.openGui(player.getServer().getPlayerList().getPlayer(player.getUUID()), new CrateContainer.Provider(tile.getBlockPos()), tile.getBlockPos());
        //ModNetwork.CHANNEL.send(PacketDistributor.PLAYER.with(() -> player.getServer().getPlayerList().getPlayer(player.getUUID())), new SOpenCratePacket());
    }

    public ItemStack getItemFromJSON(String id, JSONObject json) {
        ItemStack stack = new ItemStack(ForgeRegistries.ITEMS.getValue(new ResourceLocation(id)), json.getInt("amount"));
        //Name
        stack.setHoverName(new StringTextComponent(json.getString("name")));

        //Enchants
        JSONArray enchA = json.getJSONArray("ench");

        for (int i = 0; i < enchA.length(); i++) {
            String string = enchA.getString(i);
            String[] ench = string.split(";");

            stack.enchant(Objects.requireNonNull(ForgeRegistries.ENCHANTMENTS.getValue(new ResourceLocation(ench[0]))), Integer.parseInt(ench[1]));
        }


        //Lore
        CompoundNBT nbt = stack.getTag();
        CompoundNBT display;
        ListNBT lore;
        if (nbt.get("display") != null) {
            display = (CompoundNBT) nbt.get("display");
            if (display.get("Lore") != null) {
                lore = (ListNBT) display.get("Lore");
            } else {
                lore = new ListNBT();
            }
        } else {
            lore = new ListNBT();
            display = new CompoundNBT();
        }

        JSONArray loreA = json.getJSONArray("lore");

        for (int i = 0; i < loreA.length(); i++) {
            String string = loreA.getString(i);

            CompoundNBT tagRawJson = new CompoundNBT();
            tagRawJson.putString("tag", string);
            lore.add(tagRawJson.get("tag"));
        }

        display.put("Lore", lore);
        nbt.put("display", display);
        stack.setTag(nbt);

        //Add percent chance
        stack.getTag().putInt("CrateChance", json.getInt("chance"));

        return stack;
    }

    public void loadFromCfg() {
        JSONObject infos = CrateManager.getCrates().get(crateType);

        this.name = infos.getString("name");
        this.permission = infos.getString("permission");

        Iterator<String> keys = infos.getJSONObject("loot").keys();

        while (keys.hasNext()) {
            String key = keys.next();
            if (infos.getJSONObject("loot").get(key) instanceof JSONObject) loots.put(key, (JSONObject) infos.getJSONObject("loot").get(key));
        }
    }

    public CrateType getCrateType() {
        if (isBlockDisabled()) return null;
        return crateType;
    }

    public String getName() {
        return name;
    }

    public String getPermission() {
        return permission;
    }

    public Map<String, JSONObject> getLoots() {
        return loots;
    }

    public boolean isBlockDisabled() {
        return blockDisabled;
    }
}
