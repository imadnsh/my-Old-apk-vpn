package io.sentry;

import io.sentry.config.AbstractC7152a;
import io.sentry.protocol.C7295n;
import io.sentry.protocol.C7307w;
import java.util.HashMap;
import java.util.Map;

/* renamed from: io.sentry.v2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7409v2 implements InterfaceC6831M0 {

    /* renamed from: a */
    public final C7307w f49443a;

    /* renamed from: b */
    public C7226j3 f49444b;

    /* renamed from: c */
    public final Double f49445c;

    /* renamed from: d */
    public final String f49446d;

    /* renamed from: e */
    public final EnumC7421x2 f49447e;

    /* renamed from: f */
    public Integer f49448f;

    /* renamed from: g */
    public Map f49449g;

    /* renamed from: h */
    public HashMap f49450h;

    public C7409v2(C7307w c7307w, Double d, String str, EnumC7421x2 enumC7421x2) {
        this.f49443a = c7307w;
        this.f49445c = d;
        this.f49446d = str;
        this.f49447e = enumC7421x2;
    }

    /* renamed from: a */
    public final void m31311a(String str, C7295n c7295n) {
        if (this.f49449g == null) {
            this.f49449g = new HashMap();
        }
        this.f49449g.put(str, c7295n);
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("timestamp").mo30647u(iLogger, AbstractC7152a.m31044n(this.f49445c.doubleValue()));
        interfaceC7263p1.mo30639l("trace_id").mo30647u(iLogger, this.f49443a);
        if (this.f49444b != null) {
            interfaceC7263p1.mo30639l("span_id").mo30647u(iLogger, this.f49444b);
        }
        interfaceC7263p1.mo30639l("body").mo30640n(this.f49446d);
        interfaceC7263p1.mo30639l("level").mo30647u(iLogger, this.f49447e);
        if (this.f49448f != null) {
            interfaceC7263p1.mo30639l("severity_number").mo30647u(iLogger, this.f49448f);
        }
        if (this.f49449g != null) {
            interfaceC7263p1.mo30639l("attributes").mo30647u(iLogger, this.f49449g);
        }
        HashMap hashMap = this.f49450h;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                interfaceC7263p1.mo30639l(str).mo30647u(iLogger, this.f49450h.get(str));
            }
        }
        interfaceC7263p1.endObject();
    }
}
