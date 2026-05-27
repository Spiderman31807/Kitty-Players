package kittyplayers;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.HumanoidModel;

import com.mojang.blaze3d.vertex.PoseStack;

public class EarLayer<S extends HumanoidRenderState, M extends HumanoidModel<S>> extends RenderLayer<S, M> {
	private static final ModelLayerLocation modelLayer = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("kitty_players", "ear"), "main");
	private static final ResourceLocation blackTex = ResourceLocation.fromNamespaceAndPath("kitty_players", "textures/black_ears.png");
	private static final ResourceLocation whiteTex = ResourceLocation.fromNamespaceAndPath("kitty_players", "textures/white_ears.png");
	private final EarModel model;

	public EarLayer(RenderLayerParent<S, M> parent, EntityModelSet modelSet) {
		super(parent);
		this.model = new EarModel(modelSet.bakeLayer(modelLayer));
	}

	@Override
	public void render(PoseStack pose, MultiBufferSource buffer, int light, S state, float headYaw, float headPitch) {
		CustomData.Type type = CustomData.Type.None;
		if (state instanceof KittyRenderState kittyState)
			type = kittyState.getEarType();
		if (type == CustomData.Type.None)
			return;
		this.model.setupAnim(state);
		ResourceLocation texture = type == CustomData.Type.Black ? blackTex : whiteTex;
		coloredCutoutModelCopyLayerRender(this.model, texture, pose, buffer, light, state, -1);
	}
}