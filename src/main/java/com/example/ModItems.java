package com.example;

import java.util.function.Function;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;

import com.example.items.suspicious_substance;

public class ModItems {
    public static Item register(ResourceKey<Item> itemKey, Function<Item.Properties, Item> itemFactory,
            Item.Properties settings, ResourceKey<CreativeModeTab> tab) {
        // Create the item instance.
        Item item = itemFactory.apply(settings.setId(itemKey));

        // Register the item.
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        if (tab != null) {
			CreativeModeTabEvents.modifyOutputEvent(tab)
				.register((creativeTab) -> creativeTab.accept(item));
		}

        return item;
    }

    public static void initialize() {
        suspicious_substance.initialize();
        // Add future item classes right below:
        // MagicWand.initialize();
    }
}