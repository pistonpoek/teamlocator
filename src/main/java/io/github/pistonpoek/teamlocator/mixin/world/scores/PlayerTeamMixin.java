package io.github.pistonpoek.teamlocator.mixin.world.scores;

import io.github.pistonpoek.teamlocator.world.scores.TeamLocatorBarVisibilityOption;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Scoreboard;
import net.minecraft.world.scores.Team;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin(PlayerTeam.class)
public class PlayerTeamMixin implements TeamLocatorBarVisibilityOption {
    @Final
    @Shadow
    private Scoreboard scoreboard;

    @Unique
    private Team.Visibility teamlocator$locatorBarVisibility = Team.Visibility.ALWAYS;

    @Override
    public Team.Visibility teamlocator$getLocatorBarVisibility() {
        return teamlocator$locatorBarVisibility;
    }

    @Override
    public void teamlocator$setLocatorBarVisibility(Team.Visibility visibility) {
        this.teamlocator$locatorBarVisibility = visibility;
        this.scoreboard.onTeamChanged((PlayerTeam) (Object) this);
    }
}
