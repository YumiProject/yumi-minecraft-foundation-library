/*
 * Copyright 2026 Yumi Project
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package dev.yumi.mc.core.api.entrypoint.client;

import dev.yumi.mc.core.api.ModContainer;
import org.jspecify.annotations.NullMarked;

/// A mod bootstrap initializer which is run only on [net.fabricmc.api.EnvType#CLIENT].
///
/// This value is suitable for registering modded entries into [net.minecraft.client.core.registries.BuiltInClientRegistries].
///
/// In mod manifests, the value is defined with {@value #ENTRYPOINT_KEY} key.
///
/// @author LambdAurora
/// @version 1.3.0
/// @since 1.3.0
/// @see dev.yumi.mc.core.api.entrypoint.ModInitializer
/// @see ClientModInitializer
/// @see dev.yumi.mc.core.api.entrypoint.server.DedicatedServerModInitializer
/// @see dev.yumi.mc.core.api.entrypoint Entrypoints - Registering entrypoints
@NullMarked
public interface ClientModBootstrapInitializer {
	/// Represents the key which this entrypoint is defined with, whose value is {@value}.
	String ENTRYPOINT_KEY = "yumi:client_bootstrap";

	/// Runs the client mod bootstrap initializer.
	///
	/// @param mod the mod which is initialized
	void onBootstrapClient(ModContainer mod);
}
