package kittyplayers;

import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.ModelLayerLocation;

@EventBusSubscriber(value = Dist.CLIENT)
public class ClientEvents {
	@SubscribeEvent
	public static void registerModels(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("kitty_players", "ear"), "main"), () -> EarModel.createLayer(CubeDeformation.NONE));
		event.registerLayerDefinition(new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("kitty_players", "tail"), "main"), () -> TailModel.createLayer(CubeDeformation.NONE));
	}
}