package io.sentry.protocol;

import com.applovin.sdk.AppLovinEventParameters;
import com.google.android.gms.common.Scopes;
import io.sentry.AbstractC7162e;
import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import io.sentry.util.AbstractC7386b;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.protocol.I */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7279I implements InterfaceC6831M0 {

    /* renamed from: a */
    public String f48968a;

    /* renamed from: b */
    public String f48969b;

    /* renamed from: c */
    public String f48970c;

    /* renamed from: d */
    public String f48971d;

    /* renamed from: e */
    public String f48972e;

    /* renamed from: f */
    public C7293l f48973f;

    /* renamed from: g */
    public ConcurrentHashMap f48974g;

    /* renamed from: h */
    public ConcurrentHashMap f48975h;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7279I.class == obj.getClass()) {
            C7279I c7279i = (C7279I) obj;
            if (AbstractC7386b.m31268i(this.f48968a, c7279i.f48968a) && AbstractC7386b.m31268i(this.f48969b, c7279i.f48969b) && AbstractC7386b.m31268i(this.f48970c, c7279i.f48970c) && AbstractC7386b.m31268i(this.f48971d, c7279i.f48971d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f48968a, this.f48969b, this.f48970c, this.f48971d});
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        if (this.f48968a != null) {
            interfaceC7263p1.mo30639l(Scopes.EMAIL).mo30640n(this.f48968a);
        }
        if (this.f48969b != null) {
            interfaceC7263p1.mo30639l("id").mo30640n(this.f48969b);
        }
        if (this.f48970c != null) {
            interfaceC7263p1.mo30639l(AppLovinEventParameters.USER_ACCOUNT_IDENTIFIER).mo30640n(this.f48970c);
        }
        if (this.f48971d != null) {
            interfaceC7263p1.mo30639l("ip_address").mo30640n(this.f48971d);
        }
        if (this.f48972e != null) {
            interfaceC7263p1.mo30639l("name").mo30640n(this.f48972e);
        }
        if (this.f48973f != null) {
            interfaceC7263p1.mo30639l("geo");
            this.f48973f.serialize(interfaceC7263p1, iLogger);
        }
        if (this.f48974g != null) {
            interfaceC7263p1.mo30639l("data").mo30647u(iLogger, this.f48974g);
        }
        ConcurrentHashMap concurrentHashMap = this.f48975h;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                AbstractC7162e.m31097a(this.f48975h, str, interfaceC7263p1, str, iLogger);
            }
        }
        interfaceC7263p1.endObject();
    }
}
