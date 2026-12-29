package p000;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import com.ironsource.C4933c7;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.services.UnityAdsConstants;
import java.lang.ref.WeakReference;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class TG0 {

    /* renamed from: b */
    public static WX1 f14606b;

    /* renamed from: a */
    public static final LinearInterpolator f14605a = new LinearInterpolator();

    /* renamed from: c */
    public static final C9568Qz0 f14607c = C9568Qz0.m6130w("t", "s", "e", "o", "i", "h", "to", C4933c7.f34623H0);

    /* renamed from: d */
    public static final C9568Qz0 f14608d = C9568Qz0.m6130w("x", "y");

    /* renamed from: a */
    public static Interpolator m6986a(PointF pointF, PointF pointF2) {
        WeakReference weakReference;
        Interpolator pathInterpolator;
        pointF.x = AbstractC14135z01.m36259b(pointF.x, -1.0f, 1.0f);
        pointF.y = AbstractC14135z01.m36259b(pointF.y, -100.0f, 100.0f);
        pointF2.x = AbstractC14135z01.m36259b(pointF2.x, -1.0f, 1.0f);
        float m36259b = AbstractC14135z01.m36259b(pointF2.y, -100.0f, 100.0f);
        pointF2.y = m36259b;
        float f = pointF.x;
        float f2 = pointF.y;
        float f3 = pointF2.x;
        Matrix matrix = AbstractC11644jl2.f50351a;
        int i = f != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? (int) (IronSourceError.ERROR_NON_EXISTENT_INSTANCE * f) : 17;
        if (f2 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            i = (int) (i * 31 * f2);
        }
        if (f3 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            i = (int) (i * 31 * f3);
        }
        if (m36259b != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            i = (int) (i * 31 * m36259b);
        }
        synchronized (TG0.class) {
            if (f14606b == null) {
                f14606b = new WX1(0);
            }
            weakReference = (WeakReference) f14606b.m7962c(i);
        }
        Interpolator interpolator = weakReference != null ? (Interpolator) weakReference.get() : null;
        if (weakReference != null && interpolator != null) {
            return interpolator;
        }
        try {
            pathInterpolator = new PathInterpolator(pointF.x, pointF.y, pointF2.x, pointF2.y);
        } catch (IllegalArgumentException e) {
            pathInterpolator = "The Path cannot loop back on itself.".equals(e.getMessage()) ? new PathInterpolator(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT), pointF2.y) : new LinearInterpolator();
        }
        try {
            WeakReference weakReference2 = new WeakReference(pathInterpolator);
            synchronized (TG0.class) {
                f14606b.m7963d(i, weakReference2);
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
        return pathInterpolator;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x002d. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.view.animation.Interpolator] */
    /* JADX WARN: Type inference failed for: r8v2, types: [android.view.animation.Interpolator] */
    /* renamed from: b */
    public static RG0 m6987b(AbstractC12704qC0 abstractC12704qC0, C13393uU0 c13393uU0, float f, Nl2 nl2, boolean z, boolean z2) {
        Object obj;
        LinearInterpolator m6986a;
        Interpolator m6986a2;
        Interpolator m6986a3;
        Object obj2;
        C9568Qz0 c9568Qz0;
        C9568Qz0 c9568Qz02;
        PointF pointF;
        C9568Qz0 c9568Qz03 = f14607c;
        LinearInterpolator linearInterpolator = f14605a;
        if (!z || !z2) {
            C9568Qz0 c9568Qz04 = c9568Qz03;
            if (!z) {
                return new RG0(nl2.mo3552i(abstractC12704qC0, f));
            }
            abstractC12704qC0.beginObject();
            PointF pointF2 = null;
            PointF pointF3 = null;
            PointF pointF4 = null;
            PointF pointF5 = null;
            boolean z3 = false;
            Object obj3 = null;
            float f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            Object obj4 = null;
            while (abstractC12704qC0.hasNext()) {
                C9568Qz0 c9568Qz05 = c9568Qz04;
                switch (abstractC12704qC0.mo2243i(c9568Qz05)) {
                    case 0:
                        c9568Qz04 = c9568Qz05;
                        f2 = (float) abstractC12704qC0.nextDouble();
                        continue;
                    case 1:
                        obj3 = nl2.mo3552i(abstractC12704qC0, f);
                        break;
                    case 2:
                        obj4 = nl2.mo3552i(abstractC12704qC0, f);
                        break;
                    case 3:
                        pointF5 = GC0.m2509b(abstractC12704qC0, 1.0f);
                        break;
                    case 4:
                        pointF2 = GC0.m2509b(abstractC12704qC0, 1.0f);
                        break;
                    case 5:
                        if (abstractC12704qC0.nextInt() != 1) {
                            z3 = false;
                            break;
                        } else {
                            z3 = true;
                            break;
                        }
                    case 6:
                        pointF3 = GC0.m2509b(abstractC12704qC0, f);
                        break;
                    case 7:
                        pointF4 = GC0.m2509b(abstractC12704qC0, f);
                        break;
                    default:
                        abstractC12704qC0.skipValue();
                        break;
                }
                c9568Qz04 = c9568Qz05;
            }
            abstractC12704qC0.endObject();
            if (z3) {
                obj = obj3;
            } else {
                if (pointF5 != null && pointF2 != null) {
                    m6986a = m6986a(pointF5, pointF2);
                    obj = obj4;
                    RG0 rg0 = new RG0(c13393uU0, obj3, obj, m6986a, f2, (Float) null);
                    rg0.f13003o = pointF3;
                    rg0.f13004p = pointF4;
                    return rg0;
                }
                obj = obj4;
            }
            m6986a = linearInterpolator;
            RG0 rg02 = new RG0(c13393uU0, obj3, obj, m6986a, f2, (Float) null);
            rg02.f13003o = pointF3;
            rg02.f13004p = pointF4;
            return rg02;
        }
        abstractC12704qC0.beginObject();
        PointF pointF6 = null;
        PointF pointF7 = null;
        PointF pointF8 = null;
        boolean z4 = false;
        PointF pointF9 = null;
        PointF pointF10 = null;
        PointF pointF11 = null;
        Object obj5 = null;
        PointF pointF12 = null;
        PointF pointF13 = null;
        float f3 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        Object obj6 = null;
        while (abstractC12704qC0.hasNext()) {
            int mo2243i = abstractC12704qC0.mo2243i(c9568Qz03);
            C9568Qz0 c9568Qz06 = f14608d;
            LinearInterpolator linearInterpolator2 = linearInterpolator;
            switch (mo2243i) {
                case 0:
                    c9568Qz0 = c9568Qz03;
                    f3 = (float) abstractC12704qC0.nextDouble();
                    linearInterpolator = linearInterpolator2;
                    c9568Qz03 = c9568Qz0;
                    break;
                case 1:
                    c9568Qz0 = c9568Qz03;
                    obj5 = nl2.mo3552i(abstractC12704qC0, f);
                    linearInterpolator = linearInterpolator2;
                    c9568Qz03 = c9568Qz0;
                    break;
                case 2:
                    c9568Qz0 = c9568Qz03;
                    obj6 = nl2.mo3552i(abstractC12704qC0, f);
                    linearInterpolator = linearInterpolator2;
                    c9568Qz03 = c9568Qz0;
                    break;
                case 3:
                    c9568Qz0 = c9568Qz03;
                    boolean z5 = z4;
                    Object obj7 = obj5;
                    PointF pointF14 = pointF12;
                    if (abstractC12704qC0.mo2240g() == 3) {
                        abstractC12704qC0.beginObject();
                        float f4 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        float f5 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        float f6 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        float f7 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        while (abstractC12704qC0.hasNext()) {
                            int mo2243i2 = abstractC12704qC0.mo2243i(c9568Qz06);
                            if (mo2243i2 != 0) {
                                if (mo2243i2 != 1) {
                                    abstractC12704qC0.skipValue();
                                } else if (abstractC12704qC0.mo2240g() == 7) {
                                    f7 = (float) abstractC12704qC0.nextDouble();
                                    f5 = f7;
                                } else {
                                    abstractC12704qC0.beginArray();
                                    f5 = (float) abstractC12704qC0.nextDouble();
                                    f7 = abstractC12704qC0.mo2240g() == 7 ? (float) abstractC12704qC0.nextDouble() : f5;
                                    abstractC12704qC0.endArray();
                                }
                            } else if (abstractC12704qC0.mo2240g() == 7) {
                                f6 = (float) abstractC12704qC0.nextDouble();
                                f4 = f6;
                            } else {
                                abstractC12704qC0.beginArray();
                                f4 = (float) abstractC12704qC0.nextDouble();
                                f6 = abstractC12704qC0.mo2240g() == 7 ? (float) abstractC12704qC0.nextDouble() : f4;
                                abstractC12704qC0.endArray();
                            }
                        }
                        PointF pointF15 = new PointF(f4, f5);
                        pointF12 = new PointF(f6, f7);
                        abstractC12704qC0.endObject();
                        pointF11 = pointF15;
                    } else {
                        pointF9 = GC0.m2509b(abstractC12704qC0, f);
                        pointF12 = pointF14;
                    }
                    z4 = z5;
                    linearInterpolator = linearInterpolator2;
                    obj5 = obj7;
                    c9568Qz03 = c9568Qz0;
                    break;
                case 4:
                    boolean z6 = z4;
                    if (abstractC12704qC0.mo2240g() == 3) {
                        abstractC12704qC0.beginObject();
                        float f8 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        float f9 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        float f10 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        float f11 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        while (abstractC12704qC0.hasNext()) {
                            Object obj8 = obj5;
                            int mo2243i3 = abstractC12704qC0.mo2243i(c9568Qz06);
                            if (mo2243i3 != 0) {
                                c9568Qz02 = c9568Qz03;
                                if (mo2243i3 != 1) {
                                    abstractC12704qC0.skipValue();
                                } else if (abstractC12704qC0.mo2240g() == 7) {
                                    f11 = (float) abstractC12704qC0.nextDouble();
                                    pointF12 = pointF12;
                                    f9 = f11;
                                } else {
                                    pointF = pointF12;
                                    abstractC12704qC0.beginArray();
                                    f9 = (float) abstractC12704qC0.nextDouble();
                                    f11 = abstractC12704qC0.mo2240g() == 7 ? (float) abstractC12704qC0.nextDouble() : f9;
                                    abstractC12704qC0.endArray();
                                    pointF12 = pointF;
                                }
                            } else {
                                c9568Qz02 = c9568Qz03;
                                pointF = pointF12;
                                if (abstractC12704qC0.mo2240g() == 7) {
                                    f10 = (float) abstractC12704qC0.nextDouble();
                                    pointF12 = pointF;
                                    f8 = f10;
                                } else {
                                    abstractC12704qC0.beginArray();
                                    f8 = (float) abstractC12704qC0.nextDouble();
                                    f10 = abstractC12704qC0.mo2240g() == 7 ? (float) abstractC12704qC0.nextDouble() : f8;
                                    abstractC12704qC0.endArray();
                                    pointF12 = pointF;
                                }
                            }
                            obj5 = obj8;
                            c9568Qz03 = c9568Qz02;
                        }
                        c9568Qz0 = c9568Qz03;
                        PointF pointF16 = new PointF(f8, f9);
                        pointF6 = new PointF(f10, f11);
                        abstractC12704qC0.endObject();
                        pointF13 = pointF16;
                    } else {
                        c9568Qz0 = c9568Qz03;
                        pointF10 = GC0.m2509b(abstractC12704qC0, f);
                    }
                    z4 = z6;
                    linearInterpolator = linearInterpolator2;
                    c9568Qz03 = c9568Qz0;
                    break;
                case 5:
                    z4 = abstractC12704qC0.nextInt() == 1;
                    linearInterpolator = linearInterpolator2;
                    break;
                case 6:
                    pointF7 = GC0.m2509b(abstractC12704qC0, f);
                    linearInterpolator = linearInterpolator2;
                    break;
                case 7:
                    pointF8 = GC0.m2509b(abstractC12704qC0, f);
                    linearInterpolator = linearInterpolator2;
                    break;
                default:
                    abstractC12704qC0.skipValue();
                    linearInterpolator = linearInterpolator2;
                    break;
            }
        }
        LinearInterpolator linearInterpolator3 = linearInterpolator;
        boolean z7 = z4;
        Object obj9 = obj5;
        PointF pointF17 = pointF12;
        abstractC12704qC0.endObject();
        if (z7) {
            obj2 = obj9;
        } else {
            if (pointF9 != null && pointF10 != null) {
                linearInterpolator3 = m6986a(pointF9, pointF10);
            } else if (pointF11 != null && pointF17 != null && pointF13 != null && pointF6 != null) {
                m6986a2 = m6986a(pointF11, pointF13);
                m6986a3 = m6986a(pointF17, pointF6);
                obj2 = obj6;
                linearInterpolator3 = null;
                RG0 rg03 = (m6986a2 != null || m6986a3 == null) ? new RG0(c13393uU0, obj9, obj2, linearInterpolator3, f3, (Float) null) : new RG0(c13393uU0, obj9, obj2, m6986a2, m6986a3, f3);
                rg03.f13003o = pointF7;
                rg03.f13004p = pointF8;
                return rg03;
            }
            obj2 = obj6;
        }
        m6986a2 = null;
        m6986a3 = null;
        if (m6986a2 != null) {
        }
        rg03.f13003o = pointF7;
        rg03.f13004p = pointF8;
        return rg03;
    }
}
