package com.glebconfetka.instantredstone;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.world.level.block.Block;

import java.util.Locale;

public final class InstantRedstone implements ModInitializer {
    private static volatile long currentGameTime;

    @Override
    public void onInitialize() {
        ServerTickEvents.START_WORLD_TICK.register(world -> currentGameTime = world.getGameTime());
    }

    public static long currentGameTime() {
        return currentGameTime;
    }

    public static boolean shouldAccelerate(Block block) {
        String name = block.getClass().getSimpleName().toLowerCase(Locale.ROOT);
        return name.contains("repeater")
                || name.contains("comparator")
                || name.contains("redstone");
    }
}
