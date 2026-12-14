package com.example.template.devshim;

import net.neoforged.fml.loading.ProgramArgs;
import net.neoforged.neoforgespi.EarlyBootstrapper;

/**
 * Dev-only: warms up the NeoFobric bridge during FML's EarlyBootstrapper phase.
 *
 * <p>Why this is needed: the dev runtime classpath contains fabric-loader (localRuntime), whose
 * {@code FabricGlobalPropertyService} is picked up by sponge-mixin. That service reads
 * {@code FabricLauncherBase.properties}, a map that only gets a value once a Fabric launcher has
 * been created. In production the bridge boots that launcher during discovery whenever run/mods
 * contains Fabric jars, through {@code FabricBridge.ensureLauncherRegistered()}, which creates a
 * {@code BridgedLauncher} and fills the map. In a dev run run/mods is empty, the bridge never
 * boots, and MixinFacade initialisation dies with
 * {@code NullPointerException: FabricLauncherBase.getProperties() is null}.
 *
 * <p>This class calls the bridge's own registration entry point before MixinFacade runs, matching
 * production behaviour. The source set is only on the dev runtime classpath and is never packed
 * into the produced jar.
 */
public final class DevBridgeWarmup implements EarlyBootstrapper {
    @Override
    public String name() {
        return "templatemod-dev-bridge-warmup";
    }

    @Override
    public void bootstrap(ProgramArgs args) {
        try {
            Class.forName("net.neoforged.fabricbridge.FabricBridge")
                    .getMethod("ensureLauncherRegistered")
                    .invoke(null);
        } catch (Throwable ignored) {
            // No bridge (not a NeoFobric environment): nothing to warm up.
        }
    }
}
