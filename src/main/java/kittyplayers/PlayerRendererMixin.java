package kittyplayers.mixin;

import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.client.renderer.entity.state.PlayerRenderState;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.player.AbstractClientPlayer;

import kittyplayers.*;

@Mixin(PlayerRenderer.class)
public abstract class PlayerRendererMixin {
	@Inject(method = "<init>", at = @At("TAIL"))
	private void constructor(EntityRendererProvider.Context context, boolean slim, CallbackInfo info) {
		PlayerRenderer instance = (PlayerRenderer) (Object) this;
		instance.addLayer(new EarLayer(instance, context.getModelSet()));
		instance.addLayer(new TailLayer(instance, context.getModelSet()));
	}

	@Inject(method = "extractRenderState", at = @At("TAIL"))
	private void extractRenderState(AbstractClientPlayer player, PlayerRenderState state, float partialTick, CallbackInfo callback) {
		if (state instanceof KittyRenderState kittyState) {
			kittyState.setEarType(player.getData(CustomData.Ears.get()));
			kittyState.setTailType(player.getData(CustomData.Tail.get()));
		}
	}
}