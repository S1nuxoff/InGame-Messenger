package com.sinuxoff.ingamemessenger.hooks;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import com.sinuxoff.ingamemessenger.client.ClientEvents;

/**
 * Forge 1.21.8+ draws the hotbar and what sits on it (health, food, experience...) as its own stack of layers,
 * calling each part directly: the whole stack is skipped while the chat is open. Not there on Fabric and older Forge.
 */
@Pseudo
@Mixin(targets = "net.minecraftforge.client.gui.overlay.ForgeLayeredDraw", remap = false)
public abstract class ForgeLayersMixin {
    @Shadow
    public abstract net.minecraft.resources.Identifier getName();

    @Inject(method = {"render", "extract"}, at = @At("HEAD"), cancellable = true, require = 0)
    private void ingamemessenger$hotbar(CallbackInfo ci) {
        if (ClientEvents.hideHotbar() && "minecraft:hotbar".equals(String.valueOf(getName()))) {
            ci.cancel();
        }
    }
}
