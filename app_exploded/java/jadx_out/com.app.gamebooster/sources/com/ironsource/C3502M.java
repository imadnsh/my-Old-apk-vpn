package com.ironsource;

import java.util.HashMap;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.M */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C3502M {

    /* renamed from: a */
    public static final C3502M f28907a = new C3502M();

    /* renamed from: b */
    private static final HashMap<String, Long> f28908b = new HashMap<>();

    private C3502M() {
    }

    /* renamed from: a */
    public final HashMap<String, Long> m18976a() {
        return f28908b;
    }

    /* renamed from: b */
    public final long m18979b(String str) {
        AbstractC10379bz0.m10865q(str, C3415H2.f28555p);
        Long l = f28908b.get(str);
        if (l == null) {
            return -1L;
        }
        return System.currentTimeMillis() - l.longValue();
    }

    /* renamed from: c */
    public final long m18980c(String str) {
        AbstractC10379bz0.m10865q(str, C3415H2.f28555p);
        Long l = f28908b.get(str);
        if (l != null) {
            return l.longValue();
        }
        return -1L;
    }

    /* renamed from: a */
    public final boolean m18978a(String str, long j) {
        AbstractC10379bz0.m10865q(str, C3415H2.f28555p);
        if (str.length() == 0) {
            return false;
        }
        HashMap<String, Long> hashMap = f28908b;
        if (hashMap.containsKey(str)) {
            return false;
        }
        hashMap.put(str, Long.valueOf(j));
        return true;
    }

    /* renamed from: a */
    public final boolean m18977a(String str) {
        AbstractC10379bz0.m10865q(str, C3415H2.f28555p);
        HashMap<String, Long> hashMap = f28908b;
        if (hashMap.get(str) == null) {
            return false;
        }
        hashMap.remove(str);
        return true;
    }
}
