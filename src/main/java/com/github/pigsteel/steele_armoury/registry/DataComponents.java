package com.github.pigsteel.steele_armoury.registry;

import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

import java.util.function.UnaryOperator;

public class DataComponents {

	private static <T> DataComponentType<T> register(
			final Identifier id,
			final UnaryOperator<DataComponentType.Builder<T>> builder
	) {
		DataComponentType<T> type = builder
				.apply(DataComponentType.<T>builder())
				.build();

		return Registry.register(BuiltInRegistries.DATA_COMPONENT_TYPE, id, type);
	}
}
