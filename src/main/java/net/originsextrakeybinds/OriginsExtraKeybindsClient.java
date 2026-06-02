package net.originsextrakeybinds;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public class OriginsExtraKeybindsClient implements ClientModInitializer {
    public static final String MOD_ID = "originsextrakeybinds";
    public static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(
            Identifier.fromNamespaceAndPath(MOD_ID, "category")
    );

    public static KeyMapping TERTIARY_ACTIVE;
    public static KeyMapping QUATERNARY_ACTIVE;
    public static KeyMapping QUINARY_ACTIVE;
    public static KeyMapping SENARY_ACTIVE;
    public static KeyMapping SEPTENARY_ACTIVE;
    public static KeyMapping OCTONARY_ACTIVE;
    public static KeyMapping NONARY_ACTIVE;
    public static KeyMapping DENARY_ACTIVE;

    @Override
    public void onInitializeClient() {
        TERTIARY_ACTIVE = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.originsextrakeybinds.tertiary_active",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_UNKNOWN,
                CATEGORY
        ));

        QUATERNARY_ACTIVE = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.originsextrakeybinds.quaternary_active",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_UNKNOWN,
                CATEGORY
        ));

        QUINARY_ACTIVE = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.originsextrakeybinds.quinary_active",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_UNKNOWN,
                CATEGORY
        ));

        SENARY_ACTIVE = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.originsextrakeybinds.senary_active",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_UNKNOWN,
                CATEGORY
        ));

        SEPTENARY_ACTIVE = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.originsextrakeybinds.septenary_active",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_UNKNOWN,
                CATEGORY
        ));

        OCTONARY_ACTIVE = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.originsextrakeybinds.octonary_active",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_UNKNOWN,
                CATEGORY
        ));

        NONARY_ACTIVE = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.originsextrakeybinds.nonary_active",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_UNKNOWN,
                CATEGORY
        ));

        DENARY_ACTIVE = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.originsextrakeybinds.denary_active",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_UNKNOWN,
                CATEGORY
        ));
    }
}
