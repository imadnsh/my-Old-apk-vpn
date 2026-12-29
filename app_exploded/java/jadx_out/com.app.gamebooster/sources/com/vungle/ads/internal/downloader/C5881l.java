package com.vungle.ads.internal.downloader;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.C6143n2;
import com.vungle.ads.internal.model.C6010b;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.C6362u;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;

/* renamed from: com.vungle.ads.internal.downloader.l */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5881l {

    /* renamed from: a */
    public final EnumC5880k f41667a;

    /* renamed from: b */
    public final C6010b f41668b;

    /* renamed from: c */
    public final C6362u f41669c;

    /* renamed from: d */
    public final int f41670d;

    /* renamed from: e */
    public final AtomicBoolean f41671e;

    /* renamed from: f */
    public final AtomicInteger f41672f;

    /* renamed from: g */
    public final List f41673g;

    /* renamed from: h */
    public C6143n2 f41674h;

    public /* synthetic */ C5881l(EnumC5880k enumC5880k, C6010b c6010b) {
        this(enumC5880k, c6010b, null, 3);
    }

    /* renamed from: a */
    public final C6010b m27662a() {
        return this.f41668b;
    }

    /* renamed from: b */
    public final int m27664b() {
        return this.f41672f.get();
    }

    /* renamed from: c */
    public final C6362u m27665c() {
        return this.f41669c;
    }

    /* renamed from: d */
    public final List m27666d() {
        List list = this.f41673g;
        AbstractC10379bz0.m10864p(list, "retryReasons");
        return AbstractC8207tz.m34825u1(list);
    }

    /* renamed from: e */
    public final boolean m27667e() {
        return this.f41671e.get();
    }

    /* renamed from: f */
    public final void m27668f() {
        C6143n2 c6143n2 = new C6143n2(Sdk.SDKMetric.SDKMetricType.TEMPLATE_DOWNLOAD_DURATION_MS);
        this.f41674h = c6143n2;
        c6143n2.mo28077e();
    }

    /* renamed from: g */
    public final void m27669g() {
        C6143n2 c6143n2 = this.f41674h;
        if (c6143n2 != null) {
            c6143n2.mo28076d();
            AnalyticsClient.INSTANCE.m27571a(c6143n2, this.f41669c, this.f41668b.f41947b);
        }
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("DownloadRequest{priority=");
        m17298a.append(this.f41667a);
        m17298a.append(", url='");
        m17298a.append(this.f41668b.f41947b);
        m17298a.append("', path='");
        m17298a.append(this.f41668b.f41948c);
        m17298a.append("', cancelled=");
        m17298a.append(this.f41671e);
        m17298a.append(", retryAttempt=");
        m17298a.append(this.f41672f.get());
        m17298a.append(", maxRetries=");
        m17298a.append(this.f41670d);
        m17298a.append(", logEntry=");
        m17298a.append(this.f41669c);
        m17298a.append('}');
        return m17298a.toString();
    }

    public C5881l(EnumC5880k enumC5880k, C6010b c6010b, C6362u c6362u, int i) {
        AbstractC10379bz0.m10865q(enumC5880k, HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY);
        AbstractC10379bz0.m10865q(c6010b, "asset");
        this.f41667a = enumC5880k;
        this.f41668b = c6010b;
        this.f41669c = c6362u;
        this.f41670d = i;
        this.f41671e = new AtomicBoolean(false);
        this.f41672f = new AtomicInteger(0);
        this.f41673g = Collections.synchronizedList(new ArrayList());
    }

    /* renamed from: a */
    public final void m27663a(String str) {
        AbstractC10379bz0.m10865q(str, "reason");
        this.f41673g.add(str);
    }
}
