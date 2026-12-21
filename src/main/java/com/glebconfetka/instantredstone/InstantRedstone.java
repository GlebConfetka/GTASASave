package com.glebconfetka.instantredstone;

import net.fabricmc.api.ModInitializer;
import net.minecraft.world.level.block.Block;

import java.util.Locale;

public final class InstantRedstone implements ModInitializer {
    private static volatile long currentGameTime;

    @Override
    public void onInitialize() {
        // LevelTicksMixin captures the active world's game time.
    }

    public static void updateCurrentGameTime(long gameTime) {
        currentGameTime = gameTime;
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
