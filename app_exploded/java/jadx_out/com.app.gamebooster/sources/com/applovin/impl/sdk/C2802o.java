package com.applovin.impl.sdk;

import android.app.ActivityManager;
import com.applovin.impl.AbstractC2501a4;
import com.applovin.impl.AbstractC2546c3;
import com.applovin.impl.AbstractC2615j2;
import com.applovin.impl.AbstractC2817t7;
import com.applovin.impl.C2548c5;
import com.applovin.impl.C2595h2;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.impl.sdk.p011ad.AppLovinAdImpl;
import com.applovin.sdk.AppLovinSdkUtils;
import io.sentry.android.core.RunnableC6909J0;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.applovin.impl.sdk.o */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2802o {

    /* renamed from: l */
    private static final a f25928l = new a();

    /* renamed from: a */
    private final C2782l f25929a;

    /* renamed from: c */
    private long f25931c;

    /* renamed from: d */
    private Long f25932d;

    /* renamed from: e */
    private long f25933e;

    /* renamed from: h */
    private long f25936h;

    /* renamed from: i */
    private Object f25937i;

    /* renamed from: b */
    private final AtomicBoolean f25930b = new AtomicBoolean();

    /* renamed from: f */
    private final Object f25934f = new Object();

    /* renamed from: g */
    private final AtomicBoolean f25935g = new AtomicBoolean();

    /* renamed from: j */
    private final Map f25938j = new HashMap();

    /* renamed from: k */
    private final Object f25939k = new Object();

    /* renamed from: com.applovin.impl.sdk.o$a */
    public static class a {

        /* renamed from: a */
        private long f25940a = -1;

        /* renamed from: b */
        private int f25941b;

        /* renamed from: a */
        public boolean m15035a(Object obj) {
            return obj instanceof a;
        }

        /* renamed from: b */
        public long m15036b() {
            return this.f25940a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return aVar.m15035a((Object) this) && m15036b() == aVar.m15036b() && m15034a() == aVar.m15034a();
        }

        public int hashCode() {
            long m15036b = m15036b();
            return m15034a() + ((((int) (m15036b ^ (m15036b >>> 32))) + 59) * 59);
        }

        public String toString() {
            return "FullScreenAdTracker.LostShowAttemptsData(lastAttemptedTimeMillis=" + m15036b() + ", attemptCount=" + m15034a() + ")";
        }

        /* renamed from: a */
        public static /* synthetic */ int m15032a(a aVar) {
            int i = aVar.f25941b;
            aVar.f25941b = i + 1;
            return i;
        }

        /* renamed from: a */
        public int m15034a() {
            return this.f25941b;
        }
    }

    public C2802o(C2782l c2782l) {
        this.f25929a = c2782l;
    }

    /* renamed from: c */
    public Long m15028c() {
        return this.f25932d;
    }

    /* renamed from: d */
    public boolean m15030d() {
        return this.f25930b.get();
    }

    /* renamed from: e */
    public boolean m15031e() {
        return this.f25935g.get();
    }

    /* renamed from: a */
    public void m15024a(boolean z) {
        synchronized (this.f25934f) {
            try {
                this.f25935g.set(z);
                if (z) {
                    this.f25936h = System.currentTimeMillis();
                    this.f25929a.m14635Q();
                    if (C2803p.m15039a()) {
                        this.f25929a.m14635Q().m15050a("FullScreenAdTracker", "Setting fullscreen ad pending display: " + this.f25936h);
                    }
                    ActivityManager.MemoryInfo m15143a = AbstractC2817t7.m15143a((ActivityManager) C2782l.m14609p().getSystemService("activity"));
                    if (m15143a != null) {
                        this.f25933e = m15143a.availMem;
                    }
                    Long l = (Long) this.f25929a.m14652a(C2548c5.f23536O1);
                    if (l.longValue() >= 0) {
                        AppLovinSdkUtils.runOnUiThreadDelayed(new RunnableC6909J0(25, this, l), l.longValue());
                    }
                } else {
                    this.f25936h = 0L;
                    this.f25929a.m14635Q();
                    if (C2803p.m15039a()) {
                        this.f25929a.m14635Q().m15050a("FullScreenAdTracker", "Setting fullscreen ad not pending display: " + System.currentTimeMillis());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public long m15025b() {
        return this.f25931c;
    }

    /* renamed from: c */
    public void m15029c(String str) {
        synchronized (this.f25939k) {
            try {
                a aVar = (a) this.f25938j.get(str);
                if (aVar == null) {
                    aVar = new a();
                    this.f25938j.put(str, aVar);
                }
                aVar.f25940a = System.currentTimeMillis();
                a.m15032a(aVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public void m15027b(Object obj) {
        if (!AbstractC2501a4.m11540a(obj) && this.f25930b.compareAndSet(true, false)) {
            this.f25937i = null;
            this.f25929a.m14635Q();
            if (C2803p.m15039a()) {
                this.f25929a.m14635Q().m15050a("FullScreenAdTracker", "Setting fullscreen ad hidden: " + System.currentTimeMillis());
            }
            AppLovinBroadcastManager.sendBroadcastWithAdObject("com.applovin.fullscreen_ad_hidden", obj);
        }
    }

    /* renamed from: b */
    public a m15026b(String str) {
        a aVar;
        synchronized (this.f25939k) {
            aVar = (a) this.f25938j.get(str);
            if (aVar == null) {
                aVar = f25928l;
            }
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m15018a(Long l) {
        if (m15031e() && System.currentTimeMillis() - this.f25936h >= l.longValue()) {
            this.f25929a.m14635Q();
            if (C2803p.m15039a()) {
                this.f25929a.m14635Q().m15050a("FullScreenAdTracker", "Resetting \"pending display\" state...");
            }
            this.f25935g.set(false);
        }
    }

    /* renamed from: a */
    public Object m15021a() {
        return this.f25937i;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m15022a(java.lang.Object r8) {
        /*
            r7 = this;
            boolean r0 = com.applovin.impl.AbstractC2501a4.m11540a(r8)
            if (r0 == 0) goto L8
            goto L8d
        L8:
            java.util.concurrent.atomic.AtomicBoolean r0 = r7.f25930b
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r1, r2)
            if (r0 == 0) goto L8d
            r7.f25937i = r8
            long r0 = java.lang.System.currentTimeMillis()
            r7.f25931c = r0
            com.applovin.impl.sdk.l r0 = r7.f25929a
            r0.m14635Q()
            boolean r0 = com.applovin.impl.sdk.C2803p.m15039a()
            if (r0 == 0) goto L40
            com.applovin.impl.sdk.l r0 = r7.f25929a
            com.applovin.impl.sdk.p r0 = r0.m14635Q()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Setting fullscreen ad displayed: "
            r1.<init>(r2)
            long r2 = r7.f25931c
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "FullScreenAdTracker"
            r0.m15050a(r2, r1)
        L40:
            android.content.Context r0 = com.applovin.impl.sdk.C2782l.m14609p()
            java.lang.String r1 = "activity"
            java.lang.Object r0 = r0.getSystemService(r1)
            android.app.ActivityManager r0 = (android.app.ActivityManager) r0
            android.app.ActivityManager$MemoryInfo r0 = com.applovin.impl.AbstractC2817t7.m15143a(r0)
            r1 = 0
            if (r0 == 0) goto L66
            long r3 = r7.f25933e
            int r5 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r5 <= 0) goto L66
            long r5 = r0.availMem
            long r3 = r3 - r5
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            r7.f25932d = r0
            r7.f25933e = r1
            goto L69
        L66:
            r0 = 0
            r7.f25932d = r0
        L69:
            java.lang.String r0 = "com.applovin.fullscreen_ad_displayed"
            com.applovin.impl.sdk.AppLovinBroadcastManager.sendBroadcastWithAdObject(r0, r8)
            com.applovin.impl.sdk.l r0 = r7.f25929a
            com.applovin.impl.c5 r3 = com.applovin.impl.C2548c5.f23544P1
            java.lang.Object r0 = r0.m14652a(r3)
            java.lang.Long r0 = (java.lang.Long) r0
            long r3 = r0.longValue()
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 < 0) goto L8d
            iA2 r1 = new iA2
            r2 = 2
            r1.<init>(r7, r0, r8, r2)
            long r2 = r0.longValue()
            com.applovin.sdk.AppLovinSdkUtils.runOnUiThreadDelayed(r1, r2)
        L8d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.C2802o.m15022a(java.lang.Object):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m15019a(Long l, Object obj) {
        if (this.f25930b.get() && System.currentTimeMillis() - this.f25931c >= l.longValue()) {
            this.f25929a.m14635Q();
            if (C2803p.m15039a()) {
                this.f25929a.m14635Q().m15050a("FullScreenAdTracker", "Resetting \"display\" state...");
            }
            HashMap hashMap = new HashMap();
            if (obj instanceof AbstractC2770b) {
                hashMap.putAll(AbstractC2615j2.m12719a((AppLovinAdImpl) obj));
            } else if (obj instanceof AbstractC2546c3) {
                hashMap.putAll(AbstractC2615j2.m12717a((AbstractC2546c3) obj));
            }
            this.f25929a.m14617E().m12564a(C2595h2.f24322m1, "fullscreenAdDisplayStateTimeout", hashMap);
            m15027b(obj);
        }
    }

    /* renamed from: a */
    public void m15023a(String str) {
        synchronized (this.f25939k) {
            this.f25938j.remove(str);
        }
    }
}
