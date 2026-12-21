package com.glebconfetka.instantredstone.mixin;

import com.glebconfetka.instantredstone.InstantRedstone;
import net.minecraft.core.BlockPos;
import net.minecraft.world.ticks.LevelTicks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.BiConsumer;

@Mixin(LevelTicks.class)
public abstract class LevelTicksMixin<T> {
    @Inject(method = "tick", at = @At("HEAD"))
    private void instantredstone$captureGameTime(long gameTime, int maxTicks, BiConsumer<BlockPos, T> ticker, CallbackInfo ci) {
        InstantRedstone.updateCurrentGameTime(gameTime);
    }
}
