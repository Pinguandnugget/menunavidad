package com.salvandonavidad.client;

import com.salvandonavidad.SalvandoNavidad;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class BotonNavidad extends AbstractButton {
    private static final ResourceLocation TEXTURA =
            new ResourceLocation(SalvandoNavidad.ID, "textures/boton.png");
    private final Runnable accion;

    private float brillo;

    public BotonNavidad(int x, int y, String texto, Runnable accion) {
        super(x, y, 200, 24, Component.literal(texto));
        this.accion = accion;
    }

    @Override
    public void onPress() {
        accion.run();
    }

    @Override
    protected void renderWidget(GuiGraphics g, int mouseX, int mouseY, float partial) {
        boolean encima = isHoveredOrFocused();
        brillo += ((encima ? 1.0F : 0.0F) - brillo) * 0.25F; // crece suavemente

        float escala = 1.0F + 0.04F * brillo;
        g.pose().pushPose();
        g.pose().translate(getX() + width / 2.0F, getY() + height / 2.0F, 0);
        g.pose().scale(escala, escala, 1);
        RenderSystem.enableBlend();
        g.blit(TEXTURA, -width / 2, -height / 2 - 5, 0, encima ? 30 : 0, width, 30, 200, 60);
        g.drawCenteredString(Minecraft.getInstance().font, getMessage(), 0, -3,
                encima ? 0xFFFFA0 : 0xFFFFFF);
        g.pose().popPose();
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput salida) {
        defaultButtonNarrationText(salida);
    }
}
