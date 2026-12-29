package io.sentry.protocol;

import io.sentry.C7319r2;
import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: io.sentry.protocol.u */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7305u implements InterfaceC6831M0 {

    /* renamed from: a */
    public String f49147a;

    /* renamed from: b */
    public String f49148b;

    /* renamed from: c */
    public CopyOnWriteArraySet f49149c;

    /* renamed from: d */
    public CopyOnWriteArraySet f49150d;

    /* renamed from: e */
    public HashMap f49151e;

    public C7305u(String str, String str2) {
        this.f49147a = str;
        this.f49148b = str2;
    }

    /* renamed from: a */
    public final String m31220a() {
        return this.f49147a;
    }

    /* renamed from: b */
    public final String m31221b() {
        return this.f49148b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7305u.class == obj.getClass()) {
            C7305u c7305u = (C7305u) obj;
            if (this.f49147a.equals(c7305u.f49147a) && this.f49148b.equals(c7305u.f49148b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f49147a, this.f49148b});
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("name").mo30640n(this.f49147a);
        interfaceC7263p1.mo30639l("version").mo30640n(this.f49148b);
        CopyOnWriteArraySet copyOnWriteArraySet = this.f49149c;
        if (copyOnWriteArraySet == null) {
            copyOnWriteArraySet = C7319r2.m31227d().f49209b;
        }
        CopyOnWriteArraySet copyOnWriteArraySet2 = this.f49150d;
        if (copyOnWriteArraySet2 == null) {
            copyOnWriteArraySet2 = C7319r2.m31227d().f49208a;
        }
        if (!copyOnWriteArraySet.isEmpty()) {
            interfaceC7263p1.mo30639l("packages").mo30647u(iLogger, copyOnWriteArraySet);
        }
        if (!copyOnWriteArraySet2.isEmpty()) {
            interfaceC7263p1.mo30639l("integrations").mo30647u(iLogger, copyOnWriteArraySet2);
        }
        HashMap hashMap = this.f49151e;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                interfaceC7263p1.mo30639l(str).mo30647u(iLogger, this.f49151e.get(str));
            }
        }
        interfaceC7263p1.endObject();
    }
}
