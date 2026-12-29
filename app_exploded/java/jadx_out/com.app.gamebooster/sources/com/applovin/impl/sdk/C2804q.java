package com.applovin.impl.sdk;

import com.applovin.impl.AbstractC2546c3;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.applovin.impl.sdk.q */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2804q {

    /* renamed from: a */
    private final C2803p f25944a;

    /* renamed from: b */
    private final Map f25945b = new HashMap(5);

    /* renamed from: c */
    private final Object f25946c = new Object();

    /* renamed from: d */
    private final Map f25947d = Collections.synchronizedMap(new HashMap(5));

    /* renamed from: e */
    private final Map f25948e = Collections.synchronizedMap(new HashMap(5));

    /* renamed from: com.applovin.impl.sdk.q$a */
    public static class a {

        /* renamed from: a */
        private final String f25949a;

        /* renamed from: b */
        private final String f25950b;

        /* renamed from: c */
        private final String f25951c;

        public a(String str, String str2, String str3) {
            this.f25949a = str;
            this.f25950b = str2;
            this.f25951c = str3;
        }

        /* renamed from: a */
        public boolean m15065a(Object obj) {
            return obj instanceof a;
        }

        /* renamed from: b */
        public String m15066b() {
            return this.f25949a;
        }

        /* renamed from: c */
        public String m15067c() {
            return this.f25951c;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!aVar.m15065a(this)) {
                return false;
            }
            String m15066b = m15066b();
            String m15066b2 = aVar.m15066b();
            if (m15066b != null ? !m15066b.equals(m15066b2) : m15066b2 != null) {
                return false;
            }
            String m15064a = m15064a();
            String m15064a2 = aVar.m15064a();
            if (m15064a != null ? !m15064a.equals(m15064a2) : m15064a2 != null) {
                return false;
            }
            String m15067c = m15067c();
            String m15067c2 = aVar.m15067c();
            return m15067c != null ? m15067c.equals(m15067c2) : m15067c2 == null;
        }

        public int hashCode() {
            String m15066b = m15066b();
            int hashCode = m15066b == null ? 43 : m15066b.hashCode();
            String m15064a = m15064a();
            int hashCode2 = ((hashCode + 59) * 59) + (m15064a == null ? 43 : m15064a.hashCode());
            String m15067c = m15067c();
            return (hashCode2 * 59) + (m15067c != null ? m15067c.hashCode() : 43);
        }

        public String toString() {
            return "MediationWaterfallWinnerTracker.WinningAd(bCode=" + m15066b() + ", adapterName=" + m15064a() + ", networkName=" + m15067c() + ")";
        }

        /* renamed from: a */
        public String m15064a() {
            return this.f25950b;
        }
    }

    public C2804q(C2782l c2782l) {
        this.f25944a = c2782l.m14635Q();
    }

    /* renamed from: a */
    public String m15058a(String str) {
        return (String) this.f25948e.get(str);
    }

    /* renamed from: b */
    public void m15061b(AbstractC2546c3 abstractC2546c3) {
        this.f25947d.put(abstractC2546c3.getAdUnitId(), abstractC2546c3.m11934T());
    }

    /* renamed from: c */
    public void m15063c(AbstractC2546c3 abstractC2546c3) {
        synchronized (this.f25946c) {
            try {
                if (C2803p.m15039a()) {
                    this.f25944a.m15050a("MediationWaterfallWinnerTracker", "Tracking winning ad: " + abstractC2546c3);
                }
                this.f25945b.put(abstractC2546c3.getAdUnitId(), new a(abstractC2546c3.m11918C(), abstractC2546c3.m13572c(), abstractC2546c3.getNetworkName()));
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f25948e.put(abstractC2546c3.getAdUnitId(), abstractC2546c3.m11934T());
    }

    /* renamed from: a */
    public void m15059a(AbstractC2546c3 abstractC2546c3) {
        synchronized (this.f25946c) {
            try {
                String adUnitId = abstractC2546c3.getAdUnitId();
                a aVar = (a) this.f25945b.get(adUnitId);
                if (aVar == null) {
                    if (C2803p.m15039a()) {
                        this.f25944a.m15050a("MediationWaterfallWinnerTracker", "No previous winner to clear.");
                    }
                    return;
                }
                if (abstractC2546c3.m11918C().equals(aVar.m15066b())) {
                    if (C2803p.m15039a()) {
                        this.f25944a.m15050a("MediationWaterfallWinnerTracker", "Clearing previous winning ad: " + aVar);
                    }
                    this.f25945b.remove(adUnitId);
                } else if (C2803p.m15039a()) {
                    this.f25944a.m15050a("MediationWaterfallWinnerTracker", "Previous winner not cleared for ad: " + abstractC2546c3 + " , since it could have already been updated with a new ad: " + aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public String m15060b(String str) {
        return (String) this.f25947d.get(str);
    }

    /* renamed from: c */
    public a m15062c(String str) {
        a aVar;
        synchronized (this.f25946c) {
            aVar = (a) this.f25945b.get(str);
        }
        return aVar;
    }
}
