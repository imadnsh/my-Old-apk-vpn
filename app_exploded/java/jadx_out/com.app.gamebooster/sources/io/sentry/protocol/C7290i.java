package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import io.sentry.util.AbstractC7386b;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.protocol.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7290i implements InterfaceC6831M0 {

    /* renamed from: a */
    public final String f49060a;

    /* renamed from: b */
    public final boolean f49061b;

    /* renamed from: c */
    public ConcurrentHashMap f49062c;

    public C7290i(String str, boolean z) {
        this.f49060a = str;
        this.f49061b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7290i.class == obj.getClass()) {
            C7290i c7290i = (C7290i) obj;
            if (AbstractC7386b.m31268i(this.f49060a, c7290i.f49060a) && AbstractC7386b.m31268i(Boolean.valueOf(this.f49061b), Boolean.valueOf(c7290i.f49061b))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f49060a, Boolean.valueOf(this.f49061b)});
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("flag").mo30640n(this.f49060a);
        interfaceC7263p1.mo30639l("result").mo30634e(this.f49061b);
        ConcurrentHashMap concurrentHashMap = this.f49062c;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                interfaceC7263p1.mo30639l(str).mo30647u(iLogger, this.f49062c.get(str));
            }
        }
        interfaceC7263p1.endObject();
    }
}
