package com.blackmoss.fullscreenrecipebrowse;

import com.blackmoss.fullscreenrecipebrowse.client.screen.FullScreenBrowseScreen;
import com.blackmoss.fullscreenrecipebrowse.client.screen.FullScreenGuiProperties;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NonNull;

@JeiPlugin
public final class JeiRuntimeHolder implements IModPlugin {
    @Override
    public @NonNull Identifier getPluginUid() {
        return FullScreenRecipeBrowse.identifier("jei_runtime_holder");
    }

    @Override
    public void registerGuiHandlers(@NonNull IGuiHandlerRegistration registration) {
        registration.addGuiScreenHandler(
                FullScreenBrowseScreen.class,
                screen -> new FullScreenGuiProperties(FullScreenBrowseScreen.class, screen.width, screen.height));
    }
}
