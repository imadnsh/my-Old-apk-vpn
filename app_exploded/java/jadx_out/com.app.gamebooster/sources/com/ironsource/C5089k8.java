package com.ironsource;

import p000.GD0;

/* renamed from: com.ironsource.k8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5089k8 {

    /* renamed from: a */
    private final int f35403a;

    /* renamed from: b */
    private final int f35404b;

    public C5089k8(int i, int i2) {
        this.f35403a = i;
        this.f35404b = i2;
    }

    /* renamed from: a */
    public final int m22186a() {
        return this.f35403a;
    }

    /* renamed from: b */
    public final int m22188b() {
        return this.f35404b;
    }

    /* renamed from: c */
    public final int m22189c() {
        return this.f35404b;
    }

    /* renamed from: d */
    public final int m22190d() {
        return this.f35403a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5089k8)) {
            return false;
        }
        C5089k8 c5089k8 = (C5089k8) obj;
        return this.f35403a == c5089k8.f35403a && this.f35404b == c5089k8.f35404b;
    }

    public int hashCode() {
        return Integer.hashCode(this.f35404b) + (Integer.hashCode(this.f35403a) * 31);
    }

    public String toString() {
        return GD0.m2525g(this.f35403a, "ISContainerParams(width=", this.f35404b, ", height=", ")");
    }

    /* renamed from: a */
    public final C5089k8 m22187a(int i, int i2) {
        return new C5089k8(i, i2);
    }

    /* renamed from: a */
    public static /* synthetic */ C5089k8 m22185a(C5089k8 c5089k8, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = c5089k8.f35403a;
        }
        if ((i3 & 2) != 0) {
            i2 = c5089k8.f35404b;
        }
        return c5089k8.m22187a(i, i2);
    }
}
