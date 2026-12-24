package com.salvandonavidad.client;

import com.salvandonavidad.SalvandoNavidad;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.OptionsScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.CubeMap;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import java.io.InputStream;
import java.util.Properties;

public class MenuNavidad extends Screen {
    private final CubeMap panorama = new CubeMap(
            new ResourceLocation(SalvandoNavidad.ID, "textures/panorama/panorama"));
    private static final ResourceLocation TITULO =
            new ResourceLocation(SalvandoNavidad.ID, "textures/titulo.png");

    public MenuNavidad() {
        super(Component.literal("Salvando la Navidad"));
    }

    /** La IP va dentro del mod: src/main/resources/servidor.properties */
    private static String ip() {
        Properties p = new Properties();
        try (InputStream in = MenuNavidad.class.getResourceAsStream("/servidor.properties")) {
            if (in != null) p.load(in);
        } catch (Exception ignored) {
        }
        return p.getProperty("ip", "localhost:25565").trim();
    }

    @Override
    protected void init() {
        int x = width / 2 - 100;
        int y = height / 2 + 12;
        addRenderableWidget(new BotonNavidad(x, y, "Jugar", () -> {
            String ip = ip();
            ConnectScreen.startConnecting(this, minecraft, ServerAddress.parseString(ip),
                    new ServerData("Salvando la Navidad", ip, false), false);
        }));
        addRenderableWidget(new BotonNavidad(x, y + 32, "Opciones",
                () -> minecraft.setScreen(new OptionsScreen(this, minecraft.options))));
        addRenderableWidget(new BotonNavidad(x, y + 64, "Salir", () -> minecraft.stop()));
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partial) {
        // Panorama 3D que gira, como el menu de Minecraft
        // La camara se balancea para no perder de vista la casa de Santa
        float giro = (float) Math.sin(System.currentTimeMillis() / 14000.0) * 18.0F;
        panorama.render(minecraft, 6.0F, giro, 1.0F);
        g.fillGradient(0, 0, width, height / 3, 0x66000820, 0x00000820);

        // Nieve cayendo
        long t = System.currentTimeMillis();
        for (int i = 0; i < 60; i++) {
            float velocidad = 8 + i % 5 * 3;
            int y = (int) ((i * 47 + t / 1000.0 * velocidad) % height);
            int x = (int) Math.floorMod((long) (i * 83 + Math.sin(t / 900.0 + i) * 8), (long) width);
            int tam = i % 7 == 0 ? 2 : 1;
            g.fill(x, y, x + tam, y + tam, 0xAAFFFFFF);
        }

        // Titulo flotando
        RenderSystem.enableBlend();
        int tw = Math.min(280, width - 20);
        int th = tw * 224 / 1280;
        int ty = Math.max(4, height / 14) + (int) Math.round(Math.sin(t / 500.0) * 3);
        g.blit(TITULO, (width - tw) / 2, ty, tw, th, 0, 0, 1280, 224, 1280, 224);

        super.render(g, mouseX, mouseY, partial);
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return false;
    }
}
