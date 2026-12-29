package androidx.compose.foundation.layout;

import com.unity3d.services.UnityAdsConstants;
import p000.AbstractC10379bz0;
import p000.AbstractC6411d7;
import p000.C0117Bn;
import p000.C0184Cn;
import p000.C0250Dn;
import p000.C10713e11;
import p000.C14046yV0;
import p000.C2025ca;
import p000.EnumC1955bU;
import p000.InterfaceC11202h11;
import p000.InterfaceC7587l7;
import p000.InterfaceC7718n7;

/* renamed from: androidx.compose.foundation.layout.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC1783b {

    /* renamed from: a */
    public static final FillElement f20565a;

    /* renamed from: b */
    public static final FillElement f20566b;

    /* renamed from: c */
    public static final FillElement f20567c;

    /* renamed from: d */
    public static final C1785d f20568d;

    /* renamed from: e */
    public static final C1785d f20569e;

    /* renamed from: f */
    public static final C1785d f20570f;

    /* renamed from: g */
    public static final C1785d f20571g;

    /* renamed from: h */
    public static final C1785d f20572h;

    /* renamed from: i */
    public static final C1785d f20573i;

    static {
        EnumC1955bU enumC1955bU = EnumC1955bU.f21809b;
        f20565a = new FillElement(enumC1955bU, 1.0f, "fillMaxWidth");
        EnumC1955bU enumC1955bU2 = EnumC1955bU.f21808a;
        f20566b = new FillElement(enumC1955bU2, 1.0f, "fillMaxHeight");
        EnumC1955bU enumC1955bU3 = EnumC1955bU.f21810c;
        f20567c = new FillElement(enumC1955bU3, 1.0f, "fillMaxSize");
        C0117Bn c0117Bn = C14046yV0.f61204o;
        int i = 21;
        f20568d = new C1785d(enumC1955bU, false, new C2025ca(c0117Bn, i), c0117Bn, "wrapContentWidth");
        C0117Bn c0117Bn2 = C14046yV0.f61203n;
        f20569e = new C1785d(enumC1955bU, false, new C2025ca(c0117Bn2, i), c0117Bn2, "wrapContentWidth");
        C0184Cn c0184Cn = C14046yV0.f61201l;
        int i2 = 22;
        f20570f = new C1785d(enumC1955bU2, false, new C2025ca(c0184Cn, i2), c0184Cn, "wrapContentHeight");
        C0184Cn c0184Cn2 = C14046yV0.f61200k;
        f20571g = new C1785d(enumC1955bU2, false, new C2025ca(c0184Cn2, i2), c0184Cn2, "wrapContentHeight");
        C0250Dn c0250Dn = C14046yV0.f61195f;
        int i3 = 23;
        f20572h = new C1785d(enumC1955bU3, false, new C2025ca(c0250Dn, i3), c0250Dn, "wrapContentSize");
        C0250Dn c0250Dn2 = C14046yV0.f61191b;
        f20573i = new C1785d(enumC1955bU3, false, new C2025ca(c0250Dn2, i3), c0250Dn2, "wrapContentSize");
    }

    /* renamed from: a */
    public static final InterfaceC11202h11 m9422a(InterfaceC11202h11 interfaceC11202h11, float f, float f2) {
        return interfaceC11202h11.then(new C1784c(f, f2));
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC11202h11 m9423b(float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = Float.NaN;
        }
        if ((i & 2) != 0) {
            f2 = Float.NaN;
        }
        return m9422a(C10713e11.f43760a, f, f2);
    }

    /* renamed from: c */
    public static final InterfaceC11202h11 m9424c(InterfaceC11202h11 interfaceC11202h11, float f) {
        return interfaceC11202h11.then(f == 1.0f ? f20566b : new FillElement(EnumC1955bU.f21808a, f, "fillMaxHeight"));
    }

    /* renamed from: d */
    public static final InterfaceC11202h11 m9425d(InterfaceC11202h11 interfaceC11202h11, float f) {
        return interfaceC11202h11.then(f == 1.0f ? f20565a : new FillElement(EnumC1955bU.f21809b, f, "fillMaxWidth"));
    }

    /* renamed from: e */
    public static final InterfaceC11202h11 m9426e(InterfaceC11202h11 interfaceC11202h11, float f) {
        return interfaceC11202h11.then(new C1782a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, true, 5));
    }

    /* renamed from: f */
    public static final InterfaceC11202h11 m9427f(InterfaceC11202h11 interfaceC11202h11, float f, float f2) {
        return interfaceC11202h11.then(new C1782a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f2, true, 5));
    }

    /* renamed from: g */
    public static /* synthetic */ InterfaceC11202h11 m9428g(InterfaceC11202h11 interfaceC11202h11, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = Float.NaN;
        }
        if ((i & 2) != 0) {
            f2 = Float.NaN;
        }
        return m9427f(interfaceC11202h11, f, f2);
    }

    /* renamed from: h */
    public static final InterfaceC11202h11 m9429h(InterfaceC11202h11 interfaceC11202h11, float f) {
        return interfaceC11202h11.then(new C1782a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, false, 5));
    }

    /* renamed from: i */
    public static final InterfaceC11202h11 m9430i(InterfaceC11202h11 interfaceC11202h11, float f, float f2) {
        return interfaceC11202h11.then(new C1782a(f, f2, f, f2, false));
    }

    /* renamed from: j */
    public static InterfaceC11202h11 m9431j(InterfaceC11202h11 interfaceC11202h11, float f, float f2, float f3, float f4, int i) {
        return interfaceC11202h11.then(new C1782a(f, (i & 2) != 0 ? Float.NaN : f2, (i & 4) != 0 ? Float.NaN : f3, (i & 8) != 0 ? Float.NaN : f4, false));
    }

    /* renamed from: k */
    public static final InterfaceC11202h11 m9432k(float f) {
        return new C1782a(f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, 10);
    }

    /* renamed from: l */
    public static final InterfaceC11202h11 m9433l(InterfaceC11202h11 interfaceC11202h11, float f) {
        return interfaceC11202h11.then(new C1782a(f, f, f, f, true));
    }

    /* renamed from: m */
    public static final InterfaceC11202h11 m9434m(InterfaceC11202h11 interfaceC11202h11, float f, float f2) {
        return interfaceC11202h11.then(new C1782a(f, f2, f, f2, true));
    }

    /* renamed from: n */
    public static final InterfaceC11202h11 m9435n(InterfaceC11202h11 interfaceC11202h11, float f, float f2, float f3, float f4) {
        return interfaceC11202h11.then(new C1782a(f, f2, f3, f4, true));
    }

    /* renamed from: o */
    public static /* synthetic */ InterfaceC11202h11 m9436o(InterfaceC11202h11 interfaceC11202h11, float f, int i) {
        float f2 = AbstractC6411d7.f43093b;
        if ((i & 4) != 0) {
            f2 = Float.NaN;
        }
        return m9435n(interfaceC11202h11, f, Float.NaN, f2, Float.NaN);
    }

    /* renamed from: p */
    public static final InterfaceC11202h11 m9437p(InterfaceC11202h11 interfaceC11202h11, float f) {
        return interfaceC11202h11.then(new C1782a(f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, true, 10));
    }

    /* renamed from: q */
    public static final InterfaceC11202h11 m9438q(InterfaceC11202h11 interfaceC11202h11, float f, float f2) {
        return interfaceC11202h11.then(new C1782a(f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, true, 10));
    }

    /* renamed from: r */
    public static final InterfaceC11202h11 m9439r(InterfaceC11202h11 interfaceC11202h11, InterfaceC7718n7 interfaceC7718n7, boolean z) {
        return interfaceC11202h11.then((!AbstractC10379bz0.m10859k(interfaceC7718n7, C14046yV0.f61201l) || z) ? (!AbstractC10379bz0.m10859k(interfaceC7718n7, C14046yV0.f61200k) || z) ? new C1785d(EnumC1955bU.f21808a, z, new C2025ca(interfaceC7718n7, 22), interfaceC7718n7, "wrapContentHeight") : f20571g : f20570f);
    }

    /* renamed from: t */
    public static InterfaceC11202h11 m9441t(InterfaceC11202h11 interfaceC11202h11, int i) {
        C0250Dn c0250Dn = C14046yV0.f61195f;
        return interfaceC11202h11.then(c0250Dn.equals(c0250Dn) ? f20572h : c0250Dn.equals(C14046yV0.f61191b) ? f20573i : new C1785d(EnumC1955bU.f21810c, false, new C2025ca(c0250Dn, 23), c0250Dn, "wrapContentSize"));
    }

    /* renamed from: u */
    public static final InterfaceC11202h11 m9442u(InterfaceC11202h11 interfaceC11202h11, InterfaceC7587l7 interfaceC7587l7, boolean z) {
        return interfaceC11202h11.then((!AbstractC10379bz0.m10859k(interfaceC7587l7, C14046yV0.f61204o) || z) ? (!AbstractC10379bz0.m10859k(interfaceC7587l7, C14046yV0.f61203n) || z) ? new C1785d(EnumC1955bU.f21809b, z, new C2025ca(interfaceC7587l7, 21), interfaceC7587l7, "wrapContentWidth") : f20569e : f20568d);
    }
}
