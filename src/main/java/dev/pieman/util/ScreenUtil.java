package dev.pieman.util;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;

import java.lang.reflect.InvocationTargetException;

/**
 * Compatibility helper for changing the active screen.
 *
 * <p>Minecraft 26.1 exposes {@code Minecraft#setScreen}, while 26.2 and 26.3
 * expose {@code Gui#setScreen} instead. Both methods have the same effect; the
 * helper selects the one available at runtime so a single build can support
 * all three versions.</p>
 */
public final class ScreenUtil {
    private ScreenUtil() {
    }

    public static void setScreen(Minecraft minecraft, Screen screen) {
        try {
            minecraft.gui.getClass().getMethod("setScreen", Screen.class).invoke(minecraft.gui, screen);
            return;
        } catch (NoSuchMethodException ignored) {
            // Minecraft 26.1 does not expose Gui#setScreen; fall through.
        } catch (InvocationTargetException e) {
            throw new IllegalStateException("Failed to change screen", e.getCause());
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Failed to change screen", e);
        }

        try {
            Minecraft.class.getMethod("setScreen", Screen.class).invoke(minecraft, screen);
        } catch (InvocationTargetException e) {
            throw new IllegalStateException("Failed to change screen", e.getCause());
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Failed to change screen", e);
        }
    }
}
