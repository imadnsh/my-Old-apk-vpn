package io.sentry.rrweb;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.sentry.AbstractC7162e;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: io.sentry.rrweb.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7340a extends AbstractC7341b implements InterfaceC6831M0 {

    /* renamed from: c */
    public String f49264c;

    /* renamed from: d */
    public double f49265d;

    /* renamed from: e */
    public String f49266e;

    /* renamed from: f */
    public String f49267f;

    /* renamed from: g */
    public String f49268g;

    /* renamed from: h */
    public EnumC7361t2 f49269h;

    /* renamed from: i */
    public ConcurrentHashMap f49270i;

    /* renamed from: j */
    public HashMap f49271j;

    /* renamed from: k */
    public ConcurrentHashMap f49272k;

    /* renamed from: l */
    public ConcurrentHashMap f49273l;

    public C7340a() {
        super(EnumC7342c.Custom);
        this.f49264c = "breadcrumb";
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("type").mo30647u(iLogger, this.f49274a);
        interfaceC7263p1.mo30639l("timestamp").mo30631b(this.f49275b);
        interfaceC7263p1.mo30639l("data");
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("tag").mo30640n(this.f49264c);
        interfaceC7263p1.mo30639l(HandleInvocationsFromAdViewer.KEY_PAYLOAD);
        interfaceC7263p1.beginObject();
        if (this.f49266e != null) {
            interfaceC7263p1.mo30639l("type").mo30640n(this.f49266e);
        }
        interfaceC7263p1.mo30639l("timestamp").mo30647u(iLogger, BigDecimal.valueOf(this.f49265d));
        if (this.f49267f != null) {
            interfaceC7263p1.mo30639l("category").mo30640n(this.f49267f);
        }
        if (this.f49268g != null) {
            interfaceC7263p1.mo30639l("message").mo30640n(this.f49268g);
        }
        if (this.f49269h != null) {
            interfaceC7263p1.mo30639l("level").mo30647u(iLogger, this.f49269h);
        }
        if (this.f49270i != null) {
            interfaceC7263p1.mo30639l("data").mo30647u(iLogger, this.f49270i);
        }
        ConcurrentHashMap concurrentHashMap = this.f49272k;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                AbstractC7162e.m31097a(this.f49272k, str, interfaceC7263p1, str, iLogger);
            }
        }
        interfaceC7263p1.endObject();
        ConcurrentHashMap concurrentHashMap2 = this.f49273l;
        if (concurrentHashMap2 != null) {
            for (String str2 : concurrentHashMap2.keySet()) {
                AbstractC7162e.m31097a(this.f49273l, str2, interfaceC7263p1, str2, iLogger);
            }
        }
        interfaceC7263p1.endObject();
        HashMap hashMap = this.f49271j;
        if (hashMap != null) {
            for (String str3 : hashMap.keySet()) {
                Object obj = this.f49271j.get(str3);
                interfaceC7263p1.mo30639l(str3);
                interfaceC7263p1.mo30647u(iLogger, obj);
            }
        }
        interfaceC7263p1.endObject();
    }
}
