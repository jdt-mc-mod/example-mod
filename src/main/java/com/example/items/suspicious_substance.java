package com.example.items;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import com.example.ModItemIDs;
import com.example.ModItems;
import net.minecraft.world.item.CreativeModeTabs;

public class suspicious_substance {
  public static final ResourceKey<Item> SUSPICIOUS_SUBSTANCE_KEY = ModItemIDs.create("suspicious_substance");
  public static final Item SUSPICIOUS_SUBSTANCE = ModItems.register(
      SUSPICIOUS_SUBSTANCE_KEY,
      Item::new,
      new Item.Properties(),
      CreativeModeTabs.INGREDIENTS
    );

  public static void initialize() {
  }
}
