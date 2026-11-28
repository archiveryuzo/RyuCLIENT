package com.ryuclient;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import org.lwjgl.glfw.GLFW;

public final class RyuClient implements ClientModInitializer {
    public static final String MOD_ID = "ryuclient";
    public static final ModuleManager MODULES = new ModuleManager();
    private static KeyMapping openGui;
    private static KeyMapping zoomKey;
    private static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(Identifier.fromNamespaceAndPath(MOD_ID, "main"));

    @Override
    public void onInitializeClient() {
        openGui = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.ryuclient.open_gui", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, CATEGORY));
        zoomKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.ryuclient.zoom", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_C, CATEGORY));

        MODULES.registerDefaults();
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGui.consumeClick()) client.setScreen(new NebulaScreen());
            MODULES.setEnabled("Zoom", zoomKey.isDown());
            MODULES.tick(client);
        });

        HudElementRegistry.addLast(Identifier.fromNamespaceAndPath(MOD_ID, "nebula_hud"), RyuClient::renderHud);
    }

    private static void renderHud(GuiGraphics g, net.minecraft.client.DeltaTracker tickCounter) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.options.hideGui) return;
        int x = 8, y = 8;
        if (MODULES.enabled("Keystrokes")) {
            panel(g, x, y, 92, 48, "KEYS");
            drawKey(g, mc, "W", GLFW.GLFW_KEY_W, x + 39, y + 15);
            drawKey(g, mc, "A", GLFW.GLFW_KEY_A, x + 20, y + 27);
            drawKey(g, mc, "S", GLFW.GLFW_KEY_S, x + 39, y + 27);
            drawKey(g, mc, "D", GLFW.GLFW_KEY_D, x + 58, y + 27);
            y += 54;
        }
        if (MODULES.enabled("Armor HUD")) {
            panel(g, x, y, 142, 42, "ARMOR");
            String[] labels = {"HELM", "CHEST", "LEGS", "BOOTS"};
            EquipmentSlot[] slots = {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
            for (int i = 0; i < 4; i++) {
                var stack = mc.player.getItemBySlot(slots[i]);
                String value = stack.isEmpty() ? "--" : String.valueOf(stack.getMaxDamage() - stack.getDamageValue());
                g.drawString(mc.font, labels[i] + " " + value, x + 7 + (i % 2) * 68, y + 14 + (i / 2) * 12, 0xFFE8D8FF, false);
            }
            y += 48;
        }
        if (MODULES.enabled("Inventory HUD")) {
            panel(g, x, y, 142, 32, "HOTBAR");
            for (int i = 0; i < 9; i++) {
                var stack = mc.player.getInventory().getItem(i);
                if (!stack.isEmpty()) g.drawString(mc.font, stack.getCount() + "", x + 7 + (i % 5) * 25, y + 16 + (i / 5) * 10, 0xFFFFFFFF, false);
            }
            y += 38;
        }
        if (MODULES.enabled("Waypoints")) {
            panel(g, g.guiWidth() - 126, 8, 118, 28, "POSITION");
            g.drawString(mc.font, (int) mc.player.getX() + " " + (int) mc.player.getY() + " " + (int) mc.player.getZ(), g.guiWidth() - 118, 23, 0xFFFFFFFF, false);
        }
    }

    private static void drawKey(GuiGraphics g, Minecraft mc, String label, int key, int x, int y) {
        boolean pressed = GLFW.glfwGetKey(mc.getWindow().handle(), key) == GLFW.GLFW_PRESS;
        int color = pressed ? 0xFFFFFFFF : 0xFFE8D8FF;
        g.fill(x - 3, y - 2, x + 15, y + 10, pressed ? 0xFF8D4BC2 : 0xFF332342);
        g.drawString(mc.font, label, x, y, color, false);
    }

    static void panel(GuiGraphics g, int x, int y, int w, int h, String label) {
        g.fill(x, y, x + w, y + h, 0xD9161028);
        g.fill(x, y, x + w, y + 2, 0xFFB66CFF);
        g.drawString(Minecraft.getInstance().font, label, x + 7, y + 4, 0xFFCDA6FF, false);
    }
}
