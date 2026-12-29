package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class ND1 {

    /* renamed from: a */
    public C0752LC f9982a;

    /* renamed from: b */
    public int f9983b;

    /* renamed from: c */
    public C1009P7 f9984c;

    /* renamed from: d */
    public Function2 f9985d;

    /* renamed from: e */
    public int f9986e;

    /* renamed from: f */
    public A31 f9987f;

    /* renamed from: g */
    public O31 f9988g;

    public ND1(C0752LC c0752lc) {
        this.f9982a = c0752lc;
    }

    /* renamed from: a */
    public static boolean m4903a(C8024rR c8024rR, O31 o31) {
        AbstractC10379bz0.m10863o(c8024rR, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
        InterfaceC10299bX1 interfaceC10299bX1 = c8024rR.f56153c;
        if (interfaceC10299bX1 == null) {
            interfaceC10299bX1 = U81.f15242l;
        }
        return !interfaceC10299bX1.mo7277l(c8024rR.m33820i().f55522f, o31.m5135g(c8024rR));
    }

    /* renamed from: b */
    public final boolean m4904b() {
        if (this.f9982a != null) {
            C1009P7 c1009p7 = this.f9984c;
            if (c1009p7 != null ? c1009p7.m5540a() : false) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public final EnumC12010lz0 m4905c(Object obj) {
        EnumC12010lz0 m4305r;
        C0752LC c0752lc = this.f9982a;
        return (c0752lc == null || (m4305r = c0752lc.m4305r(this, obj)) == null) ? EnumC12010lz0.f51992a : m4305r;
    }

    /* renamed from: d */
    public final void m4906d() {
        C0752LC c0752lc = this.f9982a;
        if (c0752lc != null) {
            c0752lc.f8495o = true;
            c0752lc.f8500t.m5459j();
        }
        this.f9982a = null;
        this.f9987f = null;
        this.f9988g = null;
        this.f9985d = null;
    }

    /* renamed from: e */
    public final void m4907e(boolean z) {
        int i = this.f9983b;
        this.f9983b = z ? i | 32 : i & (-33);
    }
}
