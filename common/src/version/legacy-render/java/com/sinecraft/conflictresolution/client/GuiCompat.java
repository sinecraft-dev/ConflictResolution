package com.sinecraft.conflictresolution.client;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;

public final class GuiCompat {

    private GuiCompat() {

    }

    public static void extractRenderState(AbstractWidget widget, GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {

        widget.extractRenderState(graphics, mouseX, mouseY, partialTick);
    }
}
