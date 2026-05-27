package kittyplayers;

import net.minecraft.world.entity.AnimationState;

public interface KittyRenderState {
	abstract CustomData.Type getEarType();

	abstract void setEarType(CustomData.Type type);

	abstract CustomData.Type getTailType();

	abstract void setTailType(CustomData.Type type);
}