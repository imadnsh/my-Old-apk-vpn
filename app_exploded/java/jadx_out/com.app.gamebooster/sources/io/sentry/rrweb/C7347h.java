package io.sentry.rrweb;

import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import java.util.HashMap;

/* renamed from: io.sentry.rrweb.h */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7347h implements InterfaceC6831M0 {

    /* renamed from: a */
    public int f49285a;

    /* renamed from: b */
    public float f49286b;

    /* renamed from: c */
    public float f49287c;

    /* renamed from: d */
    public long f49288d;

    /* renamed from: e */
    public HashMap f49289e;

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("id").mo30631b(this.f49285a);
        interfaceC7263p1.mo30639l("x").mo30632c(this.f49286b);
        interfaceC7263p1.mo30639l("y").mo30632c(this.f49287c);
        interfaceC7263p1.mo30639l("timeOffset").mo30631b(this.f49288d);
        HashMap hashMap = this.f49289e;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                Object obj = this.f49289e.get(str);
                interfaceC7263p1.mo30639l(str);
                interfaceC7263p1.mo30647u(iLogger, obj);
            }
        }
        interfaceC7263p1.endObject();
    }
}
