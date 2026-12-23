package com.infinity.titancraft.entity;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;

import com.infinity.titancraft.Titancraft;

public class ModEntities {
    
    public static final ResourceKey<EntityType<?>> TICK_KEY = ResourceKey.create(net.minecraft.core.registries.Registries.ENTITY_TYPE, Titancraft.id("tickentity"));

    public static final EntityType<TickEntity> TICK = Registry.register(
        BuiltInRegistries.ENTITY_TYPE, TICK_KEY,
        EntityType.Builder.of(TickEntity::new, MobCategory.CREATURE)
            .sized(0.8f, 1.0f).build(TICK_KEY)
    );

    public static void init() {
        FabricDefaultAttributeRegistry.register(TICK, TickEntity.createAttribute());
    }

}
