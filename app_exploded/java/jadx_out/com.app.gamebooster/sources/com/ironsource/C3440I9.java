package com.ironsource;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;
import p000.GD0;

/* renamed from: com.ironsource.I9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3440I9 {

    /* renamed from: a */
    private final String f28607a;

    /* renamed from: b */
    private final int f28608b;

    /* renamed from: c */
    private final String f28609c;

    public C3440I9() {
        this(null, 0, null, 7, null);
    }

    /* renamed from: a */
    public final String m18599a() {
        return this.f28607a;
    }

    /* renamed from: b */
    public final int m18600b() {
        return this.f28608b;
    }

    /* renamed from: c */
    public final String m18601c() {
        return this.f28609c;
    }

    /* renamed from: d */
    public final String m18602d() {
        return this.f28609c;
    }

    /* renamed from: e */
    public final String m18603e() {
        return this.f28607a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3440I9)) {
            return false;
        }
        C3440I9 c3440i9 = (C3440I9) obj;
        return AbstractC10379bz0.m10859k(this.f28607a, c3440i9.f28607a) && this.f28608b == c3440i9.f28608b && AbstractC10379bz0.m10859k(this.f28609c, c3440i9.f28609c);
    }

    /* renamed from: f */
    public final int m18604f() {
        return this.f28608b;
    }

    public int hashCode() {
        int m2519a = GD0.m2519a(this.f28608b, this.f28607a.hashCode() * 31, 31);
        String str = this.f28609c;
        return m2519a + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return AbstractC0804Lz.m4595l(this.f28609c, ")", AbstractC8323vk.m35206q("InstanceInformation(instanceId=", this.f28607a, ", instanceType=", this.f28608b, ", dynamicDemandSourceId="));
    }

    public C3440I9(String str, int i, String str2) {
        AbstractC10379bz0.m10865q(str, "instanceId");
        this.f28607a = str;
        this.f28608b = i;
        this.f28609c = str2;
    }

    /* renamed from: a */
    public final C3440I9 m18598a(String str, int i, String str2) {
        AbstractC10379bz0.m10865q(str, "instanceId");
        return new C3440I9(str, i, str2);
    }

    /* renamed from: a */
    public static /* synthetic */ C3440I9 m18597a(C3440I9 c3440i9, String str, int i, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = c3440i9.f28607a;
        }
        if ((i2 & 2) != 0) {
            i = c3440i9.f28608b;
        }
        if ((i2 & 4) != 0) {
            str2 = c3440i9.f28609c;
        }
        return c3440i9.m18598a(str, i, str2);
    }

    public /* synthetic */ C3440I9(String str, int i, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? "" : str2);
    }
}
