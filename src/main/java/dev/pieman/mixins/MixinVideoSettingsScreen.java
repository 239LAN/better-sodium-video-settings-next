package dev.pieman.mixins;

import dev.pieman.util.ScreenUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.OptionsSubScreen;
import net.minecraft.client.gui.screens.options.VideoSettingsScreen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

/**
 * Adds a "Sodium Video Settings" button to the vanilla video settings screen.
 *
 * <p>Sodium's screen is opened reflectively through
 * {@code net.caffeinemc.mods.sodium.client.gui.VideoSettingsScreen#createScreen},
 * which keeps this mod working without a compile-time Sodium dependency and
 * still lets Reese's Sodium Options take over when it is installed.</p>
 */
@Mixin(VideoSettingsScreen.class)
public abstract class MixinVideoSettingsScreen extends OptionsSubScreen {
    protected MixinVideoSettingsScreen(Screen lastScreen, Minecraft minecraft, Options options) {
        super(lastScreen, options, Component.translatable("options.videoTitle"));
    }

    @Override
    protected void addFooter() {
        LinearLayout row = this.layout.addToFooter(LinearLayout.horizontal().spacing(8));
        row.addChild(Button.builder(Component.translatable("text.bsvsbn.sodiumvideosettings"),
                button -> this.bsvsbn$openSodiumVideoSettings()).width(150).build());
        row.addChild(Button.builder(CommonComponents.GUI_DONE,
                button -> this.onClose()).width(150).build());
    }

    @Unique
    private void bsvsbn$openSodiumVideoSettings() {
        Screen screen = this.bsvsbn$createSodiumScreen();
        if (screen != null) {
            ScreenUtil.setScreen(this.minecraft, screen);
        }
    }

    @Unique
    private Screen bsvsbn$createSodiumScreen() {
        try {
            Class<?> sodiumVideoSettings = Class.forName("net.caffeinemc.mods.sodium.client.gui.VideoSettingsScreen");
            return (Screen) sodiumVideoSettings.getMethod("createScreen", Screen.class).invoke(null, this);
        } catch (ReflectiveOperationException | LinkageError e) {
            LoggerFactory.getLogger("bsvsbn").error("Failed to open Sodium's video settings screen", e);
            return null;
        }
    }
}
