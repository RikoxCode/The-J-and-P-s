package net.rikoxcode.createsteampack.screen.custom;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class SteampackLoaderScreen extends AbstractContainerScreen<SteampackLoaderMenu> {
    public SteampackLoaderScreen(SteampackLoaderMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 176;
        this.imageHeight = 166;
        this.inventoryLabelY = 72;
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        int left = this.leftPos;
        int top = this.topPos;

        guiGraphics.fill(left, top, left + this.imageWidth, top + this.imageHeight, 0xFF2F3136);
        guiGraphics.fill(left + 7, top + 17, left + 169, top + 68, 0xFF1E1F22);
        guiGraphics.fill(left + 7, top + 52, left + 169, top + 60, 0xFF3B3D42);

        int progress = this.menu.getScaledProgress(160);
        guiGraphics.fill(left + 8, top + 53, left + 8 + progress, top + 59, 0xFF83D1F5);
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(guiGraphics, mouseX, mouseY, partialTick);
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        this.renderTooltip(guiGraphics, mouseX, mouseY);
    }

    @Override
    protected void renderLabels(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        guiGraphics.drawString(this.font, this.title, 8, 6, 0xFFFFFF, false);
        guiGraphics.drawString(this.font, this.playerInventoryTitle, 8, this.inventoryLabelY, 0xFFFFFF, false);
        guiGraphics.drawString(this.font, Component.translatable("screen.createsteampack.steampack_loader.water", this.menu.getWaterMb()), 8, 20, 0x9AD1FF, false);
        guiGraphics.drawString(this.font, Component.translatable("screen.createsteampack.steampack_loader.lava", this.menu.getLavaMb()), 8, 31, 0xFF9F5E, false);
        guiGraphics.drawString(this.font, Component.translatable("screen.createsteampack.steampack_loader.su", this.menu.getSuProgress(), this.menu.getSuPerRefill()), 8, 42, 0xD5D8E0, false);
    }
}

