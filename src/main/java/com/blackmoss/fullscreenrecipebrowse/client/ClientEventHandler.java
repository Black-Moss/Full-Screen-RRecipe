package com.blackmoss.fullscreenrecipebrowse.client;

import com.blackmoss.fullscreenrecipebrowse.FullScreenRecipeBrowse;
import com.blackmoss.fullscreenrecipebrowse.client.screen.FullScreenBrowseScreen;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;

@EventBusSubscriber(modid = FullScreenRecipeBrowse.MODID, value = Dist.CLIENT)
public final class ClientEventHandler {
    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft minecraft = Minecraft.getInstance();
        if (!FullScreenBrowseKeyBindings.OPEN_BROWSER.consumeClick()) {
            return;
        }
        if (minecraft.screen != null) {
            return;
        }
        minecraft.setScreen(new FullScreenBrowseScreen());
    }
}
