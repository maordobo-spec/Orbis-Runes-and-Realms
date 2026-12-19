package com.example.orbisrunes;

import com.example.orbisrunes.registry.ModBlocks;
import com.example.orbisrunes.registry.ModCreativeTabs;
import com.example.orbisrunes.registry.ModItems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(OrbisRunesMod.MOD_ID)
public class OrbisRunesMod {
    public static final String MOD_ID = "orbisrunes";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public OrbisRunesMod(IEventBus modEventBus) {
        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModCreativeTabs.CREATIVE_MODE_TABS.register(modEventBus);
        LOGGER.info("Orbis Runes and Realms initialized!");
    }
}
