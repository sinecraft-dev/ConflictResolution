package com.sinecraft.conflictresolution.mixin;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.options.controls.KeyBindsList;
import net.minecraft.client.gui.screens.options.controls.KeyBindsScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(KeyBindsScreen.class)
public interface AccessKeyBindsScreen {

    @Accessor("keyBindsList")
    KeyBindsList conflictresolution$getKeyBindsList();

    @Accessor("keyBindsList")
    void conflictresolution$setKeyBindsList(KeyBindsList keyBindsList);

    @Accessor("resetButton")
    void conflictresolution$setResetButton(Button resetButton);
}
