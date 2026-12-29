package p000;

import android.util.Log;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import io.sentry.android.core.AbstractC6925S;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class O81 extends AbstractC0515Hm {
    static {
        if (AbstractC14007yB2.f60964h) {
            return;
        }
        try {
            Log.i("NitroMmkvOnLoad", "Loading NitroMmkv C++ library...");
            System.loadLibrary("NitroMmkv");
            Log.i("NitroMmkvOnLoad", "Successfully loaded NitroMmkv C++ library!");
            AbstractC14007yB2.f60964h = true;
        } catch (Error e) {
            AbstractC6925S.m30752i("NitroMmkvOnLoad", "Failed to load NitroMmkv C++ library! Is it properly installed and linked? Is the name correct? (see `CMakeLists.txt`, at `add_library(...)`)", e);
            throw e;
        }
    }

    @Override // p000.AbstractC0515Hm
    public final NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        return null;
    }

    @Override // p000.AbstractC0515Hm
    public final InterfaceC14003yA1 getReactModuleInfoProvider() {
        return new C0177Cg(6);
    }
}
