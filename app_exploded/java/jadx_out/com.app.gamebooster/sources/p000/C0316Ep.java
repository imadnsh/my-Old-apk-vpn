package p000;

import android.content.Context;
import com.unity3d.services.UnityAdsConstants;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: Ep */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0316Ep {

    /* renamed from: a */
    public C11257hN0 f3728a = null;

    /* renamed from: b */
    public C11257hN0 f3729b = null;

    /* renamed from: c */
    public C11257hN0 f3730c = null;

    /* renamed from: d */
    public C11257hN0 f3731d = null;

    /* renamed from: e */
    public C11257hN0 f3732e = null;

    /* renamed from: f */
    public C11257hN0 f3733f = null;

    /* renamed from: g */
    public C11257hN0 f3734g = null;

    /* renamed from: h */
    public C11257hN0 f3735h = null;

    /* renamed from: i */
    public C11257hN0 f3736i = null;

    /* renamed from: j */
    public C11257hN0 f3737j = null;

    /* renamed from: k */
    public C11257hN0 f3738k = null;

    /* renamed from: l */
    public C11257hN0 f3739l = null;

    /* renamed from: m */
    public C11257hN0 f3740m = null;

    /* renamed from: a */
    public static C1538XC m2008a(C0018AG c0018ag, C0018AG c0018ag2, C0018AG c0018ag3, C0018AG c0018ag4, float f, float f2) {
        float f3 = c0018ag.f129b;
        float f4 = c0018ag3.f129b;
        float f5 = f3 + f4;
        float f6 = c0018ag.f128a;
        float f7 = c0018ag2.f128a;
        float f8 = f6 + f7;
        float f9 = c0018ag2.f129b;
        float f10 = c0018ag4.f129b;
        float f11 = f9 + f10;
        float f12 = c0018ag3.f128a;
        float f13 = c0018ag4.f128a;
        float f14 = f12 + f13;
        float f15 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        float min = f5 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? Math.min(f2 / f5, 1.0f) : 0.0f;
        float min2 = f8 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? Math.min(f / f8, 1.0f) : 0.0f;
        float min3 = f11 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? Math.min(f2 / f11, 1.0f) : 0.0f;
        if (f14 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            f15 = Math.min(f / f14, 1.0f);
        }
        return new C1538XC(new C0018AG(Math.min(min2, min) * f6, Math.min(min2, min) * f3), new C0018AG(Math.min(min3, min2) * f7, Math.min(min3, min2) * f9), new C0018AG(Math.min(f15, min) * f12, Math.min(f15, min) * f4), new C0018AG(Math.min(f15, min3) * f13, Math.min(f15, min3) * f10));
    }

    /* renamed from: b */
    public final C11257hN0 m2009b(EnumC0252Dp enumC0252Dp) {
        AbstractC10379bz0.m10865q(enumC0252Dp, "property");
        switch (enumC0252Dp.ordinal()) {
            case 0:
                return this.f3728a;
            case 1:
                return this.f3729b;
            case 2:
                return this.f3730c;
            case 3:
                return this.f3732e;
            case 4:
                return this.f3731d;
            case 5:
                return this.f3733f;
            case 6:
                return this.f3734g;
            case 7:
                return this.f3735h;
            case 8:
                return this.f3736i;
            case 9:
                return this.f3740m;
            case 10:
                return this.f3739l;
            case 11:
                return this.f3738k;
            case 12:
                return this.f3737j;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* renamed from: c */
    public final boolean m2010c() {
        return (this.f3728a == null && this.f3729b == null && this.f3730c == null && this.f3731d == null && this.f3732e == null && this.f3733f == null && this.f3734g == null && this.f3735h == null && this.f3736i == null && this.f3737j == null && this.f3738k == null && this.f3739l == null && this.f3740m == null) ? false : true;
    }

    /* renamed from: d */
    public final C1538XC m2011d(int i, Context context, float f, float f2) {
        AbstractC10379bz0.m10865q(context, "context");
        C0018AG c0018ag = new C0018AG(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        if (i == 0) {
            C11257hN0 c11257hN0 = this.f3737j;
            if (c11257hN0 == null && (c11257hN0 = this.f3733f) == null && (c11257hN0 = this.f3729b) == null) {
                c11257hN0 = this.f3728a;
            }
            C0018AG c0018ag2 = c11257hN0 != null ? new C0018AG(c11257hN0, f, f2) : c0018ag;
            C11257hN0 c11257hN02 = this.f3739l;
            if (c11257hN02 == null && (c11257hN02 = this.f3734g) == null && (c11257hN02 = this.f3730c) == null) {
                c11257hN02 = this.f3728a;
            }
            C0018AG c0018ag3 = c11257hN02 != null ? new C0018AG(c11257hN02, f, f2) : c0018ag;
            C11257hN0 c11257hN03 = this.f3738k;
            if (c11257hN03 == null && (c11257hN03 = this.f3735h) == null && (c11257hN03 = this.f3731d) == null) {
                c11257hN03 = this.f3728a;
            }
            C0018AG c0018ag4 = c11257hN03 != null ? new C0018AG(c11257hN03, f, f2) : c0018ag;
            C11257hN0 c11257hN04 = this.f3740m;
            if (c11257hN04 == null && (c11257hN04 = this.f3736i) == null && (c11257hN04 = this.f3732e) == null) {
                c11257hN04 = this.f3728a;
            }
            if (c11257hN04 != null) {
                c0018ag = new C0018AG(c11257hN04, f, f2);
            }
            return m2008a(c0018ag2, c0018ag3, c0018ag4, c0018ag, f, f2);
        }
        if (i != 1) {
            throw new IllegalArgumentException("Expected?.resolved layout direction");
        }
        if (context.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).getBoolean("RCTI18nUtil_makeRTLFlipLeftAndRightStyles", true)) {
            C11257hN0 c11257hN05 = this.f3739l;
            if (c11257hN05 == null && (c11257hN05 = this.f3734g) == null && (c11257hN05 = this.f3730c) == null) {
                c11257hN05 = this.f3728a;
            }
            C0018AG c0018ag5 = c11257hN05 != null ? new C0018AG(c11257hN05, f, f2) : c0018ag;
            C11257hN0 c11257hN06 = this.f3737j;
            if (c11257hN06 == null && (c11257hN06 = this.f3733f) == null && (c11257hN06 = this.f3729b) == null) {
                c11257hN06 = this.f3728a;
            }
            C0018AG c0018ag6 = c11257hN06 != null ? new C0018AG(c11257hN06, f, f2) : c0018ag;
            C11257hN0 c11257hN07 = this.f3740m;
            if (c11257hN07 == null && (c11257hN07 = this.f3736i) == null && (c11257hN07 = this.f3732e) == null) {
                c11257hN07 = this.f3728a;
            }
            C0018AG c0018ag7 = c11257hN07 != null ? new C0018AG(c11257hN07, f, f2) : c0018ag;
            C11257hN0 c11257hN08 = this.f3738k;
            if (c11257hN08 == null && (c11257hN08 = this.f3735h) == null && (c11257hN08 = this.f3731d) == null) {
                c11257hN08 = this.f3728a;
            }
            if (c11257hN08 != null) {
                c0018ag = new C0018AG(c11257hN08, f, f2);
            }
            return m2008a(c0018ag5, c0018ag6, c0018ag7, c0018ag, f, f2);
        }
        C11257hN0 c11257hN09 = this.f3739l;
        if (c11257hN09 == null && (c11257hN09 = this.f3734g) == null && (c11257hN09 = this.f3729b) == null) {
            c11257hN09 = this.f3728a;
        }
        C0018AG c0018ag8 = c11257hN09 != null ? new C0018AG(c11257hN09, f, f2) : c0018ag;
        C11257hN0 c11257hN010 = this.f3737j;
        if (c11257hN010 == null && (c11257hN010 = this.f3733f) == null && (c11257hN010 = this.f3730c) == null) {
            c11257hN010 = this.f3728a;
        }
        C0018AG c0018ag9 = c11257hN010 != null ? new C0018AG(c11257hN010, f, f2) : c0018ag;
        C11257hN0 c11257hN011 = this.f3740m;
        if (c11257hN011 == null && (c11257hN011 = this.f3735h) == null && (c11257hN011 = this.f3731d) == null) {
            c11257hN011 = this.f3728a;
        }
        C0018AG c0018ag10 = c11257hN011 != null ? new C0018AG(c11257hN011, f, f2) : c0018ag;
        C11257hN0 c11257hN012 = this.f3738k;
        if (c11257hN012 == null && (c11257hN012 = this.f3736i) == null && (c11257hN012 = this.f3732e) == null) {
            c11257hN012 = this.f3728a;
        }
        if (c11257hN012 != null) {
            c0018ag = new C0018AG(c11257hN012, f, f2);
        }
        return m2008a(c0018ag8, c0018ag9, c0018ag10, c0018ag, f, f2);
    }

    /* renamed from: e */
    public final void m2012e(EnumC0252Dp enumC0252Dp, C11257hN0 c11257hN0) {
        AbstractC10379bz0.m10865q(enumC0252Dp, "property");
        switch (enumC0252Dp.ordinal()) {
            case 0:
                this.f3728a = c11257hN0;
                return;
            case 1:
                this.f3729b = c11257hN0;
                return;
            case 2:
                this.f3730c = c11257hN0;
                return;
            case 3:
                this.f3732e = c11257hN0;
                return;
            case 4:
                this.f3731d = c11257hN0;
                return;
            case 5:
                this.f3733f = c11257hN0;
                return;
            case 6:
                this.f3734g = c11257hN0;
                return;
            case 7:
                this.f3735h = c11257hN0;
                return;
            case 8:
                this.f3736i = c11257hN0;
                return;
            case 9:
                this.f3740m = c11257hN0;
                return;
            case 10:
                this.f3739l = c11257hN0;
                return;
            case 11:
                this.f3738k = c11257hN0;
                return;
            case 12:
                this.f3737j = c11257hN0;
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0316Ep)) {
            return false;
        }
        C0316Ep c0316Ep = (C0316Ep) obj;
        return AbstractC10379bz0.m10859k(this.f3728a, c0316Ep.f3728a) && AbstractC10379bz0.m10859k(this.f3729b, c0316Ep.f3729b) && AbstractC10379bz0.m10859k(this.f3730c, c0316Ep.f3730c) && AbstractC10379bz0.m10859k(this.f3731d, c0316Ep.f3731d) && AbstractC10379bz0.m10859k(this.f3732e, c0316Ep.f3732e) && AbstractC10379bz0.m10859k(this.f3733f, c0316Ep.f3733f) && AbstractC10379bz0.m10859k(this.f3734g, c0316Ep.f3734g) && AbstractC10379bz0.m10859k(this.f3735h, c0316Ep.f3735h) && AbstractC10379bz0.m10859k(this.f3736i, c0316Ep.f3736i) && AbstractC10379bz0.m10859k(this.f3737j, c0316Ep.f3737j) && AbstractC10379bz0.m10859k(this.f3738k, c0316Ep.f3738k) && AbstractC10379bz0.m10859k(this.f3739l, c0316Ep.f3739l) && AbstractC10379bz0.m10859k(this.f3740m, c0316Ep.f3740m);
    }

    public final int hashCode() {
        C11257hN0 c11257hN0 = this.f3728a;
        int hashCode = (c11257hN0 == null ? 0 : c11257hN0.hashCode()) * 31;
        C11257hN0 c11257hN02 = this.f3729b;
        int hashCode2 = (hashCode + (c11257hN02 == null ? 0 : c11257hN02.hashCode())) * 31;
        C11257hN0 c11257hN03 = this.f3730c;
        int hashCode3 = (hashCode2 + (c11257hN03 == null ? 0 : c11257hN03.hashCode())) * 31;
        C11257hN0 c11257hN04 = this.f3731d;
        int hashCode4 = (hashCode3 + (c11257hN04 == null ? 0 : c11257hN04.hashCode())) * 31;
        C11257hN0 c11257hN05 = this.f3732e;
        int hashCode5 = (hashCode4 + (c11257hN05 == null ? 0 : c11257hN05.hashCode())) * 31;
        C11257hN0 c11257hN06 = this.f3733f;
        int hashCode6 = (hashCode5 + (c11257hN06 == null ? 0 : c11257hN06.hashCode())) * 31;
        C11257hN0 c11257hN07 = this.f3734g;
        int hashCode7 = (hashCode6 + (c11257hN07 == null ? 0 : c11257hN07.hashCode())) * 31;
        C11257hN0 c11257hN08 = this.f3735h;
        int hashCode8 = (hashCode7 + (c11257hN08 == null ? 0 : c11257hN08.hashCode())) * 31;
        C11257hN0 c11257hN09 = this.f3736i;
        int hashCode9 = (hashCode8 + (c11257hN09 == null ? 0 : c11257hN09.hashCode())) * 31;
        C11257hN0 c11257hN010 = this.f3737j;
        int hashCode10 = (hashCode9 + (c11257hN010 == null ? 0 : c11257hN010.hashCode())) * 31;
        C11257hN0 c11257hN011 = this.f3738k;
        int hashCode11 = (hashCode10 + (c11257hN011 == null ? 0 : c11257hN011.hashCode())) * 31;
        C11257hN0 c11257hN012 = this.f3739l;
        int hashCode12 = (hashCode11 + (c11257hN012 == null ? 0 : c11257hN012.hashCode())) * 31;
        C11257hN0 c11257hN013 = this.f3740m;
        return hashCode12 + (c11257hN013 != null ? c11257hN013.hashCode() : 0);
    }

    public final String toString() {
        return "BorderRadiusStyle(uniform=" + this.f3728a + ", topLeft=" + this.f3729b + ", topRight=" + this.f3730c + ", bottomLeft=" + this.f3731d + ", bottomRight=" + this.f3732e + ", topStart=" + this.f3733f + ", topEnd=" + this.f3734g + ", bottomStart=" + this.f3735h + ", bottomEnd=" + this.f3736i + ", startStart=" + this.f3737j + ", startEnd=" + this.f3738k + ", endStart=" + this.f3739l + ", endEnd=" + this.f3740m + ")";
    }
}
