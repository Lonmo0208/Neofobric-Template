package com.example.template;

import net.fabricmc.api.ClientModInitializer;

/**
 * Client entry point: fabric-loader's {@code client} entry point.
 *
 * <p>NeoForge client APIs can be referenced directly when needed, for example:
 *
 * <pre>
 * &#64;EventBusSubscriber(modid = TemplateMod.MOD_ID, value = Dist.CLIENT)
 * public class NeoForgeClientHooks {
 *     &#64;SubscribeEvent
 *     static void onClientSetup(FMLClientSetupEvent event) { ... }
 * }
 * </pre>
 *
 * <p>Note: NeoForge client events do not flow through Fabric's client entry point; they are
 * dispatched on the NeoForge bus. This entry point only handles Fabric-side client initialisation.
 */
public class TemplateModClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// Client initialisation code goes here
	}
}
