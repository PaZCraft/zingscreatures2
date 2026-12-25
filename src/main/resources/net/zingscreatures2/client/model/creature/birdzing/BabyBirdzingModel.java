package net.zingscreatures2.client.model.creature.birdzing;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public abstract class BabyBirdzingModel extends BirdzingModel {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public BabyBirdzingModel(final ModelPart root) {
        super(root);
    }

	public static LayerDefinition createBodyLayer() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();
		root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -1.2843F, -2.9739F, 4.0F, 2.0F, 6.0F), PartPose.offset(0.0F, 21.2843F, 0.9739F));
		body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 8).addBox(-2.0F, -2.0F, -4.0F, 4.0F, 3.0F, 4.0F), PartPose.offset(0.0F, -0.2843F, -2.9739F));
		body.addOrReplaceChild("left_wing_lower", CubeListBuilder.create().texOffs(0, 15).addBox(0.0F, -5.5F, -1.0F, 0.0F, 5.0F, 2.0F), PartPose.offset(-1.0F, -0.7843F, 0.0261F));
		body.addOrReplaceChild("right_wing_lower", CubeListBuilder.create().texOffs(0, 15).addBox(0.0F, -5.5F, -1.0F, 0.0F, 5.0F, 2.0F), PartPose.offset(1.0F, -0.7843F, 0.0261F));
		body.addOrReplaceChild("leg1", CubeListBuilder.create().texOffs(16, 8).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F), PartPose.offset(1.5F, 0.7157F, -2.4739F));
		body.addOrReplaceChild("leg2", CubeListBuilder.create().texOffs(16, 8).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F), PartPose.offset(-1.5F, 0.7157F, -2.4739F));
		body.addOrReplaceChild("leg3", CubeListBuilder.create().texOffs(16, 8).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F), PartPose.offset(1.5F, 0.7157F, 2.5261F));
		body.addOrReplaceChild("leg4", CubeListBuilder.create().texOffs(16, 8).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F), PartPose.offset(-1.5F, 0.7157F, 2.5261F));
		body.addOrReplaceChild("lower_tail", CubeListBuilder.create().texOffs(8, 15).addBox(-1.0F, -0.9226F, -0.0937F, 2.0F, 1.0F, 2.0F), PartPose.offsetAndRotation(0.0F, -0.7255F, 2.7913F, -0.4363F, 0.0F, 0.0F));
		return LayerDefinition.create(mesh, 32, 32);
	}

}
