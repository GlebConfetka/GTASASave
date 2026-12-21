package com.glebconfetka.instantredstone.mixin;

import com.glebconfetka.instantredstone.InstantRedstone;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.ticks.ScheduledTick;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ScheduledTick.class)
public abstract class ScheduledTickMixin<T> {
    @Shadow @Final @Mutable private long triggerTick;
    @Shadow @Final private T type;

    @Inject(method = "<init>", at = @At("TAIL"))
    private void instantredstone$removeRedstoneDelay(CallbackInfo ci) {
        if (this.type instanceof Block block && InstantRedstone.shouldAccelerate(block)) {
            this.triggerTick = InstantRedstone.currentGameTime();
        }
    }
}
