package com.supersnetwork.effectiveiriscompat;

import net.irisshaders.iris.api.v0.IrisApi;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ShaderPipelineStateTest {
    private static void check(boolean enabled, boolean active) {
        IrisApi.Mock.enabled = enabled;
        IrisApi.Mock.active = active;
        assertEquals("Incorrect render path", active, ShaderPipelineState.isShaderPackInUse());
    }

    @Test
    public void followsActivePipelineAcrossTransitions() {
        check(false, false);
        check(true, false);
        check(true, true);
        check(false, true);
        check(true, false);
        check(false, false);
    }
}
