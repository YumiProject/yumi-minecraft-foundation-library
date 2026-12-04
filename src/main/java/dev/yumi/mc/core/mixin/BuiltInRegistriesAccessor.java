package dev.yumi.mc.core.mixin;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.BuiltinRegistryBuilder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(BuiltInRegistries.class)
interface BuiltInRegistriesAccessor {
	@Accessor
	static BuiltinRegistryBuilder getBUILDER() {
		throw new IllegalStateException("Mixin injection failed.");
	}
}
