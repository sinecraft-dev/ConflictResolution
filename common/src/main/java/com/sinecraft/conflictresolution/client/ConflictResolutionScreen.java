package com.sinecraft.conflictresolution.client;

import com.sinecraft.conflictresolution.ConflictResolutionConstants;
import com.sinecraft.conflictresolution.mixin.AccessKeyBindsScreen;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Options;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.FocusableTextWidget;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.controls.KeyBindsScreen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

public class ConflictResolutionScreen extends KeyBindsScreen {

    private ConflictResolutionList conflictList;

    public ConflictResolutionScreen(Screen lastScreen, Options options) {

        super(lastScreen, options);
        // Older versions touch the private reset button from extractRenderState; keep it non-null even though we do not add it.
        ((AccessKeyBindsScreen) this).conflictresolution$setResetButton(Button.builder(Component.empty(), _ -> {
        }).build());
        this.layout.setHeaderHeight(54);
        this.layout.setFooterHeight(44);
    }

    @Override
    protected void addTitle() {

        LinearLayout header = this.layout.addToHeader(LinearLayout.vertical().spacing(2),
                settings -> settings.paddingVertical(6));
        header.addChild(new StringWidget(getTitle(), this.font), settings -> settings.alignHorizontallyCenter());
        Component descriptionText = ConflictResolutionConstants.COMPONENT_DESCRIPTION.copy()
                .withStyle(ChatFormatting.GRAY);
        FocusableTextWidget description = FocusableTextWidget.builder(descriptionText, this.font, 0)
                .maxWidth(Math.max(100, Math.min(420, this.width - 16)))
                .alwaysShowBorder(false)
                .backgroundFill(FocusableTextWidget.BackgroundFill.NEVER)
                .build();
        description.active = false;
        header.addChild(description, settings -> settings.alignHorizontallyCenter());
    }

    @Override
    protected void addContents() {

        this.conflictList = new ConflictResolutionList(this, this.minecraft);
        ((AccessKeyBindsScreen) this).conflictresolution$setKeyBindsList(this.conflictList);
        this.layout.addToContents(this.conflictList);
    }

    @Override
    protected void addFooter() {

        this.layout.addToFooter(Button.builder(CommonComponents.GUI_BACK, _ -> this.onClose()).width(200).build());
    }

    public void updateResetAllButton() {

    }

    @Override
    public Component getTitle() {

        return ConflictResolutionConstants.COMPONENT_TITLE;
    }
}
