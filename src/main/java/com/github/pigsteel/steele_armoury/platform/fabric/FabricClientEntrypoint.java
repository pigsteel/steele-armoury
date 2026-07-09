package com.github.pigsteel.steele_armoury.platform.fabric;

//? fabric {

import com.github.pigsteel.steele_armoury.SteeleArmoury;
import dev.kikugie.fletching_table.annotation.fabric.Entrypoint;
import net.fabricmc.api.ClientModInitializer;

@Entrypoint("client")
public class FabricClientEntrypoint implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
		SteeleArmoury.onInitializeClient();
	}

}
//?}
