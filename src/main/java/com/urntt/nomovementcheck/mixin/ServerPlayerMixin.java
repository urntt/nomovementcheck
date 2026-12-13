package com.urntt.nomovementcheck.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.urntt.nomovementcheck.NoMovementCheck;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Skips the block sweep along the path of a far move that the server applies as a teleport. See
 * {@link NoMovementCheck#MAX_SIMULATED_DISTANCE_SQR}.
 *
 * <p>When a player reports a downward move, the server visits every block between the old and the new position, so
 * that water and similar blocks reset the fall distance. Shorter moves and players that are not exempt keep the
 * sweep, and the fall distance and fall damage are still updated for every move.
 */
@Mixin(ServerPlayer.class)
public abstract class ServerPlayerMixin {
	@WrapOperation(
			method = "updateFallDistanceAndCheckFallDamageForClientControlledEntity",
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/server/level/ServerPlayer;fallDamageResettingHack(Lnet/minecraft/world/phys/Vec3;)V"))
	private void nomovementcheck$skipSweepOfFarMoves(
			final ServerPlayer player,
			final Vec3 fromPos,
			final Operation<Void> original,
			@Local(argsOnly = true) final Vec3 movement) {
		if (!NoMovementCheck.isTeleport(player, movement)) {
			original.call(player, fromPos);
		}
	}
}
