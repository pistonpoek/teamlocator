package io.github.pistonpoek.teamlocator.mixin.world.scores;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Scoreboard;
import net.minecraft.world.scores.Team;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Scoreboard.class)
public abstract class ScoreboardMixin {

    @Inject(method = "loadPlayerTeam", at = @At("RETURN"))
    private void onLoadPlayerTeam(
            PlayerTeam.Packed packed,
            CallbackInfo callbackInfo,
            @Local(name = "team") PlayerTeam team) {
        Team.Visibility visibility = packed.teamlocator$getLocatorBarVisibility();
        team.teamlocator$setLocatorBarVisibility(visibility);
    }
}
