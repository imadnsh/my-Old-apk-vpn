package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* renamed from: com.ironsource.d6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C4951d6 {

    /* renamed from: e */
    public static final int f34845e = -1;

    /* renamed from: a */
    private Runnable f34846a = new a();

    /* renamed from: b */
    private int f34847b;

    /* renamed from: c */
    private InterfaceC5206o f34848c;

    /* renamed from: d */
    private C3532Nb f34849d;

    /* renamed from: com.ironsource.d6$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            IronLog.INTERNAL.verbose("loaded ads are expired");
            InterfaceC5206o interfaceC5206o = C4951d6.this.f34848c;
            if (interfaceC5206o != null) {
                interfaceC5206o.mo23188a();
            }
        }
    }

    public C4951d6(int i, InterfaceC5206o interfaceC5206o) {
        this.f34848c = interfaceC5206o;
        this.f34847b = i;
    }

    /* renamed from: b */
    public boolean m21416b() {
        return this.f34847b > 0;
    }

    /* renamed from: a */
    public void m21415a(long j) {
        if (m21416b()) {
            long millis = TimeUnit.MINUTES.toMillis(this.f34847b) - Math.max(j, 0L);
            if (millis <= 0) {
                IronLog.INTERNAL.verbose("no delay - onAdExpired called");
                this.f34848c.mo23188a();
                return;
            }
            m21414a();
            this.f34849d = new C3532Nb(millis, this.f34846a, true);
            Calendar calendar = Calendar.getInstance();
            calendar.add(14, (int) millis);
            IronLog.INTERNAL.verbose("loaded ads will expire on: " + calendar.getTime() + " in " + String.format(Locale.getDefault(), "%.2f", Double.valueOf((millis / 1000.0d) / 60.0d)) + " minutes");
        }
    }

    /* renamed from: a */
    public void m21414a() {
        if (!m21416b() || this.f34849d == null) {
            return;
        }
        IronLog.INTERNAL.verbose("canceling expiration timer");
        this.f34849d.m19186e();
        this.f34849d = null;
    }
}
