package com.sinecraft.conflictresolution.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.sinecraft.conflictresolution.ConflictResolutionConstants;
import com.sinecraft.conflictresolution.client.ConflictResolutionScreen;
import com.sinecraft.conflictresolution.client.ScreenCompat;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.client.gui.screens.options.controls.KeyBindsScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyBindsScreen.class)
public class KeyBindsScreenMixin {

    @Inject(method = "addFooter", at = @At("TAIL"))
    private void conflictresolution$addConflictResolutionButton(CallbackInfo ci, @Local(ordinal = 0) LinearLayout bottomButtons) {

        KeyBindsScreen screen = (KeyBindsScreen) (Object) this;
        bottomButtons.addChild(Button.builder(ConflictResolutionConstants.COMPONENT_BUTTON, _ -> {
            Minecraft minecraft = Minecraft.getInstance();
            ScreenCompat.setScreen(minecraft, new ConflictResolutionScreen(screen, minecraft.options));
        }).width(100).build());
    }
}
