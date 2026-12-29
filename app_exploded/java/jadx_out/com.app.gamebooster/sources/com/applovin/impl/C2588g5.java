package com.applovin.impl;

import android.os.SystemClock;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.mediation.MaxAdFormat;
import java.util.HashMap;
import java.util.Map;
import p000.AbstractC8323vk;
import p000.AbstractC9327Mm1;
import p000.GD0;

/* renamed from: com.applovin.impl.g5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2588g5 {

    /* renamed from: a */
    private final C2782l f24198a;

    /* renamed from: b */
    private final Map f24199b = new HashMap();

    /* renamed from: c */
    private final Object f24200c = new Object();

    /* renamed from: com.applovin.impl.g5$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f24201a;

        static {
            int[] iArr = new int[b.values().length];
            f24201a = iArr;
            try {
                iArr[b.AD_FORMAT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24201a[b.AD_UNIT_ID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24201a[b.ALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: com.applovin.impl.g5$b */
    public enum b {
        AD_FORMAT,
        AD_UNIT_ID,
        ALL
    }

    /* renamed from: com.applovin.impl.g5$c */
    public static class c {

        /* renamed from: a */
        private final C2598h5 f24206a;

        /* renamed from: b */
        private final long f24207b;

        /* renamed from: c */
        private final long f24208c;

        public /* synthetic */ c(C2598h5 c2598h5, long j, a aVar) {
            this(c2598h5, j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public boolean m12418d() {
            return SystemClock.elapsedRealtime() - this.f24208c > this.f24207b;
        }

        /* renamed from: a */
        public boolean m12420a(Object obj) {
            return obj instanceof c;
        }

        /* renamed from: c */
        public C2598h5 m12422c() {
            return this.f24206a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (!cVar.m12420a((Object) this) || m12421b() != cVar.m12421b() || m12419a() != cVar.m12419a()) {
                return false;
            }
            C2598h5 m12422c = m12422c();
            C2598h5 m12422c2 = cVar.m12422c();
            return m12422c != null ? m12422c.equals(m12422c2) : m12422c2 == null;
        }

        public int hashCode() {
            long m12421b = m12421b();
            long m12419a = m12419a();
            C2598h5 m12422c = m12422c();
            return ((((((int) (m12421b ^ (m12421b >>> 32))) + 59) * 59) + ((int) ((m12419a >>> 32) ^ m12419a))) * 59) + (m12422c == null ? 43 : m12422c.hashCode());
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("SignalCacheManager.SignalWrapper(signal=");
            sb.append(m12422c());
            sb.append(", expirationTimeMillis=");
            sb.append(m12421b());
            sb.append(", cacheTimestampMillis=");
            return GD0.m2527i(m12419a(), ")", sb);
        }

        private c(C2598h5 c2598h5, long j) {
            this.f24206a = c2598h5;
            this.f24207b = j;
            this.f24208c = SystemClock.elapsedRealtime();
        }

        /* renamed from: b */
        public long m12421b() {
            return this.f24207b;
        }

        /* renamed from: a */
        public long m12419a() {
            return this.f24208c;
        }
    }

    public C2588g5(C2782l c2782l) {
        this.f24198a = c2782l;
    }

    /* renamed from: a */
    public void m12413a(C2598h5 c2598h5, C2608i5 c2608i5, String str, MaxAdFormat maxAdFormat) {
        if (c2598h5 == null) {
            return;
        }
        long m12622v = c2608i5.m12622v();
        if (m12622v <= 0) {
            return;
        }
        this.f24198a.m14635Q();
        if (C2803p.m15039a()) {
            this.f24198a.m14635Q().m15050a("SignalCacheManager", "Caching signal for: " + c2608i5);
        }
        String m12412a = m12412a(c2608i5, str, maxAdFormat);
        c cVar = new c(c2598h5, m12622v, null);
        synchronized (this.f24200c) {
            this.f24199b.put(m12412a, cVar);
        }
    }

    /* renamed from: b */
    public C2598h5 m12414b(C2608i5 c2608i5, String str, MaxAdFormat maxAdFormat) {
        String m12412a = m12412a(c2608i5, str, maxAdFormat);
        synchronized (this.f24200c) {
            try {
                c cVar = (c) this.f24199b.get(m12412a);
                if (cVar == null) {
                    return null;
                }
                if (cVar.m12418d()) {
                    this.f24199b.remove(m12412a);
                    return null;
                }
                this.f24198a.m14635Q();
                if (C2803p.m15039a()) {
                    this.f24198a.m14635Q().m15050a("SignalCacheManager", "Returning cached signal for: " + c2608i5);
                }
                return cVar.f24206a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    private String m12412a(C2608i5 c2608i5, String str, MaxAdFormat maxAdFormat) {
        String m13572c = c2608i5.m13572c();
        int i = a.f24201a[c2608i5.m12620t().ordinal()];
        if (i != 1) {
            return i != 2 ? m13572c : AbstractC8323vk.m35212w(m13572c, "_", str);
        }
        StringBuilder m4816w = AbstractC9327Mm1.m4816w(m13572c, "_");
        m4816w.append(maxAdFormat.getLabel());
        return m4816w.toString();
    }
}
