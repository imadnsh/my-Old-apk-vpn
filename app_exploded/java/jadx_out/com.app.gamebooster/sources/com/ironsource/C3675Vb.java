package com.ironsource;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.AbstractC9327Mm1;

/* renamed from: com.ironsource.Vb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3675Vb {

    /* renamed from: a */
    private final EnumC3458J9 f30070a;

    /* renamed from: b */
    private final String f30071b;

    /* renamed from: c */
    private final long f30072c;

    /* renamed from: d */
    private final boolean f30073d;

    /* renamed from: e */
    private final boolean f30074e;

    public C3675Vb(EnumC3458J9 enumC3458J9, String str, long j, boolean z, boolean z2) {
        AbstractC10379bz0.m10865q(enumC3458J9, "instanceType");
        AbstractC10379bz0.m10865q(str, "adSourceNameForEvents");
        this.f30070a = enumC3458J9;
        this.f30071b = str;
        this.f30072c = j;
        this.f30073d = z;
        this.f30074e = z2;
    }

    /* renamed from: a */
    public final EnumC3458J9 m19966a() {
        return this.f30070a;
    }

    /* renamed from: b */
    public final String m19968b() {
        return this.f30071b;
    }

    /* renamed from: c */
    public final long m19969c() {
        return this.f30072c;
    }

    /* renamed from: d */
    public final boolean m19970d() {
        return this.f30073d;
    }

    /* renamed from: e */
    public final boolean m19971e() {
        return this.f30074e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3675Vb)) {
            return false;
        }
        C3675Vb c3675Vb = (C3675Vb) obj;
        return this.f30070a == c3675Vb.f30070a && AbstractC10379bz0.m10859k(this.f30071b, c3675Vb.f30071b) && this.f30072c == c3675Vb.f30072c && this.f30073d == c3675Vb.f30073d && this.f30074e == c3675Vb.f30074e;
    }

    /* renamed from: f */
    public final String m19972f() {
        return this.f30071b;
    }

    /* renamed from: g */
    public final EnumC3458J9 m19973g() {
        return this.f30070a;
    }

    /* renamed from: h */
    public final long m19974h() {
        return this.f30072c;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f30074e) + AbstractC13186t92.m34587e(AbstractC9327Mm1.m4799f(AbstractC13186t92.m34585c(this.f30070a.hashCode() * 31, 31, this.f30071b), 31, this.f30072c), 31, this.f30073d);
    }

    /* renamed from: i */
    public final boolean m19975i() {
        return this.f30074e;
    }

    /* renamed from: j */
    public final boolean m19976j() {
        return this.f30073d;
    }

    public String toString() {
        return "LoadTaskConfig(instanceType=" + this.f30070a + ", adSourceNameForEvents=" + this.f30071b + ", loadTimeoutInMills=" + this.f30072c + ", isOneFlow=" + this.f30073d + ", isMultipleAdObjects=" + this.f30074e + ")";
    }

    /* renamed from: a */
    public final C3675Vb m19967a(EnumC3458J9 enumC3458J9, String str, long j, boolean z, boolean z2) {
        AbstractC10379bz0.m10865q(enumC3458J9, "instanceType");
        AbstractC10379bz0.m10865q(str, "adSourceNameForEvents");
        return new C3675Vb(enumC3458J9, str, j, z, z2);
    }

    /* renamed from: a */
    public static /* synthetic */ C3675Vb m19965a(C3675Vb c3675Vb, EnumC3458J9 enumC3458J9, String str, long j, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            enumC3458J9 = c3675Vb.f30070a;
        }
        if ((i & 2) != 0) {
            str = c3675Vb.f30071b;
        }
        if ((i & 4) != 0) {
            j = c3675Vb.f30072c;
        }
        if ((i & 8) != 0) {
            z = c3675Vb.f30073d;
        }
        if ((i & 16) != 0) {
            z2 = c3675Vb.f30074e;
        }
        long j2 = j;
        return c3675Vb.m19967a(enumC3458J9, str, j2, z, z2);
    }

    public /* synthetic */ C3675Vb(EnumC3458J9 enumC3458J9, String str, long j, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC3458J9, str, j, z, (i & 16) != 0 ? true : z2);
    }
}
