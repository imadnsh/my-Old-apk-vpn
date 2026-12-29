package com.ironsource;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: com.ironsource.od */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5220od {

    /* renamed from: a */
    private final boolean f36963a;

    /* renamed from: b */
    private final int f36964b;

    /* JADX WARN: Multi-variable type inference failed */
    public C5220od() {
        this(false, 0 == true ? 1 : 0, 3, null);
    }

    /* renamed from: a */
    public final boolean m23344a() {
        return this.f36963a;
    }

    /* renamed from: b */
    public final int m23345b() {
        return this.f36964b;
    }

    /* renamed from: c */
    public final int m23346c() {
        return this.f36964b;
    }

    /* renamed from: d */
    public final boolean m23347d() {
        return this.f36963a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5220od)) {
            return false;
        }
        C5220od c5220od = (C5220od) obj;
        return this.f36963a == c5220od.f36963a && this.f36964b == c5220od.f36964b;
    }

    public int hashCode() {
        return Integer.hashCode(this.f36964b) + (Boolean.hashCode(this.f36963a) * 31);
    }

    public String toString() {
        return "OpenUrlConfigurations(isImmersive=" + this.f36963a + ", flags=" + this.f36964b + ")";
    }

    public C5220od(boolean z, int i) {
        this.f36963a = z;
        this.f36964b = i;
    }

    /* renamed from: a */
    public final C5220od m23343a(boolean z, int i) {
        return new C5220od(z, i);
    }

    /* renamed from: a */
    public static /* synthetic */ C5220od m23342a(C5220od c5220od, boolean z, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = c5220od.f36963a;
        }
        if ((i2 & 2) != 0) {
            i = c5220od.f36964b;
        }
        return c5220od.m23343a(z, i);
    }

    public /* synthetic */ C5220od(boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? 805306368 : i);
    }
}
