package com.ironsource;

import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.GD0;

/* renamed from: com.ironsource.s */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C5282s {

    /* renamed from: a */
    private final String f37190a;

    /* renamed from: b */
    private final EnumC3458J9 f37191b;

    /* renamed from: c */
    private final boolean f37192c;

    /* renamed from: d */
    private final String f37193d;

    /* renamed from: e */
    private final long f37194e;

    public C5282s(String str, EnumC3458J9 enumC3458J9, boolean z, String str2, long j) {
        AbstractC10379bz0.m10865q(str, "adSourceNameForEvents");
        AbstractC10379bz0.m10865q(enumC3458J9, "instanceType");
        AbstractC10379bz0.m10865q(str2, "providerName");
        this.f37190a = str;
        this.f37191b = enumC3458J9;
        this.f37192c = z;
        this.f37193d = str2;
        this.f37194e = j;
    }

    /* renamed from: a */
    public final String m23593a() {
        return this.f37190a;
    }

    /* renamed from: b */
    public final EnumC3458J9 m23594b() {
        return this.f37191b;
    }

    /* renamed from: c */
    public final boolean m23595c() {
        return this.f37192c;
    }

    /* renamed from: d */
    public final String m23596d() {
        return this.f37193d;
    }

    /* renamed from: e */
    public final long m23597e() {
        return this.f37194e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5282s)) {
            return false;
        }
        C5282s c5282s = (C5282s) obj;
        return AbstractC10379bz0.m10859k(this.f37190a, c5282s.f37190a) && this.f37191b == c5282s.f37191b && this.f37192c == c5282s.f37192c && AbstractC10379bz0.m10859k(this.f37193d, c5282s.f37193d) && this.f37194e == c5282s.f37194e;
    }

    /* renamed from: f */
    public final String m23598f() {
        return this.f37190a;
    }

    /* renamed from: g */
    public final EnumC3458J9 m23599g() {
        return this.f37191b;
    }

    /* renamed from: h */
    public final long m23600h() {
        return this.f37194e;
    }

    public int hashCode() {
        return Long.hashCode(this.f37194e) + AbstractC13186t92.m34585c(AbstractC13186t92.m34587e((this.f37191b.hashCode() + (this.f37190a.hashCode() * 31)) * 31, 31, this.f37192c), 31, this.f37193d);
    }

    /* renamed from: i */
    public final String m23601i() {
        return this.f37193d;
    }

    /* renamed from: j */
    public final boolean m23602j() {
        return this.f37192c;
    }

    public String toString() {
        String str = this.f37190a;
        EnumC3458J9 enumC3458J9 = this.f37191b;
        boolean z = this.f37192c;
        String str2 = this.f37193d;
        long j = this.f37194e;
        StringBuilder sb = new StringBuilder("AdFormatConfig(adSourceNameForEvents=");
        sb.append(str);
        sb.append(", instanceType=");
        sb.append(enumC3458J9);
        sb.append(", isOneFlow=");
        sb.append(z);
        sb.append(", providerName=");
        sb.append(str2);
        sb.append(", loadTimeoutInMillis=");
        return GD0.m2527i(j, ")", sb);
    }

    /* renamed from: a */
    public final C5282s m23592a(String str, EnumC3458J9 enumC3458J9, boolean z, String str2, long j) {
        AbstractC10379bz0.m10865q(str, "adSourceNameForEvents");
        AbstractC10379bz0.m10865q(enumC3458J9, "instanceType");
        AbstractC10379bz0.m10865q(str2, "providerName");
        return new C5282s(str, enumC3458J9, z, str2, j);
    }

    /* renamed from: a */
    public static /* synthetic */ C5282s m23591a(C5282s c5282s, String str, EnumC3458J9 enumC3458J9, boolean z, String str2, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = c5282s.f37190a;
        }
        if ((i & 2) != 0) {
            enumC3458J9 = c5282s.f37191b;
        }
        if ((i & 4) != 0) {
            z = c5282s.f37192c;
        }
        if ((i & 8) != 0) {
            str2 = c5282s.f37193d;
        }
        if ((i & 16) != 0) {
            j = c5282s.f37194e;
        }
        long j2 = j;
        return c5282s.m23592a(str, enumC3458J9, z, str2, j2);
    }
}
