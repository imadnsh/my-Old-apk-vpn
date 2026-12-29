package expo.modules.adapters.react;

import com.facebook.react.bridge.BaseJavaModule;
import p000.E11;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class ModuleRegistryReadyNotifier extends BaseJavaModule {
    private E11 mModuleRegistry;

    public ModuleRegistryReadyNotifier(E11 e11) {
        this.mModuleRegistry = e11;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "ModuleRegistryReadyNotifier";
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void initialize() {
        E11 e11 = this.mModuleRegistry;
        synchronized (e11) {
            if (!e11.f3100c) {
                e11.m1720a();
                e11.f3100c = true;
            }
        }
    }
}
