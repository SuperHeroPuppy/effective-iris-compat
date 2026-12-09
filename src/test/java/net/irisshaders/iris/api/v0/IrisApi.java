package net.irisshaders.iris.api.v0;

public interface IrisApi {
    static IrisApi getInstance() {
        return Mock.INSTANCE;
    }

    IrisApiConfig getConfig();
    boolean isShaderPackInUse();

    class Mock implements IrisApi {
        static final Mock INSTANCE = new Mock();
        public static boolean enabled, active;

        public IrisApiConfig getConfig() {
            return () -> enabled;
        }

        public boolean isShaderPackInUse() {
            return active;
        }
    }
}
