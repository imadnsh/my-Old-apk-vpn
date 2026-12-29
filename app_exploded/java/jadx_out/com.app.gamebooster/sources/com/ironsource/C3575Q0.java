package com.ironsource;

import p000.AbstractC9327Mm1;

/* renamed from: com.ironsource.Q0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3575Q0 {

    /* renamed from: a */
    private final long f29602a;

    public C3575Q0(long j) {
        this.f29602a = j;
    }

    /* renamed from: a */
    public final long m19369a() {
        return this.f29602a;
    }

    /* renamed from: b */
    public final long m19371b() {
        return this.f29602a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3575Q0) && this.f29602a == ((C3575Q0) obj).f29602a;
    }

    public int hashCode() {
        return Long.hashCode(this.f29602a);
    }

    public String toString() {
        return AbstractC9327Mm1.m4806m(this.f29602a, "AdUnitInteractionData(impressionTimeout=", ")");
    }

    /* renamed from: a */
    public final C3575Q0 m19370a(long j) {
        return new C3575Q0(j);
    }

    /* renamed from: a */
    public static /* synthetic */ C3575Q0 m19368a(C3575Q0 c3575q0, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = c3575q0.f29602a;
        }
        return c3575q0.m19370a(j);
    }
}
