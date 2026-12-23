package com.infinity.titancraft.client.entity.models;

// Made with Blockbench 5.1.6
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

import com.infinity.titancraft.Titancraft;
import com.infinity.titancraft.client.entity.TickRenderState;

import net.minecraft.client.animation.KeyframeAnimation;

public class TickModel extends EntityModel<TickRenderState> {
	
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(Titancraft.id("tickentity"), "main");
	private final ModelPart tick1;
	// private final ModelPart explodinglights;
	private final ModelPart mainbody;
	private final ModelPart bone;
	private final ModelPart leg1;
	private final ModelPart leg2;
	private final ModelPart leg3;
	private final ModelPart leg4;

	private final KeyframeAnimation idleAnim;

	public TickModel(ModelPart root) {
		super(root);

		this.tick1 = root.getChild("tick1");
		// this.explodinglights = this.tick1.getChild("exploding lights");
		this.mainbody = this.tick1.getChild("mainbody");
		this.bone = this.mainbody.getChild("bone");
		this.leg1 = this.tick1.getChild("leg1");
		this.leg2 = this.tick1.getChild("leg2");
		this.leg3 = this.tick1.getChild("leg3");
		this.leg4 = this.tick1.getChild("leg4");

		this.idleAnim = TickModelAnimation.idle.bake(root);
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition tick1 = partdefinition.addOrReplaceChild("tick1", CubeListBuilder.create(), PartPose.offset(-6.0F, 17.0F, 6.0F));

		// PartDefinition explodinglights = tick1.addOrReplaceChild("exploding lights", CubeListBuilder.create().texOffs(0, 68).addBox(-6.0F, -7.0F, -6.0F, 12.0F, 9.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offset(6.0F, -4.25F, -6.0F));

		PartDefinition mainbody = tick1.addOrReplaceChild("mainbody", CubeListBuilder.create().texOffs(0, 21).addBox(-6.0F, 0.75F, -6.0F, 12.0F, 3.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offset(6.0F, -2.0F, -6.0F));

		PartDefinition bone = mainbody.addOrReplaceChild("bone", CubeListBuilder.create().texOffs(0, 36).addBox(-4.5F, -0.25F, -4.5F, 10.0F, 2.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(0, 1).addBox(-5.0F, -9.0F, -5.0F, 11.0F, 9.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.5F, 0.0F, -0.5F));

		PartDefinition leg1 = tick1.addOrReplaceChild("leg1", CubeListBuilder.create(), PartPose.offset(12.0F, 0.0F, -12.0F));

		PartDefinition cube_r1 = leg1.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(48, 0).addBox(-0.4717F, -1.1329F, -1.0F, 4.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.25F, 0.0F, -0.3999F, 0.6956F, -0.583F));

		PartDefinition leg2 = tick1.addOrReplaceChild("leg2", CubeListBuilder.create(), PartPose.offset(12.0F, 0.0F, 0.0F));

		PartDefinition cube_r2 = leg2.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(40, 36).addBox(-1.0F, -0.9063F, -0.5774F, 2.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.4363F, 0.7854F, 0.0F));

		PartDefinition leg3 = tick1.addOrReplaceChild("leg3", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -12.0F));

		PartDefinition cube_r3 = leg3.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(48, 10).addBox(-3.5283F, -1.1329F, -1.0F, 4.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.25F, 0.0F, -0.3999F, -0.6956F, 0.583F));

		PartDefinition leg4 = tick1.addOrReplaceChild("leg4", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r4 = leg4.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 48).addBox(-1.0F, -0.9063F, -0.5774F, 2.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.4363F, -0.7854F, 0.0F));

		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void setupAnim(TickRenderState state) {
		super.setupAnim(state);

		idleAnim.apply((long) (state.ageInTicks * 50.0F), 1.0F);
	}

}