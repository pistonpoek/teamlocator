package io.github.pistonpoek.teamlocator.data;

import io.github.pistonpoek.teamlocator.command.ModTeamCommand;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

/**
 * Mod data provider for language.
 */
public class ModLanguageProvider extends FabricLanguageProvider {
    /**
     * Construct a mod language provider for data generation.
     *
     * @param output           Data output to generate language data into.
     * @param registriesFuture Registry lookup to initialize the data provider with.
     */
    protected ModLanguageProvider(FabricPackOutput output,
                               CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider registryLookup,
                                     TranslationBuilder translationBuilder) {
        translationBuilder.add(ModTeamCommand.TEAM_LOCATOR_BAR_VISIBILITY_UNCHANGED_KEY,
                "Nothing changed. Locator bar visibility is already that value");
        translationBuilder.add(ModTeamCommand.TEAM_LOCATOR_BAR_VISIBILITY_SUCCESS_KEY,
                "Locator bar visibility for team %s is now %s");
    }
}
