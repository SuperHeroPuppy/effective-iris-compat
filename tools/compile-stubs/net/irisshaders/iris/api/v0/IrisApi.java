package net.irisshaders.iris.api.v0;

/** Compile-only declarations matching the Iris 1.7.6 API. Never packaged. */
public interface IrisApi {
    static IrisApi getInstance() { throw new UnsupportedOperationException("Compile-only Iris API"); }
    IrisApiConfig getConfig();
    boolean isShaderPackInUse();
}
