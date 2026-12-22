package io.github.pistonpoek.teamlocator.mixin.world.waypoints;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.waypoints.WaypointTransmitter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(WaypointTransmitter.class)
public interface WaypointTransmitterMixin {

    @Inject(method = "doesSourceIgnoreReceiver(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/server/level/ServerPlayer;)Z",
            at = @At("HEAD"), cancellable = true)
    private static void checkTeamWaypointVisibility(
            LivingEntity source,
            ServerPlayer receiver,
            CallbackInfoReturnable<Boolean> callbackInfoReturnable
    ) {
        if (!(source.getTeam() instanceof PlayerTeam playerTeam)) {
            return;
        }

        boolean ignoreReceiver = switch (playerTeam.teamlocator$getLocatorBarVisibility()) {
            case NEVER -> true;
            case HIDE_FOR_OTHER_TEAMS -> !playerTeam.isAlliedTo(receiver.getTeam());
            case HIDE_FOR_OWN_TEAM -> playerTeam.isAlliedTo(receiver.getTeam());
            case ALWAYS -> false;
        };

        if (ignoreReceiver) {
            callbackInfoReturnable.setReturnValue(true);
        }
    }
}
