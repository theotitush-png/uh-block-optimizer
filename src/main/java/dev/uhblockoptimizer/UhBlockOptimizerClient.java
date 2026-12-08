package dev.uhblockoptimizer;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class UhBlockOptimizerClient implements ClientModInitializer {
    public static final String MOD_ID = "uh_block_optimizer";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        LOGGER.info("Uh Block Optimizer initialized. Server placement rules remain respected.");
    }
}
