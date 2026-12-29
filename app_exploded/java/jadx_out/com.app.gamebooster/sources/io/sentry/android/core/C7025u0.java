package io.sentry.android.core;

import com.ironsource.C5126m4;
import io.sentry.C6826L;
import io.sentry.C7185h3;
import io.sentry.C7226j3;
import io.sentry.C7230k2;
import io.sentry.EnumC6843P0;
import io.sentry.EnumC7236l3;
import io.sentry.InterfaceC6802F;
import io.sentry.android.core.internal.util.C6981e;
import io.sentry.android.core.performance.C7013g;
import io.sentry.android.core.performance.C7014h;
import io.sentry.android.core.performance.EnumC7012f;
import io.sentry.protocol.C7276F;
import io.sentry.protocol.C7282a;
import io.sentry.protocol.C7286e;
import io.sentry.protocol.C7295n;
import io.sentry.protocol.C7307w;
import io.sentry.protocol.C7310z;
import io.sentry.util.C7385a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p000.C0983Ok;

/* renamed from: io.sentry.android.core.u0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7025u0 implements InterfaceC6802F {

    /* renamed from: a */
    public final C0983Ok f48238a;

    /* renamed from: b */
    public final SentryAndroidOptions f48239b;

    /* renamed from: c */
    public final C7385a f48240c = new C7385a();

    public C7025u0(SentryAndroidOptions sentryAndroidOptions, C0983Ok c0983Ok) {
        this.f48239b = sentryAndroidOptions;
        this.f48238a = c0983Ok;
    }

    /* renamed from: a */
    public static void m30880a(C7013g c7013g, C7276F c7276f) {
        C7226j3 c7226j3;
        if (c7013g.f48170a != EnumC7012f.COLD) {
            return;
        }
        C7286e c7286e = c7276f.f47584b;
        ArrayList arrayList = c7276f.f48962s;
        C7185h3 mo31165j = c7286e.mo31165j();
        if (mo31165j == null) {
            return;
        }
        C7307w c7307w = mo31165j.f48759a;
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                c7226j3 = null;
                break;
            }
            C7310z c7310z = (C7310z) it.next();
            if (c7310z.f49173f.contentEquals("app.start.cold")) {
                c7226j3 = c7310z.f49171d;
                break;
            }
        }
        if (c7226j3 == null && "app.start".equals(mo31165j.f48763e)) {
            c7226j3 = mo31165j.f48760b;
        }
        boolean equals = "app.start".equals(mo31165j.f48763e);
        C7014h c7014h = new C7014h();
        C7014h c7014h2 = c7013g.f48173d;
        long j = c7014h2.f48195b;
        long j2 = c7014h2.f48196c;
        long j3 = C7013g.f48168y;
        c7014h.f48194a = "Process Initialization";
        c7014h.f48195b = j;
        c7014h.f48196c = j2;
        c7014h.f48197d = j3;
        if (c7014h.m30863d() && Math.abs(c7014h.m30860a()) <= 10000) {
            arrayList.add(m30884i(c7014h, c7226j3, c7307w, "process.load", equals));
        }
        ArrayList arrayList2 = new ArrayList(c7013g.f48176g.values());
        Collections.sort(arrayList2);
        if (!arrayList2.isEmpty()) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList.add(m30884i((C7014h) it2.next(), c7226j3, c7307w, "contentprovider.load", equals));
            }
        }
        C7014h c7014h3 = c7013g.f48175f;
        if (c7014h3.m30864e()) {
            arrayList.add(m30884i(c7014h3, c7226j3, c7307w, "application.load", equals));
        }
    }

    /* renamed from: b */
    public static boolean m30881b(C7276F c7276f) {
        Iterator it = c7276f.f48962s.iterator();
        while (it.hasNext()) {
            C7310z c7310z = (C7310z) it.next();
            if (c7310z.f49173f.contentEquals("app.start.cold") || c7310z.f49173f.contentEquals("app.start.warm")) {
                return true;
            }
        }
        C7185h3 mo31165j = c7276f.f47584b.mo31165j();
        return mo31165j != null && mo31165j.f48763e.equals("app.start");
    }

    /* renamed from: d */
    public static void m30882d(C7276F c7276f, String str) {
        C7185h3 mo31165j = c7276f.f47584b.mo31165j();
        if (mo31165j == null) {
            return;
        }
        mo31165j.f48768j.put("app.vitals.start.type", str);
        Object obj = mo31165j.f48768j.get("app.vitals.start.screen");
        Iterator it = c7276f.f48962s.iterator();
        while (it.hasNext()) {
            C7310z c7310z = (C7310z) it.next();
            Map map = c7310z.f49178k;
            if (map == null) {
                map = new ConcurrentHashMap();
                c7310z.f49178k = map;
            }
            map.put("app.vitals.start.type", str);
            if (obj != null) {
                map.put("app.vitals.start.screen", obj);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00be A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0039 A[SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m30883f(io.sentry.protocol.C7276F r11) {
        /*
            java.util.ArrayList r11 = r11.f48962s
            java.util.Iterator r0 = r11.iterator()
            r1 = 0
            r2 = r1
        L8:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L2f
            java.lang.Object r3 = r0.next()
            io.sentry.protocol.z r3 = (io.sentry.protocol.C7310z) r3
            java.lang.String r4 = "ui.load.initial_display"
            java.lang.String r5 = r3.f49173f
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L20
            r1 = r3
            goto L2b
        L20:
            java.lang.String r4 = "ui.load.full_display"
            java.lang.String r5 = r3.f49173f
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L2b
            r2 = r3
        L2b:
            if (r1 == 0) goto L8
            if (r2 == 0) goto L8
        L2f:
            if (r1 != 0) goto L35
            if (r2 != 0) goto L35
            goto Lc7
        L35:
            java.util.Iterator r11 = r11.iterator()
        L39:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto Lc7
            java.lang.Object r0 = r11.next()
            io.sentry.protocol.z r0 = (io.sentry.protocol.C7310z) r0
            if (r0 == r1) goto L39
            if (r0 != r2) goto L4a
            goto L39
        L4a:
            java.util.Map r3 = r0.f49178k
            java.lang.Double r4 = r0.f49168a
            r5 = 0
            r6 = 1
            if (r3 == 0) goto L65
            java.lang.String r7 = "thread.name"
            java.lang.Object r3 = r3.get(r7)
            if (r3 == 0) goto L65
            java.lang.String r7 = "main"
            boolean r3 = r7.equals(r3)
            if (r3 == 0) goto L63
            goto L65
        L63:
            r3 = r5
            goto L66
        L65:
            r3 = r6
        L66:
            if (r1 == 0) goto L86
            double r7 = r4.doubleValue()
            java.lang.Double r9 = r1.f49168a
            double r9 = r9.doubleValue()
            int r9 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r9 < 0) goto L86
            java.lang.Double r9 = r1.f49169b
            if (r9 == 0) goto L82
            double r9 = r9.doubleValue()
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 > 0) goto L86
        L82:
            if (r3 == 0) goto L86
            r3 = r6
            goto L87
        L86:
            r3 = r5
        L87:
            if (r2 == 0) goto La4
            double r7 = r4.doubleValue()
            java.lang.Double r4 = r2.f49168a
            double r9 = r4.doubleValue()
            int r4 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r4 < 0) goto La4
            java.lang.Double r4 = r2.f49169b
            if (r4 == 0) goto La3
            double r9 = r4.doubleValue()
            int r4 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r4 > 0) goto La4
        La3:
            r5 = r6
        La4:
            if (r3 != 0) goto La8
            if (r5 == 0) goto L39
        La8:
            java.util.Map r4 = r0.f49178k
            if (r4 != 0) goto Lb3
            java.util.concurrent.ConcurrentHashMap r4 = new java.util.concurrent.ConcurrentHashMap
            r4.<init>()
            r0.f49178k = r4
        Lb3:
            if (r3 == 0) goto Lbc
            java.lang.String r0 = "ui.contributes_to_ttid"
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r4.put(r0, r3)
        Lbc:
            if (r5 == 0) goto L39
            java.lang.String r0 = "ui.contributes_to_ttfd"
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r4.put(r0, r3)
            goto L39
        Lc7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.C7025u0.m30883f(io.sentry.protocol.F):void");
    }

    /* renamed from: i */
    public static C7310z m30884i(C7014h c7014h, C7226j3 c7226j3, C7307w c7307w, String str, boolean z) {
        long j;
        HashMap hashMap = new HashMap(2);
        hashMap.put("thread.id", Long.valueOf(C6981e.f48075b));
        hashMap.put("thread.name", C5126m4.i.f35958c0);
        if (!z) {
            Boolean bool = Boolean.TRUE;
            hashMap.put("ui.contributes_to_ttid", bool);
            hashMap.put("ui.contributes_to_ttfd", bool);
        }
        Double valueOf = Double.valueOf(c7014h.f48195b / 1000.0d);
        if (c7014h.m30863d()) {
            j = c7014h.m30860a() + c7014h.f48195b;
        } else {
            j = 0;
        }
        return new C7310z(valueOf, Double.valueOf(j / 1000.0d), c7307w, new C7226j3(), c7226j3, str, c7014h.f48194a, EnumC7236l3.OK, "auto.ui", new ConcurrentHashMap(), new ConcurrentHashMap(), hashMap);
    }

    @Override // io.sentry.InterfaceC6802F
    /* renamed from: g */
    public final C7230k2 mo30450g(C7230k2 c7230k2, C6826L c6826l) {
        return c7230k2;
    }

    @Override // io.sentry.InterfaceC6802F
    /* renamed from: h */
    public final C7276F mo30451h(C7276F c7276f, C6826L c6826l) {
        Map map;
        C7014h m30855b;
        SentryAndroidOptions sentryAndroidOptions = this.f48239b;
        C7385a c7385a = this.f48240c;
        c7385a.m31259c();
        try {
            if (!sentryAndroidOptions.isTracingEnabled()) {
                c7385a.close();
                return c7276f;
            }
            C7013g m30851c = C7013g.m30851c();
            boolean m30881b = m30881b(c7276f);
            HashMap hashMap = c7276f.f48963t;
            C7286e c7286e = c7276f.f47584b;
            if (m30881b) {
                C7185h3 mo31165j = c7286e.mo31165j();
                boolean z = mo31165j != null && "app.start".equals(mo31165j.f48763e);
                boolean z2 = (mo31165j == null || !z || mo31165j.f48768j.containsKey("app.vitals.start.screen")) ? false : true;
                if (m30851c.f48182m && (z2 || Boolean.TRUE.equals(m30851c.f48171b))) {
                    if (z2) {
                        m30855b = m30851c.f48173d;
                        if (!m30855b.m30863d() || !m30855b.m30864e()) {
                            m30855b = m30851c.f48174e;
                        }
                    } else {
                        m30855b = m30851c.m30855b(sentryAndroidOptions);
                    }
                    long m30860a = m30855b.m30860a();
                    C7385a c7385a2 = (C7385a) m30851c.f48193x.f48805b;
                    c7385a2.m31259c();
                    c7385a2.close();
                    boolean z3 = m30860a != 0;
                    if (z3) {
                        if (z3) {
                            hashMap.put(m30851c.f48170a == EnumC7012f.COLD ? "app_start_cold" : "app_start_warm", new C7295n(Float.valueOf(m30860a), EnumC6843P0.MILLISECOND.apiName()));
                        }
                        m30880a(m30851c, c7276f);
                        m30851c.m30856d();
                    }
                }
                C7282a mo31160e = c7286e.mo31160e();
                if (mo31160e == null) {
                    mo31160e = new C7282a();
                    c7286e.mo31170o(mo31160e);
                }
                String str = m30851c.f48170a == EnumC7012f.COLD ? "cold" : "warm";
                mo31160e.f49000j = str;
                if (z) {
                    m30882d(c7276f, str);
                }
            }
            m30883f(c7276f);
            C7307w c7307w = c7276f.f47583a;
            C7185h3 mo31165j2 = c7286e.mo31165j();
            if (c7307w != null && mo31165j2 != null && mo31165j2.f48763e.contentEquals("ui.load")) {
                C0983Ok c0983Ok = this.f48238a;
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) c0983Ok.f11082c;
                C7385a c7385a3 = (C7385a) c0983Ok.f11085f;
                c7385a3.m31259c();
                try {
                    if (c0983Ok.m5354e()) {
                        Map map2 = (Map) concurrentHashMap.get(c7307w);
                        concurrentHashMap.remove(c7307w);
                        c7385a3.close();
                        map = map2;
                    } else {
                        c7385a3.close();
                        map = null;
                    }
                    if (map != null) {
                        hashMap.putAll(map);
                    }
                } finally {
                }
            }
            c7385a.close();
            return c7276f;
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
