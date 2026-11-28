package com.ryuclient;

import java.util.LinkedHashMap;
import java.util.Map;

public final class ModuleManager {
    private final Map<String, Boolean> modules = new LinkedHashMap<>();

    public void registerDefaults() {
        add("Keystrokes", true);
        add("Armor HUD", true); add("Zoom", false); add("Freelook", false);
        add("Waypoints", true); add("Custom Animations", true); add("Inventory HUD", true);
    }
    private void add(String name, boolean enabled) { modules.put(name, enabled); }
    public boolean enabled(String name) { return modules.getOrDefault(name, false); }
    public void setEnabled(String name, boolean value) { if (modules.containsKey(name)) modules.put(name, value); }
    public void toggle(String name) { setEnabled(name, !enabled(name)); }
    public Map<String, Boolean> all() { return Map.copyOf(modules); }
    public void tick(net.minecraft.client.Minecraft client) {
        // Utility module updates are registered here as the project grows.
    }
}
