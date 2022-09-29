package fr.summumnetwork.skyblockmod.core.init;

import fr.summumnetwork.skyblockmod.SkyblockMod;
import fr.summumnetwork.skyblockmod.common.containers.ConvertContainer;
import fr.summumnetwork.skyblockmod.common.containers.CrateContainer;
import net.minecraft.inventory.container.ContainerType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.common.extensions.IForgeContainerType;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class ModContainers {

    public static final DeferredRegister<ContainerType<?>> CONTAINERS = DeferredRegister.create(ForgeRegistries.CONTAINERS, SkyblockMod.MOD_ID);

    public static final RegistryObject<ContainerType<ConvertContainer>> CONVERT = CONTAINERS.register("convert", () -> {
        ContainerType<ConvertContainer> containerType = IForgeContainerType.create((windowId, inv, data) -> new ConvertContainer(windowId, inv));
        return containerType;
    });
    public static final RegistryObject<ContainerType<CrateContainer>> CRATE = CONTAINERS.register("crate", () -> {
        ContainerType<CrateContainer> containerType = IForgeContainerType.create(((windowId, inv, data) -> {
            BlockPos pos = data.readBlockPos();
            World world = inv.player.level;

            return new CrateContainer(windowId, inv, world, pos);
        }));
        return containerType;
    });
}
