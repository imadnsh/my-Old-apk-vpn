package io.sentry.rrweb;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.sentry.AbstractC7162e;
import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.rrweb.l */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7351l extends AbstractC7341b implements InterfaceC6831M0 {

    /* renamed from: c */
    public String f49300c;

    /* renamed from: d */
    public String f49301d;

    /* renamed from: e */
    public String f49302e;

    /* renamed from: f */
    public double f49303f;

    /* renamed from: g */
    public double f49304g;

    /* renamed from: h */
    public ConcurrentHashMap f49305h;

    /* renamed from: i */
    public HashMap f49306i;

    /* renamed from: j */
    public ConcurrentHashMap f49307j;

    /* renamed from: k */
    public ConcurrentHashMap f49308k;

    public C7351l() {
        super(EnumC7342c.Custom);
        this.f49300c = "performanceSpan";
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("type").mo30647u(iLogger, this.f49274a);
        interfaceC7263p1.mo30639l("timestamp").mo30631b(this.f49275b);
        interfaceC7263p1.mo30639l("data");
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("tag").mo30640n(this.f49300c);
        interfaceC7263p1.mo30639l(HandleInvocationsFromAdViewer.KEY_PAYLOAD);
        interfaceC7263p1.beginObject();
        if (this.f49301d != null) {
            interfaceC7263p1.mo30639l("op").mo30640n(this.f49301d);
        }
        if (this.f49302e != null) {
            interfaceC7263p1.mo30639l("description").mo30640n(this.f49302e);
        }
        interfaceC7263p1.mo30639l("startTimestamp").mo30647u(iLogger, BigDecimal.valueOf(this.f49303f));
        interfaceC7263p1.mo30639l("endTimestamp").mo30647u(iLogger, BigDecimal.valueOf(this.f49304g));
        if (this.f49305h != null) {
            interfaceC7263p1.mo30639l("data").mo30647u(iLogger, this.f49305h);
        }
        ConcurrentHashMap concurrentHashMap = this.f49307j;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                AbstractC7162e.m31097a(this.f49307j, str, interfaceC7263p1, str, iLogger);
            }
        }
        interfaceC7263p1.endObject();
        ConcurrentHashMap concurrentHashMap2 = this.f49308k;
        if (concurrentHashMap2 != null) {
            for (String str2 : concurrentHashMap2.keySet()) {
                AbstractC7162e.m31097a(this.f49308k, str2, interfaceC7263p1, str2, iLogger);
            }
        }
        interfaceC7263p1.endObject();
        HashMap hashMap = this.f49306i;
        if (hashMap != null) {
            for (String str3 : hashMap.keySet()) {
                Object obj = this.f49306i.get(str3);
                interfaceC7263p1.mo30639l(str3);
                interfaceC7263p1.mo30647u(iLogger, obj);
            }
        }
        interfaceC7263p1.endObject();
    }
}
