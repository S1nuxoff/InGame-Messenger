package com.sinuxoff.ingamemessenger.mixin;

import net.minecraft.client.renderer.PostChain;
import org.spongepowered.asm.mixin.Mixin;

/** Before 1.20.5: the blur's passes, to set their radius (the game has no blur behind menus there). */
@Mixin(PostChain.class)
public interface PostChainAccessor {
    //? if <1.20.5 {
    /*@org.spongepowered.asm.mixin.gen.Accessor("passes")
    java.util.List<net.minecraft.client.renderer.PostPass> ingamemessenger$passes();
    *///?}
}
