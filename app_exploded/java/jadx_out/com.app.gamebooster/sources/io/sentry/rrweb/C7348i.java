package io.sentry.rrweb;

import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import java.util.HashMap;
import java.util.List;

/* renamed from: io.sentry.rrweb.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7348i extends AbstractC7344e implements InterfaceC6831M0 {

    /* renamed from: d */
    public int f49290d;

    /* renamed from: e */
    public List f49291e;

    /* renamed from: f */
    public HashMap f49292f;

    /* renamed from: g */
    public HashMap f49293g;

    public C7348i() {
        super(EnumC7343d.TouchMove);
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("type").mo30647u(iLogger, this.f49274a);
        interfaceC7263p1.mo30639l("timestamp").mo30631b(this.f49275b);
        interfaceC7263p1.mo30639l("data");
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("source").mo30647u(iLogger, this.f49276c);
        List list = this.f49291e;
        if (list != null && !list.isEmpty()) {
            interfaceC7263p1.mo30639l("positions").mo30647u(iLogger, this.f49291e);
        }
        interfaceC7263p1.mo30639l("pointerId").mo30631b(this.f49290d);
        HashMap hashMap = this.f49293g;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                Object obj = this.f49293g.get(str);
                interfaceC7263p1.mo30639l(str);
                interfaceC7263p1.mo30647u(iLogger, obj);
            }
        }
        interfaceC7263p1.endObject();
        HashMap hashMap2 = this.f49292f;
        if (hashMap2 != null) {
            for (String str2 : hashMap2.keySet()) {
                Object obj2 = this.f49292f.get(str2);
                interfaceC7263p1.mo30639l(str2);
                interfaceC7263p1.mo30647u(iLogger, obj2);
            }
        }
        interfaceC7263p1.endObject();
    }
}
