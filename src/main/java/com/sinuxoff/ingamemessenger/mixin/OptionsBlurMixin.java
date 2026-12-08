package com.sinuxoff.ingamemessenger.mixin;

import net.minecraft.client.Options;
import org.spongepowered.asm.mixin.Mixin;

/** The blur behind the open chat and the mod's windows: the player's own strength for it, not the menus' one. */
@Mixin(Options.class)
public abstract class OptionsBlurMixin {
    //? if >=1.21 {
    @org.spongepowered.asm.mixin.injection.Inject(method = "getMenuBackgroundBlurriness", at = @org.spongepowered.asm.mixin.injection.At("HEAD"),
            cancellable = true)
    private void ingamemessenger$blur(org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable<Integer> cir) {
        int b = com.sinuxoff.ingamemessenger.client.ClientEvents.blurStrength();
        if (b >= 0) {
            cir.setReturnValue(b);
        }
    }
    //?}
}
