package io.sentry;

import io.sentry.config.AbstractC7152a;
import io.sentry.protocol.C7307w;
import java.util.HashMap;
import java.util.Map;

/* renamed from: io.sentry.A2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6785A2 implements InterfaceC6831M0 {

    /* renamed from: a */
    public C7307w f47338a;

    /* renamed from: b */
    public C7226j3 f47339b;

    /* renamed from: c */
    public Double f47340c;

    /* renamed from: d */
    public String f47341d;

    /* renamed from: e */
    public String f47342e;

    /* renamed from: f */
    public String f47343f;

    /* renamed from: g */
    public Double f47344g;

    /* renamed from: h */
    public Map f47345h;

    /* renamed from: i */
    public HashMap f47346i;

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("timestamp").mo30647u(iLogger, AbstractC7152a.m31044n(this.f47340c.doubleValue()));
        interfaceC7263p1.mo30639l("type").mo30640n(this.f47343f);
        interfaceC7263p1.mo30639l("name").mo30640n(this.f47341d);
        interfaceC7263p1.mo30639l("value").mo30645s(this.f47344g);
        interfaceC7263p1.mo30639l("trace_id").mo30647u(iLogger, this.f47338a);
        if (this.f47339b != null) {
            interfaceC7263p1.mo30639l("span_id").mo30647u(iLogger, this.f47339b);
        }
        if (this.f47342e != null) {
            interfaceC7263p1.mo30639l("unit").mo30647u(iLogger, this.f47342e);
        }
        if (this.f47345h != null) {
            interfaceC7263p1.mo30639l("attributes").mo30647u(iLogger, this.f47345h);
        }
        HashMap hashMap = this.f47346i;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                interfaceC7263p1.mo30639l(str).mo30647u(iLogger, this.f47346i.get(str));
            }
        }
        interfaceC7263p1.endObject();
    }
}
