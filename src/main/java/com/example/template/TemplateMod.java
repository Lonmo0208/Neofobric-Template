package com.example.template;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Primary entry point (NeoForge identity): loaded by NeoForge/FML through the {@code @Mod} annotation.
 *
 * <p>In a NeoFobric client the mod is loaded by NeoForge, while the fabric-loader on the bridge side
 * loads the jar's Fabric identity in parallel (see {@link TemplateFabricHooks}). One codebase thereby
 * uses both loaders' APIs: NeoForge classes sit on the game's parent loader, Fabric classes on the
 * bridge loader.
 */
@Mod(TemplateMod.MOD_ID)
public class TemplateMod {
	public static final String MOD_ID = "templatemod";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public TemplateMod() {
		LOGGER.info("Template Mod loaded by NeoForge (primary), NeoFobric bridge will load the Fabric side in parallel");

		// ---- NeoForge side: global event bus ----
		NeoForge.EVENT_BUS.register(this);
	}

	@SubscribeEvent
	public void onServerStarting(ServerStartingEvent event) {
		LOGGER.info("NeoForge event: server starting");
	}
}
