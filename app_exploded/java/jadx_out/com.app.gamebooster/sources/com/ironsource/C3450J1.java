package com.ironsource;

import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.J1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3450J1 {

    /* renamed from: a */
    private final String f28735a;

    /* renamed from: b */
    private final boolean f28736b;

    public C3450J1(String str, boolean z) {
        AbstractC10379bz0.m10865q(str, "processName");
        this.f28735a = str;
        this.f28736b = z;
    }

    /* renamed from: a */
    public final String m18661a() {
        return this.f28735a;
    }

    /* renamed from: b */
    public final boolean m18662b() {
        return this.f28736b;
    }

    /* renamed from: c */
    public final String m18663c() {
        return this.f28735a;
    }

    /* renamed from: d */
    public final boolean m18664d() {
        return this.f28736b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3450J1)) {
            return false;
        }
        C3450J1 c3450j1 = (C3450J1) obj;
        return AbstractC10379bz0.m10859k(this.f28735a, c3450j1.f28735a) && this.f28736b == c3450j1.f28736b;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f28736b) + (this.f28735a.hashCode() * 31);
    }

    public String toString() {
        return "AnrProcessIdentity(processName=" + this.f28735a + ", isMainProcess=" + this.f28736b + ")";
    }

    /* renamed from: a */
    public final C3450J1 m18660a(String str, boolean z) {
        AbstractC10379bz0.m10865q(str, "processName");
        return new C3450J1(str, z);
    }

    /* renamed from: a */
    public static /* synthetic */ C3450J1 m18659a(C3450J1 c3450j1, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = c3450j1.f28735a;
        }
        if ((i & 2) != 0) {
            z = c3450j1.f28736b;
        }
        return c3450j1.m18660a(str, z);
    }
}
