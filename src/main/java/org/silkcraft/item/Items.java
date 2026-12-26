package org.silkcraft.item;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import org.silkcraft.SilkCraft;

import java.util.function.Function;
/// SPDX-FileCopyrightText: PadjokeJ
/// SPDX-FileContributor: PadjokeJ
///
/// SPDX-License-Identifier: AGPL-3.0-or-later
public final class Items {
    public static final Item MEMORY_LOCKET = register(create("memory_locket"), new Item.Properties());
    public static final Item STRAIGHT_PIN = register(create("straight_pin"), new Item.Properties().stacksTo(1));

    public static ResourceKey<Item> create(String id) {
        return ResourceKey.create(Registries.ITEM, SilkCraft.id(id));
    }

    private static Item register(ResourceKey<Item> itemKey, Function<Item.Properties, Item> factory, Item.Properties properties) {
        Item item = factory.apply(properties.setId(itemKey));

        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }

    private static Item register(ResourceKey<Item> itemKey, Item.Properties properties) {
        return register(itemKey, Item::new, properties);
    }

    public static void registerAllItems() {
        SilkCraft.LOGGER.info("Registering items");
    }
}
