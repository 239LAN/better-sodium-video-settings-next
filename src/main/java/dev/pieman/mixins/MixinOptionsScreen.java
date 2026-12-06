package dev.pieman.mixins;

import net.minecraft.client.Options;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.client.gui.screens.options.VideoSettingsScreen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Dynamic;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Restores the vanilla "Video Settings" button on the options screen.
 *
 * <p>Sodium 0.9 installs its own handler on the same button by injecting into
 * {@code OptionsScreen#lambda$init$2}. Mixin applies the lowest-priority
 * injector first, so this mixin uses {@code -5000} to cancel the lambda before
 * Sodium's handler can replace the screen.</p>
 */
@Mixin(value = OptionsScreen.class, priority = -5000)
public abstract class MixinOptionsScreen extends Screen {
    @Shadow
    @Final
    private Options options;

    protected MixinOptionsScreen(Component title) {
        super(title);
    }

    @Dynamic
    @Inject(method = "lambda$init$2", at = @At("HEAD"), cancellable = true)
    private void bsvsbn$openVanillaVideoSettings(CallbackInfoReturnable<Screen> cir) {
        cir.setReturnValue(new VideoSettingsScreen(this, this.minecraft, this.options));
    }
}
