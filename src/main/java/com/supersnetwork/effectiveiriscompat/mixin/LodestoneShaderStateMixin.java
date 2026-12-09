package com.supersnetwork.effectiveiriscompat.mixin;

import com.supersnetwork.effectiveiriscompat.ShaderPipelineState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "team.lodestar.lodestone.helpers.ShadersHelper$LoadedOnly", remap = false)
public abstract class LodestoneShaderStateMixin {
    @Inject(method = "isShadersEnabled()Z", at = @At("HEAD"), cancellable = true, remap = false, require = 1)
    private static void eic$useActualPipeline(CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(ShaderPipelineState.isShaderPackInUse());
    }
}
