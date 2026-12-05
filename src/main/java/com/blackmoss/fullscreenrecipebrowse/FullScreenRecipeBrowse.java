package com.blackmoss.fullscreenrecipebrowse;

import com.mojang.logging.LogUtils;
import net.minecraft.resources.Identifier;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(FullScreenRecipeBrowse.MODID)
public class FullScreenRecipeBrowse {
    public static final String MODID = "fullscreenrecipebrowse";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static Identifier identifier(String path) {
        return Identifier.fromNamespaceAndPath(MODID, path);
    }
}
