package com.example.template;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;

/**
 * Fabric-side entry point: loaded in parallel by the fabric-loader on the NeoFobric bridge side
 * (declared in {@code fabric.mod.json}).
 *
 * <p>NeoForge already loaded the same code through its {@code @Mod} identity; this class handles the
 * Fabric API side. One jar, two loaders, each recognising its own entry point - that is precisely
 * what NeoFobric's dual-loader setup is for.
 */
public class TemplateFabricHooks implements ModInitializer {
	public static final Logger LOGGER = LoggerFactory.getLogger("template-mod/fabric");

	@Override
	public void onInitialize() {
		LOGGER.info("Template Mod Fabric side loaded by fabric-loader (inside NeoFobric)");

		// ---- Fabric API usage example ----
		// net.fabricmc.fabric.api.* comes in through compileOnly (see build.gradle), so it is visible
		// at compile time; at runtime the bridge-side fabric-loader provides the same classes. Both
		// APIs are used from the same codebase.
		ServerLifecycleEvents.SERVER_STARTING.register(server -> LOGGER.info("Fabric API event: server starting"));
	}
}
