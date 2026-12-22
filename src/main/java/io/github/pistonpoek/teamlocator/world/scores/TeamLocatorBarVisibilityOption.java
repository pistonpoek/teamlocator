package io.github.pistonpoek.teamlocator.world.scores;

import net.minecraft.world.scores.Team;
import org.spongepowered.asm.mixin.Unique;

/**
 * Interface for team locator bar visibility options
 */
public interface TeamLocatorBarVisibilityOption {
    /**
     * Get the locator bar visibility option value.
     *
     * @return Visibility value for the locator bar.
     */
    @Unique
    default Team.Visibility teamlocator$getLocatorBarVisibility() {
        throw new AssertionError("Implemented in Mixin");
    }

    /**
     * Set the locator bar visibility option.
     *
     * @param value Visibility value to set for the locator bar.
     */
    @Unique
    default void teamlocator$setLocatorBarVisibility(Team.Visibility value) {
        throw new AssertionError("Implemented in Mixin");
    }
}
