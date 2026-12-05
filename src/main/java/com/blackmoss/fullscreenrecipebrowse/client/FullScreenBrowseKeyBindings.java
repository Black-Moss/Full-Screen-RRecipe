package com.blackmoss.fullscreenrecipebrowse.client;

import com.blackmoss.fullscreenrecipebrowse.FullScreenRecipeBrowse;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.settings.KeyConflictContext;
import net.neoforged.neoforge.client.settings.KeyModifier;
import org.lwjgl.glfw.GLFW;

public final class FullScreenBrowseKeyBindings {
    public static final KeyMapping.Category CATEGORY =
            new KeyMapping.Category(
                    FullScreenRecipeBrowse.identifier(FullScreenRecipeBrowse.MODID));

    public static final KeyMapping OPEN_BROWSER =
            new KeyMapping(
                    "key.fullscreenrecipebrowse.open_browser",
                    KeyConflictContext.IN_GAME,
                    KeyModifier.SHIFT,
                    InputConstants.Type.KEYSYM,
                    GLFW.GLFW_KEY_J,
                    CATEGORY);

    public static void register(RegisterKeyMappingsEvent event) {
        event.registerCategory(CATEGORY);
        event.register(OPEN_BROWSER);
    }
}
