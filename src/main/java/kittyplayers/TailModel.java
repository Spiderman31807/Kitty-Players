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

public class TailModel<T extends HumanoidRenderState> extends HumanoidModel<T> {
	public static final AnimationDefinition idle = AnimationDefinition.Builder.withLength(3.7083F).looping()
			.addAnimation("tail_base",
					new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(-52.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM),
							new Keyframe(0.5417F, KeyframeAnimations.degreeVec(-58.2893F, 2.8986F, -13.6031F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(1.2083F, KeyframeAnimations.degreeVec(-23.073F, 11.2733F, -12.7166F), AnimationChannel.Interpolations.CATMULLROM),
							new Keyframe(1.9167F, KeyframeAnimations.degreeVec(-52.0F, -12.0174F, 16.1064F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(2.7083F, KeyframeAnimations.degreeVec(-43.6544F, 14.8747F, -8.1078F), AnimationChannel.Interpolations.CATMULLROM),
							new Keyframe(3.6667F, KeyframeAnimations.degreeVec(-52.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.CATMULLROM)))
			.addAnimation("tail_segment1",
					new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(0.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(0.5417F, KeyframeAnimations.degreeVec(5.0767F, 9.9616F, 0.8804F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(1.2083F, KeyframeAnimations.degreeVec(5.0429F, 7.4713F, 0.6574F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(1.9167F, KeyframeAnimations.degreeVec(5.019F, -4.9809F, -0.4369F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(2.5417F, KeyframeAnimations.degreeVec(5.0429F, -7.4713F, -0.6574F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(3.2917F, KeyframeAnimations.degreeVec(0.3905F, 0.7663F, 0.0677F), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("tail_segment2",
					new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(5.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(0.5417F, KeyframeAnimations.degreeVec(5.0429F, 7.4713F, 0.6574F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(1.2083F, KeyframeAnimations.degreeVec(5.0767F, 9.9616F, 0.8804F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(1.9167F, KeyframeAnimations.degreeVec(5.0047F, -2.4905F, -0.218F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(2.5417F, KeyframeAnimations.degreeVec(5.0767F, -9.9616F, -0.8804F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(3.2917F, KeyframeAnimations.degreeVec(5.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("tail_segment3",
					new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(5.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(0.5417F, KeyframeAnimations.degreeVec(5.019F, 4.9809F, 0.4369F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(1.2083F, KeyframeAnimations.degreeVec(5.1208F, 12.4517F, 1.1069F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(1.9167F, KeyframeAnimations.degreeVec(5.019F, -4.9809F, -0.4369F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(2.5417F, KeyframeAnimations.degreeVec(5.019F, -4.9809F, -0.4369F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(3.2917F, KeyframeAnimations.degreeVec(5.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("tail_segment4",
					new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(5.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(0.5417F, KeyframeAnimations.degreeVec(5.0429F, 7.4713F, 0.6574F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(1.2083F, KeyframeAnimations.degreeVec(5.2413F, 17.4313F, 1.5741F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(1.9167F, KeyframeAnimations.degreeVec(5.0767F, -9.9616F, -0.8804F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(2.5417F, KeyframeAnimations.degreeVec(5.1754F, -14.9416F, -1.3378F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(3.2917F, KeyframeAnimations.degreeVec(5.0047F, -2.4905F, -0.218F), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("tail_segment5",
					new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(5.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(0.5417F, KeyframeAnimations.degreeVec(5.1208F, 12.4517F, 1.1069F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(1.2083F, KeyframeAnimations.degreeVec(5.1754F, 14.9416F, 1.3378F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(1.9167F, KeyframeAnimations.degreeVec(5.0767F, -9.9616F, -0.8804F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(2.5417F, KeyframeAnimations.degreeVec(5.1208F, -12.4517F, -1.1069F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(3.2917F, KeyframeAnimations.degreeVec(5.0047F, 2.4905F, 0.218F), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("tail_segment6",
					new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(10.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(0.5417F, KeyframeAnimations.degreeVec(10.8052F, 22.1399F, 4.1141F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(1.2083F, KeyframeAnimations.degreeVec(10.6276F, 19.6835F, 3.6164F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(1.9167F, KeyframeAnimations.degreeVec(10.8052F, -22.1399F, -4.1141F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(2.5417F, KeyframeAnimations.degreeVec(10.8194F, -21.466F, -4.0092F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(3.2917F, KeyframeAnimations.degreeVec(10.0093F, -2.462F, -0.4344F), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("tail_segment7",
					new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(5.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(0.5417F, KeyframeAnimations.degreeVec(5.1754F, 14.9416F, 1.3378F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(1.2083F, KeyframeAnimations.degreeVec(5.4096F, 22.4097F, 2.0675F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(1.9167F, KeyframeAnimations.degreeVec(5.3191F, -19.9207F, -1.8169F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(2.5417F, KeyframeAnimations.degreeVec(5.3513F, -18.3343F, -1.6974F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(3.2917F, KeyframeAnimations.degreeVec(5.0047F, 2.4905F, 0.218F), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("tail_segment8",
					new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(5.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(0.5417F, KeyframeAnimations.degreeVec(5.0767F, 9.9616F, 0.8804F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(1.2083F, KeyframeAnimations.degreeVec(5.6121F, 25.1968F, 2.3954F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(1.9167F, KeyframeAnimations.degreeVec(5.0767F, -9.9616F, -0.8804F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(2.5417F, KeyframeAnimations.degreeVec(5.1381F, -11.772F, -1.0528F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(3.2917F, KeyframeAnimations.degreeVec(5.0047F, 2.4905F, 0.218F), AnimationChannel.Interpolations.LINEAR)))
			.addAnimation("tail_segment9",
					new AnimationChannel(AnimationChannel.Targets.ROTATION, new Keyframe(0.0F, KeyframeAnimations.degreeVec(5.0F, 0.0F, 0.0F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(0.5417F, KeyframeAnimations.degreeVec(5.1208F, 12.4517F, 1.1069F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(1.2083F, KeyframeAnimations.degreeVec(5.6963F, 22.9285F, 2.2026F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(1.9167F, KeyframeAnimations.degreeVec(5.4096F, -22.4097F, -2.0675F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(2.5417F, KeyframeAnimations.degreeVec(5.1769F, -10.8658F, -0.9951F), AnimationChannel.Interpolations.LINEAR),
							new Keyframe(3.2917F, KeyframeAnimations.degreeVec(5.0047F, -2.4905F, -0.218F), AnimationChannel.Interpolations.LINEAR)))
			.build();

	private static final AnimationState animation = new AnimationState();
	private final KeyframeAnimation idleAnimation;
	private final ModelPart body;

	public TailModel(ModelPart root) {
		super(root, RenderType::entityTranslucent);
		this.body = root.getChild("body");
		this.idleAnimation = idle.bake(root);
	}

	public static LayerDefinition createLayer(CubeDeformation deformation) {
		MeshDefinition mesh = HumanoidModel.createMesh(deformation, 0);
		PartDefinition root = mesh.getRoot();
		PartDefinition body = root.getChild("body");
		root.getChild("head").clearChild("hat");
		root.clearChild("head");
		root.clearChild("left_arm");
		root.clearChild("right_arm");
		root.clearChild("left_leg");
		root.clearChild("right_leg");

		PartDefinition lastSegment = null;
		for (int index = 0; index < 10; index++) {
			CubeListBuilder builder = CubeListBuilder.create().texOffs(index < 5 ? 0 : 8, index * 4 % 20);
			builder.addBox(-1, -1, 0, 2, 2, 2, deformation);
			if (lastSegment == null)
				lastSegment = body.addOrReplaceChild("tail_base", builder, PartPose.offset(0, 8, 2));
			else
				lastSegment = lastSegment.addOrReplaceChild("tail_segment" + index, builder, PartPose.offset(0, 0, 2));
		}
		animation.start(0);
		return LayerDefinition.create(mesh, 16, 32);
	}

	@Override
	public void setupAnim(T state) {
		this.body.visible = state.bedOrientation == null;
		if (!this.body.visible)
			return;

		super.setupAnim(state);
		this.idleAnimation.apply(animation, state.ageInTicks);
		this.body.skipDraw = true;
	}
}