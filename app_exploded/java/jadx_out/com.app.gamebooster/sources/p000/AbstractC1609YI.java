package p000;

import android.app.Notification;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Gainmap;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.media3.common.util.Consumer;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.ViewManager;
import com.unity3d.services.UnityAdsConstants;
import expo.modules.kotlin.records.Field;
import io.sentry.android.core.AbstractC6925S;
import java.io.IOException;
import java.io.InputStream;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.DispatchException;

/* renamed from: YI */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1609YI {

    /* renamed from: a */
    public static final C0053An f18452a = new C0053An(-1.0f, -1.0f);

    /* renamed from: b */
    public static final C0053An f18453b = new C0053An(1.0f, -1.0f);

    /* renamed from: c */
    public static final C0053An f18454c = new C0053An(-1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);

    /* renamed from: d */
    public static final C0053An f18455d = new C0053An(1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);

    /* renamed from: e */
    public static final C0053An f18456e = new C0053An(-1.0f, 1.0f);

    /* renamed from: f */
    public static final C0053An f18457f = new C0053An(1.0f, 1.0f);

    /* renamed from: g */
    public static final C8592zn f18458g = new C8592zn(-1.0f);

    /* renamed from: h */
    public static final C8592zn f18459h = new C8592zn(1.0f);

    /* renamed from: i */
    public static final int[] f18460i = new int[0];

    /* renamed from: j */
    public static final long[] f18461j = new long[0];

    /* renamed from: k */
    public static final Object[] f18462k = new Object[0];

    /* renamed from: l */
    public static final byte[] f18463l = {48, 49, 53, 0};

    /* renamed from: m */
    public static final byte[] f18464m = {48, 49, 48, 0};

    /* renamed from: n */
    public static final byte[] f18465n = {48, 48, 57, 0};

    /* renamed from: o */
    public static final byte[] f18466o = {48, 48, 53, 0};

    /* renamed from: p */
    public static final byte[] f18467p = {48, 48, 49, 0};

    /* renamed from: q */
    public static final byte[] f18468q = {48, 48, 49, 0};

    /* renamed from: r */
    public static final byte[] f18469r = {48, 48, 50, 0};

    /* renamed from: s */
    public static C9714Tr0 f18470s;

    /* renamed from: A */
    public static Map m8492A(Map map) {
        String concat;
        HashSet hashSet = new HashSet();
        for (String str : map.keySet()) {
            if (!E12.m1735v0(str, "top", false)) {
                hashSet.add(str);
            }
        }
        if (!(map instanceof HashMap)) {
            map = new HashMap(map);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            Object obj = map.get(str2);
            if (obj == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (E12.m1735v0(str2, "on", false)) {
                concat = str2.substring(2);
                AbstractC10379bz0.m10864p(concat, "substring(...)");
            } else {
                String substring = str2.substring(0, 1);
                AbstractC10379bz0.m10864p(substring, "substring(...)");
                Locale locale = Locale.getDefault();
                AbstractC10379bz0.m10864p(locale, "getDefault(...)");
                String upperCase = substring.toUpperCase(locale);
                AbstractC10379bz0.m10864p(upperCase, "toUpperCase(...)");
                String substring2 = str2.substring(1);
                AbstractC10379bz0.m10864p(substring2, "substring(...)");
                concat = upperCase.concat(substring2);
            }
            map.put("top" + concat, obj);
        }
        return map;
    }

    /* renamed from: B */
    public static C13054sN1 m8493B(int i, int i2, EnumC13543vN1 enumC13543vN1, float f, float f2, float f3, float f4, int i3, int i4, int i5, int i6) {
        C13054sN1 c13054sN1 = (C13054sN1) C13054sN1.f56943k.mo3940b();
        if (c13054sN1 == null) {
            c13054sN1 = new C13054sN1();
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        c13054sN1.init(i, i2, uptimeMillis);
        c13054sN1.f56952i = enumC13543vN1;
        c13054sN1.f56944a = f;
        c13054sN1.f56945b = f2;
        c13054sN1.f56946c = f3;
        c13054sN1.f56947d = f4;
        c13054sN1.f56948e = i3;
        c13054sN1.f56949f = i4;
        c13054sN1.f56950g = i5;
        c13054sN1.f56951h = i6;
        c13054sN1.f56953j = uptimeMillis;
        return c13054sN1;
    }

    /* renamed from: C */
    public static final InterfaceC11202h11 m8494C(Function1 function1) {
        return new SF0(function1, null);
    }

    /* renamed from: D */
    public static final InterfaceC11202h11 m8495D(InterfaceC11202h11 interfaceC11202h11, Function1 function1) {
        return interfaceC11202h11.then(new SF0(null, function1));
    }

    /* renamed from: E */
    public static void m8496E(O22 o22, int i, Consumer consumer) {
        long mo1408c = o22.mo1408c(i);
        List mo1407b = o22.mo1407b(mo1408c);
        if (mo1407b.isEmpty()) {
            return;
        }
        if (i == o22.mo1409d() - 1) {
            throw new IllegalStateException();
        }
        long mo1408c2 = o22.mo1408c(i + 1) - o22.mo1408c(i);
        if (mo1408c2 > 0) {
            consumer.accept(new C1346UH(mo1407b, mo1408c, mo1408c2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0239  */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final p000.AbstractC11317hl1 m8497F(int r50, p000.InterfaceC1537XB r51, int r52) {
        /*
            Method dump skipped, instructions count: 1556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC1609YI.m8497F(int, XB, int):hl1");
    }

    /* renamed from: G */
    public static boolean m8498G(Context context, int i, C13080sa1 c13080sa1) {
        AbstractC10379bz0.m10865q(context, "context");
        String str = c13080sa1.f57065a;
        C9571Ra1 c9571Ra1 = new C9571Ra1(context);
        if (!c9571Ra1.f13220b.areNotificationsEnabled()) {
            AbstractC6925S.m30769z("NotificationHelper", "Notifications disabled — skipping notificationId=" + i);
            return false;
        }
        V91 v91 = new V91(context, str);
        v91.f16104w.icon = c13080sa1.f57068d;
        v91.f16086e = V91.m7585b(c13080sa1.f57066b);
        String str2 = c13080sa1.f57067c;
        v91.f16087f = V91.m7585b(str2);
        T91 t91 = new T91(0);
        t91.f14511f = V91.m7585b(str2);
        v91.m7590f(t91);
        v91.m7588d(16, true);
        v91.f16091j = c13080sa1.f57069e;
        v91.f16088g = c13080sa1.f57070f;
        Notification m7586a = v91.m7586a();
        AbstractC10379bz0.m10864p(m7586a, "build(...)");
        c9571Ra1.m6437a(i, m7586a);
        Log.d("NotificationHelper", "Notification posted — id=" + i + " channel=" + str);
        return true;
    }

    /* renamed from: H */
    public static final void m8499H(WritableArray writableArray, Object obj) {
        if (obj == null || (obj instanceof Ti2)) {
            writableArray.pushNull();
            return;
        }
        if (obj instanceof ReadableArray) {
            writableArray.pushArray((ReadableArray) obj);
            return;
        }
        if (obj instanceof ReadableMap) {
            writableArray.pushMap((ReadableMap) obj);
            return;
        }
        if (obj instanceof String) {
            writableArray.pushString((String) obj);
            return;
        }
        if (obj instanceof Integer) {
            writableArray.pushInt(((Number) obj).intValue());
            return;
        }
        if (obj instanceof Long) {
            writableArray.pushLong(((Number) obj).longValue());
        } else if (obj instanceof Number) {
            writableArray.pushDouble(((Number) obj).doubleValue());
        } else {
            if (!(obj instanceof Boolean)) {
                throw new IllegalArgumentException(AbstractC9327Mm1.m4811r("Could not put '", "' to WritableArray", obj.getClass()));
            }
            writableArray.pushBoolean(((Boolean) obj).booleanValue());
        }
    }

    /* renamed from: I */
    public static final void m8500I(WritableMap writableMap, String str, Object obj) {
        AbstractC10379bz0.m10865q(str, "key");
        if (obj == null || (obj instanceof Ti2)) {
            writableMap.putNull(str);
            return;
        }
        if (obj instanceof ReadableArray) {
            writableMap.putArray(str, (ReadableArray) obj);
            return;
        }
        if (obj instanceof ReadableMap) {
            writableMap.putMap(str, (ReadableMap) obj);
            return;
        }
        if (obj instanceof String) {
            writableMap.putString(str, (String) obj);
            return;
        }
        if (obj instanceof Integer) {
            writableMap.putInt(str, ((Number) obj).intValue());
            return;
        }
        if (obj instanceof Long) {
            writableMap.putLong(str, ((Number) obj).longValue());
        } else if (obj instanceof Number) {
            writableMap.putDouble(str, ((Number) obj).doubleValue());
        } else {
            if (!(obj instanceof Boolean)) {
                throw new IllegalArgumentException(AbstractC9327Mm1.m4811r("Could not put '", "' to WritableMap", obj.getClass()));
            }
            writableMap.putBoolean(str, ((Boolean) obj).booleanValue());
        }
    }

    /* renamed from: J */
    public static void m8501J(Map map, Map map2) {
        if (map == null || map2 == null || map2.isEmpty()) {
            return;
        }
        for (Map.Entry entry : map2.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            Object obj = map.get(str);
            if (obj != null && Cg2.m1314b0(value) && Cg2.m1314b0(obj)) {
                if (!(obj instanceof HashMap)) {
                    HashMap hashMap = new HashMap((Map) obj);
                    map.replace(str, Cg2.m1334m(hashMap));
                    obj = hashMap;
                }
                Map m1334m = Cg2.m1334m(obj);
                AbstractC10379bz0.m10863o(value, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
                m8501J(m1334m, Cg2.m1334m(value));
            } else {
                map.put(str, value);
            }
        }
    }

    /* renamed from: K */
    public static final void m8502K(C7770nu c7770nu, InterfaceC8489yF interfaceC8489yF, boolean z) {
        Object obj = C7770nu.f53601g.get(c7770nu);
        Throwable mo2289e = c7770nu.mo2289e(obj);
        Object m34972o = mo2289e != null ? AbstractC13426uh0.m34972o(mo2289e) : c7770nu.mo2290g(obj);
        if (!z) {
            interfaceC8489yF.resumeWith(m34972o);
            return;
        }
        AbstractC10379bz0.m10863o(interfaceC8489yF, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        C0231DU c0231du = (C0231DU) interfaceC8489yF;
        AbstractC0017AF abstractC0017AF = c0231du.f2699e;
        Object obj2 = c0231du.f2701g;
        InterfaceC0481HG interfaceC0481HG = abstractC0017AF.get$context();
        Object m3118V = AbstractC0492HP.m3118V(interfaceC0481HG, obj2);
        Mi2 m4009E0 = m3118V != AbstractC0492HP.f5749i ? AbstractC0677K8.m4009E0(abstractC0017AF, interfaceC0481HG, m3118V) : null;
        try {
            abstractC0017AF.resumeWith(m34972o);
            if (m4009E0 == null || m4009E0.m4765k0()) {
                AbstractC0492HP.m3111O(interfaceC0481HG, m3118V);
            }
        } catch (Throwable th) {
            if (m4009E0 == null || m4009E0.m4765k0()) {
                AbstractC0492HP.m3111O(interfaceC0481HG, m3118V);
            }
            throw th;
        }
    }

    /* renamed from: L */
    public static Bitmap m8503L(Bitmap bitmap) {
        Gainmap gainmap;
        Bitmap gainmapContents;
        Bitmap gainmapContents2;
        float[] ratioMin;
        float[] ratioMax;
        float[] gamma;
        float[] epsilonSdr;
        float[] epsilonHdr;
        float displayRatioForFullHdr;
        float minDisplayRatioForHdrTransition;
        gainmap = bitmap.getGainmap();
        if (gainmap != null) {
            gainmapContents = gainmap.getGainmapContents();
            Bitmap.Config config = gainmapContents.getConfig();
            Bitmap.Config config2 = Bitmap.Config.ALPHA_8;
            if (config == config2) {
                ColorMatrixColorFilter colorMatrixColorFilter = AbstractC12774qh0.f55711a;
                gainmapContents2 = gainmap.getGainmapContents();
                if (gainmapContents2.getConfig() == config2) {
                    H02.m2939n(gainmapContents2.getConfig() == config2, "");
                    Bitmap createBitmap = Bitmap.createBitmap(gainmapContents2.getWidth(), gainmapContents2.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    Paint paint = new Paint();
                    paint.setColorFilter(AbstractC12774qh0.f55711a);
                    canvas.drawBitmap(gainmapContents2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, paint);
                    canvas.setBitmap(null);
                    Gainmap m33595t = AbstractC12771qg0.m33595t(createBitmap);
                    ratioMin = gainmap.getRatioMin();
                    m33595t.setRatioMin(ratioMin[0], ratioMin[1], ratioMin[2]);
                    ratioMax = gainmap.getRatioMax();
                    m33595t.setRatioMax(ratioMax[0], ratioMax[1], ratioMax[2]);
                    gamma = gainmap.getGamma();
                    m33595t.setGamma(gamma[0], gamma[1], gamma[2]);
                    epsilonSdr = gainmap.getEpsilonSdr();
                    m33595t.setEpsilonSdr(epsilonSdr[0], epsilonSdr[1], epsilonSdr[2]);
                    epsilonHdr = gainmap.getEpsilonHdr();
                    m33595t.setEpsilonHdr(epsilonHdr[0], epsilonHdr[1], epsilonHdr[2]);
                    displayRatioForFullHdr = gainmap.getDisplayRatioForFullHdr();
                    m33595t.setDisplayRatioForFullHdr(displayRatioForFullHdr);
                    minDisplayRatioForHdrTransition = gainmap.getMinDisplayRatioForHdrTransition();
                    m33595t.setMinDisplayRatioForHdrTransition(minDisplayRatioForHdrTransition);
                    gainmap = m33595t;
                }
                bitmap.setGainmap(gainmap);
            }
        }
        return bitmap.copy(Bitmap.Config.HARDWARE, false);
    }

    /* renamed from: M */
    public static final InterfaceC11202h11 m8504M(InterfaceC11202h11 interfaceC11202h11, C11254hL1 c11254hL1, C11061g82 c11061g82, C11224h82 c11224h82, C1941bG c1941bG) {
        return interfaceC11202h11.then(new C13017s72(c11254hL1, c11061g82, c11224h82, c1941bG));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0059 A[LOOP:0: B:14:0x0053->B:16:0x0059, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m8505N(p000.O22 r12, p000.W22 r13, androidx.media3.common.util.Consumer r14) {
        /*
            long r0 = r13.f16680b
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r5 = 0
            if (r4 != 0) goto Le
            r4 = r5
            goto L27
        Le:
            int r4 = r12.mo1406a(r0)
            r6 = -1
            if (r4 != r6) goto L19
            int r4 = r12.mo1409d()
        L19:
            if (r4 <= 0) goto L27
            int r6 = r4 + (-1)
            long r6 = r12.mo1408c(r6)
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 != 0) goto L27
            int r4 = r4 + (-1)
        L27:
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L51
            int r2 = r12.mo1409d()
            if (r4 >= r2) goto L51
            java.util.List r7 = r12.mo1407b(r0)
            long r2 = r12.mo1408c(r4)
            boolean r6 = r7.isEmpty()
            if (r6 != 0) goto L51
            long r8 = r13.f16680b
            int r6 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r6 >= 0) goto L51
            UH r6 = new UH
            long r10 = r2 - r8
            r6.<init>(r7, r8, r10)
            r14.accept(r6)
            r2 = 1
            goto L52
        L51:
            r2 = r5
        L52:
            r3 = r4
        L53:
            int r6 = r12.mo1409d()
            if (r3 >= r6) goto L5f
            m8496E(r12, r3, r14)
            int r3 = r3 + 1
            goto L53
        L5f:
            boolean r13 = r13.f16679a
            if (r13 == 0) goto L87
            if (r2 == 0) goto L67
            int r4 = r4 + (-1)
        L67:
            if (r5 >= r4) goto L6f
            m8496E(r12, r5, r14)
            int r5 = r5 + 1
            goto L67
        L6f:
            if (r2 == 0) goto L87
            UH r6 = new UH
            java.util.List r7 = r12.mo1407b(r0)
            long r8 = r12.mo1408c(r4)
            long r12 = r12.mo1408c(r4)
            long r10 = r0 - r12
            r6.<init>(r7, r8, r10)
            r14.accept(r6)
        L87:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC1609YI.m8505N(O22, W22, androidx.media3.common.util.Consumer):void");
    }

    /* renamed from: O */
    public static final WritableArray m8506O(Collection collection, X81 x81) {
        AbstractC10379bz0.m10865q(collection, "<this>");
        WritableArray m8139d = x81.m8139d();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            m8499H(m8139d, Y81.m8447s(it.next(), x81));
        }
        return m8139d;
    }

    /* renamed from: P */
    public static final WritableArray m8507P(Pair pair, X81 x81) {
        AbstractC10379bz0.m10865q(pair, "<this>");
        WritableArray m8139d = x81.m8139d();
        Object m8447s = Y81.m8447s(pair.f51157a, x81);
        Object m8447s2 = Y81.m8447s(pair.f51158b, x81);
        m8499H(m8139d, m8447s);
        m8499H(m8139d, m8447s2);
        return m8139d;
    }

    /* renamed from: Q */
    public static final WritableArray m8508Q(double[] dArr, X81 x81) {
        AbstractC10379bz0.m10865q(dArr, "<this>");
        WritableArray m8139d = x81.m8139d();
        for (double d : dArr) {
            m8139d.pushDouble(d);
        }
        return m8139d;
    }

    /* renamed from: R */
    public static final WritableArray m8509R(float[] fArr, X81 x81) {
        AbstractC10379bz0.m10865q(fArr, "<this>");
        WritableArray m8139d = x81.m8139d();
        for (float f : fArr) {
            m8139d.pushDouble(f);
        }
        return m8139d;
    }

    /* renamed from: S */
    public static final WritableArray m8510S(int[] iArr, X81 x81) {
        AbstractC10379bz0.m10865q(iArr, "<this>");
        WritableArray m8139d = x81.m8139d();
        for (int i : iArr) {
            m8139d.pushInt(i);
        }
        return m8139d;
    }

    /* renamed from: T */
    public static final WritableArray m8511T(Object[] objArr, X81 x81) {
        AbstractC10379bz0.m10865q(objArr, "<this>");
        WritableArray m8139d = x81.m8139d();
        for (Object obj : objArr) {
            m8499H(m8139d, Y81.m8447s(obj, x81));
        }
        return m8139d;
    }

    /* renamed from: U */
    public static final WritableArray m8512U(boolean[] zArr, X81 x81) {
        AbstractC10379bz0.m10865q(zArr, "<this>");
        WritableArray m8139d = x81.m8139d();
        for (boolean z : zArr) {
            m8139d.pushBoolean(z);
        }
        return m8139d;
    }

    /* renamed from: V */
    public static final WritableMap m8513V(XD1 xd1, X81 x81) {
        Object obj;
        AbstractC10379bz0.m10865q(xd1, "<this>");
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        ArrayList m1301Q = Cg2.m1301Q(AbstractC13019s81.m34068K(xd1.getClass()));
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m1301Q, 10));
        Iterator it = m1301Q.iterator();
        while (it.hasNext()) {
            InterfaceC11241hF0 interfaceC11241hF0 = (InterfaceC11241hF0) it.next();
            Iterator it2 = interfaceC11241hF0.getAnnotations().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                if (((Annotation) obj) instanceof Field) {
                    break;
                }
            }
            Field field = (Field) obj;
            if (field != null) {
                String key = field.key();
                String str = AbstractC10379bz0.m10859k(key, "") ? null : key;
                if (str == null) {
                    str = interfaceC11241hF0.getName();
                }
                if (interfaceC11241hF0 instanceof NE0) {
                    java.lang.reflect.Field m4014I = AbstractC0677K8.m4014I(interfaceC11241hF0);
                    if (m4014I != null) {
                        m4014I.setAccessible(true);
                    }
                    Method m4015J = AbstractC0677K8.m4015J(interfaceC11241hF0.getGetter());
                    if (m4015J != null) {
                        m4015J.setAccessible(true);
                    }
                    Method m4015J2 = AbstractC0677K8.m4015J(((NE0) interfaceC11241hF0).getSetter());
                    if (m4015J2 != null) {
                        m4015J2.setAccessible(true);
                    }
                } else {
                    java.lang.reflect.Field m4014I2 = AbstractC0677K8.m4014I(interfaceC11241hF0);
                    if (m4014I2 != null) {
                        m4014I2.setAccessible(true);
                    }
                    Method m4015J3 = AbstractC0677K8.m4015J(interfaceC11241hF0.getGetter());
                    if (m4015J3 != null) {
                        m4015J3.setAccessible(true);
                    }
                }
                m8500I(createMap, str, Y81.m8447s(interfaceC11241hF0.get(xd1), x81));
            }
            arrayList.add(Ti2.f14964a);
        }
        return createMap;
    }

    /* renamed from: W */
    public static final WritableMap m8514W(Bundle bundle, X81 x81) {
        AbstractC10379bz0.m10865q(bundle, "<this>");
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        for (String str : bundle.keySet()) {
            Object m8447s = Y81.m8447s(bundle.get(str), x81);
            AbstractC10379bz0.m10862n(str);
            m8500I(createMap, str, m8447s);
        }
        return createMap;
    }

    /* renamed from: X */
    public static final WritableMap m8515X(Map map, X81 x81) {
        AbstractC10379bz0.m10865q(map, "<this>");
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            m8500I(createMap, String.valueOf(key), Y81.m8447s(entry.getValue(), x81));
        }
        return createMap;
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, kotlin.Lazy] */
    /* renamed from: Y */
    public static final Object m8516Y(Enum r7) {
        Object obj;
        AbstractC10379bz0.m10865q(r7, "<this>");
        Class<?> cls = r7.getClass();
        JF1 jf1 = IF1.f6249a;
        InterfaceC13198tE0 m1302R = Cg2.m1302R(jf1.mo3768b(cls));
        if (m1302R == null) {
            throw new IllegalArgumentException("Cannot convert enum without the primary constructor to js value");
        }
        if (m1302R.getParameters().isEmpty()) {
            return r7.name();
        }
        if (m1302R.getParameters().size() != 1) {
            throw new IllegalStateException(AbstractC9327Mm1.m4811r("Enum '", "' cannot be used as return type (incompatible with JS)", r7.getClass()));
        }
        String name = ((YE0) ((VE0) AbstractC8207tz.m34795Q0(m1302R.getParameters()))).getName();
        AbstractC10379bz0.m10862n(name);
        Collection m11009a = ((C10423cE0) ((C10913fE0) jf1.mo3768b(r7.getClass())).f44837c.getValue()).m11009a();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : m11009a) {
            WD0 wd0 = (WD0) obj2;
            if (!(wd0.mo7883p().mo899I() != null) && (wd0 instanceof InterfaceC11241hF0)) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (AbstractC10379bz0.m10859k(((InterfaceC11241hF0) obj).getName(), name)) {
                break;
            }
        }
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.reflect.KProperty1<kotlin.Enum<*>, *>");
        return ((InterfaceC11241hF0) obj).get(r7);
    }

    /* renamed from: Z */
    public static final ArrayList m8517Z(Collection collection) {
        AbstractC10379bz0.m10865q(collection, "<this>");
        Collection collection2 = collection;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(collection2, 10));
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            arrayList.add(Y81.m8445p(2, it.next()));
        }
        return arrayList;
    }

    /* renamed from: a */
    public static final void m8518a(Function1 function1, InterfaceC11202h11 interfaceC11202h11, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-932836462);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29349f(interfaceC11202h11) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29353h(function1) ? 32 : 16;
        }
        if (c6548fC.m29327O(i2 & 1, (i2 & 19) != 18)) {
            AbstractC9028Gz0.m2892q(c6548fC, AbstractC13426uh0.m34974r(interfaceC11202h11, function1));
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C8517yd(interfaceC11202h11, function1, i, 1);
        }
    }

    /* renamed from: a0 */
    public static final Map m8519a0(Map map) {
        AbstractC10379bz0.m10865q(map, "<this>");
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(new Pair(String.valueOf(entry.getKey()), Y81.m8445p(2, entry.getValue())));
        }
        return AbstractC10949fW0.m29447t0(arrayList);
    }

    /* renamed from: b */
    public static C11698k32 m8520b() {
        return new C11698k32(null);
    }

    /* renamed from: c */
    public static final int m8521c(int i, int i2, int[] iArr) {
        AbstractC10379bz0.m10865q(iArr, "array");
        int i3 = i - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i2) {
                i4 = i5 + 1;
            } else {
                if (i6 <= i2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return ~i4;
    }

    /* renamed from: d */
    public static final int m8522d(long[] jArr, int i, long j) {
        AbstractC10379bz0.m10865q(jArr, "array");
        int i2 = i - 1;
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = (i3 + i2) >>> 1;
            long j2 = jArr[i4];
            if (j2 < j) {
                i3 = i4 + 1;
            } else {
                if (j2 <= j) {
                    return i4;
                }
                i2 = i4 - 1;
            }
        }
        return ~i3;
    }

    /* renamed from: e */
    public static final Object m8523e(InterfaceC8489yF interfaceC8489yF, A90 a90, InterfaceC13254te0 interfaceC13254te0, InterfaceC9040He0 interfaceC9040He0, InterfaceC13999y90[] interfaceC13999y90Arr) {
        C6676hA c6676hA = new C6676hA(null, a90, interfaceC13254te0, interfaceC9040He0, interfaceC13999y90Arr);
        B90 b90 = new B90(interfaceC8489yF.get$context(), interfaceC8489yF, 0);
        Object m29079o0 = AbstractC6490eM.m29079o0(b90, true, b90, c6676hA);
        return m29079o0 == EnumC1281TG.f14601a ? m29079o0 : Ti2.f14964a;
    }

    /* renamed from: f */
    public static final AbstractC7902pd m8524f(AbstractC7902pd abstractC7902pd) {
        AbstractC7902pd mo32240c = abstractC7902pd.mo32240c();
        int mo32239b = mo32240c.mo32239b();
        for (int i = 0; i < mo32239b; i++) {
            mo32240c.mo32242e(abstractC7902pd.mo32238a(i), i);
        }
        return mo32240c;
    }

    /* renamed from: g */
    public static final long m8525g() {
        return Thread.currentThread().getId();
    }

    /* renamed from: h */
    public static Bitmap m8526h(InputStream inputStream, BitmapFactory.Options options, C7473jU c7473jU) {
        int i = Build.VERSION.SDK_INT;
        Bitmap bitmap = null;
        if (i == 34) {
            if (((i == 34 && options.inPreferredConfig == Bitmap.Config.HARDWARE) ? ((Boolean) AbstractC8978Ga2.f5097d.get()).booleanValue() : false) && m8540v(c7473jU)) {
                Bitmap.Config config = options.inPreferredConfig;
                Bitmap.Config config2 = Bitmap.Config.HARDWARE;
                H02.m2939n(config == config2, "");
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                try {
                    Bitmap decodeStream = BitmapFactory.decodeStream(inputStream, null, options);
                    if (decodeStream == null) {
                        if (decodeStream != null) {
                            decodeStream.recycle();
                        }
                        options.inPreferredConfig = config2;
                        return null;
                    }
                    try {
                        Bitmap m8503L = m8503L(decodeStream);
                        decodeStream.recycle();
                        options.inPreferredConfig = config2;
                        return m8503L;
                    } catch (Throwable th) {
                        th = th;
                        bitmap = decodeStream;
                        if (bitmap != null) {
                            bitmap.recycle();
                        }
                        options.inPreferredConfig = Bitmap.Config.HARDWARE;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }
        return BitmapFactory.decodeStream(inputStream, null, options);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0084, code lost:
    
        if (r2.emit(r9, r0) == r1) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0072 A[Catch: all -> 0x0034, TRY_LEAVE, TryCatch #1 {all -> 0x0034, blocks: (B:12:0x002e, B:14:0x0055, B:20:0x006a, B:22:0x0072, B:32:0x0046, B:35:0x0051), top: B:7:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0084 -> B:13:0x0031). Please report as a decompilation issue!!! */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m8527i(p000.A90 r6, p000.AD1 r7, boolean r8, p000.AbstractC0017AF r9) {
        /*
            boolean r0 = r9 instanceof p000.D90
            if (r0 == 0) goto L13
            r0 = r9
            D90 r0 = (p000.D90) r0
            int r1 = r0.f2476k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2476k = r1
            goto L18
        L13:
            D90 r0 = new D90
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f2475j
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f2476k
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4a
            if (r2 == r4) goto L3e
            if (r2 != r3) goto L36
            boolean r8 = r0.f2474i
            er r6 = r0.f2473h
            AD1 r7 = r0.f2472g
            A90 r2 = r0.f2471f
            p000.AbstractC13426uh0.m34954S(r9)     // Catch: java.lang.Throwable -> L34
        L31:
            r9 = r6
            r6 = r2
            goto L55
        L34:
            r6 = move-exception
            goto L90
        L36:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3e:
            boolean r8 = r0.f2474i
            er r6 = r0.f2473h
            AD1 r7 = r0.f2472g
            A90 r2 = r0.f2471f
            p000.AbstractC13426uh0.m34954S(r9)     // Catch: java.lang.Throwable -> L34
            goto L6a
        L4a:
            p000.AbstractC13426uh0.m34954S(r9)
            boolean r9 = r6 instanceof p000.C13081sa2
            if (r9 != 0) goto L98
            er r9 = r7.iterator()     // Catch: java.lang.Throwable -> L34
        L55:
            r0.f2471f = r6     // Catch: java.lang.Throwable -> L34
            r0.f2472g = r7     // Catch: java.lang.Throwable -> L34
            r0.f2473h = r9     // Catch: java.lang.Throwable -> L34
            r0.f2474i = r8     // Catch: java.lang.Throwable -> L34
            r0.f2476k = r4     // Catch: java.lang.Throwable -> L34
            java.lang.Object r2 = r9.m29205a(r0)     // Catch: java.lang.Throwable -> L34
            if (r2 != r1) goto L66
            goto L86
        L66:
            r5 = r2
            r2 = r6
            r6 = r9
            r9 = r5
        L6a:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L34
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L34
            if (r9 == 0) goto L87
            java.lang.Object r9 = r6.m29206c()     // Catch: java.lang.Throwable -> L34
            r0.f2471f = r2     // Catch: java.lang.Throwable -> L34
            r0.f2472g = r7     // Catch: java.lang.Throwable -> L34
            r0.f2473h = r6     // Catch: java.lang.Throwable -> L34
            r0.f2474i = r8     // Catch: java.lang.Throwable -> L34
            r0.f2476k = r3     // Catch: java.lang.Throwable -> L34
            java.lang.Object r9 = r2.emit(r9, r0)     // Catch: java.lang.Throwable -> L34
            if (r9 != r1) goto L31
        L86:
            return r1
        L87:
            if (r8 == 0) goto L8d
            r6 = 0
            r7.mo128c(r6)
        L8d:
            Ti2 r6 = p000.Ti2.f14964a
            return r6
        L90:
            throw r6     // Catch: java.lang.Throwable -> L91
        L91:
            r9 = move-exception
            if (r8 == 0) goto L97
            p000.AbstractC10216az0.m10509e(r7, r6)
        L97:
            throw r9
        L98:
            sa2 r6 = (p000.C13081sa2) r6
            java.lang.Throwable r6 = r6.f57071a
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC1609YI.m8527i(A90, AD1, boolean, AF):java.lang.Object");
    }

    /* renamed from: j */
    public static ColorStateList m8528j(Context context, C12555pI1 c12555pI1, int i) {
        int resourceId;
        ColorStateList m29040I;
        TypedArray typedArray = (TypedArray) c12555pI1.f54707c;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (m29040I = AbstractC6490eM.m29040I(resourceId, context)) == null) ? c12555pI1.m33196f(i) : m29040I;
    }

    /* renamed from: k */
    public static ColorStateList m8529k(Context context, TypedArray typedArray, int i) {
        int resourceId;
        ColorStateList m29040I;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (m29040I = AbstractC6490eM.m29040I(resourceId, context)) == null) ? typedArray.getColorStateList(i) : m29040I;
    }

    /* renamed from: l */
    public static Drawable m8530l(Context context, TypedArray typedArray, int i) {
        int resourceId;
        Drawable m33386y;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (m33386y = AbstractC12602pe0.m33386y(resourceId, context)) == null) ? typedArray.getDrawable(i) : m33386y;
    }

    /* renamed from: m */
    public static String m8531m(int i, Context context) {
        if (context == null) {
            return "";
        }
        if (i == 1) {
            return context.getString(2131951876);
        }
        if (i != 7) {
            switch (i) {
                case 9:
                    break;
                case 10:
                    return context.getString(2131951880);
                case 11:
                    return context.getString(2131951879);
                case 12:
                    return context.getString(2131951877);
                default:
                    AbstractC6925S.m30751h("BiometricUtils", "Unknown error code: " + i);
                    return context.getString(2131951802);
            }
        }
        return context.getString(2131951878);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x01b8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01b9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x014a  */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p000.C10845er0 m8532n(java.io.InputStream r12) {
        /*
            Method dump skipped, instructions count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC1609YI.m8532n(java.io.InputStream):er0");
    }

    /* renamed from: o */
    public static final int m8533o(int i, int i2, int i3) {
        if (i3 > 0) {
            if (i < i2) {
                int i4 = i2 % i3;
                if (i4 < 0) {
                    i4 += i3;
                }
                int i5 = i % i3;
                if (i5 < 0) {
                    i5 += i3;
                }
                int i6 = (i4 - i5) % i3;
                if (i6 < 0) {
                    i6 += i3;
                }
                return i2 - i6;
            }
        } else {
            if (i3 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (i > i2) {
                int i7 = -i3;
                int i8 = i % i7;
                if (i8 < 0) {
                    i8 += i7;
                }
                int i9 = i2 % i7;
                if (i9 < 0) {
                    i9 += i7;
                }
                int i10 = (i8 - i9) % i7;
                if (i10 < 0) {
                    i10 += i7;
                }
                return i10 + i2;
            }
        }
        return i2;
    }

    /* renamed from: p */
    public static int m8534p(int i, Context context) {
        if (i == 0) {
            return 0;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, AbstractC9615Rv1.f13504y);
        TypedValue typedValue = new TypedValue();
        boolean value = obtainStyledAttributes.getValue(4, typedValue);
        if (!value) {
            value = obtainStyledAttributes.getValue(2, typedValue);
        }
        obtainStyledAttributes.recycle();
        if (value) {
            return typedValue.getComplexUnit() == 2 ? Math.round(TypedValue.complexToFloat(typedValue.data) * context.getResources().getDisplayMetrics().density) : TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics());
        }
        return 0;
    }

    /* renamed from: q */
    public static final void m8535q(InterfaceC0481HG interfaceC0481HG, Throwable th) {
        if (th instanceof DispatchException) {
            th = ((DispatchException) th).f51160a;
        }
        try {
            InterfaceC0823MG interfaceC0823MG = (InterfaceC0823MG) interfaceC0481HG.get(C0756LG.f8560a);
            if (interfaceC0823MG != null) {
                interfaceC0823MG.handleException(interfaceC0481HG, th);
            } else {
                LV1.m4354J(interfaceC0481HG, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                C90.m1089h(runtimeException, th);
                th = runtimeException;
            }
            LV1.m4354J(interfaceC0481HG, th);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    /* renamed from: r */
    public static final LinkedHashMap m8536r(InterfaceC10348bo2 interfaceC10348bo2) {
        AbstractC10379bz0.m10865q(interfaceC10348bo2, "resolver");
        return AbstractC10949fW0.m29441n0(Ih2.f6540c, AbstractC10949fW0.m29437j0(new Pair("ViewManagerNames", new ArrayList(interfaceC10348bo2.mo7148x())), new Pair("LazyViewManagersEnabled", Boolean.TRUE)));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    /* renamed from: s */
    public static final LinkedHashMap m8537s(List list, Map map, Map map2) {
        AbstractC10379bz0.m10865q(list, "viewManagers");
        LinkedHashMap m29450w0 = AbstractC10949fW0.m29450w0(Ih2.f6540c);
        Object obj = Ih2.f6538a;
        Object obj2 = Ih2.f6539b;
        if (map != null) {
            map.putAll(obj);
        }
        if (map2 != null) {
            map2.putAll(obj2);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ViewManager viewManager = (ViewManager) it.next();
            String name = viewManager.getName();
            AbstractC10379bz0.m10864p(name, "getName(...)");
            LinkedHashMap m8538t = m8538t(viewManager, map, map2);
            if (!m8538t.isEmpty()) {
                m29450w0.put(name, m8538t);
            }
        }
        m29450w0.put("genericBubblingEventTypes", obj);
        m29450w0.put("genericDirectEventTypes", obj2);
        return m29450w0;
    }

    /* renamed from: t */
    public static final LinkedHashMap m8538t(ViewManager viewManager, Map map, Map map2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Object> exportedCustomBubblingEventTypeConstants = viewManager.getExportedCustomBubblingEventTypeConstants();
        if (exportedCustomBubblingEventTypeConstants != null) {
            if (AbstractC1676ZI.m8941t() && AbstractC1676ZI.m8921U()) {
                exportedCustomBubblingEventTypeConstants = m8492A(exportedCustomBubblingEventTypeConstants);
            }
            m8501J(map, exportedCustomBubblingEventTypeConstants);
            m8501J(exportedCustomBubblingEventTypeConstants, null);
            linkedHashMap.put("bubblingEventTypes", exportedCustomBubblingEventTypeConstants);
        }
        Map<String, Object> exportedCustomDirectEventTypeConstants = viewManager.getExportedCustomDirectEventTypeConstants();
        AbstractC10379bz0.m10864p(viewManager.getName(), "getName(...)");
        if (exportedCustomDirectEventTypeConstants != null) {
            if (AbstractC1676ZI.m8941t() && AbstractC1676ZI.m8921U()) {
                exportedCustomDirectEventTypeConstants = m8492A(exportedCustomDirectEventTypeConstants);
            }
            m8501J(map2, exportedCustomDirectEventTypeConstants);
            m8501J(exportedCustomDirectEventTypeConstants, null);
            linkedHashMap.put("directEventTypes", exportedCustomDirectEventTypeConstants);
        }
        Map<String, Object> exportedViewConstants = viewManager.getExportedViewConstants();
        if (exportedViewConstants != null) {
            linkedHashMap.put("Constants", exportedViewConstants);
        }
        Map<String, Integer> commandsMap = viewManager.getCommandsMap();
        if (commandsMap != null) {
            linkedHashMap.put("Commands", commandsMap);
        }
        Map<String, String> nativeProps = viewManager.getNativeProps();
        if (!nativeProps.isEmpty()) {
            linkedHashMap.put("NativeProps", nativeProps);
        }
        return linkedHashMap;
    }

    /* renamed from: u */
    public static boolean m8539u(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    /* renamed from: v */
    public static boolean m8540v(C7473jU c7473jU) {
        try {
            boolean m31532q = c7473jU.m31532q();
            if (!Log.isLoggable("GlideBitmapFactory", 2)) {
                return m31532q;
            }
            Log.v("GlideBitmapFactory", "isLikelyToContainGainmap=" + m31532q);
            return m31532q;
        } catch (IOException e) {
            if (!Log.isLoggable("GlideBitmapFactory", 2)) {
                return false;
            }
            Log.v("GlideBitmapFactory", "isLikelyToContainGainmap failed", e);
            return false;
        }
    }

    /* renamed from: w */
    public static HF1 m8541w(InterfaceC7703mt interfaceC7703mt, InterfaceC13254te0 interfaceC13254te0) {
        if (interfaceC13254te0 != null) {
            return new HF1(interfaceC7703mt, interfaceC13254te0);
        }
        throw new IllegalArgumentException("Argument for @NotNull parameter 'initializer' of kotlin/reflect/jvm/internal/ReflectProperties.lazySoft must not be null");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: x */
    public static List m8542x(C11602jW1 c11602jW1, int i, C11602jW1 c11602jW12, boolean z, boolean z2, boolean z3) {
        C12994s00 c12994s00;
        boolean z4;
        int i2;
        int i3;
        int m31581u = c11602jW1.m31581u(i);
        int i4 = i + m31581u;
        int m31567f = c11602jW1.m31567f(i);
        int m31567f2 = c11602jW1.m31567f(i4);
        int i5 = m31567f2 - m31567f;
        boolean z5 = i >= 0 && (c11602jW1.f50045b[(c11602jW1.m31578r(i) * 5) + 1] & 201326592) != 0;
        c11602jW12.m31583w(m31581u);
        c11602jW12.m31584x(i5, c11602jW12.f50063t);
        if (c11602jW1.f50050g < i4) {
            c11602jW1.m31542B(i4);
        }
        if (c11602jW1.f50054k < m31567f2) {
            c11602jW1.m31543C(m31567f2, i4);
        }
        int[] iArr = c11602jW12.f50045b;
        int i6 = c11602jW12.f50063t;
        int i7 = i6 * 5;
        AbstractC7626li.m32288g0(i7, i * 5, i4 * 5, c11602jW1.f50045b, iArr);
        Object[] objArr = c11602jW12.f50046c;
        int i8 = c11602jW12.f50052i;
        System.arraycopy(c11602jW1.f50046c, m31567f, objArr, i8, i5);
        int i9 = c11602jW12.f50065v;
        iArr[i7 + 2] = i9;
        int i10 = i6 - i;
        int i11 = i6 + m31581u;
        int m31568g = i8 - c11602jW12.m31568g(i6, iArr);
        int i12 = c11602jW12.f50056m;
        int i13 = c11602jW12.f50055l;
        int length = objArr.length;
        boolean z6 = z5;
        int i14 = i12;
        int i15 = i6;
        while (i15 < i11) {
            if (i15 != i6) {
                int i16 = (i15 * 5) + 2;
                iArr[i16] = iArr[i16] + i10;
            }
            int[] iArr2 = iArr;
            int m31568g2 = c11602jW12.m31568g(i15, iArr) + m31568g;
            if (i14 < i15) {
                i2 = i6;
                i3 = 0;
            } else {
                i2 = i6;
                i3 = c11602jW12.f50054k;
            }
            iArr2[(i15 * 5) + 4] = C11602jW1.m31539i(m31568g2, i3, i13, length);
            if (i15 == i14) {
                i14++;
            }
            i15++;
            i6 = i2;
            iArr = iArr2;
        }
        int[] iArr3 = iArr;
        c11602jW12.f50056m = i14;
        int m30310b = AbstractC11439iW1.m30310b(c11602jW1.f50047d, i, c11602jW1.m31576p());
        int m30310b2 = AbstractC11439iW1.m30310b(c11602jW1.f50047d, i4, c11602jW1.m31576p());
        if (m30310b < m30310b2) {
            ArrayList arrayList = c11602jW1.f50047d;
            ArrayList arrayList2 = new ArrayList(m30310b2 - m30310b);
            for (int i17 = m30310b; i17 < m30310b2; i17++) {
                C1009P7 c1009p7 = (C1009P7) arrayList.get(i17);
                c1009p7.f11348a += i10;
                arrayList2.add(c1009p7);
            }
            c11602jW12.f50047d.addAll(AbstractC11439iW1.m30310b(c11602jW12.f50047d, c11602jW12.f50063t, c11602jW12.m31576p()), arrayList2);
            arrayList.subList(m30310b, m30310b2).clear();
            c12994s00 = arrayList2;
        } else {
            c12994s00 = C12994s00.f56619a;
        }
        C12994s00 c12994s002 = c12994s00;
        if (!c12994s002.isEmpty()) {
            HashMap hashMap = c11602jW1.f50048e;
            HashMap hashMap2 = c11602jW12.f50048e;
            if (hashMap != null && hashMap2 != null) {
                int size = c12994s002.size();
                for (int i18 = 0; i18 < size; i18++) {
                }
            }
        }
        int i19 = c11602jW12.f50065v;
        c11602jW12.m31555O(i9);
        int m31545E = c11602jW1.m31545E(i, c11602jW1.f50045b);
        if (!z3) {
            z4 = false;
        } else if (z) {
            boolean z7 = m31545E >= 0;
            if (z7) {
                c11602jW1.m31556P();
                c11602jW1.m31562a(m31545E - c11602jW1.f50063t);
                c11602jW1.m31556P();
            }
            c11602jW1.m31562a(i - c11602jW1.f50063t);
            boolean m31548H = c11602jW1.m31548H();
            if (z7) {
                c11602jW1.m31553M();
                c11602jW1.m31570j();
                c11602jW1.m31553M();
                c11602jW1.m31570j();
            }
            z4 = m31548H;
        } else {
            boolean m31549I = c11602jW1.m31549I(i, m31581u);
            c11602jW1.m31550J(m31567f, i5, i - 1);
            z4 = m31549I;
        }
        if (z4) {
            AbstractC6613gC.m29747a("Unexpectedly removed anchors");
        }
        int i20 = c11602jW12.f50058o;
        int i21 = iArr3[i7 + 1];
        c11602jW12.f50058o = i20 + ((1073741824 & i21) != 0 ? 1 : i21 & 67108863);
        if (z2) {
            c11602jW12.f50063t = i11;
            c11602jW12.f50052i = i8 + i5;
        }
        if (z6) {
            c11602jW12.m31560T(i9);
        }
        return c12994s00;
    }

    /* renamed from: y */
    public static final C11371i31 m8543y(AbstractC1140R3... abstractC1140R3Arr) {
        ArrayList arrayList = new ArrayList(abstractC1140R3Arr.length);
        if (abstractC1140R3Arr.length <= 0) {
            Pair[] pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
            return new C11371i31(AbstractC10949fW0.m29439l0((Pair[]) Arrays.copyOf(pairArr, pairArr.length)));
        }
        AbstractC1140R3 abstractC1140R3 = abstractC1140R3Arr[0];
        throw null;
    }

    /* renamed from: z */
    public static final boolean m8544z(ViewGroup viewGroup) {
        int i = 0;
        while (true) {
            if (!(i < viewGroup.getChildCount())) {
                return false;
            }
            int i2 = i + 1;
            View childAt = viewGroup.getChildAt(i);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            if (childAt.getTag(2131362333) != null) {
                return true;
            }
            i = i2;
        }
    }
}
