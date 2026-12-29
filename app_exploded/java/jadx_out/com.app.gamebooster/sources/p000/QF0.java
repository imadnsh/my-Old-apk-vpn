package p000;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.icu.util.ULocale;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Parcelable;
import android.os.Trace;
import android.text.Layout;
import android.text.Spannable;
import android.text.TextPaint;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LocaleSpan;
import android.text.style.RelativeSizeSpan;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.widget.RemoteViews;
import androidx.compose.p003ui.node.LayoutNode;
import androidx.media3.common.C1848C;
import com.facebook.hermes.intl.JSRangeErrorException;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.google.android.gms.ads.RequestConfiguration;
import com.unity3d.services.UnityAdsConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class QF0 {

    /* renamed from: b */
    public static final C10685ds0 f12350b = new C10685ds0(false);

    /* renamed from: c */
    public static final C7894pV f12351c = new C7894pV("NO_OWNER", 2);

    /* renamed from: d */
    public static final C11403iE1 f12352d = new C11403iE1(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 10.0f, 10.0f);

    /* renamed from: e */
    public static final C13833x80 f12353e = new C13833x80();

    /* renamed from: a */
    public final /* synthetic */ int f12354a;

    public /* synthetic */ QF0(int i) {
        this.f12354a = i;
    }

    /* renamed from: A */
    public static final boolean m5947A(QP1 qp1) {
        Object m5135g = qp1.f12459d.f7900a.m5135g(UP1.f15402J);
        if (m5135g == null) {
            m5135g = null;
        }
        EnumC11780kc2 enumC11780kc2 = (EnumC11780kc2) m5135g;
        O31 o31 = qp1.f12459d.f7900a;
        Object m5135g2 = o31.m5135g(UP1.f15433y);
        if (m5135g2 == null) {
            m5135g2 = null;
        }
        C12720qJ1 c12720qJ1 = (C12720qJ1) m5135g2;
        boolean z = enumC11780kc2 != null;
        Object m5135g3 = o31.m5135g(UP1.f15401I);
        if (((Boolean) (m5135g3 != null ? m5135g3 : null)) == null || (c12720qJ1 != null && c12720qJ1.f55431a == 4)) {
            return z;
        }
        return true;
    }

    /* renamed from: B */
    public static final String m5948B(QP1 qp1, Resources resources) {
        KP1 kp1 = qp1.f12459d;
        KP1 kp12 = qp1.f12459d;
        Object m5135g = kp1.f7900a.m5135g(UP1.f15410b);
        String str = null;
        if (m5135g == null) {
            m5135g = null;
        }
        O31 o31 = kp12.f7900a;
        Object m5135g2 = o31.m5135g(UP1.f15402J);
        if (m5135g2 == null) {
            m5135g2 = null;
        }
        EnumC11780kc2 enumC11780kc2 = (EnumC11780kc2) m5135g2;
        Object m5135g3 = o31.m5135g(UP1.f15433y);
        if (m5135g3 == null) {
            m5135g3 = null;
        }
        C12720qJ1 c12720qJ1 = (C12720qJ1) m5135g3;
        if (enumC11780kc2 != null) {
            int ordinal = enumC11780kc2.ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (m5135g == null) {
                        m5135g = resources.getString(2131951914);
                    }
                } else if (c12720qJ1 != null && c12720qJ1.f55431a == 2 && m5135g == null) {
                    m5135g = resources.getString(2131952236);
                }
            } else if (c12720qJ1 != null && c12720qJ1.f55431a == 2 && m5135g == null) {
                m5135g = resources.getString(2131952238);
            }
        }
        Object m5135g4 = o31.m5135g(UP1.f15401I);
        if (m5135g4 == null) {
            m5135g4 = null;
        }
        Boolean bool = (Boolean) m5135g4;
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            if ((c12720qJ1 == null || c12720qJ1.f55431a != 4) && m5135g == null) {
                m5135g = booleanValue ? resources.getString(2131952224) : resources.getString(2131952124);
            }
        }
        Object m5135g5 = o31.m5135g(UP1.f15411c);
        if (m5135g5 == null) {
            m5135g5 = null;
        }
        C9123Is1 c9123Is1 = (C9123Is1) m5135g5;
        if (c9123Is1 != null) {
            if (c9123Is1 != C9123Is1.f6665d) {
                if (m5135g == null) {
                    C1986bz c1986bz = c9123Is1.f6667b;
                    float f = c1986bz.f22178b;
                    float f2 = c1986bz.f22177a;
                    float f3 = f - f2 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 0.0f : (c9123Is1.f6666a - f2) / (f - f2);
                    if (f3 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        f3 = 0.0f;
                    }
                    if (f3 > 1.0f) {
                        f3 = 1.0f;
                    }
                    m5135g = resources.getString(2131952247, Integer.valueOf(f3 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 0 : f3 == 1.0f ? 100 : C10987fk0.m29587r(Math.round(f3 * 100), 1, 99)));
                }
            } else if (m5135g == null) {
                m5135g = resources.getString(2131951913);
            }
        }
        XP1 xp1 = UP1.f15398F;
        if (o31.m5131c(xp1)) {
            O31 o312 = new QP1(qp1.f12456a, true, qp1.f12458c, kp12).m6025k().f7900a;
            Object m5135g6 = o312.m5135g(UP1.f15409a);
            if (m5135g6 == null) {
                m5135g6 = null;
            }
            Collection collection = (Collection) m5135g6;
            if (collection == null || collection.isEmpty()) {
                Object m5135g7 = o312.m5135g(UP1.f15394B);
                if (m5135g7 == null) {
                    m5135g7 = null;
                }
                Collection collection2 = (Collection) m5135g7;
                if (collection2 == null || collection2.isEmpty()) {
                    Object m5135g8 = o312.m5135g(xp1);
                    if (m5135g8 == null) {
                        m5135g8 = null;
                    }
                    CharSequence charSequence = (CharSequence) m5135g8;
                    if (charSequence == null || charSequence.length() == 0) {
                        str = resources.getString(2131952233);
                    }
                }
            }
            m5135g = str;
        }
        return (String) m5135g;
    }

    /* renamed from: C */
    public static final C8380wd m5949C(QP1 qp1) {
        KP1 kp1 = qp1.f12459d;
        XP1 xp1 = UP1.f15409a;
        C8380wd c8380wd = (C8380wd) AbstractC13263th0.m34733z(kp1, UP1.f15398F);
        List list = (List) AbstractC13263th0.m34733z(qp1.f12459d, UP1.f15394B);
        return c8380wd == null ? list != null ? (C8380wd) AbstractC8207tz.m34797S0(list) : null : c8380wd;
    }

    /* renamed from: D */
    public static final long m5950D(KeyEvent keyEvent) {
        return AbstractC0677K8.m4030i(keyEvent.getKeyCode());
    }

    /* renamed from: E */
    public static Object m5951E(Bundle bundle, String str, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return AbstractC1394V2.m7553b(bundle, str, cls);
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (cls.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }

    /* renamed from: F */
    public static final int m5952F(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        if (action != 0) {
            return action != 1 ? 0 : 1;
        }
        return 2;
    }

    /* renamed from: G */
    public static final int m5953G(AQ1 aq1, AQ1[] aq1Arr) {
        AbstractC10379bz0.m10865q(aq1Arr, "typeParams");
        int hashCode = (aq1.mo113i().hashCode() * 31) + Arrays.hashCode(aq1Arr);
        int mo109e = aq1.mo109e();
        int i = 1;
        while (true) {
            int i2 = 0;
            if (!(mo109e > 0)) {
                break;
            }
            int i3 = mo109e - 1;
            int i4 = i * 31;
            String mo113i = aq1.mo112h(aq1.mo109e() - mo109e).mo113i();
            if (mo113i != null) {
                i2 = mo113i.hashCode();
            }
            i = i4 + i2;
            mo109e = i3;
        }
        int mo109e2 = aq1.mo109e();
        int i5 = 1;
        while (true) {
            if (!(mo109e2 > 0)) {
                return (((hashCode * 31) + i) * 31) + i5;
            }
            int i6 = mo109e2 - 1;
            int i7 = i5 * 31;
            QF0 mo106b = aq1.mo112h(aq1.mo109e() - mo109e2).mo106b();
            i5 = i7 + (mo106b != null ? mo106b.hashCode() : 0);
            mo109e2 = i6;
        }
    }

    /* renamed from: H */
    public static final int m5954H(int i, int i2) {
        return (i >> i2) & 31;
    }

    /* renamed from: I */
    public static final int m5955I(RemoteViews remoteViews, C12604pe2 c12604pe2, int i, int i2, Integer num) {
        if (i == -1) {
            throw new IllegalArgumentException("viewStubId must not be View.NO_ID");
        }
        int intValue = num != null ? num.intValue() : c12604pe2.f54959g.incrementAndGet();
        if (intValue != -1) {
            remoteViews.setInt(i, "setInflatedId", intValue);
        }
        if (i2 != 0) {
            remoteViews.setInt(i, "setLayoutResource", i2);
        }
        remoteViews.setViewVisibility(i, 0);
        return intValue;
    }

    /* renamed from: J */
    public static final boolean m5956J(AbstractC0900NT abstractC0900NT) {
        boolean z = true;
        if (abstractC0900NT instanceof C0623JT) {
            return true;
        }
        if (!(AbstractC10379bz0.m10859k(abstractC0900NT, C0705KT.f7961a) ? true : AbstractC10379bz0.m10859k(abstractC0900NT, C0769LT.f8696a) ? true : AbstractC10379bz0.m10859k(abstractC0900NT, C0836MT.f9364a)) && abstractC0900NT != null) {
            z = false;
        }
        if (z) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: K */
    public static final boolean m5957K(QP1 qp1) {
        AbstractC11715k91 m6019d = qp1.m6019d();
        KP1 kp1 = qp1.f12459d;
        if (m6019d != null ? m6019d.m31866c1() : false) {
            return true;
        }
        XP1 xp1 = UP1.f15409a;
        if (kp1.f7900a.m5131c(UP1.f15424p)) {
            return true;
        }
        return kp1.f7900a.m5131c(UP1.f15423o);
    }

    /* renamed from: L */
    public static final boolean m5958L(QP1 qp1) {
        if (!m5957K(qp1)) {
            KP1 kp1 = qp1.f12459d;
            if (kp1.f7902c) {
                return true;
            }
            O31 o31 = kp1.f7900a;
            Object[] objArr = o31.f10619b;
            Object[] objArr2 = o31.f10620c;
            long[] jArr = o31.f10618a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                int i4 = (i << 3) + i3;
                                Object obj = objArr[i4];
                                Object obj2 = objArr2[i4];
                                if (((XP1) obj).f17647c) {
                                    return true;
                                }
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        }
                    }
                    if (i == length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return false;
    }

    /* renamed from: M */
    public static final long m5959M(float f, long j) {
        return (Float.isNaN(f) || f >= 1.0f) ? j : C8604zz.m36408b(C8604zz.m36410d(j) * f, j);
    }

    /* renamed from: N */
    public static final int m5960N(int i, int i2) {
        if (i2 == 255) {
            return i;
        }
        if (i2 == 0) {
            return i & 16777215;
        }
        return (i & 16777215) | ((((i >>> 24) * (i2 + (i2 >> 7))) >> 8) << 24);
    }

    /* renamed from: O */
    public static final Object m5961O(InterfaceC13119sn1 interfaceC13119sn1, AbstractC10695dv1 abstractC10695dv1) {
        AbstractC10379bz0.m10863o(abstractC10695dv1, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        Object obj = interfaceC13119sn1.get(abstractC10695dv1);
        if (obj == null) {
            obj = abstractC10695dv1.mo8473b();
        }
        return ((El2) obj).mo1969a(interfaceC13119sn1);
    }

    /* renamed from: P */
    public static final float m5962P(long j, float f, InterfaceC2015cR interfaceC2015cR) {
        float m4649c;
        long m4648b = M92.m4648b(j);
        if (N92.m4900a(m4648b, 4294967296L)) {
            if (interfaceC2015cR.mo498d0() <= 1.05d) {
                return interfaceC2015cR.mo1650I(j);
            }
            m4649c = M92.m4649c(j) / M92.m4649c(interfaceC2015cR.mo1662u(f));
        } else {
            if (!N92.m4900a(m4648b, 8589934592L)) {
                return Float.NaN;
            }
            m4649c = M92.m4649c(j);
        }
        return m4649c * f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: Q */
    public static final void m5963Q(Drawable drawable, Drawable.Callback callback, Cd2 cd2) {
        if (drawable == 0) {
            return;
        }
        drawable.setCallback(callback);
        Bd2 bd2 = drawable instanceof Bd2 ? (Bd2) drawable : null;
        if (bd2 != null) {
            bd2.mo707f(cd2);
        }
    }

    /* renamed from: R */
    public static final void m5964R(Spannable spannable, long j, int i, int i2) {
        if (j != 16) {
            spannable.setSpan(new ForegroundColorSpan(AbstractC14007yB2.m36023a0(j)), i, i2, 33);
        }
    }

    /* renamed from: S */
    public static final void m5965S(Spannable spannable, long j, InterfaceC2015cR interfaceC2015cR, int i, int i2) {
        long m4648b = M92.m4648b(j);
        if (N92.m4900a(m4648b, 4294967296L)) {
            spannable.setSpan(new AbsoluteSizeSpan(C10987fk0.m29576l0(interfaceC2015cR.mo1650I(j)), false), i, i2, 33);
        } else if (N92.m4900a(m4648b, 8589934592L)) {
            spannable.setSpan(new RelativeSizeSpan(M92.m4649c(j)), i, i2, 33);
        }
    }

    /* renamed from: T */
    public static final void m5966T(Spannable spannable, JQ0 jq0, int i, int i2) {
        if (jq0 != null) {
            ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(jq0, 10));
            Iterator it = jq0.f7132a.iterator();
            while (it.hasNext()) {
                arrayList.add(((IQ0) it.next()).f6358a);
            }
            Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
            spannable.setSpan(new LocaleSpan(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length))), i, i2, 33);
        }
    }

    /* renamed from: U */
    public static final void m5967U(Spannable spannable, Object obj, int i, int i2) {
        spannable.setSpan(obj, i, i2, 33);
    }

    /* renamed from: V */
    public static final C12956rn1 m5968V(C11021fv1[] c11021fv1Arr, InterfaceC13119sn1 interfaceC13119sn1, InterfaceC13119sn1 interfaceC13119sn12) {
        C12793qn1 c12793qn1 = new C12793qn1(C12956rn1.f56457d);
        for (C11021fv1 c11021fv1 : c11021fv1Arr) {
            AbstractC10695dv1 abstractC10695dv1 = c11021fv1.f45302a;
            if (c11021fv1.f45307f || !interfaceC13119sn1.containsKey(abstractC10695dv1)) {
                c12793qn1.put(abstractC10695dv1, abstractC10695dv1.m28942c(c11021fv1, (El2) interfaceC13119sn12.get(abstractC10695dv1)));
            }
        }
        return c12793qn1.m33683a();
    }

    /* renamed from: a */
    public static final C12493ow0 m5969a(InterfaceC14014yF0 interfaceC14014yF0, String str) {
        return new C12493ow0(str, new C12656pw0(interfaceC14014yF0));
    }

    /* renamed from: b */
    public static final void m5970b(C8940Fi0 c8940Fi0, InterfaceC11202h11 interfaceC11202h11, HK0 hk0, InterfaceC12947rk1 interfaceC12947rk1, InterfaceC0719Kh interfaceC0719Kh, InterfaceC0573Ih interfaceC0573Ih, InterfaceC10083a90 interfaceC10083a90, boolean z, C8083s9 c8083s9, Function1 function1, InterfaceC1537XB interfaceC1537XB, int i, int i2) {
        int i3;
        InterfaceC11202h11 interfaceC11202h112;
        HK0 hk02;
        InterfaceC12947rk1 interfaceC12947rk12;
        InterfaceC0719Kh interfaceC0719Kh2;
        InterfaceC10083a90 interfaceC10083a902;
        boolean z2;
        int i4;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-2072102870);
        if ((i & 6) == 0) {
            i3 = (c6548fC.m29349f(c8940Fi0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            interfaceC11202h112 = interfaceC11202h11;
            i3 |= c6548fC.m29349f(interfaceC11202h112) ? 32 : 16;
        } else {
            interfaceC11202h112 = interfaceC11202h11;
        }
        if ((i & 384) == 0) {
            hk02 = hk0;
            i3 |= c6548fC.m29349f(hk02) ? 256 : 128;
        } else {
            hk02 = hk0;
        }
        if ((i & 3072) == 0) {
            interfaceC12947rk12 = interfaceC12947rk1;
            i3 |= c6548fC.m29349f(interfaceC12947rk12) ? 2048 : 1024;
        } else {
            interfaceC12947rk12 = interfaceC12947rk1;
        }
        if ((i & 24576) == 0) {
            i3 |= c6548fC.m29351g(false) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            interfaceC0719Kh2 = interfaceC0719Kh;
            i3 |= c6548fC.m29349f(interfaceC0719Kh2) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
        } else {
            interfaceC0719Kh2 = interfaceC0719Kh;
        }
        if ((1572864 & i) == 0) {
            i3 |= c6548fC.m29349f(interfaceC0573Ih) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            interfaceC10083a902 = interfaceC10083a90;
            i3 |= c6548fC.m29349f(interfaceC10083a902) ? 8388608 : 4194304;
        } else {
            interfaceC10083a902 = interfaceC10083a90;
        }
        if ((100663296 & i) == 0) {
            z2 = z;
            i3 |= c6548fC.m29351g(z2) ? 67108864 : 33554432;
        } else {
            z2 = z;
        }
        if ((i & 805306368) == 0) {
            i3 |= c6548fC.m29349f(c8083s9) ? C1848C.BUFFER_FLAG_LAST_SAMPLE : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (c6548fC.m29353h(function1) ? 4 : 2);
        } else {
            i4 = i2;
        }
        boolean z3 = true;
        if (c6548fC.m29327O(i3 & 1, ((i3 & 306783379) == 306783378 && (i4 & 3) == 2) ? false : true)) {
            c6548fC.m29332T();
            if ((i & 1) != 0 && !c6548fC.m29376y()) {
                c6548fC.m29330R();
            }
            c6548fC.m29368q();
            int i5 = (i3 & 14) | ((i3 >> 15) & 112);
            boolean z4 = (((i5 & 14) ^ 6) > 4 && c6548fC.m29349f(c8940Fi0)) || (i5 & 6) == 4;
            if ((((i5 & 112) ^ 48) <= 32 || !c6548fC.m29349f(interfaceC0573Ih)) && (i5 & 48) != 32) {
                z3 = false;
            }
            boolean z5 = z4 | z3;
            Object m29325L = c6548fC.m29325L();
            if (z5 || m29325L == C1472WB.f16785a) {
                m29325L = new C9102Ii0(new C2025ca(c8940Fi0, interfaceC0573Ih));
                c6548fC.m29358j0(m29325L);
            }
            int i6 = i3 >> 3;
            int i7 = (i6 & 234881024) | (i6 & 14) | 196608 | (i6 & 112) | (i3 & 7168) | (57344 & i3) | (3670016 & i6) | (29360128 & i6) | ((i3 << 12) & 1879048192);
            int i8 = ((i3 >> 18) & 14) | ((i4 << 3) & 112);
            InterfaceC11202h11 interfaceC11202h113 = interfaceC11202h112;
            C10987fk0.m29565g(interfaceC11202h113, hk02, (C9102Ii0) m29325L, interfaceC12947rk12, interfaceC10083a902, z2, c8083s9, interfaceC0719Kh2, interfaceC0573Ih, function1, c6548fC, i7, i8);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C12066mK0(c8940Fi0, interfaceC11202h11, hk0, interfaceC12947rk1, interfaceC0719Kh, interfaceC0573Ih, interfaceC10083a90, z, c8083s9, function1, i, i2);
        }
    }

    /* renamed from: c */
    public static final void m5971c(final C8940Fi0 c8940Fi0, final InterfaceC11202h11 interfaceC11202h11, final HK0 hk0, InterfaceC12947rk1 interfaceC12947rk1, final InterfaceC0719Kh interfaceC0719Kh, final InterfaceC0573Ih interfaceC0573Ih, InterfaceC10083a90 interfaceC10083a90, boolean z, final Function1 function1, InterfaceC1537XB interfaceC1537XB, final int i) {
        final InterfaceC12947rk1 interfaceC12947rk12;
        final InterfaceC10083a90 interfaceC10083a902;
        final boolean z2;
        int i2;
        InterfaceC10083a90 interfaceC10083a903;
        boolean z3;
        InterfaceC12947rk1 interfaceC12947rk13;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1485410512);
        int i3 = i | (c6548fC.m29349f(c8940Fi0) ? 4 : 2) | (c6548fC.m29349f(interfaceC11202h11) ? 32 : 16) | (c6548fC.m29349f(hk0) ? 256 : 128) | 104885248 | (c6548fC.m29353h(function1) ? C1848C.BUFFER_FLAG_LAST_SAMPLE : 268435456);
        if (c6548fC.m29327O(i3 & 1, (306783379 & i3) != 306783378)) {
            c6548fC.m29332T();
            if ((i & 1) == 0 || c6548fC.m29376y()) {
                float f = 0;
                C13273tk1 c13273tk1 = new C13273tk1(f, f, f, f);
                C7529kM m1525a = DY1.m1525a(c6548fC);
                boolean m29349f = c6548fC.m29349f(m1525a);
                Object m29325L = c6548fC.m29325L();
                if (m29349f || m29325L == C1472WB.f16785a) {
                    m29325L = new C7672mO(m1525a);
                    c6548fC.m29358j0(m29325L);
                }
                i2 = i3 & (-29360129);
                interfaceC10083a903 = (C7672mO) m29325L;
                z3 = true;
                interfaceC12947rk13 = c13273tk1;
            } else {
                c6548fC.m29330R();
                i2 = i3 & (-29360129);
                interfaceC12947rk13 = interfaceC12947rk1;
                interfaceC10083a903 = interfaceC10083a90;
                z3 = z;
            }
            c6548fC.m29368q();
            m5970b(c8940Fi0, interfaceC11202h11, hk0, interfaceC12947rk13, interfaceC0719Kh, interfaceC0573Ih, interfaceC10083a903, z3, AbstractC8889Ej1.m1954a(c6548fC), function1, c6548fC, i2 & 268435454, (i2 >> 27) & 14);
            interfaceC12947rk12 = interfaceC12947rk13;
            interfaceC10083a902 = interfaceC10083a903;
            z2 = z3;
        } else {
            c6548fC.m29330R();
            interfaceC12947rk12 = interfaceC12947rk1;
            interfaceC10083a902 = interfaceC10083a90;
            z2 = z;
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new Function2(interfaceC11202h11, hk0, interfaceC12947rk12, interfaceC0719Kh, interfaceC0573Ih, interfaceC10083a902, z2, function1, i) { // from class: lK0

                /* renamed from: b */
                public final /* synthetic */ InterfaceC11202h11 f51469b;

                /* renamed from: c */
                public final /* synthetic */ HK0 f51470c;

                /* renamed from: d */
                public final /* synthetic */ InterfaceC12947rk1 f51471d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC0719Kh f51472e;

                /* renamed from: f */
                public final /* synthetic */ InterfaceC0573Ih f51473f;

                /* renamed from: g */
                public final /* synthetic */ InterfaceC10083a90 f51474g;

                /* renamed from: h */
                public final /* synthetic */ boolean f51475h;

                /* renamed from: i */
                public final /* synthetic */ Function1 f51476i;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m1345r0 = Cg2.m1345r0(1769473);
                    QF0.m5971c(C8940Fi0.this, this.f51469b, this.f51470c, this.f51471d, this.f51472e, this.f51473f, this.f51474g, this.f51475h, this.f51476i, (InterfaceC1537XB) obj, m1345r0);
                    return Ti2.f14964a;
                }
            };
        }
    }

    /* renamed from: d */
    public static final boolean m5972d(QP1 qp1) {
        KP1 m6025k = qp1.m6025k();
        return !m6025k.f7900a.m5131c(UP1.f15417i);
    }

    /* renamed from: e */
    public static final Object[] m5973e(Object[] objArr, int i, Object obj, Object obj2) {
        Object[] objArr2 = new Object[objArr.length + 2];
        AbstractC7626li.m32294m0(objArr, 0, objArr2, i, 6);
        AbstractC7626li.m32291j0(objArr, i + 2, objArr2, i, objArr.length);
        objArr2[i] = obj;
        objArr2[i + 1] = obj2;
        return objArr2;
    }

    /* renamed from: f */
    public static final boolean m5974f(String str) {
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (AbstractC10379bz0.m10869u(charAt, 128) >= 0 || Character.isLetter(charAt)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    public static final boolean m5975g(QP1 qp1, Resources resources) {
        Object m5135g = qp1.f12459d.f7900a.m5135g(UP1.f15409a);
        if (m5135g == null) {
            m5135g = null;
        }
        List list = (List) m5135g;
        return !m5957K(qp1) && (qp1.f12459d.f7902c || (qp1.m6029o() && ((list != null ? (String) AbstractC8207tz.m34797S0(list) : null) != null || m5949C(qp1) != null || m5948B(qp1, resources) != null || m5947A(qp1))));
    }

    /* renamed from: h */
    public static final Object[] m5976h(int i, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 2];
        AbstractC7626li.m32294m0(objArr, 0, objArr2, i, 6);
        AbstractC7626li.m32291j0(objArr, i, objArr2, i + 2, objArr.length);
        return objArr2;
    }

    /* renamed from: i */
    public static final Object[] m5977i(int i, Object[] objArr) {
        Object[] objArr2 = new Object[objArr.length - 1];
        AbstractC7626li.m32294m0(objArr, 0, objArr2, i, 6);
        AbstractC7626li.m32291j0(objArr, i, objArr2, i + 1, objArr.length);
        return objArr2;
    }

    /* renamed from: j */
    public static final int m5978j(int i, int i2, int i3) {
        return Math.min(Math.max(0, i3 - i), i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x025d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0182 -> B:17:0x0193). Please report as a decompilation issue!!! */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m5979k(p000.C12604pe2 r22, android.widget.RemoteViews r23, p000.InterfaceC10978fh0 r24, p000.C9454Ow0 r25) {
        /*
            Method dump skipped, instructions count: 631
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.QF0.m5979k(pe2, android.widget.RemoteViews, fh0, Ow0):void");
    }

    /* renamed from: l */
    public static final void m5980l(RemoteViews remoteViews, C9752Uj0 c9752Uj0, int i) {
        AbstractC0900NT abstractC0900NT = c9752Uj0.f15685a;
        int i2 = Build.VERSION.SDK_INT;
        C0705KT c0705kt = C0705KT.f7961a;
        C0836MT c0836mt = C0836MT.f9364a;
        if (i2 >= 31) {
            if (i2 >= 33 || !Uv2.m7484S(c0836mt, c0705kt).contains(abstractC0900NT)) {
                C8586zh.f61930a.m36342b(remoteViews, i, abstractC0900NT);
                return;
            }
            return;
        }
        List m7484S = Uv2.m7484S(c0836mt, C0769LT.f8696a, c0705kt);
        Object obj = WJ0.f16843a;
        if (m7484S.contains(abstractC0900NT)) {
            return;
        }
        throw new IllegalArgumentException("Using a height of " + abstractC0900NT + " requires a complex layout before API 31");
    }

    /* renamed from: m */
    public static final void m5981m(RemoteViews remoteViews, Xs2 xs2, int i) {
        AbstractC0900NT abstractC0900NT = xs2.f18057a;
        int i2 = Build.VERSION.SDK_INT;
        C0705KT c0705kt = C0705KT.f7961a;
        C0836MT c0836mt = C0836MT.f9364a;
        if (i2 >= 31) {
            if (i2 >= 33 || !Uv2.m7484S(c0836mt, c0705kt).contains(abstractC0900NT)) {
                C8586zh.f61930a.m36343c(remoteViews, i, abstractC0900NT);
                return;
            }
            return;
        }
        List m7484S = Uv2.m7484S(c0836mt, C0769LT.f8696a, c0705kt);
        Object obj = WJ0.f16843a;
        if (m7484S.contains(abstractC0900NT)) {
            return;
        }
        throw new IllegalArgumentException("Using a width of " + abstractC0900NT + " requires a complex layout before API 31");
    }

    /* renamed from: n */
    public static final JB0 m5982n(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "<this>");
        JB0 jb0 = interfaceC0415GM instanceof JB0 ? (JB0) interfaceC0415GM : null;
        if (jb0 != null) {
            return jb0;
        }
        throw new IllegalStateException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC0415GM.getClass(), new StringBuilder("This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got ")));
    }

    /* renamed from: o */
    public static final VB0 m5983o(I00 i00) {
        AbstractC10379bz0.m10865q(i00, "<this>");
        VB0 vb0 = i00 instanceof VB0 ? (VB0) i00 : null;
        if (vb0 != null) {
            return vb0;
        }
        throw new IllegalStateException(AbstractC8323vk.m35199j(IF1.f6249a, i00.getClass(), new StringBuilder("This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got ")));
    }

    /* renamed from: p */
    public static final InterfaceC11202h11 m5984p(InterfaceC11202h11 interfaceC11202h11, InterfaceC8462xq interfaceC8462xq) {
        return interfaceC11202h11.then(new C8530yq(interfaceC8462xq));
    }

    /* renamed from: q */
    public static final void m5985q(int i, int i2, int i3, int i4, int i5) {
        AbstractC8978Ga2.m2706m(i4 >= 0, "count (%d) ! >= 0", Integer.valueOf(i4));
        AbstractC8978Ga2.m2706m(i >= 0, "offset (%d) ! >= 0", Integer.valueOf(i));
        AbstractC8978Ga2.m2706m(i3 >= 0, "otherOffset (%d) ! >= 0", Integer.valueOf(i3));
        AbstractC8978Ga2.m2706m(i + i4 <= i5, "offset (%d) + count (%d) ! <= %d", Integer.valueOf(i), Integer.valueOf(i4), Integer.valueOf(i5));
        AbstractC8978Ga2.m2706m(i3 + i4 <= i2, "otherOffset (%d) + count (%d) ! <= %d", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i2));
    }

    /* renamed from: r */
    public static final void m5986r(long j, EnumC8937Fg1 enumC8937Fg1) {
        if (enumC8937Fg1 == EnumC8937Fg1.f4454a) {
            if (C7945qE.m33512g(j) != Integer.MAX_VALUE) {
                return;
            }
            AbstractC13634vw0.m35246c("Vertically scrollable component was measured with an infinity maximum height constraints, which is disallowed. One of the common reasons is nesting layouts like LazyColumn and Column(Modifier.verticalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyColumn scope. There could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
        } else {
            if (C7945qE.m33513h(j) != Integer.MAX_VALUE) {
                return;
            }
            AbstractC13634vw0.m35246c("Horizontally scrollable component was measured with an infinity maximum width constraints, which is disallowed. One of the common reasons is nesting layouts like LazyRow and Row(Modifier.horizontalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyRow scope. There could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
        }
    }

    /* renamed from: s */
    public static void m5987s(InterfaceC0955OJ interfaceC0955OJ) {
        if (interfaceC0955OJ != null) {
            try {
                interfaceC0955OJ.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: t */
    public static final InterfaceC13858xI0 m5988t(InterfaceC13858xI0 interfaceC13858xI0, HashSet hashSet) {
        InterfaceC13858xI0 m5988t;
        C13557vU1 c13557vU1 = C13557vU1.f59082a;
        InterfaceC11466ig2 mo804f0 = c13557vU1.mo804f0(interfaceC13858xI0);
        if (!hashSet.add(mo804f0)) {
            return null;
        }
        Eg2 m9151O = AbstractC10075a61.m9151O(mo804f0);
        if (m9151O != null) {
            InterfaceC13858xI0 m7477J = Uv2.m7477J(m9151O);
            InterfaceC13858xI0 m5988t2 = m5988t(m7477J, hashSet);
            if (m5988t2 != null) {
                return ((m5988t2 instanceof MU1) && AbstractC10075a61.m9178h0((MU1) m5988t2) && AbstractC10075a61.m9176g0(interfaceC13858xI0) && (AbstractC10075a61.m9166b0(c13557vU1.mo804f0(m7477J)) || ((m7477J instanceof MU1) && AbstractC10075a61.m9178h0((MU1) m7477J)))) ? c13557vU1.m35139p0(m7477J) : (AbstractC10075a61.m9176g0(m5988t2) || !AbstractC10075a61.m9172e0(interfaceC13858xI0)) ? m5988t2 : c13557vU1.m35139p0(m5988t2);
            }
            return null;
        }
        if (AbstractC10075a61.m9166b0(mo804f0)) {
            AbstractC10379bz0.m10865q(interfaceC13858xI0, "$receiver");
            if (!(interfaceC13858xI0 instanceof AbstractC13206tI0)) {
                StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb.append(interfaceC13858xI0);
                sb.append(", ");
                throw new IllegalArgumentException(AbstractC8323vk.m35199j(IF1.f6249a, interfaceC13858xI0.getClass(), sb).toString());
            }
            KU1 m35936i = AbstractC13960xw0.m35936i((AbstractC13206tI0) interfaceC13858xI0);
            if (m35936i == null || (m5988t = m5988t(m35936i, hashSet)) == null) {
                return null;
            }
            if (!AbstractC10075a61.m9176g0(interfaceC13858xI0)) {
                return m5988t;
            }
            if (!AbstractC10075a61.m9176g0(m5988t) && (!(m5988t instanceof MU1) || !AbstractC10075a61.m9178h0((MU1) m5988t))) {
                return c13557vU1.m35139p0(m5988t);
            }
        }
        return interfaceC13858xI0;
    }

    /* renamed from: u */
    public static final void m5989u(Drawable drawable, Drawable drawable2) {
        if (drawable2 == null || drawable == null || drawable == drawable2) {
            return;
        }
        drawable.setBounds(drawable2.getBounds());
        drawable.setChangingConfigurations(drawable2.getChangingConfigurations());
        drawable.setLevel(drawable2.getLevel());
        drawable.setVisible(drawable2.isVisible(), false);
        drawable.setState(drawable2.getState());
    }

    /* renamed from: v */
    public static NQ0 m5990v(String str) {
        NQ0 nq0 = new NQ0();
        nq0.f10121a = null;
        nq0.f10122b = null;
        nq0.f10123c = false;
        ULocale.Builder builder = new ULocale.Builder();
        nq0.f10122b = builder;
        try {
            builder.setLanguageTag(str);
            nq0.f10123c = true;
            return nq0;
        } catch (RuntimeException e) {
            throw new JSRangeErrorException(e.getMessage());
        }
    }

    /* renamed from: w */
    public static final C13046sJ1 m5991w(Context context, Class cls, String str) {
        AbstractC10379bz0.m10865q(context, "context");
        if (AbstractC13814x12.m35599K0(str)) {
            throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        }
        return new C13046sJ1(context, cls, str);
    }

    /* renamed from: x */
    public static final C12515p31 m5992x(TP1 tp1, Function1 function1) {
        Trace.beginSection("getAllUncoveredSemanticsNodesToIntObjectMap");
        try {
            QP1 m6998a = tp1.m6998a();
            LayoutNode layoutNode = m6998a.f12458c;
            if (layoutNode.m9470K() && layoutNode.m9469J()) {
                C12515p31 c12515p31 = new C12515p31(48);
                T41 t41 = new T41(27);
                C8808Cx0 m3496u0 = IK1.m3496u0(m6998a.m6022g());
                ((Region) t41.f14375b).set(m3496u0.f2320a, m3496u0.f2321b, m3496u0.f2322c, m3496u0.f2323d);
                m5993y(t41, m6998a, c12515p31, function1, m6998a, new T41(27));
                return c12515p31;
            }
            C12515p31 c12515p312 = AbstractC13963xx0.f60838a;
            AbstractC10379bz0.m10863o(c12515p312, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.emptyIntObjectMap>");
            return c12515p312;
        } finally {
            Trace.endSection();
        }
    }

    /* renamed from: y */
    public static final void m5993y(T41 t41, QP1 qp1, C12515p31 c12515p31, Function1 function1, QP1 qp12, T41 t412) {
        C11403iE1 m31877p1;
        LayoutNode layoutNode;
        QP1 qp13 = qp1;
        int i = qp13.f12462g;
        T41 t413 = t412;
        Region region = (Region) t413.f14375b;
        LayoutNode layoutNode2 = qp12.f12458c;
        int i2 = qp12.f12462g;
        boolean z = (layoutNode2.m9470K() && layoutNode2.m9469J()) ? false : true;
        T41 t414 = t41;
        Region region2 = (Region) t414.f14375b;
        if (!region2.isEmpty() || i2 == i) {
            if (!z || qp12.f12460e) {
                InterfaceC0620JQ m6021f = qp12.m6021f();
                if (m6021f == null) {
                    m31877p1 = ((C8806Cw0) layoutNode2.f20651G.f55489d).m31877p1();
                } else {
                    AbstractC11039g11 node = ((AbstractC11039g11) m6021f).getNode();
                    Object m5135g = qp12.f12459d.f7900a.m5135g(JP1.f7106b);
                    if (m5135g == null) {
                        m5135g = null;
                    }
                    boolean z2 = m5135g != null;
                    if (!node.getNode().isAttached()) {
                        m31877p1 = C11403iE1.f47004e;
                    } else if (z2) {
                        m31877p1 = IK1.m3492q0(node, 8).m31877p1();
                    } else {
                        AbstractC11715k91 m3492q0 = IK1.m3492q0(node, 8);
                        m31877p1 = AbstractC13263th0.m34729v(m3492q0).mo8546C(m3492q0, true);
                    }
                }
                C8808Cx0 m3496u0 = IK1.m3496u0(m31877p1);
                region.set(m3496u0.f2320a, m3496u0.f2321b, m3496u0.f2322c, m3496u0.f2323d);
                if (i2 == i) {
                    i2 = -1;
                }
                if (!region.op(region2, Region.Op.INTERSECT)) {
                    if (qp12.f12460e) {
                        QP1 m6026l = qp12.m6026l();
                        c12515p31.m33137i(i2, new SP1(qp12, IK1.m3496u0((m6026l == null || (layoutNode = m6026l.f12458c) == null || !layoutNode.m9470K()) ? f12352d : m6026l.m6022g())));
                        return;
                    } else {
                        if (i2 == -1) {
                            Rect bounds = region.getBounds();
                            c12515p31.m33137i(i2, new SP1(qp12, new C8808Cx0(bounds.left, bounds.top, bounds.right, bounds.bottom)));
                            return;
                        }
                        return;
                    }
                }
                Rect bounds2 = region.getBounds();
                c12515p31.m33137i(i2, new SP1(qp12, new C8808Cx0(bounds2.left, bounds2.top, bounds2.right, bounds2.bottom)));
                List m6015j = QP1.m6015j(4, qp12);
                int size = m6015j.size() - 1;
                while (-1 < size) {
                    if (!((Boolean) function1.invoke(m6015j.get(size))).booleanValue()) {
                        m5993y(t414, qp13, c12515p31, function1, (QP1) m6015j.get(size), t413);
                    }
                    size--;
                    t414 = t41;
                    qp13 = qp1;
                    t413 = t412;
                }
                if (m5958L(qp12)) {
                    region2.op(m3496u0.f2320a, m3496u0.f2321b, m3496u0.f2322c, m3496u0.f2323d, Region.Op.DIFFERENCE);
                }
            }
        }
    }

    /* renamed from: z */
    public static final WritableArray m5994z(CharSequence charSequence, Layout layout, Context context) {
        AbstractC10379bz0.m10865q(charSequence, "text");
        AbstractC10379bz0.m10865q(context, "context");
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        WritableArray createArray = Arguments.createArray();
        AbstractC10379bz0.m10864p(createArray, "createArray(...)");
        TextPaint textPaint = new TextPaint(layout.getPaint());
        textPaint.setTextSize(textPaint.getTextSize() * 100.0f);
        int i = 0;
        int i2 = 1;
        textPaint.getTextBounds(RequestConfiguration.MAX_AD_CONTENT_RATING_T, 0, 1, new Rect());
        float height = (r6.height() / 100.0f) / displayMetrics.density;
        String str = "x";
        textPaint.getTextBounds("x", 0, 1, new Rect());
        float height2 = (r8.height() / 100.0f) / displayMetrics.density;
        int lineCount = layout.getLineCount();
        while (i < lineCount) {
            float lineWidth = (charSequence.length() <= 0 || charSequence.charAt(layout.getLineEnd(i) - i2) != '\n') ? layout.getLineWidth(i) : layout.getLineMax(i);
            layout.getLineBounds(i, new Rect());
            WritableMap createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(createMap);
            readableMapBuilder.put(str, layout.getLineLeft(i) / displayMetrics.density);
            readableMapBuilder.put("y", r12.top / displayMetrics.density);
            readableMapBuilder.put("width", lineWidth / displayMetrics.density);
            readableMapBuilder.put("height", r12.height() / displayMetrics.density);
            readableMapBuilder.put("descender", layout.getLineDescent(i) / displayMetrics.density);
            readableMapBuilder.put("ascender", (-layout.getLineAscent(i)) / displayMetrics.density);
            readableMapBuilder.put("baseline", layout.getLineBaseline(i) / displayMetrics.density);
            readableMapBuilder.put("capHeight", height);
            readableMapBuilder.put("xHeight", height2);
            readableMapBuilder.put("text", charSequence.subSequence(layout.getLineStart(i), layout.getLineEnd(i)).toString());
            createArray.pushMap(createMap);
            i++;
            str = str;
            lineCount = lineCount;
            i2 = 1;
        }
        return createArray;
    }

    public int hashCode() {
        switch (this.f12354a) {
            case 25:
                return toString().hashCode();
            default:
                return super.hashCode();
        }
    }

    public String toString() {
        switch (this.f12354a) {
            case 25:
                String mo8168i = IF1.f6249a.mo3768b(getClass()).mo8168i();
                AbstractC10379bz0.m10862n(mo8168i);
                return mo8168i;
            default:
                return super.toString();
        }
    }
}
