package kittyplayers;

import net.minecraft.world.entity.AnimationState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.animation.KeyframeAnimations;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.animation.Keyframe;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.animation.AnimationChannel;

public class EarModel<T extends HumanoidRenderState> extends HumanoidModel<T> {
	public static final AnimationDefinition idle = AnimationDefinition.Builder.withLength(5.0833F).looping()
			.addAnimation("right_ear",
					new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.431F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(1.25F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 12.0446F), AnimationChannel.Interpolations.CATMULLROM),
							new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 14.4665F), AnimationChannel.Interpolations.CATMULLROM),
							new Keyframe(3.5F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 9.0F), AnimationChannel.Interpolations.LINEAR), new Keyframe(5.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 2.431F), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("left_ear", new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.431F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(1.25F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -12.0446F), AnimationChannel.Interpolations.CATMULLROM),
					new Keyframe(2.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -14.4665F), AnimationChannel.Interpolations.CATMULLROM), new Keyframe(3.5417F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -9.0F), AnimationChannel.Interpolations.LINEAR),
					new Keyframe(5.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, -2.431F), AnimationChannel.Interpolations.CATMULLROM)))
			.build();
	private static final AnimationState animationState = new AnimationState();
	private final KeyframeAnimation idleAnimation;
	private final ModelPart rightEar;
	private final ModelPart leftEar;
	private final ModelPart head;

	public EarModel(ModelPart root) {
		super(root, RenderType::entityTranslucent);
		this.head = root.getChild("head");
		this.rightEar = head.getChild("right_ear");
		this.leftEar = head.getChild("left_ear");
		this.idleAnimation = idle.bake(root);
	}

	public static LayerDefinition createLayer(CubeDeformation deformation) {
		MeshDefinition mesh = HumanoidModel.createMesh(deformation, 0);
		PartDefinition root = mesh.getRoot();
		PartDefinition head = root.getChild("head");
		head.clearChild("hat");
		root.clearChild("body");
		root.clearChild("left_arm");
		root.clearChild("right_arm");
		root.clearChild("left_leg");
		root.clearChild("right_leg");

		PartDefinition rightEar = head.addOrReplaceChild("right_ear",
				CubeListBuilder.create().texOffs(10, 2).addBox(-2, -5, -1, 4, 5, 1, deformation).texOffs(15, 16).addBox(-1, -5, 0, 2, 5, 1, deformation).texOffs(22, 3).addBox(-1, -7, -1, 2, 2, 1, deformation).texOffs(3, 2)
						.addBox(-3, -4, -0.5f, 1, 4, 0, deformation).texOffs(3, 2).addBox(2, -4, -0.5f, 1, 4, 0, deformation).texOffs(1, 10).addBox(-2, -6, -0.5f, 1, 1, 0, deformation).texOffs(17, 11).addBox(1, -6, -0.5f, 1, 1, 0, deformation),
				PartPose.offsetAndRotation(2.1f, -6, 0, 0, -0.0231f, 0.4356f));

		PartDefinition leftEar = head.addOrReplaceChild("left_ear",
				CubeListBuilder.create().texOffs(3, 16).addBox(-2, -5, -1, 4, 5, 1, deformation).texOffs(24, 16).addBox(-1, -5, 0, 2, 5, 1, deformation).texOffs(5, 10).addBox(-1, -7, -1, 2, 2, 1, deformation).texOffs(6, 2)
						.addBox(-3, -4, -0, 1, 4, 0, deformation).texOffs(6, 2).addBox(2, -4, -0, 1, 4, 0, deformation).texOffs(17, 11).addBox(-2, -6, -0.5f, 1, 1, 0, deformation).texOffs(1, 10).addBox(1, -6, -0.5f, 1, 1, 0, deformation),
				PartPose.offsetAndRotation(-2, -6, 0, 0, -0.0231f, -0.4356f));
		animationState.startIfStopped(0);
		return LayerDefinition.create(mesh, 32, 32);
	}

	@Override
	public void setupAnim(T state) {
		super.setupAnim(state);
		this.idleAnimation.apply(animationState, state.ageInTicks);
		this.head.skipDraw = true;
	}
}