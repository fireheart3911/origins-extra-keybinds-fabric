package net.originsextrakeybinds;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class OriginsExtraKeybindsClient implements ClientModInitializer {
    public static final String MOD_ID = "originsextrakeybinds";
    public static final String CATEGORY = "category.originsextrakeybinds";

    public static KeyBinding TERTIARY_ACTIVE;
    public static KeyBinding QUATERNARY_ACTIVE;
    public static KeyBinding QUINARY_ACTIVE;
    public static KeyBinding SENARY_ACTIVE;
    public static KeyBinding SEPTENARY_ACTIVE;
    public static KeyBinding OCTONARY_ACTIVE;
    public static KeyBinding NONARY_ACTIVE;
    public static KeyBinding DENARY_ACTIVE;

    @Override
    public void onInitializeClient() {
        TERTIARY_ACTIVE = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.originsextrakeybinds.tertiary_active",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_UNKNOWN,
                CATEGORY
        ));

        QUATERNARY_ACTIVE = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.originsextrakeybinds.quaternary_active",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_UNKNOWN,
                CATEGORY
        ));

        QUINARY_ACTIVE = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.originsextrakeybinds.quinary_active",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_UNKNOWN,
                CATEGORY
        ));

        SENARY_ACTIVE = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.originsextrakeybinds.senary_active",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_UNKNOWN,
                CATEGORY
        ));

        SEPTENARY_ACTIVE = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.originsextrakeybinds.septenary_active",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_UNKNOWN,
                CATEGORY
        ));

        OCTONARY_ACTIVE = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.originsextrakeybinds.octonary_active",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_UNKNOWN,
                CATEGORY
        ));

        NONARY_ACTIVE = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.originsextrakeybinds.nonary_active",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_UNKNOWN,
                CATEGORY
        ));

        DENARY_ACTIVE = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.originsextrakeybinds.denary_active",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_UNKNOWN,
                CATEGORY
        ));
    }
}
