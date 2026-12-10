/*
 * Copyright 2026 Yumi Project
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package dev.yumi.mc.core.mixin.client;

import dev.yumi.mc.core.api.YumiMods;
import dev.yumi.mc.core.api.entrypoint.client.ClientModBootstrapInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.core.registries.BuiltinRegistryBuilder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Environment(EnvType.CLIENT)
@Mixin(BuiltinRegistryBuilder.class)
abstract class BuiltInRegistryBuilderMixin {
	@Inject(method = "createContents", at = @At("RETURN"))
	private void onInitialize(CallbackInfo ci) {
		if ((Object) this == BuiltInClientRegistriesAccessor.getBUILDER()) {
			YumiMods.get().invokeEntrypoints(
					ClientModBootstrapInitializer.ENTRYPOINT_KEY,
					ClientModBootstrapInitializer.class, ClientModBootstrapInitializer::onBootstrapClient
			);
		}
	}
}
