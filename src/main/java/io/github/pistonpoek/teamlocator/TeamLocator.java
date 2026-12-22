package io.github.pistonpoek.teamlocator;

import io.github.pistonpoek.teamlocator.command.ModCommands;
import io.github.pistonpoek.teamlocator.util.ModIdentifier;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Initializer of the team locator bar mod.
 */
public class TeamLocator implements ModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger(ModIdentifier.MOD_NAME);

    @Override
    public void onInitialize() {
        ModCommands.init();
    }
}
