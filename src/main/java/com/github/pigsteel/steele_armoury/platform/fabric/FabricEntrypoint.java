package com.github.pigsteel.steele_armoury.platform.fabric;

//? fabric {

import com.github.pigsteel.steele_armoury.SteeleArmoury;
import dev.kikugie.fletching_table.annotation.fabric.Entrypoint;
import net.fabricmc.api.ModInitializer;

@Entrypoint("main")
public class FabricEntrypoint implements ModInitializer {

	@Override
	public void onInitialize() {
		SteeleArmoury.onInitialize();
		FabricEventSubscriber.registerEvents();
	}
}
//?}
