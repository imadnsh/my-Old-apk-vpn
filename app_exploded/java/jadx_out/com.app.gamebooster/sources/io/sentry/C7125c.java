package io.sentry;

import io.sentry.protocol.C7307w;
import io.sentry.protocol.EnumC7278H;
import io.sentry.util.AbstractC7386b;
import io.sentry.util.C7385a;
import java.text.DecimalFormat;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p000.C6769ib;
import p000.O02;

/* renamed from: io.sentry.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C7125c {

    /* renamed from: i */
    public static final C6769ib f48585i = new C6769ib(9);

    /* renamed from: a */
    public final ConcurrentHashMap f48586a;

    /* renamed from: b */
    public final C7385a f48587b;

    /* renamed from: c */
    public Double f48588c;

    /* renamed from: d */
    public Double f48589d;

    /* renamed from: e */
    public final String f48590e;

    /* renamed from: f */
    public boolean f48591f;

    /* renamed from: g */
    public final boolean f48592g;

    /* renamed from: h */
    public final ILogger f48593h;

    public C7125c(ILogger iLogger) {
        this(new ConcurrentHashMap(), null, null, null, false, iLogger);
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00df  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static io.sentry.C7125c m30958a(io.sentry.ILogger r18, java.lang.String r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.C7125c.m30958a(io.sentry.ILogger, java.lang.String, boolean):io.sentry.c");
    }

    /* renamed from: c */
    public static String m30959c(Double d) {
        if (AbstractC7386b.m31274o(d, false)) {
            return ((DecimalFormat) f48585i.get()).format(d);
        }
        return null;
    }

    /* renamed from: b */
    public final String m30960b(String str) {
        return (String) this.f48586a.get(str);
    }

    /* renamed from: d */
    public final void m30961d(String str, String str2) {
        if (this.f48591f) {
            ConcurrentHashMap concurrentHashMap = this.f48586a;
            if (str2 == null) {
                concurrentHashMap.remove(str);
            } else {
                concurrentHashMap.put(str, str2);
            }
        }
    }

    /* renamed from: e */
    public final void m30962e(C7307w c7307w, C7307w c7307w2, C6864U2 c6864u2, O02 o02, String str, EnumC7278H enumC7278H) {
        m30961d("sentry-trace_id", c7307w.m31222a());
        m30961d("sentry-public_key", c6864u2.retrieveParsedDsn().f47354b);
        m30961d("sentry-release", c6864u2.getRelease());
        m30961d("sentry-environment", c6864u2.getEnvironment());
        if (enumC7278H == null || EnumC7278H.URL.equals(enumC7278H)) {
            str = null;
        }
        m30961d("sentry-transaction", str);
        if (c7307w2 != null && !C7307w.f49159b.equals(c7307w2)) {
            m30961d("sentry-replay_id", c7307w2.m31222a());
        }
        m30961d("sentry-org_id", c6864u2.getEffectiveOrgId());
        Double d = o02 == null ? null : (Double) o02.f10594b;
        if (this.f48591f) {
            this.f48588c = d;
        }
        Boolean bool = o02 == null ? null : (Boolean) o02.f10593a;
        m30961d("sentry-sampled", bool == null ? null : bool.toString());
        Double d2 = o02 != null ? (Double) o02.f10595c : null;
        if (this.f48591f) {
            this.f48589d = d2;
        }
    }

    /* renamed from: f */
    public final C7254n3 m30963f() {
        String m30960b = m30960b("sentry-trace_id");
        String m30960b2 = m30960b("sentry-replay_id");
        String m30960b3 = m30960b("sentry-public_key");
        if (m30960b == null || m30960b3 == null) {
            return null;
        }
        C7254n3 c7254n3 = new C7254n3(new C7307w(m30960b), m30960b3, m30960b("sentry-release"), m30960b("sentry-environment"), m30960b("sentry-user_id"), m30960b("sentry-transaction"), m30959c(this.f48588c), m30960b("sentry-sampled"), m30960b2 != null ? new C7307w(m30960b2) : null, m30959c(this.f48589d));
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        C7385a c7385a = this.f48587b;
        c7385a.m31259c();
        try {
            for (Map.Entry entry : this.f48586a.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                if (!AbstractC7117b.f48574a.contains(str) && str2 != null) {
                    concurrentHashMap.put(str.replaceFirst("sentry-", ""), str2);
                }
            }
            c7385a.close();
            c7254n3.f48896k = concurrentHashMap;
            return c7254n3;
        } finally {
        }
    }

    public C7125c(ConcurrentHashMap concurrentHashMap, Double d, Double d2, String str, boolean z, ILogger iLogger) {
        this.f48587b = new C7385a();
        this.f48586a = concurrentHashMap;
        this.f48588c = d;
        this.f48589d = d2;
        this.f48593h = iLogger;
        this.f48590e = str;
        this.f48591f = true;
        this.f48592g = z;
    }
}
