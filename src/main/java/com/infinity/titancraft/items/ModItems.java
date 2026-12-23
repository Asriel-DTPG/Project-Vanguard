package com.infinity.titancraft.items;

import java.util.function.Function;

import com.infinity.titancraft.Titancraft;
import com.infinity.titancraft.entity.ModEntities;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.resources.ResourceKey;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;

import net.minecraft.world.item.CreativeModeTabs;

public class ModItems {
    
    public static final Item RUBY = register(create("ruby"), Item::new, new Item.Properties());
    public static final Item TICK = register(create("tick"), SpawnEggItem::new, new Item.Properties().spawnEgg(ModEntities.TICK));

    public static ResourceKey<Item> create(String name) {
        return ResourceKey.create(Registries.ITEM, Titancraft.id(name));
    }
    
    private static Item register(ResourceKey<Item> key, Function<Item.Properties, Item> factory, Item.Properties properties) {
        Item item = factory.apply(properties.setId(key));

        Registry.register(BuiltInRegistries.ITEM, key, item);

        return item;
    }

    public static void init() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(entries -> entries.accept(RUBY));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.SPAWN_EGGS).register(entries -> entries.accept(TICK));
    }

}