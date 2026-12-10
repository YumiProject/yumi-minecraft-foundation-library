/*
 * Copyright 2025 Yumi Project
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package dev.yumi.mc.core.api.entrypoint.client;

import dev.yumi.mc.core.api.ModContainer;

/// A mod initializer which is run only on [net.fabricmc.api.EnvType#CLIENT].
///
/// This value is suitable for setting up client-specific logic, such as rendering
/// or integrated server tweaks.
///
/// In mod manifests, the value is defined with {@value #ENTRYPOINT_KEY} key.
///
/// Currently, it is executed in the [net.minecraft.client.Minecraft] constructor, just before the initialization of
/// the [net.minecraft.client.Options].
/// <b>It is not suitable to register modded entries into [net.minecraft.client.core.registries.BuiltInClientRegistries],
/// use [ClientModBootstrapInitializer] instead.</b>
///
/// @author LambdAurora
/// @version 1.0.0
/// @since 1.0.0
/// @see dev.yumi.mc.core.api.entrypoint.ModInitializer
/// @see ClientModBootstrapInitializer
/// @see dev.yumi.mc.core.api.entrypoint.server.DedicatedServerModInitializer
/// @see dev.yumi.mc.core.api.entrypoint Entrypoints - Registering entrypoints
public interface ClientModInitializer {
	/// Represents the key which this entrypoint is defined with, whose value is {@value}.
	String ENTRYPOINT_KEY = "yumi:client_init";

	/// Runs the client mod initializer.
	///
	/// @param mod the mod which is initialized
	void onInitializeClient(ModContainer mod);
}
