package com.sinecraft.conflictresolution;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public final class ConflictResolutionConstants {

    private ConflictResolutionConstants() {

    }

    public static final MutableComponent COMPONENT_BUTTON = Component.translatable("conflictresolution.button");
    public static final MutableComponent COMPONENT_TITLE = Component.translatable("conflictresolution.title");
    public static final MutableComponent COMPONENT_DESCRIPTION = Component.translatable("conflictresolution.description");
    public static final MutableComponent COMPONENT_EMPTY = Component.translatable("conflictresolution.empty");
    public static final MutableComponent COMPONENT_EMPTY_HINT = Component.translatable("conflictresolution.emptyHint");
    public static final MutableComponent COMPONENT_CONTROLS_RESET = Component.translatable("controls.reset");
}
