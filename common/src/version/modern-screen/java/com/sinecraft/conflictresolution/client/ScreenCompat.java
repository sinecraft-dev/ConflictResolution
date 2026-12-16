package com.sinecraft.conflictresolution.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;

public final class ScreenCompat {

    private ScreenCompat() {

    }

    public static void setScreen(Minecraft minecraft, Screen screen) {

        minecraft.gui.setScreen(screen);
    }
}
