package dev.pieman.mixins;

import dev.pieman.util.ScreenUtil;
import net.minecraft.client.Options;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.client.gui.screens.options.VideoSettingsScreen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.function.Supplier;

/**
 * Restores the vanilla "Video Settings" button on the options screen.
 *
 * <p>Sodium replaces the supplier of this button, so the redirect below ignores
 * the supplied screen factory for the video entry and creates the vanilla
 * {@link VideoSettingsScreen} directly. The redirect is attached to
 * {@code openScreenButton}, which is shared by Minecraft 26.1 through 26.3,
 * instead of a version-specific lambda method.</p>
 */
@Mixin(OptionsScreen.class)
public abstract class MixinOptionsScreen extends Screen {
    @Shadow
    @Final
    private Options options;

    protected MixinOptionsScreen(Component title) {
        super(title);
    }

    @Shadow
    private Button openScreenButton(Component title, Supplier<Screen> screenSupplier) {
        throw new AssertionError();
    }

    @Redirect(
            method = "init",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/screens/options/OptionsScreen;openScreenButton(Lnet/minecraft/network/chat/Component;Ljava/util/function/Supplier;)Lnet/minecraft/client/gui/components/Button;"
            )
    )
    private Button bsvsbn$openVanillaVideoSettings(OptionsScreen screen, Component title, Supplier<Screen> screenSupplier) {
        Component videoTitle = Component.translatable("options.video");
        if (title.getString().equals(videoTitle.getString())) {
            return Button.builder(title, button -> ScreenUtil.setScreen(this.minecraft,
                    new VideoSettingsScreen(this, this.minecraft, this.options))).build();
        }

        return this.openScreenButton(title, screenSupplier);
    }
}
