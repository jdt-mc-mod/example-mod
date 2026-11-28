package com.example;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

// Helper to generate unique item IDs (like "template-mod:ruby")
public class ModItemIDs {

    // In modern Minecraft, every item needs an official ID tag ("ResourceKey") before it can exist.
    // Example: create("ruby") generates the key for "template-mod:ruby"
    public static ResourceKey<Item> create(String name) {
        // Registries.ITEM = Minecraft's master catalog of all items
        // TemplateMod.id(name) = turns "ruby" into "template-mod:ruby" so mods don't clash
        return ResourceKey.create(Registries.ITEM, TemplateMod.id(name));
    }
}


