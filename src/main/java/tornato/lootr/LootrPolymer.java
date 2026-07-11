package tornato.lootr;

import eu.pb4.polymer.rsm.api.RegistrySyncUtils;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.fabric.api.resource.v1.pack.PackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import noobanidus.mods.lootr.fabric.init.ModBlocks;
import noobanidus.mods.lootr.fabric.init.ModParticles;
import noobanidus.mods.lootr.fabric.init.ModStats;

import java.util.Map;

public class LootrPolymer implements ModInitializer {
    public static final String ID = "lootr_polymer";

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(ID, path);
    }

    /**
     * Maps each Lootr block to the vanilla block it should appear as on the client.
     * Anything not in this map falls back to STRUCTURE_BLOCK so it's obvious if a
     * new Lootr block was added upstream and isn't yet handled here.
     */
    public static final Map<Block, Block> BLOCKS = Map.ofEntries(
            Map.entry(ModBlocks.CHEST, Blocks.CHEST),
            Map.entry(ModBlocks.BARREL, Blocks.BARREL),
            Map.entry(ModBlocks.TRAPPED_CHEST, Blocks.TRAPPED_CHEST),
            Map.entry(ModBlocks.SHULKER_BOX, Blocks.SHULKER_BOX),
            Map.entry(ModBlocks.SUSPICIOUS_SAND, Blocks.SUSPICIOUS_SAND),
            Map.entry(ModBlocks.SUSPICIOUS_GRAVEL, Blocks.SUSPICIOUS_GRAVEL),
            Map.entry(ModBlocks.DECORATED_POT, Blocks.DECORATED_POT),
            // Trophy is a custom HorizontalDirectional block; player head is the
            // closest vanilla approximation. Not pixel-perfect, refine if needed.
            Map.entry(ModBlocks.TROPHY, Blocks.BLAST_FURNACE),
            Map.entry(ModBlocks.COPPER_CHEST, Blocks.COPPER_CHEST.weathering().unaffected()),
            Map.entry(ModBlocks.EXPOSED_COPPER_CHEST, Blocks.COPPER_CHEST.weathering().exposed()),
            Map.entry(ModBlocks.WEATHERED_COPPER_CHEST, Blocks.COPPER_CHEST.weathering().weathered()),
            Map.entry(ModBlocks.OXIDIZED_COPPER_CHEST, Blocks.COPPER_CHEST.weathering().oxidized())
    );

    @Override
    public void onInitialize() {
        FabricLoader.getInstance().getModContainer(ID).ifPresent(modContainer ->
                ResourceLoader.registerBuiltinPack(
                        id("lootr_polymer"),
                        modContainer,
                        Component.literal("Lootr Polymer"),
                        PackActivationType.ALWAYS_ENABLED));

        excludeFromSync(BuiltInRegistries.CUSTOM_STAT, ModStats.LOOTED_LOCATION);
        RegistrySyncUtils.setServerEntry(BuiltInRegistries.PARTICLE_TYPE, ModParticles.UNOPENED_PARTICLE);
        RegistrySyncUtils.setServerEntry(BuiltInRegistries.PARTICLE_TYPE, ModParticles.REFRESH_PARTICLE);
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private static void excludeFromSync(Registry registry, Object entry) {
        RegistrySyncUtils.setServerEntry(registry, entry);
    }
}
