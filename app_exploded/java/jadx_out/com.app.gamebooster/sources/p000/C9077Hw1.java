package p000;

import com.facebook.react.bridge.JavaScriptModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.swmansion.reanimated.NodesManager;
import com.swmansion.reanimated.ReanimatedModule;

/* renamed from: Hw1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9077Hw1 implements InterfaceC12274ne1 {

    /* renamed from: a */
    public final ReactApplicationContext f6092a;

    /* renamed from: b */
    public final C13316ty2 f6093b = new C13316ty2();

    public C9077Hw1(ReactApplicationContext reactApplicationContext) {
        this.f6092a = reactApplicationContext;
    }

    /* renamed from: a */
    public final void m3376a(String str, WritableMap writableMap) {
        JavaScriptModule jSModule = this.f6092a.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class);
        AbstractC10379bz0.m10864p(jSModule, "getJSModule(...)");
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) jSModule).emit(str, writableMap);
    }

    /* renamed from: b */
    public final void m3377b(AbstractC10552d20 abstractC10552d20) {
        NodesManager nodesManager;
        C13316ty2 c13316ty2 = this.f6093b;
        if (((ReanimatedModule) c13316ty2.f58126a) == null) {
            c13316ty2.f58126a = (ReanimatedModule) this.f6092a.getNativeModule(ReanimatedModule.class);
        }
        ReanimatedModule reanimatedModule = (ReanimatedModule) c13316ty2.f58126a;
        if (reanimatedModule == null || (nodesManager = reanimatedModule.getNodesManager()) == null) {
            return;
        }
        nodesManager.onEventDispatch(abstractC10552d20);
    }
}
