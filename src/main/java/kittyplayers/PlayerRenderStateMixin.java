package kittyplayers.mixin;

import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Final;

import net.minecraft.world.entity.AnimationState;
import net.minecraft.client.renderer.entity.state.PlayerRenderState;

import kittyplayers.KittyRenderState;
import kittyplayers.CustomData;

@Mixin(PlayerRenderState.class)
public abstract class PlayerRenderStateMixin implements KittyRenderState {
	@Unique
	private CustomData.Type earType = CustomData.Type.None;
	@Unique
	private CustomData.Type tailType = CustomData.Type.None;

	@Override
	public CustomData.Type getEarType() {
		return this.earType;
	}

	@Override
	public void setEarType(CustomData.Type type) {
		this.earType = type;
	}

	@Override
	public CustomData.Type getTailType() {
		return this.tailType;
	}

	@Override
	public void setTailType(CustomData.Type type) {
		this.tailType = type;
	}
}