package net.minecraft.client.gui.screens.options.controls;

public abstract class ConflictResolutionKeyBindsEntry extends KeyBindsList.Entry {

    @Override
    public void refreshEntry() {
        this.onRefreshEntry();
    }

    public abstract void onRefreshEntry();
}
