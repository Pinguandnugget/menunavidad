package com.salvandonavidad.client;

import com.salvandonavidad.SalvandoNavidad;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = SalvandoNavidad.ID, value = Dist.CLIENT)
public class Eventos {
    /** Cambia el menu principal (y la lista de servidores) por el navideño. */
    @SubscribeEvent
    public static void alAbrir(ScreenEvent.Opening e) {
        if (e.getScreen() instanceof TitleScreen || e.getScreen() instanceof JoinMultiplayerScreen) {
            e.setNewScreen(new MenuNavidad());
        }
    }
}
