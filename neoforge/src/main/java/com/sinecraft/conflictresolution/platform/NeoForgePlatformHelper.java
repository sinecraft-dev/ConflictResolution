package com.sinecraft.conflictresolution.platform;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Options;
import net.minecraft.network.chat.Component;

public class NeoForgePlatformHelper implements IPlatformHelper {

    @Override
    public boolean hasConflictingModifier(KeyMapping first, KeyMapping second) {

        return first.hasKeyModifierConflict(second);
    }

    @Override
    public Component getKeyName(KeyMapping mapping) {

        return mapping.getDisplayName();
    }

    @Override
    public void setToDefault(Options options, KeyMapping mapping) {

        mapping.setToDefault();
    }
}
