package io.sentry.react;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.android.core.C6926T;
import java.lang.ref.WeakReference;
import p000.AbstractC9327Mm1;

/* renamed from: io.sentry.react.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7322b implements ILogger {

    /* renamed from: a */
    public final C6926T f49214a = new C6926T(NativeRNSentrySpec.NAME);

    /* renamed from: b */
    public WeakReference f49215b;

    /* renamed from: a */
    public final void m31233a(EnumC7361t2 enumC7361t2, String str) {
        WeakReference weakReference = this.f49215b;
        ReactApplicationContext reactApplicationContext = weakReference != null ? (ReactApplicationContext) weakReference.get() : null;
        if (reactApplicationContext == null || !reactApplicationContext.hasActiveReactInstance()) {
            return;
        }
        try {
            WritableMap createMap = Arguments.createMap();
            createMap.putString("level", enumC7361t2.name().toLowerCase());
            createMap.putString("component", "Sentry");
            createMap.putString("message", str);
            ((DeviceEventManagerModule.RCTDeviceEventEmitter) reactApplicationContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("SentryNativeLog", createMap);
        } catch (Exception e) {
            this.f49214a.mo30505i(EnumC7361t2.DEBUG, "Failed to forward log to JS: " + e.getMessage(), new Object[0]);
        }
    }

    @Override // io.sentry.ILogger
    /* renamed from: d */
    public final void mo30503d(EnumC7361t2 enumC7361t2, Throwable th, String str, Object... objArr) {
        this.f49214a.mo30503d(enumC7361t2, th, str, objArr);
        if (objArr.length != 0) {
            str = String.format(str, objArr);
        }
        StringBuilder m4816w = AbstractC9327Mm1.m4816w(str, ": ");
        m4816w.append(th.getMessage());
        m31233a(enumC7361t2, m4816w.toString());
    }

    @Override // io.sentry.ILogger
    /* renamed from: f */
    public final void mo30504f(EnumC7361t2 enumC7361t2, String str, Throwable th) {
        this.f49214a.mo30504f(enumC7361t2, str, th);
        if (th != null) {
            StringBuilder m4816w = AbstractC9327Mm1.m4816w(str, ": ");
            m4816w.append(th.getMessage());
            str = m4816w.toString();
        }
        m31233a(enumC7361t2, str);
    }

    @Override // io.sentry.ILogger
    /* renamed from: i */
    public final void mo30505i(EnumC7361t2 enumC7361t2, String str, Object... objArr) {
        this.f49214a.mo30505i(enumC7361t2, str, objArr);
        if (objArr.length != 0) {
            str = String.format(str, objArr);
        }
        m31233a(enumC7361t2, str);
    }

    @Override // io.sentry.ILogger
    /* renamed from: k */
    public final boolean mo30506k(EnumC7361t2 enumC7361t2) {
        this.f49214a.getClass();
        return true;
    }
}
