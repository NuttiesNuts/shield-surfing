package uk.sigma_co.shield_surfing;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ShieldSurfing implements ModInitializer {
	public static final String ID = "shield_surfing";
	public static final Logger LOGGER = LoggerFactory.getLogger(ID);

	@Override
	public void onInitialize() {
		LOGGER.info("Another ModFest, another ShitFest of logs. Welcome aboard this ship- erm, console, and let's sail the high sea (of stacktraces and print logs I forgot to remove)");
		LOGGER.info("https://discord.com/channels/674795434509598731/1583981666790285383/1584326524805587175");
	}
	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(ID, path);
	}
}
