package p000;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.os.StrictMode;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewParent;
import android.view.WindowManager;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableNativeMap;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.core.AbstractC6925S;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;

/* renamed from: ZI */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1676ZI {

    /* renamed from: b */
    public static volatile ReactApplicationContext f19137b;

    /* renamed from: h */
    public static Method f19143h;

    /* renamed from: i */
    public static Method f19144i;

    /* renamed from: j */
    public static boolean f19145j;

    /* renamed from: k */
    public static DisplayMetrics f19146k;

    /* renamed from: l */
    public static DisplayMetrics f19147l;

    /* renamed from: m */
    public static ReactApplicationContext f19148m;

    /* renamed from: a */
    public static final InterfaceC8489yF[] f19136a = new InterfaceC8489yF[0];

    /* renamed from: c */
    public static volatile Ys2 f19138c = new Ys2(-1, -1, -1);

    /* renamed from: d */
    public static volatile C8195tn f19139d = new C8195tn(-1, -1, -1.0f);

    /* renamed from: e */
    public static final TA1 f19140e = new TA1(26);

    /* renamed from: f */
    public static final IA1 f19141f = new JA1();

    /* renamed from: g */
    public static final C7899pa f19142g = new C7899pa(IronSourceError.ERROR_RV_SHOW_CALLED_DURING_SHOW);

    /* renamed from: A */
    public static final DisplayMetrics m8901A() {
        DisplayMetrics displayMetrics = f19146k;
        if (displayMetrics != null) {
            return displayMetrics;
        }
        throw new IllegalStateException("DisplayMetricsHolder must be initialized with initDisplayMetricsIfNotInitialized or initDisplayMetrics");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0087 A[Catch: all -> 0x0031, TryCatch #1 {all -> 0x0031, blocks: (B:11:0x002d, B:12:0x007f, B:14:0x0087, B:15:0x0092, B:22:0x00a2, B:24:0x006e, B:28:0x00a5, B:32:0x00aa, B:33:0x00ab, B:46:0x0068, B:17:0x0093, B:19:0x0099), top: B:7:0x0021, outer: #2, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ac A[Catch: all -> 0x00b5, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00b5, blocks: (B:35:0x00ac, B:55:0x00b9, B:56:0x00bc, B:11:0x002d, B:12:0x007f, B:14:0x0087, B:15:0x0092, B:22:0x00a2, B:24:0x006e, B:28:0x00a5, B:32:0x00aa, B:33:0x00ab, B:46:0x0068, B:17:0x0093, B:19:0x0099, B:52:0x00b7), top: B:7:0x0021, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r6v4, types: [AD1] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007c -> B:12:0x007f). Please report as a decompilation issue!!! */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m8902B(p000.AbstractC0017AF r10) {
        /*
            Method dump skipped, instructions count: 196
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC1676ZI.m8902B(AF):java.lang.Object");
    }

    /* renamed from: C */
    public static final boolean m8903C(byte[] bArr, int i, byte[] bArr2) {
        AbstractC10379bz0.m10865q(bArr, "byteArray");
        AbstractC10379bz0.m10865q(bArr2, "pattern");
        if (bArr2.length + i <= bArr.length) {
            Iterable c8754Bx0 = new C8754Bx0(0, bArr2.length - 1, 1);
            if (!(c8754Bx0 instanceof Collection) || !((Collection) c8754Bx0).isEmpty()) {
                C8700Ax0 it = c8754Bx0.iterator();
                while (it.f700c) {
                    int nextInt = it.nextInt();
                    if (bArr[i + nextInt] != bArr2[nextInt]) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: D */
    public static final void m8904D(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        f19146k = displayMetrics;
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        displayMetrics2.setTo(displayMetrics);
        Object systemService = context.getSystemService("window");
        AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        ((WindowManager) systemService).getDefaultDisplay().getRealMetrics(displayMetrics2);
        f19147l = displayMetrics2;
    }

    /* renamed from: E */
    public static final void m8905E(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        if (f19147l != null) {
            return;
        }
        m8904D(context);
    }

    /* renamed from: F */
    public static final boolean m8906F(InterfaceC1218SG interfaceC1218SG) {
        ZA0 za0 = (ZA0) interfaceC1218SG.getCoroutineContext().get(V81.f16067h);
        if (za0 != null) {
            return za0.isActive();
        }
        return true;
    }

    /* renamed from: G */
    public static boolean m8907G() {
        ReactApplicationContext reactApplicationContext = f19148m;
        if (reactApplicationContext == null) {
            return false;
        }
        boolean m7579f = new V81(25).m7579f();
        FJ1 fj1 = new FJ1(reactApplicationContext);
        return m7579f || fj1.f4143a || fj1.f4144b || fj1.f4145c || fj1.f4146d || fj1.f4147e || fj1.f4148f || fj1.f4149g || fj1.f4150h || fj1.f4151i;
    }

    /* renamed from: H */
    public static final void m8908H(Activity activity, Intent intent) {
        StrictMode.VmPolicy build;
        Parcelable parcelableExtra = intent.getParcelableExtra("ACTION_INTENT");
        if (parcelableExtra == null) {
            throw new IllegalArgumentException("List adapter activity trampoline invoked without specifying target intent.");
        }
        Intent intent2 = (Intent) parcelableExtra;
        if (intent.hasExtra("android.widget.extra.CHECKED")) {
            intent2.putExtra("android.widget.extra.CHECKED", intent.getBooleanExtra("android.widget.extra.CHECKED", false));
        }
        String stringExtra = intent.getStringExtra("ACTION_TYPE");
        if (stringExtra == null) {
            throw new IllegalArgumentException("List adapter activity trampoline invoked without trampoline type");
        }
        C1205S3 c1205s3 = new C1205S3(stringExtra, activity, intent2, intent.getBundleExtra("ACTIVITY_OPTIONS"), 0);
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        if (Build.VERSION.SDK_INT >= 31) {
            build = C12344o12.f53706a.m32893a(new StrictMode.VmPolicy.Builder(vmPolicy)).build();
        } else {
            build = new StrictMode.VmPolicy.Builder().build();
        }
        StrictMode.setVmPolicy(build);
        c1205s3.invoke();
        StrictMode.setVmPolicy(vmPolicy);
        activity.finish();
    }

    /* renamed from: I */
    public static final Pair m8909I(InterfaceC13170t41 interfaceC13170t41) {
        AbstractC10379bz0.m10865q(interfaceC13170t41, "event");
        return new Pair(interfaceC13170t41.getEventName(), AbstractC10949fW0.m29436i0(new Pair("registrationName", interfaceC13170t41.mo7068h())));
    }

    /* renamed from: J */
    public static InterfaceC11861l32 m8910J(InterfaceC11861l32 interfaceC11861l32) {
        if ((interfaceC11861l32 instanceof C12350o32) || (interfaceC11861l32 instanceof C12187n32)) {
            return interfaceC11861l32;
        }
        if (interfaceC11861l32 instanceof Serializable) {
            return new C12187n32(interfaceC11861l32);
        }
        C12350o32 c12350o32 = new C12350o32();
        interfaceC11861l32.getClass();
        c12350o32.f53716a = interfaceC11861l32;
        return c12350o32;
    }

    /* renamed from: K */
    public static BigDecimal m8911K(String str) {
        m8933l(str);
        BigDecimal bigDecimal = new BigDecimal(str);
        if (Math.abs(bigDecimal.scale()) < 10000) {
            return bigDecimal;
        }
        throw new NumberFormatException("Number has unsupported scale: ".concat(str));
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x003c, code lost:
    
        if (r3 != 1918990112) goto L4;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01bf A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v15, types: [ft1] */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList m8912L(androidx.media3.common.util.ParsableByteArray r30) {
        /*
            Method dump skipped, instructions count: 449
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC1676ZI.m8912L(androidx.media3.common.util.ParsableByteArray):java.util.ArrayList");
    }

    /* renamed from: M */
    public static final C8224uF m8913M(InterfaceC1218SG interfaceC1218SG, InterfaceC0481HG interfaceC0481HG) {
        return new C8224uF(interfaceC1218SG.getCoroutineContext().plus(interfaceC0481HG));
    }

    /* renamed from: N */
    public static void m8914N(Throwable th) {
        if (Error.class.isInstance(th)) {
            throw ((Throwable) Error.class.cast(th));
        }
        if (!RuntimeException.class.isInstance(th)) {
            throw new RuntimeException(th);
        }
        throw ((Throwable) RuntimeException.class.cast(th));
    }

    /* renamed from: O */
    public static C11257hN0 m8915O(Dynamic dynamic) {
        AbstractC10379bz0.m10865q(dynamic, "dynamic");
        int i = AbstractC11094gN0.f45563a[dynamic.getType().ordinal()];
        if (i == 1) {
            double asDouble = dynamic.asDouble();
            if (asDouble >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                return new C11257hN0((float) asDouble, EnumC11420iN0.f47086a);
            }
        } else {
            if (i != 2) {
                AbstractC13498v50.m35073s("ReactNative", "Unsupported type for radius property: " + dynamic.getType());
                return null;
            }
            String asString = dynamic.asString();
            if (asString == null || !E12.m1724k0(asString, "%", false)) {
                AbstractC13498v50.m35073s("ReactNative", "Invalid string value: " + asString);
                return null;
            }
            try {
                String substring = asString.substring(0, asString.length() - 1);
                AbstractC10379bz0.m10864p(substring, "substring(...)");
                float parseFloat = Float.parseFloat(substring);
                if (parseFloat >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    return new C11257hN0(parseFloat, EnumC11420iN0.f47087b);
                }
            } catch (NumberFormatException unused) {
                AbstractC13498v50.m35073s("ReactNative", "Invalid percentage format: ".concat(asString));
                return null;
            }
        }
        return null;
    }

    /* renamed from: P */
    public static void m8916P(View view, RW0 rw0) {
        C7898pZ c7898pZ = rw0.f13172b.f11614b;
        if (c7898pZ == null || !c7898pZ.f54880a) {
            return;
        }
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            f += ((View) parent).getElevation();
        }
        PW0 pw0 = rw0.f13172b;
        if (pw0.f11624l != f) {
            pw0.f11624l = f;
            rw0.m6422v();
        }
    }

    /* renamed from: Q */
    public static final long m8917Q(float f, long j) {
        float max = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Float.intBitsToFloat((int) (j >> 32)) - f);
        float max2 = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Float.intBitsToFloat((int) (j & 4294967295L)) - f);
        return (Float.floatToRawIntBits(max) << 32) | (Float.floatToRawIntBits(max2) & 4294967295L);
    }

    /* renamed from: R */
    public static final boolean m8918R(byte[] bArr, byte[] bArr2) {
        AbstractC10379bz0.m10865q(bArr, "byteArray");
        AbstractC10379bz0.m10865q(bArr2, "pattern");
        return m8903C(bArr, 0, bArr2);
    }

    /* renamed from: S */
    public static final C10983fi2 m8919S(String str) {
        int i;
        AbstractC10379bz0.m10867s(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i2 = 0;
        char charAt = str.charAt(0);
        if (AbstractC10379bz0.m10869u(charAt, 48) < 0) {
            i = 1;
            if (length == 1 || charAt != '+') {
                return null;
            }
        } else {
            i = 0;
        }
        int i3 = 119304647;
        while (i < length) {
            int digit = Character.digit((int) str.charAt(i), 10);
            if (digit < 0) {
                return null;
            }
            if (Integer.compareUnsigned(i2, i3) > 0) {
                if (i3 != 119304647) {
                    return null;
                }
                i3 = Integer.divideUnsigned(-1, 10);
                if (Integer.compareUnsigned(i2, i3) > 0) {
                    return null;
                }
            }
            int i4 = i2 * 10;
            int i5 = digit + i4;
            if (Integer.compareUnsigned(i5, i4) < 0) {
                return null;
            }
            i++;
            i2 = i5;
        }
        return new C10983fi2(i2);
    }

    /* renamed from: T */
    public static final C11798ki2 m8920T(String str) {
        AbstractC10379bz0.m10865q(str, "<this>");
        AbstractC10379bz0.m10867s(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i = 0;
        char charAt = str.charAt(0);
        if (AbstractC10379bz0.m10869u(charAt, 48) < 0) {
            i = 1;
            if (length == 1 || charAt != '+') {
                return null;
            }
        }
        long j = 10;
        long j2 = 0;
        long j3 = 512409557603043100L;
        while (i < length) {
            int digit = Character.digit((int) str.charAt(i), 10);
            if (digit < 0) {
                return null;
            }
            if (Long.compareUnsigned(j2, j3) > 0) {
                if (j3 != 512409557603043100L) {
                    return null;
                }
                j3 = Long.divideUnsigned(-1L, j);
                if (Long.compareUnsigned(j2, j3) > 0) {
                    return null;
                }
            }
            long j4 = j2 * j;
            long j5 = (digit & 4294967295L) + j4;
            if (Long.compareUnsigned(j5, j4) < 0) {
                return null;
            }
            i++;
            j2 = j5;
        }
        return new C11798ki2(j2);
    }

    /* renamed from: U */
    public static final boolean m8921U() {
        return ((JA1) f19141f).useFabricInterop();
    }

    /* renamed from: a */
    public static final void m8922a(C12694q82 c12694q82, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1533506138);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29353h(c12694q82) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29353h(c8352wB) ? 32 : 16;
        }
        if (c6548fC.m29327O(i2 & 1, (i2 & 19) != 18)) {
            c6548fC.m29337Y(-885604480);
            AbstractC10216az0.m10507c(!c12694q82.m33488k() ? C10713e11.f43760a : AbstractC1609YI.m8504M(AbstractC13032sC2.m34166T(new C10898f82(c12694q82, null)), c12694q82.f55359y, new C11061g82(c12694q82, null), new C11224h82(c12694q82, null), new C1941bG(c12694q82, 2)), c8352wB, c6548fC, i2 & 112);
            c6548fC.m29367p(false);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C0143CA(c12694q82, c8352wB, i, 0);
        }
    }

    /* renamed from: b */
    public static final C8224uF m8923b(InterfaceC0481HG interfaceC0481HG) {
        if (interfaceC0481HG.get(V81.f16067h) == null) {
            interfaceC0481HG = interfaceC0481HG.plus(AbstractC13426uh0.m34962c());
        }
        return new C8224uF(interfaceC0481HG);
    }

    /* renamed from: c */
    public static final C8224uF m8924c() {
        C11698k32 m8520b = AbstractC1609YI.m8520b();
        C0027AP c0027ap = AbstractC0624JU.f7176a;
        return new C8224uF(AbstractC13032sC2.m34158L(m8520b, AbstractC11925lV0.f51611a));
    }

    /* renamed from: d */
    public static C6441da m8925d(String str, F92 f92, long j, InterfaceC2015cR interfaceC2015cR, InterfaceC9033Hb0 interfaceC9033Hb0, int i, int i2) {
        C12994s00 c12994s00 = C12994s00.f56619a;
        return new C6441da(new C6703ha(str, f92, c12994s00, c12994s00, interfaceC9033Hb0, interfaceC2015cR), i, 1, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m8926e(p000.C13081sa2 r4, p000.InterfaceC9040He0 r5, java.lang.Throwable r6, p000.AbstractC0017AF r7) {
        /*
            boolean r0 = r7 instanceof p000.F90
            if (r0 == 0) goto L13
            r0 = r7
            F90 r0 = (p000.F90) r0
            int r1 = r0.f4057h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4057h = r1
            goto L18
        L13:
            F90 r0 = new F90
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f4056g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f4057h
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Throwable r6 = r0.f4055f
            p000.AbstractC13426uh0.m34954S(r7)     // Catch: java.lang.Throwable -> L29
            goto L41
        L29:
            r4 = move-exception
            goto L44
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            p000.AbstractC13426uh0.m34954S(r7)
            r0.f4055f = r6     // Catch: java.lang.Throwable -> L29
            r0.f4057h = r3     // Catch: java.lang.Throwable -> L29
            java.lang.Object r4 = r5.invoke(r4, r6, r0)     // Catch: java.lang.Throwable -> L29
            if (r4 != r1) goto L41
            return r1
        L41:
            Ti2 r4 = p000.Ti2.f14964a
            return r4
        L44:
            if (r6 == 0) goto L4b
            if (r6 == r4) goto L4b
            p000.C90.m1089h(r4, r6)
        L4b:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC1676ZI.m8926e(sa2, He0, java.lang.Throwable, AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m8927f(p000.InterfaceC10608dO1 r5, float r6, p000.InterfaceC10896f80 r7, p000.AbstractC0017AF r8) {
        /*
            boolean r0 = r8 instanceof p000.C13706wN1
            if (r0 == 0) goto L13
            r0 = r8
            wN1 r0 = (p000.C13706wN1) r0
            int r1 = r0.f59695h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f59695h = r1
            goto L18
        L13:
            wN1 r0 = new wN1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f59694g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f59695h
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            VE1 r5 = r0.f59693f
            p000.AbstractC13426uh0.m34954S(r8)
            goto L4d
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            p000.AbstractC13426uh0.m34954S(r8)
            VE1 r8 = new VE1
            r8.<init>()
            xN1 r2 = new xN1
            r4 = 0
            r2.<init>(r6, r7, r8, r4)
            r0.f59693f = r8
            r0.f59695h = r3
            Z31 r6 = p000.Z31.f18970a
            java.lang.Object r5 = r5.mo2272b(r6, r2, r0)
            if (r5 != r1) goto L4c
            return r1
        L4c:
            r5 = r8
        L4d:
            float r5 = r5.f16160a
            java.lang.Float r6 = new java.lang.Float
            r6.<init>(r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC1676ZI.m8927f(dO1, float, f80, AF):java.lang.Object");
    }

    /* renamed from: g */
    public static final byte[] m8928g(String str) {
        try {
            Charset forName = Charset.forName("ASCII");
            AbstractC10379bz0.m10864p(forName, "forName(...)");
            byte[] bytes = str.getBytes(forName);
            AbstractC10379bz0.m10864p(bytes, "getBytes(...)");
            return bytes;
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("ASCII not found!", e);
        }
    }

    /* renamed from: h */
    public static final InterfaceC11202h11 m8929h(InterfaceC11202h11 interfaceC11202h11, float f, long j, AS1 as1) {
        return m8930i(interfaceC11202h11, f, new AX1(j), as1);
    }

    /* renamed from: i */
    public static final InterfaceC11202h11 m8930i(InterfaceC11202h11 interfaceC11202h11, float f, AbstractC1191Rq abstractC1191Rq, AS1 as1) {
        return interfaceC11202h11.then(new C0186Cp(f, abstractC1191Rq, as1));
    }

    /* renamed from: j */
    public static boolean m8931j() {
        ReactApplicationContext reactApplicationContext = f19148m;
        if (reactApplicationContext == null) {
            return false;
        }
        List asList = Arrays.asList(reactApplicationContext.getPackageName(), "com.android.calendar", "com.google.android.calendar");
        PackageManager packageManager = reactApplicationContext.getPackageManager();
        List<ApplicationInfo> installedApplications = packageManager.getInstalledApplications(128);
        if (installedApplications == null) {
            return false;
        }
        for (ApplicationInfo applicationInfo : installedApplications) {
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(applicationInfo.packageName, 4096);
                String[] strArr = packageInfo.requestedPermissions;
                if (strArr != null) {
                    for (int i = 0; i < strArr.length; i++) {
                        if (strArr[i].equals("android.permission.ACCESS_MOCK_LOCATION") && !asList.contains(applicationInfo.packageName) && (packageInfo.requestedPermissionsFlags[i] & 2) != 0) {
                            return true;
                        }
                    }
                } else {
                    continue;
                }
            } catch (PackageManager.NameNotFoundException e) {
                AbstractC6925S.m30751h("Mock location check error", e.getMessage());
            }
        }
        return false;
    }

    /* renamed from: k */
    public static final void m8932k(InterfaceC1218SG interfaceC1218SG, CancellationException cancellationException) {
        ZA0 za0 = (ZA0) interfaceC1218SG.getCoroutineContext().get(V81.f16067h);
        if (za0 != null) {
            za0.mo8854c(cancellationException);
        } else {
            throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + interfaceC1218SG).toString());
        }
    }

    /* renamed from: l */
    public static void m8933l(String str) {
        if (str.length() <= 10000) {
            return;
        }
        throw new NumberFormatException("Number string too large: " + str.substring(0, 30) + "...");
    }

    /* renamed from: m */
    public static final Object m8934m(Function2 function2, InterfaceC8489yF interfaceC8489yF) {
        C13215tM1 c13215tM1 = new C13215tM1(interfaceC8489yF, interfaceC8489yF.getContext());
        Object m29079o0 = AbstractC6490eM.m29079o0(c13215tM1, true, c13215tM1, function2);
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        return m29079o0;
    }

    /* renamed from: n */
    public static C14049yW1 m8935n() {
        return new C14049yW1(0);
    }

    /* renamed from: o */
    public static final Object m8936o(Class cls, Map map, List list) {
        AbstractC10379bz0.m10865q(cls, "annotationClass");
        AbstractC10379bz0.m10865q(list, "methods");
        C13497v42 m34078U = AbstractC13019s81.m34078U(new C6733i2(map, 3));
        Object newProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new C0440Gd(cls, map, AbstractC13019s81.m34078U(new C7713n2(1, cls, map)), m34078U, list));
        AbstractC10379bz0.m10863o(newProxyInstance, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt.createAnnotationInstance");
        return newProxyInstance;
    }

    /* renamed from: p */
    public static Uv2 m8937p(int i) {
        if (i != 0 && i == 1) {
            return new C1410VI();
        }
        return new UJ1();
    }

    /* renamed from: q */
    public static final Uri m8938q(C12604pe2 c12604pe2, int i, int i2, String str) {
        String str2;
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("glance-action");
        if (i2 == 1) {
            str2 = "ACTIVITY";
        } else if (i2 == 2) {
            str2 = "BROADCAST";
        } else if (i2 == 3) {
            str2 = "SERVICE";
        } else if (i2 == 4) {
            str2 = "FOREGROUND_SERVICE";
        } else {
            if (i2 != 5) {
                throw null;
            }
            str2 = "CALLBACK";
        }
        builder.path(str2);
        builder.appendQueryParameter("appWidgetId", String.valueOf(c12604pe2.f54954b));
        builder.appendQueryParameter("viewId", String.valueOf(i));
        builder.appendQueryParameter("viewSize", C0625JV.m3803c(c12604pe2.f54962j));
        builder.appendQueryParameter("extraData", str);
        if (c12604pe2.f54958f) {
            builder.appendQueryParameter("lazyCollection", String.valueOf(c12604pe2.f54963k));
            builder.appendQueryParameter("lazeViewItem", String.valueOf(-1));
        }
        return builder.build();
    }

    /* renamed from: r */
    public static final boolean m8939r() {
        return ((JA1) f19141f).enableBridgelessArchitecture();
    }

    /* renamed from: s */
    public static final boolean m8940s() {
        return ((JA1) f19141f).enableFabricLogs();
    }

    /* renamed from: t */
    public static final boolean m8941t() {
        return ((JA1) f19141f).enableFabricRenderer();
    }

    /* renamed from: u */
    public static final boolean m8942u() {
        return ((JA1) f19141f).enableNewBackgroundAndBorderDrawables();
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0079, code lost:
    
        r0 = p000.AbstractC1676ZI.f19143h;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x007b, code lost:
    
        if (r0 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x007d, code lost:
    
        r0.invoke(r10, null);
     */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8943v(android.graphics.Canvas r10, boolean r11) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 < r1) goto L10
            if (r11 == 0) goto Lc
            p000.AbstractC1932b8.m10567g(r10)
            return
        Lc:
            p000.AbstractC1932b8.m10584x(r10)
            return
        L10:
            java.lang.String r1 = "null cannot be cast to non-null type java.lang.reflect.Method"
            boolean r2 = p000.AbstractC1676ZI.f19145j
            r3 = 0
            if (r2 != 0) goto L77
            r2 = 28
            java.lang.String r4 = "insertInorderBarrier"
            java.lang.String r5 = "insertReorderBarrier"
            r6 = 1
            java.lang.Class<android.graphics.Canvas> r7 = android.graphics.Canvas.class
            if (r0 != r2) goto L56
            java.lang.Class<java.lang.Class> r0 = java.lang.Class.class
            java.lang.String r2 = "getDeclaredMethod"
            java.lang.Class<java.lang.String> r8 = java.lang.String.class
            java.lang.Class<java.lang.Object[]> r9 = java.lang.Object[].class
            java.lang.Class[] r8 = new java.lang.Class[]{r8, r9}     // Catch: java.lang.Throwable -> L75
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r2, r8)     // Catch: java.lang.Throwable -> L75
            r2 = 0
            java.lang.Class[] r8 = new java.lang.Class[r2]     // Catch: java.lang.Throwable -> L75
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r8}     // Catch: java.lang.Throwable -> L75
            java.lang.Object r5 = r0.invoke(r7, r5)     // Catch: java.lang.Throwable -> L75
            p000.AbstractC10379bz0.m10863o(r5, r1)     // Catch: java.lang.Throwable -> L75
            java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch: java.lang.Throwable -> L75
            p000.AbstractC1676ZI.f19143h = r5     // Catch: java.lang.Throwable -> L75
            java.lang.Class[] r2 = new java.lang.Class[r2]     // Catch: java.lang.Throwable -> L75
            java.lang.Object[] r2 = new java.lang.Object[]{r4, r2}     // Catch: java.lang.Throwable -> L75
            java.lang.Object r0 = r0.invoke(r7, r2)     // Catch: java.lang.Throwable -> L75
            p000.AbstractC10379bz0.m10863o(r0, r1)     // Catch: java.lang.Throwable -> L75
            java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0     // Catch: java.lang.Throwable -> L75
            p000.AbstractC1676ZI.f19144i = r0     // Catch: java.lang.Throwable -> L75
            goto L62
        L56:
            java.lang.reflect.Method r0 = r7.getDeclaredMethod(r5, r3)     // Catch: java.lang.Throwable -> L75
            p000.AbstractC1676ZI.f19143h = r0     // Catch: java.lang.Throwable -> L75
            java.lang.reflect.Method r0 = r7.getDeclaredMethod(r4, r3)     // Catch: java.lang.Throwable -> L75
            p000.AbstractC1676ZI.f19144i = r0     // Catch: java.lang.Throwable -> L75
        L62:
            java.lang.reflect.Method r0 = p000.AbstractC1676ZI.f19143h     // Catch: java.lang.Throwable -> L75
            if (r0 == 0) goto L77
            java.lang.reflect.Method r1 = p000.AbstractC1676ZI.f19144i     // Catch: java.lang.Throwable -> L75
            if (r1 != 0) goto L6b
            goto L77
        L6b:
            r0.setAccessible(r6)     // Catch: java.lang.Throwable -> L75
            java.lang.reflect.Method r0 = p000.AbstractC1676ZI.f19144i     // Catch: java.lang.Throwable -> L75
            if (r0 == 0) goto L75
            r0.setAccessible(r6)     // Catch: java.lang.Throwable -> L75
        L75:
            p000.AbstractC1676ZI.f19145j = r6
        L77:
            if (r11 == 0) goto L80
            java.lang.reflect.Method r0 = p000.AbstractC1676ZI.f19143h     // Catch: java.lang.Throwable -> L89
            if (r0 == 0) goto L80
            r0.invoke(r10, r3)     // Catch: java.lang.Throwable -> L89
        L80:
            if (r11 != 0) goto L89
            java.lang.reflect.Method r11 = p000.AbstractC1676ZI.f19144i     // Catch: java.lang.Throwable -> L89
            if (r11 == 0) goto L89
            r11.invoke(r10, r3)     // Catch: java.lang.Throwable -> L89
        L89:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC1676ZI.m8943v(android.graphics.Canvas, boolean):void");
    }

    /* renamed from: w */
    public static final WritableNativeMap m8944w(double d) {
        if (f19146k == null) {
            throw new IllegalStateException("DisplayMetricsHolder must be initialized with initDisplayMetricsIfNotInitialized or initDisplayMetrics");
        }
        if (f19147l == null) {
            throw new IllegalStateException("DisplayMetricsHolder must be initialized with initDisplayMetricsIfNotInitialized or initDisplayMetrics");
        }
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        DisplayMetrics displayMetrics = f19146k;
        AbstractC10379bz0.m10863o(displayMetrics, "null cannot be cast to non-null type android.util.DisplayMetrics");
        writableNativeMap.putMap("windowPhysicalPixels", m8946y(d, displayMetrics));
        DisplayMetrics displayMetrics2 = f19147l;
        AbstractC10379bz0.m10863o(displayMetrics2, "null cannot be cast to non-null type android.util.DisplayMetrics");
        writableNativeMap.putMap("screenPhysicalPixels", m8946y(d, displayMetrics2));
        return writableNativeMap;
    }

    /* renamed from: x */
    public static void m8945x(List list) {
        Iterator it = list.iterator();
        if (it.hasNext()) {
            throw GD0.m2522d(it);
        }
    }

    /* renamed from: y */
    public static WritableNativeMap m8946y(double d, DisplayMetrics displayMetrics) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putInt("width", displayMetrics.widthPixels);
        writableNativeMap.putInt("height", displayMetrics.heightPixels);
        writableNativeMap.putDouble("scale", displayMetrics.density);
        writableNativeMap.putDouble("fontScale", d);
        writableNativeMap.putDouble("densityDpi", displayMetrics.densityDpi);
        return writableNativeMap;
    }

    /* renamed from: z */
    public static final DisplayMetrics m8947z() {
        DisplayMetrics displayMetrics = f19147l;
        if (displayMetrics != null) {
            return displayMetrics;
        }
        throw new IllegalStateException("DisplayMetricsHolder must be initialized with initDisplayMetricsIfNotInitialized or initDisplayMetrics");
    }
}
