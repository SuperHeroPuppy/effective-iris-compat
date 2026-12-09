package org.spongepowered.asm.mixin.injection.callback;

public class CallbackInfoReturnable<R> {
    public void setReturnValue(R value) {
        throw new UnsupportedOperationException("compile only");
    }
}
