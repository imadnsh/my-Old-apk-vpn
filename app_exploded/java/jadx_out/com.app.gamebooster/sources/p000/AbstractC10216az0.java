package p000;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import androidx.compose.p003ui.node.LayoutNode;
import androidx.compose.p003ui.platform.AndroidComposeView;
import com.adjust.sdk.Constants;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.ironsource.C4933c7;
import com.ironsource.C5126m4;
import com.safedk.android.utils.Logger;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.core.AbstractC6925S;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.RandomAccess;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.locks.Lock;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: az0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC10216az0 {

    /* renamed from: a */
    public static final C8364wN f21594a;

    /* renamed from: b */
    public static final C6505eZ f21595b;

    /* renamed from: c */
    public static final C1101QW f21596c = new C1101QW(13);

    /* renamed from: d */
    public static final C12917ra1 f21597d = new C12917ra1();

    /* renamed from: e */
    public static final C13750wg1 f21598e = new C13750wg1();

    /* renamed from: f */
    public static ArrayList f21599f;

    /* renamed from: g */
    public static Constructor f21600g;

    /* renamed from: h */
    public static Method f21601h;

    /* renamed from: i */
    public static Method f21602i;

    /* renamed from: j */
    public static ScheduledExecutorService f21603j;

    static {
        int i = 12;
        f21594a = new C8364wN(i);
        f21595b = new C6505eZ(i);
    }

    /* renamed from: B */
    public static void m10494B(ReactApplicationContext reactApplicationContext) {
        AbstractC10379bz0.m10865q(reactApplicationContext, "context");
        String str = Build.BRAND;
        AbstractC10379bz0.m10864p(str, "BRAND");
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        AbstractC10379bz0.m10864p(lowerCase, "toLowerCase(...)");
        String str2 = Build.MANUFACTURER;
        AbstractC10379bz0.m10864p(str2, "MANUFACTURER");
        String lowerCase2 = str2.toLowerCase(locale);
        AbstractC10379bz0.m10864p(lowerCase2, "toLowerCase(...)");
        if (!AbstractC13814x12.m35631y0(lowerCase2, Constants.REFERRER_API_XIAOMI, false) && !AbstractC13814x12.m35631y0(lowerCase, "poco", false) && !AbstractC13814x12.m35631y0(lowerCase, "redmi", false)) {
            m10504L(reactApplicationContext, new Intent("android.settings.WIRELESS_SETTINGS"));
            return;
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.miui.networkassistant", "com.miui.networkassistant.ui.activity.TrafficManageActivity"));
        if (m10504L(reactApplicationContext, intent)) {
            return;
        }
        Intent intent2 = new Intent();
        intent2.setComponent(new ComponentName("com.xiaomi.networkbooster", "com.xiaomi.networkbooster.ui.MainActivity"));
        if (m10504L(reactApplicationContext, intent2) || m10504L(reactApplicationContext, new Intent("android.settings.WIFI_SETTINGS")) || m10504L(reactApplicationContext, new Intent("android.settings.DATA_ROAMING_SETTINGS"))) {
            return;
        }
        m10504L(reactApplicationContext, new Intent("android.settings.WIRELESS_SETTINGS"));
    }

    /* renamed from: C */
    public static int m10495C(int i, byte[] bArr, int i2) {
        while (i < i2 && bArr[i] >= 0) {
            i++;
        }
        if (i >= i2) {
            return 0;
        }
        while (i < i2) {
            int i3 = i + 1;
            byte b = bArr[i];
            if (b >= 0) {
                i = i3;
            } else if (b < -32) {
                if (i3 >= i2) {
                    return b;
                }
                if (b < -62) {
                    return -1;
                }
                i += 2;
                if (bArr[i3] > -65) {
                    return -1;
                }
            } else if (b < -16) {
                if (i3 >= i2 - 1) {
                    return m10524t(i3, bArr, i2);
                }
                int i4 = i + 2;
                byte b2 = bArr[i3];
                if (b2 > -65) {
                    return -1;
                }
                if (b == -32 && b2 < -96) {
                    return -1;
                }
                if (b == -19 && b2 >= -96) {
                    return -1;
                }
                i += 3;
                if (bArr[i4] > -65) {
                    return -1;
                }
            } else {
                if (i3 >= i2 - 2) {
                    return m10524t(i3, bArr, i2);
                }
                int i5 = i + 2;
                byte b3 = bArr[i3];
                if (b3 > -65) {
                    return -1;
                }
                if ((((b3 + 112) + (b << 28)) >> 30) != 0) {
                    return -1;
                }
                int i6 = i + 3;
                if (bArr[i5] > -65) {
                    return -1;
                }
                i += 4;
                if (bArr[i6] > -65) {
                    return -1;
                }
            }
        }
        return 0;
    }

    /* renamed from: D */
    public static boolean m10496D(Context context, String str, String str2, String str3, String str4, String str5) {
        String str6;
        String str7;
        int m2784g;
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(f21597d, "config");
        Object systemService = context.getSystemService("notification");
        AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        if (notificationManager.getNotificationChannel("mgm_channel") == null) {
            notificationManager.createNotificationChannel(new NotificationChannel("mgm_channel", "app Referral", 3));
            Log.d("NotificationHelper", "Channel created — id=mgm_channel");
        }
        String str8 = str3.equals("mgm_realtime") ? "local-scheduled" : "mgm-local";
        String str9 = str3.equals("mgm_realtime") ? "promotional" : Constants.SAMSUNG_PREINSTALL_CONTENT_URI_PATH;
        if (str3.equals("mgm_dailygg_streak")) {
            m2784g = AbstractC8997Gj1.m2784g("mgm-dailygg-singleton", "mgm-dailygg-singleton", "mgm_dailygg_streak");
            str6 = str4;
            str7 = str5;
        } else {
            Object obj = AbstractC8997Gj1.f5199a;
            str6 = str4;
            str7 = str5;
            m2784g = AbstractC8997Gj1.m2784g("mgm-".concat(str3), str6, str7);
        }
        return AbstractC1609YI.m8498G(context, m2784g, new C13080sa1("mgm_channel", str, str2, AbstractC8997Gj1.m2778a(context, m2784g, str7, str6, str8, str9, str, str2, "app://route/ReferAFriend?adj_t=25egyuo9"), 48));
    }

    /* renamed from: E */
    public static void m10497E() {
        if (f21600g == null || f21601h == null || f21602i == null) {
            Class<?> cls = Class.forName("androidx.media3.effect.ScaleAndRotateTransformation$Builder");
            f21600g = cls.getConstructor(null);
            f21601h = cls.getMethod("setRotationDegrees", Float.TYPE);
            f21602i = cls.getMethod("build", null);
        }
    }

    /* renamed from: F */
    public static List m10498F(List list) {
        return list instanceof AbstractC12315ns0 ? ((AbstractC12315ns0) list).mo32085x() : list instanceof KP0 ? ((KP0) list).f7899a : list instanceof RandomAccess ? new IP0(list) : new KP0(list);
    }

    /* renamed from: G */
    public static final InterfaceC11202h11 m10499G(InterfaceC11202h11 interfaceC11202h11, InterfaceC10608dO1 interfaceC10608dO1, EnumC8937Fg1 enumC8937Fg1, C8083s9 c8083s9, boolean z, InterfaceC10083a90 interfaceC10083a90, C13167t31 c13167t31, C14249zk1 c14249zk1) {
        float f = AbstractC1719Zx.f19718a;
        EnumC8937Fg1 enumC8937Fg12 = EnumC8937Fg1.f4454a;
        C10713e11 c10713e11 = C10713e11.f43760a;
        return interfaceC11202h11.then(enumC8937Fg1 == enumC8937Fg12 ? R81.m6242s(c10713e11, C10500cl0.f22757c) : R81.m6242s(c10713e11, C10500cl0.f22756b)).then(new JN1(c8083s9, c14249zk1, interfaceC10083a90, c13167t31, enumC8937Fg1, interfaceC10608dO1, z, false, false));
    }

    /* renamed from: H */
    public static final AbstractC8515yb m10500H(C0238Db c0238Db, int i) {
        Object obj;
        Iterator<T> it = c0238Db.getLayoutNodeToHolder().entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((LayoutNode) ((Map.Entry) obj).getKey()).f20664b == i) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry != null) {
            return (AbstractC8515yb) entry.getValue();
        }
        return null;
    }

    /* renamed from: I */
    public static final String m10501I(int i) {
        if (i == 0) {
            return "android.widget.Button";
        }
        if (i == 1) {
            return "android.widget.CheckBox";
        }
        if (i == 3) {
            return "android.widget.RadioButton";
        }
        if (i == 5) {
            return "android.widget.ImageView";
        }
        if (i == 6) {
            return "android.widget.Spinner";
        }
        if (i == 7) {
            return "android.widget.NumberPicker";
        }
        return null;
    }

    /* renamed from: J */
    public static AbstractList m10502J(List list, InterfaceC8824De0 interfaceC8824De0) {
        return list != null ? new MP0(list, interfaceC8824De0) : new NP0(list, interfaceC8824De0);
    }

    /* renamed from: K */
    public static final void m10503K(InterfaceC11264hQ1 interfaceC11264hQ1, Object obj) {
        Object mo30060l = interfaceC11264hQ1.mo30060l(obj);
        if (!(mo30060l instanceof C0864Mv)) {
        } else {
            Object obj2 = ((C0930Nv) AbstractC13263th0.m34699T(C12505p00.f54523a, new C1132Qv(interfaceC11264hQ1, obj, null))).f10536a;
        }
    }

    /* renamed from: L */
    public static boolean m10504L(Context context, Intent intent) {
        try {
            intent.addFlags(268435456);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static final void m10505a(InterfaceC11202h11 interfaceC11202h11, final boolean z, final Function1 function1, final boolean z2, InterfaceC1537XB interfaceC1537XB, final int i) {
        boolean z3;
        boolean z4;
        C6548fC c6548fC;
        final InterfaceC11202h11 interfaceC11202h112;
        AbstractC10379bz0.m10865q(function1, "onCheckedChange");
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        c6548fC2.m29340a0(-613553259);
        int i2 = i | 6;
        if ((i & 48) == 0) {
            z3 = z;
            i2 |= c6548fC2.m29351g(z3) ? 32 : 16;
        } else {
            z3 = z;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC2.m29353h(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            z4 = z2;
            i2 |= c6548fC2.m29351g(z4) ? 2048 : 1024;
        } else {
            z4 = z2;
        }
        if (c6548fC2.m29327O(i2 & 1, (i2 & 1171) != 1170)) {
            C10713e11 c10713e11 = C10713e11.f43760a;
            InterfaceC11202h11 m1309Y = Cg2.m1309Y(c10713e11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, 524284);
            long j = AbstractC11370i30.f46824g;
            c6548fC = c6548fC2;
            AbstractC12519p42.m33138a(z3, function1, m1309Y, z4, AbstractC0492HP.m3131o(j, AbstractC11370i30.f46825h, j, AbstractC11370i30.f46820c, AbstractC11370i30.f46821d, 0L, c6548fC, 65420), c6548fC, ((i2 >> 3) & 126) | ((i2 << 3) & 57344));
            interfaceC11202h112 = c10713e11;
        } else {
            c6548fC = c6548fC2;
            c6548fC.m29330R();
            interfaceC11202h112 = interfaceC11202h11;
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new Function2() { // from class: w30
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    AbstractC10216az0.m10505a(InterfaceC11202h11.this, z, function1, z2, (InterfaceC1537XB) obj, Cg2.m1345r0(i | 1));
                    return Ti2.f14964a;
                }
            };
        }
    }

    /* renamed from: b */
    public static final void m10506b(InterfaceC11202h11 interfaceC11202h11, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        final InterfaceC11202h11 interfaceC11202h112;
        final C8352wB c8352wB2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(790527681);
        int i3 = 4;
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29349f(interfaceC11202h11) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29353h(c8352wB) ? 32 : 16;
        }
        if (c6548fC.m29327O(i2 & 1, (i2 & 19) != 18)) {
            Object m29325L = c6548fC.m29325L();
            Z81 z81 = C1472WB.f16785a;
            if (m29325L == z81) {
                C9433Ol1 c9433Ol1 = new C9433Ol1(null, Y81.f18282g);
                c6548fC.m29358j0(c9433Ol1);
                m29325L = c9433Ol1;
            }
            final V31 v31 = (V31) m29325L;
            Object m29325L2 = c6548fC.m29325L();
            if (m29325L2 == z81) {
                m29325L2 = new C1761ab(v31, 12);
                c6548fC.m29358j0(m29325L2);
            }
            final InterfaceC13254te0 interfaceC13254te0 = (InterfaceC13254te0) m29325L2;
            C8687Aq1 c8687Aq1 = AbstractC1486WP.f16934a;
            final C1974bn m10788j = AbstractC10369bv2.m10788j(Cg2.f2136b, c6548fC, 6);
            interfaceC11202h112 = interfaceC11202h11;
            c8352wB2 = c8352wB;
            AbstractC9028Gz0.m2873c(new C11021fv1[]{AbstractC12362o72.f53769b.mo1432a(AbstractC10369bv2.m10768G(interfaceC13254te0, c6548fC, 2)), AbstractC12362o72.f53768a.mo1432a(m10788j)}, FB1.m2174x0(1070596993, new Function2() { // from class: oo1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj;
                    int intValue = ((Integer) obj2).intValue();
                    C6548fC c6548fC2 = (C6548fC) interfaceC1537XB2;
                    if (c6548fC2.m29327O(intValue & 1, (intValue & 3) != 2)) {
                        Object m29325L3 = c6548fC2.m29325L();
                        if (m29325L3 == C1472WB.f16785a) {
                            m29325L3 = new C2026cb(v31, 5);
                            c6548fC2.m29358j0(m29325L3);
                        }
                        InterfaceC11202h11 m6216N = R81.m6216N(InterfaceC11202h11.this, (Function1) m29325L3);
                        InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(true, C14046yV0.f61191b);
                        int hashCode = Long.hashCode(c6548fC2.f44763T);
                        InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
                        InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC2, m6216N);
                        InterfaceC1340UB.f15274S8.getClass();
                        C1081QC c1081qc = C1276TB.f14533b;
                        c6548fC2.m29344c0();
                        if (c6548fC2.f44762S) {
                            c6548fC2.m29359k(c1081qc);
                        } else {
                            c6548fC2.m29364m0();
                        }
                        C90.m1074Z(c6548fC2, m10735d, C1276TB.f14537f);
                        C90.m1074Z(c6548fC2, m29361l, C1276TB.f14536e);
                        C90.m1064P(c6548fC2, Integer.valueOf(hashCode), C1276TB.f14538g);
                        C90.m1070V(c6548fC2, C1276TB.f14539h);
                        C90.m1074Z(c6548fC2, m34941E, C1276TB.f14535d);
                        c8352wB2.invoke(c6548fC2, 0);
                        m10788j.m10727b(interfaceC13254te0, c6548fC2, 6);
                        c6548fC2.m29367p(true);
                    } else {
                        c6548fC2.m29330R();
                    }
                    return Ti2.f14964a;
                }
            }, c6548fC), c6548fC, 56);
        } else {
            interfaceC11202h112 = interfaceC11202h11;
            c8352wB2 = c8352wB;
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C1694Za(interfaceC11202h112, c8352wB2, i, i3);
        }
    }

    /* renamed from: c */
    public static final void m10507c(InterfaceC11202h11 interfaceC11202h11, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(155925518);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29349f(interfaceC11202h11) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29353h(c8352wB) ? 32 : 16;
        }
        if (c6548fC.m29327O(i2 & 1, (i2 & 19) != 18)) {
            boolean z = c6548fC.m29357j(AbstractC12362o72.f53768a) != null;
            boolean z2 = c6548fC.m29357j(AbstractC12362o72.f53769b) != null;
            if (z && z2) {
                c6548fC.m29337Y(-1977187922);
                InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(true, C14046yV0.f61191b);
                int hashCode = Long.hashCode(c6548fC.f44763T);
                InterfaceC13119sn1 m29361l = c6548fC.m29361l();
                InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, interfaceC11202h11);
                InterfaceC1340UB.f15274S8.getClass();
                C1081QC c1081qc = C1276TB.f14533b;
                c6548fC.m29344c0();
                if (c6548fC.f44762S) {
                    c6548fC.m29359k(c1081qc);
                } else {
                    c6548fC.m29364m0();
                }
                C90.m1074Z(c6548fC, m10735d, C1276TB.f14537f);
                C90.m1074Z(c6548fC, m29361l, C1276TB.f14536e);
                C90.m1064P(c6548fC, Integer.valueOf(hashCode), C1276TB.f14538g);
                C90.m1070V(c6548fC, C1276TB.f14539h);
                C90.m1074Z(c6548fC, m34941E, C1276TB.f14535d);
                c8352wB.invoke(c6548fC, Integer.valueOf((i2 >> 3) & 14));
                c6548fC.m29367p(true);
                c6548fC.m29367p(false);
            } else if (z) {
                c6548fC.m29337Y(-1976997706);
                AbstractC10369bv2.m10781c(interfaceC11202h11, c8352wB, c6548fC, i2 & 126);
                c6548fC.m29367p(false);
            } else if (z2) {
                c6548fC.m29337Y(-1976846922);
                AbstractC1486WP.m7937d(interfaceC11202h11, c8352wB, c6548fC, i2 & 126);
                c6548fC.m29367p(false);
            } else {
                c6548fC.m29337Y(-1976716505);
                m10506b(interfaceC11202h11, c8352wB, c6548fC, i2 & 126);
                c6548fC.m29367p(false);
            }
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C1694Za(interfaceC11202h11, c8352wB, i, 3);
        }
    }

    /* renamed from: d */
    public static float m10508d(float[] fArr) {
        if (fArr.length < 6) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float f7 = (((((f3 * f6) + ((f2 * f5) + (f * f4))) - (f4 * f5)) - (f2 * f3)) - (f * f6)) * 0.5f;
        return f7 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? -f7 : f7;
    }

    /* renamed from: e */
    public static final void m10509e(AD1 ad1, Throwable th) {
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        if (cancellationException == null) {
            cancellationException = AbstractC0492HP.m3120b("Channel was consumed, consumer had failed", th);
        }
        ad1.mo128c(cancellationException);
    }

    /* renamed from: f */
    public static C0726Ko m10510f(InterfaceC0655Jo interfaceC0655Jo, Drawable drawable, int i, int i2) {
        Bitmap bitmap;
        Drawable current = drawable.getCurrent();
        boolean z = false;
        if (current instanceof BitmapDrawable) {
            bitmap = ((BitmapDrawable) current).getBitmap();
        } else if (current instanceof Animatable) {
            bitmap = null;
        } else {
            if (i != Integer.MIN_VALUE || current.getIntrinsicWidth() > 0) {
                if (i2 != Integer.MIN_VALUE || current.getIntrinsicHeight() > 0) {
                    if (current.getIntrinsicWidth() > 0) {
                        i = current.getIntrinsicWidth();
                    }
                    if (current.getIntrinsicHeight() > 0) {
                        i2 = current.getIntrinsicHeight();
                    }
                    Lock lock = Kd2.f8088d;
                    lock.lock();
                    Bitmap mo3908i = interfaceC0655Jo.mo3908i(i, i2, Bitmap.Config.ARGB_8888);
                    try {
                        Canvas canvas = new Canvas(mo3908i);
                        current.setBounds(0, 0, i, i2);
                        current.draw(canvas);
                        canvas.setBitmap(null);
                        lock.unlock();
                        bitmap = mo3908i;
                        z = true;
                    } catch (Throwable th) {
                        lock.unlock();
                        throw th;
                    }
                } else if (Log.isLoggable("DrawableToBitmap", 5)) {
                    AbstractC6925S.m30769z("DrawableToBitmap", "Unable to draw " + current + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic height");
                }
            } else if (Log.isLoggable("DrawableToBitmap", 5)) {
                AbstractC6925S.m30769z("DrawableToBitmap", "Unable to draw " + current + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic width");
            }
            bitmap = null;
            z = true;
        }
        if (!z) {
            interfaceC0655Jo = f21596c;
        }
        return C0726Ko.m4190b(interfaceC0655Jo, bitmap);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0028, code lost:
    
        if (r1 <= r2) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0079  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p000.C8596zr m10511g(p000.C9576Rc0 r7, p000.C14038yR0 r8, p000.InterfaceC12998s11 r9, java.io.InputStream r10) {
        /*
            java.lang.String r0 = "fqName"
            p000.AbstractC10379bz0.m10865q(r7, r0)
            java.lang.String r0 = "module"
            p000.AbstractC10379bz0.m10865q(r9, r0)
            vr r0 = p000.C8330vr.f59371f     // Catch: java.lang.Throwable -> L66
            vr r6 = p000.AbstractC13426uh0.m34949M(r10)     // Catch: java.lang.Throwable -> L66
            vr r0 = p000.C8330vr.f59371f     // Catch: java.lang.Throwable -> L66
            int r1 = r6.f13347c     // Catch: java.lang.Throwable -> L66
            java.lang.String r2 = "ourVersion"
            p000.AbstractC10379bz0.m10865q(r0, r2)     // Catch: java.lang.Throwable -> L66
            int r2 = r0.f13347c     // Catch: java.lang.Throwable -> L66
            int r3 = r0.f13346b     // Catch: java.lang.Throwable -> L66
            int r4 = r6.f13346b     // Catch: java.lang.Throwable -> L66
            if (r4 != 0) goto L26
            if (r3 != 0) goto L69
            if (r1 != r2) goto L69
            goto L2a
        L26:
            if (r4 != r3) goto L69
            if (r1 > r2) goto L69
        L2a:
            X40 r1 = new X40     // Catch: java.lang.Throwable -> L66
            r1.<init>()     // Catch: java.lang.Throwable -> L66
            p000.AbstractC0057Ar.m323a(r1)     // Catch: java.lang.Throwable -> L66
            tD0 r2 = p000.C12814qu1.f55844k     // Catch: java.lang.Throwable -> L66
            r2.getClass()     // Catch: java.lang.Throwable -> L66
            ez r3 = new ez     // Catch: java.lang.Throwable -> L66
            r3.<init>(r10)     // Catch: java.lang.Throwable -> L66
            java.lang.Object r1 = r2.mo8265a(r3, r1)     // Catch: java.lang.Throwable -> L66
            D1 r1 = (p000.AbstractC0200D1) r1     // Catch: java.lang.Throwable -> L66
            r2 = 0
            r3.m29254a(r2)     // Catch: kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException -> L61 java.lang.Throwable -> L66
            boolean r2 = r1.isInitialized()     // Catch: java.lang.Throwable -> L66
            if (r2 == 0) goto L50
            qu1 r1 = (p000.C12814qu1) r1     // Catch: java.lang.Throwable -> L66
        L4e:
            r5 = r1
            goto L6b
        L50:
            kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException r7 = new kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException     // Catch: java.lang.Throwable -> L66
            r7.<init>()     // Catch: java.lang.Throwable -> L66
            kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException r8 = new kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException     // Catch: java.lang.Throwable -> L66
            java.lang.String r7 = r7.getMessage()     // Catch: java.lang.Throwable -> L66
            r8.<init>(r7)     // Catch: java.lang.Throwable -> L66
            r8.f51159a = r1     // Catch: java.lang.Throwable -> L66
            throw r8     // Catch: java.lang.Throwable -> L66
        L61:
            r0 = move-exception
            r7 = r0
            r7.f51159a = r1     // Catch: java.lang.Throwable -> L66
            throw r7     // Catch: java.lang.Throwable -> L66
        L66:
            r0 = move-exception
            r7 = r0
            goto L9a
        L69:
            r1 = 0
            goto L4e
        L6b:
            r10.close()
            if (r5 == 0) goto L79
            zr r1 = new zr
            r2 = r7
            r3 = r8
            r4 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            return r1
        L79:
            java.lang.UnsupportedOperationException r7 = new java.lang.UnsupportedOperationException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Kotlin built-in definition format version is not supported: expected "
            r8.<init>(r9)
            r8.append(r0)
            java.lang.String r9 = ", actual "
            r8.append(r9)
            r8.append(r6)
            java.lang.String r9 = ". Please update Kotlin"
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L9a:
            throw r7     // Catch: java.lang.Throwable -> L9b
        L9b:
            r0 = move-exception
            r8 = r0
            p000.AbstractC8978Ga2.m2713q(r10, r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC10216az0.m10511g(Rc0, yR0, s11, java.io.InputStream):zr");
    }

    /* renamed from: h */
    public static WritableMap m10512h(AbstractC11790kg0 abstractC11790kg0, int i, int i2) {
        AbstractC10379bz0.m10865q(abstractC11790kg0, "dataBuilder");
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        abstractC11790kg0.mo1191a(createMap);
        createMap.putInt("state", i);
        createMap.putInt("oldState", i2);
        return createMap;
    }

    /* renamed from: i */
    public static Object m10513i(Collection collection, InterfaceC6424dJ interfaceC6424dJ, AbstractC13426uh0 abstractC13426uh0) {
        C13316ty2 c13316ty2 = new C13316ty2(9);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            m10514j(it.next(), interfaceC6424dJ, c13316ty2, abstractC13426uh0);
        }
        return abstractC13426uh0.mo11021O();
    }

    /* renamed from: j */
    public static void m10514j(Object obj, InterfaceC6424dJ interfaceC6424dJ, C13316ty2 c13316ty2, AbstractC13426uh0 abstractC13426uh0) {
        if (obj != null) {
            if (((HashSet) c13316ty2.f58126a).add(obj) && abstractC13426uh0.mo11023i(obj)) {
                Iterator it = interfaceC6424dJ.mo5464o(obj).iterator();
                while (it.hasNext()) {
                    m10514j(it.next(), interfaceC6424dJ, c13316ty2, abstractC13426uh0);
                }
                abstractC13426uh0.mo11022g(obj);
                return;
            }
            return;
        }
        Object[] objArr = new Object[3];
        switch (22) {
            case 1:
            case 5:
            case 8:
            case 11:
            case 15:
            case 18:
            case 21:
            case 23:
                objArr[0] = "neighbors";
                break;
            case 2:
            case 12:
            case 16:
            case 19:
            case 24:
                objArr[0] = "visited";
                break;
            case 3:
            case 6:
            case 13:
            case 25:
                objArr[0] = "handler";
                break;
            case 4:
            case 7:
            case 17:
            case 20:
            default:
                objArr[0] = "nodes";
                break;
            case 9:
                objArr[0] = "predicate";
                break;
            case 10:
            case 14:
                objArr[0] = "node";
                break;
            case 22:
                objArr[0] = "current";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/DFS";
        switch (22) {
            case 7:
            case 8:
            case 9:
                objArr[2] = "ifAny";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
                objArr[2] = "dfsFromNode";
                break;
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
                objArr[2] = "topologicalOrder";
                break;
            case 22:
            case 23:
            case 24:
            case 25:
                objArr[2] = "doDfs";
                break;
            default:
                objArr[2] = C4933c7.f34711m;
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    /* renamed from: k */
    public static final C11612jb0 m10515k(C11612jb0 c11612jb0) {
        C11612jb0 m7678f = ((C9786Va0) IK1.m3495t0(c11612jb0).getFocusOwner()).m7678f();
        if (m7678f == null || !m7678f.isAttached()) {
            return null;
        }
        return m7678f;
    }

    /* renamed from: l */
    public static final EN1 m10516l(int i, ArrayList arrayList) {
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (((EN1) arrayList.get(i2)).f3319a == i) {
                return (EN1) arrayList.get(i2);
            }
        }
        return null;
    }

    /* renamed from: m */
    public static final C11403iE1 m10517m(C11612jb0 c11612jb0) {
        AbstractC11715k91 coordinator$ui;
        boolean isAttached = c11612jb0.isAttached();
        C11403iE1 c11403iE1 = C11403iE1.f47004e;
        if (isAttached && (coordinator$ui = c11612jb0.getCoordinator$ui()) != null) {
            YI0 m34729v = AbstractC13263th0.m34729v(coordinator$ui);
            if (!m34729v.mo8553k()) {
                m34729v = null;
            }
            if (m34729v != null) {
                return c11612jb0.m31630u0(m34729v);
            }
        }
        return c11403iE1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x003a, code lost:
    
        continue;
     */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final p000.C11612jb0 m10518n(p000.C11612jb0 r8) {
        /*
            g11 r0 = r8.getNode()
            boolean r0 = r0.isAttached()
            r1 = 0
            if (r0 != 0) goto Ld
            goto Ld0
        Ld:
            g11 r0 = r8.getNode()
            boolean r0 = r0.isAttached()
            if (r0 != 0) goto L1c
            java.lang.String r0 = "visitChildren called on an unattached node"
            p000.AbstractC13145sw0.m34491b(r0)
        L1c:
            X31 r0 = new X31
            r2 = 16
            g11[] r3 = new p000.AbstractC11039g11[r2]
            r0.<init>(r3)
            g11 r3 = r8.getNode()
            g11 r3 = r3.getChild$ui()
            if (r3 != 0) goto L37
            g11 r8 = r8.getNode()
            p000.IK1.m3463K(r0, r8)
            goto L3a
        L37:
            r0.m8107b(r3)
        L3a:
            int r8 = r0.f17380c
            if (r8 == 0) goto Ld0
            int r8 = r8 + (-1)
            java.lang.Object r8 = r0.m8116l(r8)
            g11 r8 = (p000.AbstractC11039g11) r8
            int r3 = r8.getAggregateChildKindSet$ui()
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 != 0) goto L52
            p000.IK1.m3463K(r0, r8)
            goto L3a
        L52:
            if (r8 == 0) goto L3a
            int r3 = r8.getKindSet$ui()
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto Lcb
            r3 = r1
        L5d:
            if (r8 == 0) goto L3a
            boolean r4 = r8 instanceof p000.C11612jb0
            r5 = 1
            if (r4 == 0) goto L8a
            jb0 r8 = (p000.C11612jb0) r8
            g11 r4 = r8.getNode()
            boolean r4 = r4.isAttached()
            if (r4 == 0) goto Lc6
            eb0 r4 = r8.m31632w0()
            int r4 = r4.ordinal()
            if (r4 == 0) goto L89
            if (r4 == r5) goto L89
            r5 = 2
            if (r4 == r5) goto L89
            r8 = 3
            if (r4 != r8) goto L83
            goto Lc6
        L83:
            kotlin.NoWhenBranchMatchedException r8 = new kotlin.NoWhenBranchMatchedException
            r8.<init>()
            throw r8
        L89:
            return r8
        L8a:
            int r4 = r8.getKindSet$ui()
            r4 = r4 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto Lc6
            boolean r4 = r8 instanceof p000.AbstractC0766LQ
            if (r4 == 0) goto Lc6
            r4 = r8
            LQ r4 = (p000.AbstractC0766LQ) r4
            g11 r4 = r4.f8682b
            r6 = 0
        L9c:
            if (r4 == 0) goto Lc3
            int r7 = r4.getKindSet$ui()
            r7 = r7 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto Lbe
            int r6 = r6 + 1
            if (r6 != r5) goto Lac
            r8 = r4
            goto Lbe
        Lac:
            if (r3 != 0) goto Lb5
            X31 r3 = new X31
            g11[] r7 = new p000.AbstractC11039g11[r2]
            r3.<init>(r7)
        Lb5:
            if (r8 == 0) goto Lbb
            r3.m8107b(r8)
            r8 = r1
        Lbb:
            r3.m8107b(r4)
        Lbe:
            g11 r4 = r4.getChild$ui()
            goto L9c
        Lc3:
            if (r6 != r5) goto Lc6
            goto L5d
        Lc6:
            g11 r8 = p000.IK1.m3465M(r3)
            goto L5d
        Lcb:
            g11 r8 = r8.getChild$ui()
            goto L52
        Ld0:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC10216az0.m10518n(jb0):jb0");
    }

    /* renamed from: o */
    public static C9428Oj0 m10519o(ReactContext reactContext) {
        WeakHashMap weakHashMap = C9428Oj0.f11073g;
        Object obj = weakHashMap.get(reactContext);
        if (obj == null) {
            obj = new C9428Oj0(reactContext);
            weakHashMap.put(reactContext, obj);
        }
        return (C9428Oj0) obj;
    }

    /* renamed from: p */
    public static boolean m10520p() {
        try {
            if (AndroidComposeView.f20689K0 == null) {
                AndroidComposeView.f20689K0 = Class.forName("android.os.SystemProperties");
            }
            if (AndroidComposeView.f20690L0 == null) {
                Class cls = AndroidComposeView.f20689K0;
                AndroidComposeView.f20690L0 = cls != null ? cls.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE) : null;
            }
            Method method = AndroidComposeView.f20690L0;
            Object invoke = method != null ? method.invoke(null, "debug.layout", Boolean.FALSE) : null;
            return AbstractC10379bz0.m10859k(invoke instanceof Boolean ? (Boolean) invoke : null, Boolean.TRUE);
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: q */
    public static final C10738e92 m10521q(KP1 kp1) {
        Function1 function1;
        ArrayList arrayList = new ArrayList();
        Object m5135g = kp1.f7900a.m5135g(JP1.f7105a);
        if (m5135g == null) {
            m5135g = null;
        }
        C8543z2 c8543z2 = (C8543z2) m5135g;
        if (c8543z2 == null || (function1 = (Function1) c8543z2.f61603b) == null || !((Boolean) function1.invoke(arrayList)).booleanValue()) {
            return null;
        }
        return (C10738e92) arrayList.get(0);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [boolean[], java.io.Serializable] */
    /* renamed from: r */
    public static Boolean m10522r(Collection collection, InterfaceC6424dJ interfaceC6424dJ, Function1 function1) {
        return (Boolean) m10513i(collection, interfaceC6424dJ, new C2007cJ(function1, new boolean[1], 0));
    }

    /* renamed from: s */
    public static int m10523s(int i, int i2) {
        if (i > -12 || i2 > -65) {
            return -1;
        }
        return i ^ (i2 << 8);
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    /* renamed from: t */
    public static int m10524t(int i, byte[] bArr, int i2) {
        byte b = bArr[i - 1];
        int i3 = i2 - i;
        if (i3 == 0) {
            if (b > -12) {
                return -1;
            }
            return b;
        }
        if (i3 == 1) {
            return m10523s(b, bArr[i]);
        }
        if (i3 != 2) {
            throw new AssertionError();
        }
        byte b2 = bArr[i];
        byte b3 = bArr[i + 1];
        if (b > -12 || b2 > -65 || b3 > -65) {
            return -1;
        }
        return (b3 << 16) ^ ((b2 << 8) ^ b);
    }

    /* renamed from: u */
    public static final void m10525u(InterfaceC0499HW interfaceC0499HW) {
        if (interfaceC0499HW.getNode().isAttached()) {
            IK1.m3492q0(interfaceC0499HW, 1).m31865b1();
        }
    }

    /* renamed from: v */
    public static final boolean m10526v(C11612jb0 c11612jb0) {
        LayoutNode layoutNode;
        AbstractC11715k91 coordinator$ui;
        LayoutNode layoutNode2;
        AbstractC11715k91 coordinator$ui2 = c11612jb0.getCoordinator$ui();
        return (coordinator$ui2 == null || (layoutNode = coordinator$ui2.f50653o) == null || !layoutNode.m9470K() || (coordinator$ui = c11612jb0.getCoordinator$ui()) == null || (layoutNode2 = coordinator$ui.f50653o) == null || !layoutNode2.m9469J()) ? false : true;
    }

    /* renamed from: w */
    public static boolean m10527w(Uri uri) {
        return uri != null && "content".equals(uri.getScheme()) && C5126m4.i.f35935L0.equals(uri.getAuthority());
    }

    /* renamed from: x */
    public static final boolean m10528x(LayoutNode layoutNode) {
        if (layoutNode.f20671i == null) {
            return false;
        }
        LayoutNode m9509w = layoutNode.m9509w();
        return (m9509w != null ? m9509w.f20671i : null) == null || layoutNode.f20652H.f61007b;
    }

    /* renamed from: A */
    public abstract Rect mo2740A();

    /* renamed from: y */
    public abstract void mo6200y(int i);

    /* renamed from: z */
    public abstract void mo6201z(Typeface typeface, boolean z);
}
