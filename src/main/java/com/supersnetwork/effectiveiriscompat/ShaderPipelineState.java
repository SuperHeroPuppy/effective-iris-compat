package com.supersnetwork.effectiveiriscompat;

import net.irisshaders.iris.api.v0.IrisApi;

/** Lodestone must choose render stages according to the current pipeline, not the user's toggle. */
public final class ShaderPipelineState {
    private static int lastState = -1;
    private ShaderPipelineState() {}
    public static boolean isShaderPackInUse() {
        IrisApi api = IrisApi.getInstance();
        boolean enabled = api.getConfig().areShadersEnabled();
        boolean active = api.isShaderPackInUse();
        int state = (enabled ? 2 : 0) | (active ? 1 : 0);
        if (state != lastState) {
            lastState = state;
            System.getLogger("Effective Iris Compat").log(System.Logger.Level.INFO,
                "[Effective Iris Compat 1.0.0] Iris toggle=" + enabled + ", shader pipeline active=" + active
                + "; Lodestone render path=" + (active ? "shader" : "vanilla"));
        }
        return active;
    }
}
