package com.infinity.titancraft.client.entity.models;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;

public class ModEntityModelLayers {

    public static final ModelLayerLocation TICK = new ModelLayerLocation(com.infinity.titancraft.Titancraft.id("tickentity"), "main");

    public static void registerModelLayers() {
        ModelLayerRegistry.registerModelLayer(TICK, TickModel::createBodyLayer);
    }
    
}