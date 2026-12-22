package io.github.pistonpoek.teamlocator.mixin.network.protocol.game;

import io.github.pistonpoek.teamlocator.world.scores.TeamLocatorBarVisibilityOption;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.protocol.game.ClientboundSetPlayerTeamPacket;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Team;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientboundSetPlayerTeamPacket.Parameters.class)
public abstract class ClientboundSetPlayerTeamPacketMixin implements TeamLocatorBarVisibilityOption {
    @Unique
    private Team.Visibility teamlocatorbar$locatorBarVisibility = Team.Visibility.ALWAYS;

    @Override
    public Team.Visibility teamlocator$getLocatorBarVisibility() {
        return teamlocatorbar$locatorBarVisibility;
    }

    @Override
    public void teamlocator$setLocatorBarVisibility(Team.Visibility visibility) {
        this.teamlocatorbar$locatorBarVisibility = visibility;
    }

    @Inject(method = "<init>(Lnet/minecraft/world/scores/PlayerTeam;)V", at = @At("TAIL"))
    private void onCreateFromTeam(PlayerTeam team, CallbackInfo callbackInfo) {
        this.teamlocatorbar$locatorBarVisibility = team.teamlocator$getLocatorBarVisibility();
    }

    @Inject(method = "write", at = @At("TAIL"))
    private void onWrite(RegistryFriendlyByteBuf output, CallbackInfo callbackInfo) {
        Team.Visibility.STREAM_CODEC.encode(output, this.teamlocatorbar$locatorBarVisibility);
    }

    @Inject(method = "<init>(Lnet/minecraft/network/RegistryFriendlyByteBuf;)V", at = @At("TAIL"))
    private void onReadFromBuf(RegistryFriendlyByteBuf input, CallbackInfo callbackInfo) {
        this.teamlocatorbar$locatorBarVisibility = Team.Visibility.STREAM_CODEC.decode(input);
    }
}

