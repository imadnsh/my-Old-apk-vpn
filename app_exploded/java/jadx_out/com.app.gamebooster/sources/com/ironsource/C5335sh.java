package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.sh */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5335sh {

    /* renamed from: a */
    private volatile String f37815a;

    /* renamed from: b */
    private volatile boolean f37816b;

    /* renamed from: c */
    private volatile int f37817c;

    /* renamed from: d */
    private volatile int f37818d = -1;

    /* renamed from: a */
    public final void m24193a(int i, String str) {
        AbstractC10379bz0.m10865q(str, "controllerUrl");
        this.f37817c = i;
        this.f37818d = i;
        this.f37816b = true;
        this.f37815a = str;
        IronLog.INTERNAL.verbose("Reset load state for attempt " + i + ", pending URL: " + str);
    }

    /* renamed from: b */
    public final String m24194b() {
        if (this.f37818d != this.f37817c) {
            IronLog.INTERNAL.verbose("Ignoring stale onPageFinished callback from attempt " + this.f37818d + ", current attempt is " + this.f37817c);
            return null;
        }
        this.f37816b = false;
        if (this.f37815a == null) {
            return null;
        }
        IronLog.INTERNAL.verbose("BLANK_PAGE load completed for attempt " + this.f37817c + ", now loading controller");
        String str = this.f37815a;
        this.f37815a = null;
        return str;
    }

    /* renamed from: c */
    public final boolean m24195c() {
        return this.f37816b;
    }

    /* renamed from: a */
    public final void m24192a() {
        this.f37815a = null;
        this.f37816b = false;
        this.f37817c = 0;
        this.f37818d = -1;
    }
}
