package com.ironsource;

import p000.AbstractC10379bz0;
import p000.AbstractC8432xM;
import p000.InterfaceC13254te0;

/* renamed from: com.ironsource.I1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3432I1 {

    /* renamed from: a */
    private final long f28598a;

    /* renamed from: b */
    private final int f28599b;

    /* renamed from: c */
    private final String f28600c;

    /* renamed from: d */
    private final int f28601d;

    /* renamed from: e */
    private final boolean f28602e;

    /* renamed from: f */
    private final String f28603f;

    /* renamed from: g */
    private final InterfaceC13254te0 f28604g;

    public C3432I1(long j, int i, String str, int i2, boolean z, String str2, InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(str, "description");
        AbstractC10379bz0.m10865q(str2, "processName");
        AbstractC10379bz0.m10865q(interfaceC13254te0, "readMainThreadStack");
        this.f28598a = j;
        this.f28599b = i;
        this.f28600c = str;
        this.f28601d = i2;
        this.f28602e = z;
        this.f28603f = str2;
        this.f28604g = interfaceC13254te0;
    }

    /* renamed from: a */
    public final long m18566a() {
        return this.f28598a;
    }

    /* renamed from: b */
    public final int m18568b() {
        return this.f28599b;
    }

    /* renamed from: c */
    public final String m18569c() {
        return this.f28600c;
    }

    /* renamed from: d */
    public final int m18570d() {
        return this.f28601d;
    }

    /* renamed from: e */
    public final boolean m18571e() {
        return this.f28602e;
    }

    public boolean equals(Object obj) {
        return this == obj;
    }

    /* renamed from: f */
    public final String m18572f() {
        return this.f28603f;
    }

    /* renamed from: g */
    public final InterfaceC13254te0 m18573g() {
        return this.f28604g;
    }

    /* renamed from: h */
    public final String m18574h() {
        return this.f28600c;
    }

    public int hashCode() {
        return System.identityHashCode(this);
    }

    /* renamed from: i */
    public final int m18575i() {
        return this.f28599b;
    }

    /* renamed from: j */
    public final String m18576j() {
        return this.f28603f;
    }

    /* renamed from: k */
    public final InterfaceC13254te0 m18577k() {
        return this.f28604g;
    }

    /* renamed from: l */
    public final int m18578l() {
        return this.f28601d;
    }

    /* renamed from: m */
    public final long m18579m() {
        return this.f28598a;
    }

    /* renamed from: n */
    public final boolean m18580n() {
        return this.f28602e;
    }

    public String toString() {
        long j = this.f28598a;
        int i = this.f28599b;
        String str = this.f28600c;
        int i2 = this.f28601d;
        boolean z = this.f28602e;
        String str2 = this.f28603f;
        InterfaceC13254te0 interfaceC13254te0 = this.f28604g;
        StringBuilder sb = new StringBuilder("AnrExitRecord(timestampMillis=");
        sb.append(j);
        sb.append(", importance=");
        sb.append(i);
        AbstractC8432xM.m35733s(i2, ", description=", str, ", reason=", sb);
        sb.append(", isAnrReason=");
        sb.append(z);
        sb.append(", processName=");
        sb.append(str2);
        sb.append(", readMainThreadStack=");
        sb.append(interfaceC13254te0);
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: a */
    public final C3432I1 m18567a(long j, int i, String str, int i2, boolean z, String str2, InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(str, "description");
        AbstractC10379bz0.m10865q(str2, "processName");
        AbstractC10379bz0.m10865q(interfaceC13254te0, "readMainThreadStack");
        return new C3432I1(j, i, str, i2, z, str2, interfaceC13254te0);
    }

    /* renamed from: a */
    public static /* synthetic */ C3432I1 m18565a(C3432I1 c3432i1, long j, int i, String str, int i2, boolean z, String str2, InterfaceC13254te0 interfaceC13254te0, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            j = c3432i1.f28598a;
        }
        long j2 = j;
        if ((i3 & 2) != 0) {
            i = c3432i1.f28599b;
        }
        int i4 = i;
        if ((i3 & 4) != 0) {
            str = c3432i1.f28600c;
        }
        String str3 = str;
        if ((i3 & 8) != 0) {
            i2 = c3432i1.f28601d;
        }
        int i5 = i2;
        if ((i3 & 16) != 0) {
            z = c3432i1.f28602e;
        }
        return c3432i1.m18567a(j2, i4, str3, i5, z, (i3 & 32) != 0 ? c3432i1.f28603f : str2, (i3 & 64) != 0 ? c3432i1.f28604g : interfaceC13254te0);
    }
}
