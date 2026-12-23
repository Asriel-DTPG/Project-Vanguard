// // Made with Blockbench 5.1.6
// // Exported for Minecraft version 1.17 or later with Mojang mappings
// // Paste this class into your mod and generate all required imports


// public class vanguardtick1<T extends Entity> extends EntityModel<T> {
// 	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
// 	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "vanguardtick1"), "main");
// 	private final ModelPart tick1;
// 	private final ModelPart mainbody;
// 	private final ModelPart bone4;
// 	private final ModelPart bone;
// 	private final ModelPart bone2;
// 	private final ModelPart bone3;

// 	public vanguardtick1(ModelPart root) {
// 		this.tick1 = root.getChild("tick1");
// 		this.mainbody = this.tick1.getChild("mainbody");
// 		this.bone4 = this.tick1.getChild("bone4");
// 		this.bone = this.tick1.getChild("bone");
// 		this.bone2 = this.tick1.getChild("bone2");
// 		this.bone3 = this.tick1.getChild("bone3");
// 	}

// 	public static LayerDefinition createBodyLayer() {
// 		MeshDefinition meshdefinition = new MeshDefinition();
// 		PartDefinition partdefinition = meshdefinition.getRoot();

// 		PartDefinition tick1 = partdefinition.addOrReplaceChild("tick1", CubeListBuilder.create(), PartPose.offset(-6.0F, 17.0F, 6.0F));

// 		PartDefinition mainbody = tick1.addOrReplaceChild("mainbody", CubeListBuilder.create().texOffs(0, 21).addBox(-6.0F, 0.75F, -6.0F, 12.0F, 3.0F, 12.0F, new CubeDeformation(0.0F))
// 		.texOffs(0, 36).addBox(-5.0F, -0.25F, -5.0F, 10.0F, 2.0F, 10.0F, new CubeDeformation(0.0F))
// 		.texOffs(0, 1).addBox(-5.5F, -9.0F, -5.5F, 11.0F, 9.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offset(6.0F, -2.0F, -6.0F));

// 		PartDefinition bone4 = tick1.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

// 		PartDefinition cube_r1 = bone4.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 48).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.4363F, -0.7854F, 0.0F));

// 		PartDefinition bone = tick1.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(12.0F, 0.0F, -12.0F));

// 		PartDefinition cube_r2 = bone.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(48, 0).addBox(-1.0F, 0.0F, -1.0F, 4.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3999F, 0.6956F, -0.583F));

// 		PartDefinition bone2 = tick1.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offset(12.0F, 0.0F, 0.0F));

// 		PartDefinition cube_r3 = bone2.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(40, 36).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.4363F, 0.7854F, 0.0F));

// 		PartDefinition bone3 = tick1.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -12.0F));

// 		PartDefinition cube_r4 = bone3.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(48, 10).addBox(-3.0F, 0.0F, -1.0F, 4.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.3999F, -0.6956F, 0.583F));

// 		return LayerDefinition.create(meshdefinition, 64, 64);
// 	}

// 	@Override
// 	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

// 	}

// 	@Override
// 	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
// 		tick1.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
// 	}
// }