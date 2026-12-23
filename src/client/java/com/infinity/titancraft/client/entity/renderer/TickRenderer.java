package com.infinity.titancraft.client.entity.renderer;

import com.infinity.titancraft.Titancraft;
import com.infinity.titancraft.client.entity.TickRenderState;
import com.infinity.titancraft.client.entity.models.TickModel;
import com.infinity.titancraft.client.entity.models.ModEntityModelLayers;
import com.infinity.titancraft.entity.TickEntity;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class TickRenderer extends MobRenderer<TickEntity, TickRenderState, TickModel> {

    private static final Identifier TEXTURE = Titancraft.id("textures/entity/tickentity.png");

    public TickRenderer(EntityRendererProvider.Context context) {
        super(context, new TickModel(context.bakeLayer(ModEntityModelLayers.TICK)), 0.375f);
    }

    @Override
    public TickRenderState createRenderState() {
        return new TickRenderState();
    }

    @Override
    public Identifier getTextureLocation(TickRenderState state) {
        return TEXTURE;
    }

}