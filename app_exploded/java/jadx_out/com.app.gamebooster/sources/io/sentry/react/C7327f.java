package io.sentry.react;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import io.sentry.EnumC7361t2;
import io.sentry.android.core.InterfaceC6899E0;
import io.sentry.util.InterfaceC7389e;

/* renamed from: io.sentry.react.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class C7327f implements InterfaceC7389e, InterfaceC6899E0 {

    /* renamed from: a */
    public final /* synthetic */ C7328g f49219a;

    @Override // io.sentry.android.core.InterfaceC6899E0
    /* renamed from: a */
    public void mo11148a() {
        C7328g c7328g = this.f49219a;
        c7328g.getClass();
        try {
            ReactApplicationContext reactApplicationContext = c7328g.f49225a;
            if (reactApplicationContext.hasActiveReactInstance()) {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) reactApplicationContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("rn_sentry_on_shake", null);
            }
        } catch (Throwable th) {
            C7328g.f49221r.mo30504f(EnumC7361t2.WARNING, "Failed to emit shake event.", th);
        }
    }

    @Override // io.sentry.util.InterfaceC7389e
    /* renamed from: e */
    public Object mo11152e() {
        return this.f49219a.f49236l;
    }
}
