package fr.nems.lungemod.client;

import com.mojang.blaze3d.platform.InputConstants;
import fr.nems.lungemod.client.logic.HotbarSelector;
import fr.nems.lungemod.client.logic.LungeRequestBuffer;
import fr.nems.lungemod.client.mixin.MinecraftAttackInvoker;
import fr.nems.lungemod.client.mixin.MultiPlayerGameModeInvoker;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import org.lwjgl.glfw.GLFW;

public final class LungeModClient implements ClientModInitializer {
    private static final int BUFFER_TICKS = 3;
    private static final LungeRequestBuffer REQUEST_BUFFER = new LungeRequestBuffer(BUFFER_TICKS);
    private static KeyMapping lungeKey;

    @Override
    public void onInitializeClient() {
        KeyMapping.Category category = new KeyMapping.Category(
                Identifier.fromNamespaceAndPath("lungemod", "main")
        );
        lungeKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.lungemod.lunge",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_LEFT_CONTROL,
                category
        ));

        ClientTickEvents.END_CLIENT_TICK.register(LungeModClient::onEndTick);
    }

    private static void onEndTick(Minecraft client) {
        while (lungeKey.consumeClick()) {
            REQUEST_BUFFER.request();
        }

        if (!canLunge(client)) {
            REQUEST_BUFFER.tick(false);
            return;
        }

        boolean cooldownReady = client.player.getAttackStrengthScale(0.0F) >= 1.0F;
        if (REQUEST_BUFFER.tick(cooldownReady)) {
            performAttributeSwap(client);
        }
    }

    private static boolean canLunge(Minecraft client) {
        return client.player != null
                && client.level != null
                && client.gameMode != null
                && client.screen == null
                && !client.player.isUsingItem();
    }

    private static void performAttributeSwap(Minecraft client) {
        Inventory inventory = client.player.getInventory();
        int carrierSlot = inventory.getSelectedSlot();
        int spearSlot = findLungeSpear(client, inventory, carrierSlot);
        if (spearSlot < 0) {
            return;
        }

        MultiPlayerGameModeInvoker slotSync = (MultiPlayerGameModeInvoker) client.gameMode;
        try {
            inventory.setSelectedSlot(spearSlot);
            slotSync.lungemod$syncSelectedSlot();
            ((MinecraftAttackInvoker) client).lungemod$startAttack();
        } finally {
            inventory.setSelectedSlot(carrierSlot);
            slotSync.lungemod$syncSelectedSlot();
        }
    }

    private static int findLungeSpear(Minecraft client, Inventory inventory, int carrierSlot) {
        Holder<Enchantment> lunge = client.level.registryAccess()
                .lookupOrThrow(Registries.ENCHANTMENT)
                .getOrThrow(Enchantments.LUNGE);
        int[] lungeLevels = new int[9];

        for (int slot = 0; slot < lungeLevels.length; slot++) {
            ItemStack stack = inventory.getItem(slot);
            if (stack.is(ItemTags.SPEARS)) {
                lungeLevels[slot] = EnchantmentHelper.getItemEnchantmentLevel(lunge, stack);
            }
        }

        return HotbarSelector.selectSpear(carrierSlot, lungeLevels);
    }
}
