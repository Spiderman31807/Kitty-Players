package kittyplayers;

import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.attachment.AttachmentType;

import net.minecraft.util.ByIdMap;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.codec.ByteBufCodecs;

import java.util.function.IntFunction;

import io.netty.buffer.ByteBuf;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.Codec;

public class CustomData {
	public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES = DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, KittyPlayersMod.MODID);
	public static final DeferredHolder<AttachmentType<?>, AttachmentType<Type>> Ears = ATTACHMENT_TYPES.register("ears", () -> AttachmentType.builder(() -> Type.None).serialize(Type.MAP_CODEC).sync(Type.STREAM_CODEC).copyOnDeath().build());
	public static final DeferredHolder<AttachmentType<?>, AttachmentType<Type>> Tail = ATTACHMENT_TYPES.register("tail", () -> AttachmentType.builder(() -> Type.None).serialize(Type.MAP_CODEC).sync(Type.STREAM_CODEC).copyOnDeath().build());

	public static enum Type {
		None, Black, White;

		public static final IntFunction<Type> BY_ID = ByIdMap.continuous(Type::getId, values(), ByIdMap.OutOfBoundsStrategy.ZERO);
		public static final StreamCodec<ByteBuf, Type> STREAM_CODEC = ByteBufCodecs.idMapper(BY_ID, Type::getId);
		public static final Codec<Type> CODEC = Codec.BYTE.xmap(Type::byId, type -> (byte) type.id);
		public static final MapCodec<Type> MAP_CODEC = CODEC.fieldOf("ear_type");
		public final int id;

		private Type() {
			this.id = this.ordinal();
		}

		public static Type byId(int id) {
			return BY_ID.apply(id);
		}

		public int getId() {
			return this.id;
		}
	}
}