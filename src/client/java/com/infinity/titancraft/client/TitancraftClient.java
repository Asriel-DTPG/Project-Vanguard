package com.infinity.titancraft.client;

import net.fabricmc.api.ClientModInitializer;

import net.minecraft.client.renderer.entity.EntityRenderers;

import com.infinity.titancraft.client.entity.models.ModEntityModelLayers;
import com.infinity.titancraft.client.entity.renderer.TickRenderer;
import com.infinity.titancraft.entity.ModEntities;

public class TitancraftClient implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.
		ModEntityModelLayers.registerModelLayers();

        EntityRenderers.register(ModEntities.TICK, TickRenderer::new);
	}

}