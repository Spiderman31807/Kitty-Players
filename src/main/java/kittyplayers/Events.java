package kittyplayers;

import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.commands.Commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;

@EventBusSubscriber
public class Events {
	@SubscribeEvent
	public static void registerCommands(RegisterCommandsEvent event) {
		LiteralArgumentBuilder base = Commands.literal("kitty");
		for (CustomData.Type type : CustomData.Type.values()) {
			base.then(Commands.literal("ears").then(Commands.literal(type.toString()).executes((context) -> {
				if (context.getSource().getPlayer() instanceof ServerPlayer player)
					player.setData(CustomData.Ears.get(), type);
				return 0;
			})));
		}
		
		for (CustomData.Type type : CustomData.Type.values()) {
			base.then(Commands.literal("tail").then(Commands.literal(type.toString()).executes((context) -> {
				if (context.getSource().getPlayer() instanceof ServerPlayer player)
					player.setData(CustomData.Tail.get(), type);
				return 0;
			})));
		}

		event.getDispatcher().register(base);
	}
}