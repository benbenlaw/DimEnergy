package com.benbenlaw.dimenergy.screen;

import com.benbenlaw.dimenergy.DimEnergy;
import edivad.dimstorage.client.screen.pattern.FrequencyScreen;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;


public class ScreenDimEnergy extends FrequencyScreen<DimEnergyMenu> {

    private static final Identifier DIMENERGY_GUI =
            DimEnergy.identifier("textures/gui/dimenergy.png");

    private static final Identifier ENERGY_BAR =
            DimEnergy.identifier("energy_bar");

    public ScreenDimEnergy(DimEnergyMenu container, Inventory inventory, Component text) {
        super(container, container.owner, inventory, text, DIMENERGY_GUI, container.isOpen);
    }

    @Override
    protected void init() {
        super.init();
        this.drawSettings(this.drawSettings);
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor guiGraphics) {
        super.extractBackground(guiGraphics);

        int x = (width - imageWidth) / 2;
        int y = (height - imageHeight) / 2;

        guiGraphics.blit(GuiPipeline.TEXTURED, DIMENERGY_GUI,
                x, y, 0, 0, imageWidth, imageHeight, 256, 256);

        int currentEnergy = Math.toIntExact(menu.owner.energyState.clientEnergy);
        int maxEnergy = menu.owner.getStorage().getCapacityAsInt();

        int barHeight = 60;
        int filled = (int)((currentEnergy / (float) maxEnergy) * barHeight);
        int topOffset = barHeight - filled;

        guiGraphics.blitSprite(
                GuiPipeline.TEXTURED,
                ENERGY_BAR,
                16, barHeight,
                0, topOffset,
                x + 11,
                y + 21 + topOffset,
                16,
                filled
        );

        boolean locked = menu.owner.isLocked();
        long in = menu.owner.getStorage().getAmountAsLong();
        long out = locked ? in : 0;
        //guiGraphics.text(this.font, Component.literal("IN: " + in + " FE"), x + 50, y + 35, -13421773, false);
        //guiGraphics.text(this.font, Component.literal("OUT: " + out + " FE"), x + 50, y + 45, -13421773, false);
        guiGraphics.text(this.font, Component.literal("Exporting: " + locked), x + 50, y + 35, -13421773, false);



   }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        super.extractRenderState(graphics);

        int x = (width - imageWidth) / 2;
        int y = (height - imageHeight) / 2;

        int barX = x + 11;
        int barY = y + 21;

        int currentEnergy = Math.toIntExact(menu.owner.energyState.clientEnergy);
        int maxEnergy = menu.owner.getStorage().getCapacityAsInt();

        int mouseX = graphics.mouseX();
        int mouseY = graphics.mouseY();

        if (mouseX >= barX && mouseX <= barX + 16 &&
                mouseY >= barY && mouseY <= barY + 60) {

            graphics.setTooltipForNextFrame(Component.literal(
                    "Energy: " + currentEnergy + " / " + maxEnergy + " FE"
            ), mouseX, mouseY);
        }
    }
}
