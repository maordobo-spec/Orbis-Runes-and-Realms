package com.example.orbisrunes.registry;

import com.example.orbisrunes.OrbisRunesMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
        DeferredRegister.create(Registries.CREATIVE_MODE_TAB, OrbisRunesMod.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> ORBIS_TAB =
        CREATIVE_MODE_TABS.register("orbis_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.orbisrunes.main"))
            .icon(() -> ModItems.RUNE_SHARD.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
                output.accept(ModBlocks.ORBIS_STONE.get());
                output.accept(ModItems.RUNE_SHARD.get());
            })
            .build()
        );
}
5. src/main/resources/assets/orbisrunes/lang/en_us.json{
  "itemGroup.orbisrunes.main": "Orbis Runes and Realms",
  "block.orbisrunes.orbis_stone": "Orbis Stone",
  "item.orbisrunes.rune_shard": "Rune Shard"
}
