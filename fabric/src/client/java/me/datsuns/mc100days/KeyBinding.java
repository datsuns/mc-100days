package me.datsuns.mc100days;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;

public class KeyBinding {
    static KeyMapping Debug = new KeyMapping("key.mc100days.visible", InputConstants.KEY_COMMA, KeyMapping.Category.MISC);

    public static void initialize() {
        KeyMappingHelper.registerKeyMapping(Debug);
    }

    public static boolean debug() {
        return Debug.consumeClick();
    }
}
