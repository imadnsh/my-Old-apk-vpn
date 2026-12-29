package p000;

import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.onesignal.rnonesignalandroid.RNOneSignal;

/* renamed from: bB1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C10253bB1 extends AbstractC0515Hm {
    @Override // p000.AbstractC0515Hm
    public final NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        if (str.equals("OneSignal")) {
            return new RNOneSignal(reactApplicationContext);
        }
        return null;
    }

    @Override // p000.AbstractC0515Hm
    public final InterfaceC14003yA1 getReactModuleInfoProvider() {
        return new C10090aB1(this);
    }
}
