package com.blackmoss.fullscreenrecipebrowse.client;

import com.blackmoss.fullscreenrecipebrowse.FullScreenRecipeBrowse;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(value = FullScreenRecipeBrowse.MODID, dist = Dist.CLIENT)
public final class FullScreenRecipeBrowseClient {
    public FullScreenRecipeBrowseClient(IEventBus modEventBus) {
        modEventBus.addListener(FullScreenBrowseKeyBindings::register);
    }
}
