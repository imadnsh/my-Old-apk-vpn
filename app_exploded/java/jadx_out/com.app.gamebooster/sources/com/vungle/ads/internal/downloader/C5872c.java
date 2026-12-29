package com.vungle.ads.internal.downloader;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.downloader.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5872c {

    /* renamed from: a */
    public final int f41648a;

    /* renamed from: b */
    public final Throwable f41649b;

    /* renamed from: c */
    public final int f41650c;

    public C5872c(int i, Throwable th, int i2) {
        AbstractC10379bz0.m10865q(th, "cause");
        this.f41648a = i;
        this.f41649b = th;
        this.f41650c = i2;
    }

    /* renamed from: a */
    public final Throwable m27646a() {
        return this.f41649b;
    }

    /* renamed from: b */
    public final int m27647b() {
        return this.f41650c;
    }

    /* renamed from: c */
    public final int m27648c() {
        return this.f41648a;
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("DownloadError(serverCode=");
        m17298a.append(this.f41648a);
        m17298a.append(", reason=");
        m17298a.append(this.f41650c);
        m17298a.append(", cause=");
        m17298a.append(this.f41649b);
        m17298a.append(')');
        return m17298a.toString();
    }
}
