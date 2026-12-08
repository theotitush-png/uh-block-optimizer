package dev.uhblockoptimizer;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.item.Items;
import net.minecraft.util.Identifier;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class UhBlockOptimizerClient implements ClientModInitializer {
    public static final String MOD_ID = "uh_block_optimizer";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static KeyBinding selectPearlKey;
    private static KeyBinding selectWindChargeKey;

    @Override
    public void onInitializeClient() {
        KeyBinding.Category category = KeyBinding.Category.create(Identifier.of(MOD_ID, "items"));
        selectPearlKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.uh_block_optimizer.select_pearl",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_G,
                category
        ));
        selectWindChargeKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.uh_block_optimizer.select_wind_charge",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_H,
                category
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (selectPearlKey.wasPressed()) {
                selectHotbarItem(client, Items.ENDER_PEARL);
            }
            while (selectWindChargeKey.wasPressed()) {
                selectHotbarItem(client, Items.WIND_CHARGE);
            }
        });

        LOGGER.info("Uh Block Optimizer initialized with Fast Pearl and Fast Wind Charge hotkeys.");
    }

    private static void selectHotbarItem(MinecraftClient client, net.minecraft.item.Item item) {
        if (client.player == null || client.currentScreen != null) {
            return;
        }

        for (int slot = 0; slot < 9; slot++) {
            if (client.player.getInventory().getStack(slot).isOf(item)) {
                client.player.getInventory().setSelectedSlot(slot);
                return;
            }
        }
    }
}
