package com.sinecraft.conflictresolution.platform;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Options;
import net.minecraft.network.chat.Component;

public interface IPlatformHelper {

    default boolean hasConflictingModifier(KeyMapping first, KeyMapping second) {

        return false;
    }

    default Component getKeyName(KeyMapping mapping) {

        return Component.translatable(mapping.getName());
    }

    default void setToDefault(Options options, KeyMapping mapping) {

        mapping.setKey(mapping.getDefaultKey());
    }
}
