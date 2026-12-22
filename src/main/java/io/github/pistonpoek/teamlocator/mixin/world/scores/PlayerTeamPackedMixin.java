package io.github.pistonpoek.teamlocator.mixin.world.scores;

import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import io.github.pistonpoek.teamlocator.world.scores.TeamLocatorBarVisibilityOption;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Team;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerTeam.Packed.class)
public class PlayerTeamPackedMixin implements TeamLocatorBarVisibilityOption {
    @Unique
    private Team.Visibility teamlocator$locatorBarVisibility = Team.Visibility.ALWAYS;

    @Override
    public Team.Visibility teamlocator$getLocatorBarVisibility() {
        return teamlocator$locatorBarVisibility;
    }

    @Override
    public void teamlocator$setLocatorBarVisibility(Team.Visibility visibility) {
        this.teamlocator$locatorBarVisibility = visibility;
    }

    @Shadow
    @Final
    @Mutable
    public static Codec<PlayerTeam.Packed> CODEC;

    @Inject(method = "<clinit>", at = @At("TAIL"))
    private static void wrapCodec(CallbackInfo callbackInfo) {
        Codec<PlayerTeam.Packed> vanillaCodec = CODEC;

        CODEC = Codec.pair(
                vanillaCodec,
                Team.Visibility.CODEC.optionalFieldOf("LocatorBarVisibility", Team.Visibility.ALWAYS).codec()
        ).xmap(
                pair -> {
                    PlayerTeam.Packed packed = pair.getFirst();
                    packed.teamlocator$setLocatorBarVisibility(pair.getSecond());
                    return packed;
                },
                packed -> Pair.of(
                        packed,
                        packed.teamlocator$getLocatorBarVisibility()
                )
        );
    }
}
