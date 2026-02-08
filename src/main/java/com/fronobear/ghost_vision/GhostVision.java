package com.fronobear.ghost_vision;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GhostVision implements ModInitializer {
    public static final String MOD_ID = "ghost_vision";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Ghost Vision Initializing...");
    }
}
