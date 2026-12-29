package p000;

import android.app.Activity;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.runtime.ReactHostImpl;
import java.lang.ref.WeakReference;

/* renamed from: Wz1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9893Wz1 implements InterfaceC11392iA1 {

    /* renamed from: a */
    public final ReactHostImpl f17344a;

    public C9893Wz1(ReactHostImpl reactHostImpl) {
        this.f17344a = reactHostImpl;
    }

    /* renamed from: a */
    public final Activity m8097a() {
        WeakReference weakReference = (WeakReference) this.f17344a.f26817o.get();
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }

    /* renamed from: b */
    public final void m8098b() {
        DeviceEventManagerModule.RCTDeviceEventEmitter rCTDeviceEventEmitter;
        ReactContext m16219b = this.f17344a.m16219b();
        if (m16219b == null || (rCTDeviceEventEmitter = (DeviceEventManagerModule.RCTDeviceEventEmitter) m16219b.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)) == null) {
            return;
        }
        rCTDeviceEventEmitter.emit("toggleElementInspector", null);
    }
}
