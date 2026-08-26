package com.replaymod.compat.morehealth.mixin;

import com.nohero.morehealth.EventHandlers.PlayerHandler;
import com.replaymod.replay.ReplayModReplay;
import cpw.mods.fml.common.network.FMLNetworkEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(PlayerHandler.class)
public class MixinPlayerHandler {
    @Inject(method = "onServerStop", at = @At(value = "HEAD"), remap = false, cancellable = true)
    public void replaymodcompat$fixSaveAttempt(FMLNetworkEvent.ClientDisconnectionFromServerEvent event, CallbackInfo ci) {
        if (ReplayModReplay.instance.getReplayStatus()) {
            ci.cancel();
        }
    }
}
