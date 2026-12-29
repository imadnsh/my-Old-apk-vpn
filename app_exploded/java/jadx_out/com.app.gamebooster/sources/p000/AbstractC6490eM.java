package p000;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.recyclerview.widget.AbstractC1900l;
import com.adjust.sdk.Constants;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.facebook.react.bridge.ReadableArray;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.horcrux.svg.SVGLength$UnitType;
import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.C5166j;
import com.unity3d.mediation.LevelPlayAdSize;
import com.unity3d.services.UnityAdsConstants;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.DispatchException;
import kotlinx.coroutines.TimeoutCancellationException;

/* renamed from: eM */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC6490eM implements InterfaceC10610dP1 {

    /* renamed from: a */
    public static final Object f44025a = null;

    /* renamed from: b */
    public static final C12101mb0 f44026b = new C12101mb0(13);

    /* renamed from: c */
    public static final C8488yE f44027c = new C8488yE("KotlinTypeRefiner", 1);

    /* renamed from: d */
    public static final C10500cl0 f44028d = new C10500cl0(2);

    /* renamed from: e */
    public static final int[] f44029e = {2130968908};

    /* renamed from: f */
    public static final int[] f44030f = {2130968915};

    /* renamed from: g */
    public static Method f44031g;

    /* renamed from: h */
    public static Method f44032h;

    /* renamed from: i */
    public static boolean f44033i;

    /* renamed from: j */
    public static int f44034j;

    /* renamed from: k */
    public static C11197gz2 f44035k;

    /* renamed from: A */
    public static final void m29034A(C6706hd c6706hd, long j, float f, InterfaceC1240Sc interfaceC1240Sc, C7482jd c7482jd, Function1 function1) {
        long mo6753d = f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? interfaceC1240Sc.mo6753d() : (long) ((j - c6706hd.f46407c) / f);
        c6706hd.f46411g = j;
        c6706hd.f46409e.setValue(interfaceC1240Sc.mo6755f(mo6753d));
        c6706hd.f46410f = interfaceC1240Sc.mo6751b(mo6753d);
        if (interfaceC1240Sc.m6752c(mo6753d)) {
            c6706hd.f46412h = c6706hd.f46411g;
            c6706hd.f46413i.setValue(Boolean.FALSE);
        }
        m29089t0(c6706hd, c7482jd);
        function1.invoke(c6706hd);
    }

    /* renamed from: B */
    public static void m29035B(Canvas canvas, boolean z) {
        Method method;
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            if (z) {
                canvas.enableZ();
                return;
            } else {
                canvas.disableZ();
                return;
            }
        }
        if (!f44033i) {
            try {
                if (i == 28) {
                    Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass());
                    f44031g = (Method) declaredMethod.invoke(Canvas.class, "insertReorderBarrier", new Class[0]);
                    f44032h = (Method) declaredMethod.invoke(Canvas.class, "insertInorderBarrier", new Class[0]);
                } else {
                    f44031g = Canvas.class.getDeclaredMethod("insertReorderBarrier", null);
                    f44032h = Canvas.class.getDeclaredMethod("insertInorderBarrier", null);
                }
                Method method2 = f44031g;
                if (method2 != null) {
                    method2.setAccessible(true);
                }
                Method method3 = f44032h;
                if (method3 != null) {
                    method3.setAccessible(true);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
            f44033i = true;
        }
        if (z) {
            try {
                Method method4 = f44031g;
                if (method4 != null) {
                    method4.invoke(canvas, null);
                }
            } catch (IllegalAccessException | InvocationTargetException unused2) {
                return;
            }
        }
        if (z || (method = f44032h) == null) {
            return;
        }
        method.invoke(canvas, null);
    }

    /* renamed from: C */
    public static final float m29036C(float f) {
        float intBitsToFloat = Float.intBitsToFloat(((int) ((Float.floatToRawIntBits(f) & 8589934591L) / 3)) + 709952852);
        float f2 = intBitsToFloat - ((intBitsToFloat - (f / (intBitsToFloat * intBitsToFloat))) * 0.33333334f);
        return f2 - ((f2 - (f / (f2 * f2))) * 0.33333334f);
    }

    /* renamed from: D */
    public static InterfaceC0569Id m29037D(InterfaceC1368Ud interfaceC1368Ud, C9576Rc0 c9576Rc0) {
        Object obj;
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        Iterator it = interfaceC1368Ud.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (AbstractC10379bz0.m10859k(((InterfaceC0569Id) obj).mo3619b(), c9576Rc0)) {
                break;
            }
        }
        return (InterfaceC0569Id) obj;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: E */
    public static double m29038E(double d, double d2, double d3, String str) {
        double doubleValue;
        String trim = str.trim();
        int length = trim.length();
        int i = length - 1;
        if (length == 0 || trim.equals(Constants.NORMAL)) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        if (trim.codePointAt(i) == 37) {
            return (Double.valueOf(trim.substring(0, i)).doubleValue() / 100.0d) * d;
        }
        int i2 = length - 2;
        if (i2 > 0) {
            String substring = trim.substring(i2);
            substring.getClass();
            switch (substring) {
                case "cm":
                    d3 = 35.43307d;
                    length = i2;
                    break;
                case "em":
                    length = i2;
                    break;
                case "in":
                    d3 = 90.0d;
                    length = i2;
                    break;
                case "mm":
                    d3 = 3.543307d;
                    length = i2;
                    break;
                case "pc":
                    d3 = 15.0d;
                    length = i2;
                    break;
                case "pt":
                    d3 = 1.25d;
                    length = i2;
                    break;
                case "px":
                    length = i2;
                    d3 = 1.0d;
                    break;
                default:
                    d3 = 1.0d;
                    break;
            }
            doubleValue = Double.valueOf(trim.substring(0, length)).doubleValue() * d3;
        } else {
            doubleValue = Double.valueOf(trim).doubleValue();
        }
        return doubleValue * d2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: F */
    public static double m29039F(CK1 ck1, double d, double d2, double d3) {
        double d4;
        if (ck1 == null) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        SVGLength$UnitType sVGLength$UnitType = ck1.f1795b;
        double d5 = ck1.f1794a;
        switch (AbstractC12319nt1.f53599a[sVGLength$UnitType.ordinal()]) {
            case 1:
            case 2:
                d3 = 1.0d;
                return AbstractC9327Mm1.m4797d(d5, d3, d2, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            case 3:
                d4 = (d5 / 100.0d) * d;
                return d4 + FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            case 4:
                return AbstractC9327Mm1.m4797d(d5, d3, d2, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            case 5:
                d3 /= 2.0d;
                return AbstractC9327Mm1.m4797d(d5, d3, d2, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            case 6:
                d3 = 35.43307d;
                return AbstractC9327Mm1.m4797d(d5, d3, d2, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            case 7:
                d3 = 3.543307d;
                return AbstractC9327Mm1.m4797d(d5, d3, d2, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            case 8:
                d3 = 90.0d;
                return AbstractC9327Mm1.m4797d(d5, d3, d2, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            case 9:
                d3 = 1.25d;
                return AbstractC9327Mm1.m4797d(d5, d3, d2, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            case 10:
                d3 = 15.0d;
                return AbstractC9327Mm1.m4797d(d5, d3, d2, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            default:
                d4 = d5 * d2;
                return d4 + FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0047, code lost:
    
        if (r5.f19951c == r9.hashCode()) goto L21;
     */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.res.ColorStateList m29040I(int r8, android.content.Context r9) {
        /*
            android.content.res.Resources r0 = r9.getResources()
            android.content.res.Resources$Theme r9 = r9.getTheme()
            bI1 r1 = new bI1
            r1.<init>(r0, r9)
            java.lang.Object r2 = p000.AbstractC10432cI1.f22373c
            monitor-enter(r2)
            java.util.WeakHashMap r3 = p000.AbstractC10432cI1.f22372b     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r3 = r3.get(r1)     // Catch: java.lang.Throwable -> L3c
            android.util.SparseArray r3 = (android.util.SparseArray) r3     // Catch: java.lang.Throwable -> L3c
            r4 = 0
            if (r3 == 0) goto L50
            int r5 = r3.size()     // Catch: java.lang.Throwable -> L3c
            if (r5 <= 0) goto L50
            java.lang.Object r5 = r3.get(r8)     // Catch: java.lang.Throwable -> L3c
            aI1 r5 = (p000.C10106aI1) r5     // Catch: java.lang.Throwable -> L3c
            if (r5 == 0) goto L50
            android.content.res.Configuration r6 = r5.f19950b     // Catch: java.lang.Throwable -> L3c
            android.content.res.Configuration r7 = r0.getConfiguration()     // Catch: java.lang.Throwable -> L3c
            boolean r6 = r6.equals(r7)     // Catch: java.lang.Throwable -> L3c
            if (r6 == 0) goto L4d
            if (r9 != 0) goto L3f
            int r6 = r5.f19951c     // Catch: java.lang.Throwable -> L3c
            if (r6 == 0) goto L49
            goto L3f
        L3c:
            r8 = move-exception
            goto Lb8
        L3f:
            if (r9 == 0) goto L4d
            int r6 = r5.f19951c     // Catch: java.lang.Throwable -> L3c
            int r7 = r9.hashCode()     // Catch: java.lang.Throwable -> L3c
            if (r6 != r7) goto L4d
        L49:
            android.content.res.ColorStateList r3 = r5.f19949a     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3c
            goto L52
        L4d:
            r3.remove(r8)     // Catch: java.lang.Throwable -> L3c
        L50:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3c
            r3 = r4
        L52:
            if (r3 == 0) goto L55
            return r3
        L55:
            java.lang.ThreadLocal r2 = p000.AbstractC10432cI1.f22371a
            java.lang.Object r3 = r2.get()
            android.util.TypedValue r3 = (android.util.TypedValue) r3
            if (r3 != 0) goto L67
            android.util.TypedValue r3 = new android.util.TypedValue
            r3.<init>()
            r2.set(r3)
        L67:
            r2 = 1
            r0.getValue(r8, r3, r2)
            int r2 = r3.type
            r3 = 28
            if (r2 < r3) goto L76
            r3 = 31
            if (r2 > r3) goto L76
            goto L87
        L76:
            android.content.res.XmlResourceParser r2 = r0.getXml(r8)
            android.content.res.ColorStateList r4 = p000.AbstractC1136Qz.m6126a(r0, r2, r9)     // Catch: java.lang.Exception -> L7f
            goto L87
        L7f:
            r2 = move-exception
            java.lang.String r3 = "ResourcesCompat"
            java.lang.String r5 = "Failed to inflate ColorStateList, leaving it to the framework"
            io.sentry.android.core.AbstractC6925S.m30742A(r3, r5, r2)
        L87:
            if (r4 == 0) goto Lb3
            java.lang.Object r2 = p000.AbstractC10432cI1.f22373c
            monitor-enter(r2)
            java.util.WeakHashMap r0 = p000.AbstractC10432cI1.f22372b     // Catch: java.lang.Throwable -> L9f
            java.lang.Object r3 = r0.get(r1)     // Catch: java.lang.Throwable -> L9f
            android.util.SparseArray r3 = (android.util.SparseArray) r3     // Catch: java.lang.Throwable -> L9f
            if (r3 != 0) goto La1
            android.util.SparseArray r3 = new android.util.SparseArray     // Catch: java.lang.Throwable -> L9f
            r3.<init>()     // Catch: java.lang.Throwable -> L9f
            r0.put(r1, r3)     // Catch: java.lang.Throwable -> L9f
            goto La1
        L9f:
            r8 = move-exception
            goto Lb1
        La1:
            aI1 r0 = new aI1     // Catch: java.lang.Throwable -> L9f
            android.content.res.Resources r1 = r1.f21738a     // Catch: java.lang.Throwable -> L9f
            android.content.res.Configuration r1 = r1.getConfiguration()     // Catch: java.lang.Throwable -> L9f
            r0.<init>(r4, r1, r9)     // Catch: java.lang.Throwable -> L9f
            r3.append(r8, r0)     // Catch: java.lang.Throwable -> L9f
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L9f
            goto Lb7
        Lb1:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L9f
            throw r8
        Lb3:
            android.content.res.ColorStateList r4 = r0.getColorStateList(r8, r9)
        Lb7:
            return r4
        Lb8:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3c
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC6490eM.m29040I(int, android.content.Context):android.content.res.ColorStateList");
    }

    /* renamed from: J */
    public static OW1 m29041J() {
        return (OW1) VW1.f16302b.get();
    }

    /* renamed from: K */
    public static final float m29042K(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    /* renamed from: L */
    public static final float m29043L(InterfaceC0481HG interfaceC0481HG) {
        W11 w11 = (W11) interfaceC0481HG.get(W81.f16755g);
        float mo7812h = w11 != null ? w11.mo7812h() : 1.0f;
        if (mo7812h >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return mo7812h;
        }
        AbstractC9227Kq1.m4200b("negative scale factor");
        return mo7812h;
    }

    /* renamed from: M */
    public static final String m29044M(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    /* renamed from: N */
    public static Executor m29045N(Context context) {
        return Build.VERSION.SDK_INT >= 28 ? AbstractC7595lF.m32171g(context) : new ExecutorC2042co(new Handler(context.getMainLooper()), 2);
    }

    /* renamed from: O */
    public static int m29046O(List list, InputStream inputStream, C13210tK0 c13210tK0) {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new C12547pE1(inputStream, c13210tK0);
        }
        inputStream.mark(5242880);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                int mo2265a = ((InterfaceC11334hr0) list.get(i)).mo2265a(inputStream, c13210tK0);
                if (mo2265a != -1) {
                    return mo2265a;
                }
            } finally {
                inputStream.reset();
            }
        }
        return -1;
    }

    /* renamed from: Q */
    public static ImageHeaderParser$ImageType m29047Q(List list, InputStream inputStream, C13210tK0 c13210tK0) {
        if (inputStream == null) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new C12547pE1(inputStream, c13210tK0);
        }
        inputStream.mark(5242880);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                ImageHeaderParser$ImageType mo2268d = ((InterfaceC11334hr0) list.get(i)).mo2268d(inputStream);
                inputStream.reset();
                if (mo2268d != ImageHeaderParser$ImageType.UNKNOWN) {
                    return mo2268d;
                }
            } catch (Throwable th) {
                inputStream.reset();
                throw th;
            }
        }
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    /* renamed from: R */
    public static ImageHeaderParser$ImageType m29048R(List list, ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                ImageHeaderParser$ImageType mo2267c = ((InterfaceC11334hr0) list.get(i)).mo2267c(byteBuffer);
                AtomicReference atomicReference = AbstractC6656gs.f45876a;
                if (mo2267c != ImageHeaderParser$ImageType.UNKNOWN) {
                    return mo2267c;
                }
            } catch (Throwable th) {
                AtomicReference atomicReference2 = AbstractC6656gs.f45876a;
                throw th;
            }
        }
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    /* renamed from: S */
    public static String m29049S(InterfaceC0597J4 interfaceC0597J4) {
        if (interfaceC0597J4 instanceof C0534I4) {
            return "image/*";
        }
        if (interfaceC0597J4 instanceof AbstractC0468H4) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: T */
    public static boolean m29050T(InterfaceC1368Ud interfaceC1368Ud, C9576Rc0 c9576Rc0) {
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        return interfaceC1368Ud.mo4982Q(c9576Rc0) != null;
    }

    /* renamed from: U */
    public static final boolean m29051U(int i, int i2, FH1 fh1) {
        return fh1 == null ? ((float) ((int) (((float) i) * 1.3333334f))) >= 2048.0f && ((int) (((float) i2) * 1.3333334f)) >= 2048 : ((int) (((float) i) * 1.3333334f)) >= fh1.f4131a && ((int) (((float) i2) * 1.3333334f)) >= fh1.f4132b;
    }

    /* renamed from: V */
    public static final boolean m29052V(F00 f00, FH1 fh1) {
        if (f00 == null) {
            return false;
        }
        f00.m2053H();
        int i = f00.f3895c;
        if (i == 90 || i == 270) {
            f00.m2053H();
            int i2 = f00.f3898f;
            f00.m2053H();
            return m29051U(i2, f00.f3897e, fh1);
        }
        f00.m2053H();
        int i3 = f00.f3897e;
        f00.m2053H();
        return m29051U(i3, f00.f3898f, fh1);
    }

    /* renamed from: W */
    public static final boolean m29053W(long j) {
        return (j & 2) != 0;
    }

    /* renamed from: X */
    public static final boolean m29054X(long j) {
        return (j & 1) != 0;
    }

    /* renamed from: Y */
    public static final boolean m29055Y(Throwable th) {
        Class<?> cls = th.getClass();
        while (!AbstractC10379bz0.m10859k(cls.getCanonicalName(), "com.intellij.openapi.progress.ProcessCanceledException")) {
            cls = cls.getSuperclass();
            if (cls == null) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a0 */
    public static final float m29056a0(float f, float f2, float f3) {
        return (f3 * f2) + ((1 - f3) * f);
    }

    /* renamed from: b0 */
    public static final int m29057b0(float f, int i, int i2) {
        return i + ((int) Math.round((i2 - i) * f));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m29058c(p000.A90 r4, java.lang.Object r5, java.lang.Object r6, p000.AbstractC0017AF r7) {
        /*
            boolean r0 = r7 instanceof p000.S90
            if (r0 == 0) goto L13
            r0 = r7
            S90 r0 = (p000.S90) r0
            int r1 = r0.f13715h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f13715h = r1
            goto L18
        L13:
            S90 r0 = new S90
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f13714g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f13715h
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2b:
            java.lang.Object r6 = r0.f13713f
            p000.AbstractC13426uh0.m34954S(r7)
            goto L3f
        L31:
            p000.AbstractC13426uh0.m34954S(r7)
            r0.f13713f = r6
            r0.f13715h = r3
            java.lang.Object r4 = r4.emit(r5, r0)
            if (r4 != r1) goto L3f
            return
        L3f:
            kotlinx.coroutines.flow.internal.AbortFlowException r4 = new kotlinx.coroutines.flow.internal.AbortFlowException
            r4.<init>(r6)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC6490eM.m29058c(A90, java.lang.Object, java.lang.Object, AF):void");
    }

    /* renamed from: c0 */
    public static OW1 m29059c0(OW1 ow1) {
        if (ow1 instanceof C12930re2) {
            C12930re2 c12930re2 = (C12930re2) ow1;
            if (c12930re2.f56299t == AbstractC1609YI.m8525g()) {
                c12930re2.f56297r = null;
                return ow1;
            }
        }
        if (ow1 instanceof C13093se2) {
            C13093se2 c13093se2 = (C13093se2) ow1;
            if (c13093se2.f57122i == AbstractC1609YI.m8525g()) {
                c13093se2.f57121h = null;
                return ow1;
            }
        }
        OW1 m7647g = VW1.m7647g(ow1, null, false);
        m7647g.m5222j();
        return m7647g;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0120 A[Catch: CancellationException -> 0x003b, TRY_LEAVE, TryCatch #1 {CancellationException -> 0x003b, blocks: (B:13:0x0036, B:15:0x010b, B:17:0x0120, B:22:0x0143, B:24:0x0153, B:26:0x015d, B:34:0x016a, B:35:0x016f, B:37:0x0170), top: B:12:0x0036 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x018b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m29060d(p000.C7482jd r23, p000.InterfaceC1240Sc r24, long r25, final kotlin.jvm.functions.Function1 r27, p000.AbstractC0017AF r28) {
        /*
            Method dump skipped, instructions count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC6490eM.m29060d(jd, Sc, long, kotlin.jvm.functions.Function1, AF):java.lang.Object");
    }

    /* renamed from: d0 */
    public static int m29061d0(int i, int i2, int i3) {
        return (i & (~i3)) | (i2 & i3);
    }

    /* renamed from: f0 */
    public static Object m29062f0(C7889pR c7889pR, InterfaceC13254te0 interfaceC13254te0) {
        OW1 c12930re2;
        OW1 ow1 = (OW1) VW1.f16302b.get();
        if (ow1 instanceof C12930re2) {
            C12930re2 c12930re22 = (C12930re2) ow1;
            if (c12930re22.f56299t == AbstractC1609YI.m8525g()) {
                Function1 function1 = c12930re22.f56297r;
                Function1 function12 = c12930re22.f56298s;
                try {
                    ((C12930re2) ow1).f56297r = VW1.m7651k(c7889pR, function1, true);
                    ((C12930re2) ow1).f56298s = function12;
                    return interfaceC13254te0.invoke();
                } finally {
                    c12930re22.f56297r = function1;
                    c12930re22.f56298s = function12;
                }
            }
        }
        if (ow1 == null || (ow1 instanceof T31)) {
            c12930re2 = new C12930re2(ow1 instanceof T31 ? (T31) ow1 : null, c7889pR, null, true, false);
        } else {
            c12930re2 = ow1.mo3870u(c7889pR);
        }
        try {
            OW1 m5222j = c12930re2.m5222j();
            try {
                Object invoke = interfaceC13254te0.invoke();
                OW1.m5213q(m5222j);
                c12930re2.mo3866c();
                return invoke;
            } catch (Throwable th) {
                OW1.m5213q(m5222j);
                throw th;
            }
        } catch (Throwable th2) {
            c12930re2.mo3866c();
            throw th2;
        }
    }

    /* renamed from: g */
    public static Object m29063g(float f, InterfaceC6771id interfaceC6771id, Function2 function2, P32 p32, int i) {
        if ((i & 8) != 0) {
            interfaceC6771id = AbstractC0677K8.m4049x0(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 7, null);
        }
        InterfaceC6771id interfaceC6771id2 = interfaceC6771id;
        C12278nf2 c12278nf2 = AbstractC13100sh0.f57139b;
        Float f2 = new Float(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        Float f3 = new Float(f);
        Float f4 = new Float(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        Function1 function1 = c12278nf2.f53374a;
        AbstractC7902pd abstractC7902pd = (AbstractC7902pd) function1.invoke(f4);
        if (abstractC7902pd == null) {
            abstractC7902pd = ((AbstractC7902pd) function1.invoke(f2)).mo32240c();
        }
        AbstractC7902pd abstractC7902pd2 = abstractC7902pd;
        Object m29060d = m29060d(new C7482jd(c12278nf2, f2, abstractC7902pd2, 56), new C11544j62(interfaceC6771id2, c12278nf2, f2, f3, abstractC7902pd2), Long.MIN_VALUE, new C11441iX1(function2, 2), p32);
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        Ti2 ti2 = Ti2.f14964a;
        if (m29060d != enumC1281TG) {
            m29060d = ti2;
        }
        return m29060d == enumC1281TG ? m29060d : ti2;
    }

    /* renamed from: g0 */
    public static TypedArray m29064g0(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int... iArr2) {
        m29072l(context, attributeSet, i, i2);
        m29078o(context, attributeSet, iArr, i, i2, iArr2);
        return context.obtainStyledAttributes(attributeSet, iArr, i, i2);
    }

    /* renamed from: h */
    public static final Object m29065h(C7482jd c7482jd, C7529kM c7529kM, boolean z, Function1 function1, AbstractC0017AF abstractC0017AF) {
        Object m29060d = m29060d(c7482jd, new C7465jM(c7529kM, c7482jd.f50149a, c7482jd.f50150b.getValue(), c7482jd.f50151c), z ? c7482jd.f50152d : Long.MIN_VALUE, function1, abstractC0017AF);
        return m29060d == EnumC1281TG.f14601a ? m29060d : Ti2.f14964a;
    }

    /* renamed from: h0 */
    public static C12555pI1 m29066h0(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2, int... iArr2) {
        m29072l(context, attributeSet, i, i2);
        m29078o(context, attributeSet, iArr, i, i2, iArr2);
        return new C12555pI1(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    /* renamed from: i */
    public static final Object m29067i(C7482jd c7482jd, Float f, InterfaceC6771id interfaceC6771id, boolean z, Function1 function1, AbstractC0017AF abstractC0017AF) {
        Object m29060d = m29060d(c7482jd, new C11544j62(interfaceC6771id, c7482jd.f50149a, c7482jd.f50150b.getValue(), f, c7482jd.f50151c), z ? c7482jd.f50152d : Long.MIN_VALUE, function1, abstractC0017AF);
        return m29060d == EnumC1281TG.f14601a ? m29060d : Ti2.f14964a;
    }

    /* renamed from: j */
    public static /* synthetic */ Object m29068j(C7482jd c7482jd, Float f, MY1 my1, boolean z, Function1 function1, AbstractC0017AF abstractC0017AF, int i) {
        if ((i & 2) != 0) {
            my1 = AbstractC0677K8.m4049x0(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 7, null);
        }
        MY1 my12 = my1;
        if ((i & 8) != 0) {
            function1 = new NL1(25);
        }
        return m29067i(c7482jd, f, my12, z, function1, abstractC0017AF);
    }

    /* renamed from: j0 */
    public static void m29069j0(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        if (Build.VERSION.SDK_INT >= 33) {
            context.registerReceiver(broadcastReceiver, intentFilter, null, null, 2);
        } else {
            context.registerReceiver(broadcastReceiver, intentFilter, null, null, 0);
        }
    }

    /* renamed from: k */
    public static boolean m29070k(C9273Lm1[] c9273Lm1Arr, C9273Lm1[] c9273Lm1Arr2) {
        if (c9273Lm1Arr == null || c9273Lm1Arr2 == null || c9273Lm1Arr.length != c9273Lm1Arr2.length) {
            return false;
        }
        for (int i = 0; i < c9273Lm1Arr.length; i++) {
            C9273Lm1 c9273Lm1 = c9273Lm1Arr[i];
            char c = c9273Lm1.f8942a;
            C9273Lm1 c9273Lm12 = c9273Lm1Arr2[i];
            if (c != c9273Lm12.f8942a || c9273Lm1.f8943b.length != c9273Lm12.f8943b.length) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002b, code lost:
    
        r9 = r6 & r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002d, code lost:
    
        if (r5 != (-1)) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        m29083q0(r1, r9, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        r13[r5] = m29061d0(r13[r5], r9, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
    
        return r2;
     */
    /* renamed from: k0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int m29071k0(java.lang.Object r9, java.lang.Object r10, int r11, java.lang.Object r12, int[] r13, java.lang.Object[] r14, java.lang.Object[] r15) {
        /*
            int r0 = p000.AbstractC13426uh0.m34952Q(r9)
            r1 = r0 & r11
            int r2 = m29081p0(r1, r12)
            r3 = -1
            if (r2 != 0) goto Le
            goto L40
        Le:
            int r4 = ~r11
            r0 = r0 & r4
            r5 = r3
        L11:
            int r2 = r2 + (-1)
            r6 = r13[r2]
            r7 = r6 & r4
            if (r7 != r0) goto L3c
            r7 = r14[r2]
            boolean r7 = p000.AbstractC0492HP.m3139w(r9, r7)
            if (r7 == 0) goto L3c
            if (r15 == 0) goto L2b
            r7 = r15[r2]
            boolean r7 = p000.AbstractC0492HP.m3139w(r10, r7)
            if (r7 == 0) goto L3c
        L2b:
            r9 = r6 & r11
            if (r5 != r3) goto L33
            m29083q0(r1, r9, r12)
            return r2
        L33:
            r10 = r13[r5]
            int r9 = m29061d0(r10, r9, r11)
            r13[r5] = r9
            return r2
        L3c:
            r5 = r6 & r11
            if (r5 != 0) goto L41
        L40:
            return r3
        L41:
            r8 = r5
            r5 = r2
            r2 = r8
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC6490eM.m29071k0(java.lang.Object, java.lang.Object, int, java.lang.Object, int[], java.lang.Object[], java.lang.Object[]):int");
    }

    /* renamed from: l */
    public static void m29072l(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC9615Rv1.f13479L, i, i2);
        boolean z = obtainStyledAttributes.getBoolean(1, false);
        obtainStyledAttributes.recycle();
        if (z) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(2130969304, typedValue, true) || (typedValue.type == 18 && typedValue.data == 0)) {
                m29080p(context, "Theme.MaterialComponents", f44030f);
            }
        }
        m29080p(context, "Theme.AppCompat", f44029e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: l0 */
    public static void m29073l0(Activity activity, String[] strArr, int i) {
        HashSet hashSet = new HashSet();
        for (int i2 = 0; i2 < strArr.length; i2++) {
            if (TextUtils.isEmpty(strArr[i2])) {
                throw new IllegalArgumentException(AbstractC0804Lz.m4595l(Arrays.toString(strArr), " must not contain null or empty values", new StringBuilder("Permission request for permissions ")));
            }
            if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(strArr[i2], "android.permission.POST_NOTIFICATIONS")) {
                hashSet.add(Integer.valueOf(i2));
            }
        }
        int size = hashSet.size();
        String[] strArr2 = size > 0 ? new String[strArr.length - size] : strArr;
        if (size > 0) {
            if (size == strArr.length) {
                return;
            }
            int i3 = 0;
            for (int i4 = 0; i4 < strArr.length; i4++) {
                if (!hashSet.contains(Integer.valueOf(i4))) {
                    strArr2[i3] = strArr[i4];
                    i3++;
                }
            }
        }
        if (activity instanceof InterfaceC1660Z3) {
            ((InterfaceC1660Z3) activity).validateRequestPermissionsRequestCode(i);
        }
        activity.requestPermissions(strArr, i);
    }

    /* renamed from: m */
    public static void m29074m(int i, Object[] objArr) {
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == null) {
                throw new NullPointerException(AbstractC9327Mm1.m4805l(i2, "at index "));
            }
        }
    }

    /* renamed from: m0 */
    public static void m29075m0(OW1 ow1, OW1 ow12, Function1 function1) {
        if (ow1 != ow12) {
            ow12.getClass();
            OW1.m5213q(ow1);
            ow12.mo3866c();
        } else if (ow1 instanceof C12930re2) {
            ((C12930re2) ow1).f56297r = function1;
        } else if (ow1 instanceof C13093se2) {
            ((C13093se2) ow1).f57121h = function1;
        } else {
            throw new IllegalStateException(("Non-transparent snapshot was reused: " + ow1).toString());
        }
    }

    /* renamed from: n */
    public static int m29076n(Context context, String str) {
        if (str != null) {
            return (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) ? context.checkPermission(str, Process.myPid(), Process.myUid()) : new C9571Ra1(context).f13220b.areNotificationsEnabled() ? 0 : -1;
        }
        throw new NullPointerException("permission must be non-null");
    }

    /* renamed from: n0 */
    public static boolean m29077n0(Activity activity, String str) {
        int i = Build.VERSION.SDK_INT;
        if (i < 33 && TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return false;
        }
        if (i < 32 && i == 31) {
            try {
                return ((Boolean) PackageManager.class.getMethod("shouldShowRequestPermissionRationale", String.class).invoke(activity.getApplication().getPackageManager(), str)).booleanValue();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return activity.shouldShowRequestPermissionRationale(str);
            }
        }
        return activity.shouldShowRequestPermissionRationale(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        if (r0.getResourceId(0, -1) != (-1)) goto L10;
     */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m29078o(android.content.Context r5, android.util.AttributeSet r6, int[] r7, int r8, int r9, int... r10) {
        /*
            int[] r0 = p000.AbstractC9615Rv1.f13479L
            android.content.res.TypedArray r0 = r5.obtainStyledAttributes(r6, r0, r8, r9)
            r1 = 2
            r2 = 0
            boolean r1 = r0.getBoolean(r1, r2)
            if (r1 != 0) goto L12
            r0.recycle()
            return
        L12:
            int r1 = r10.length
            r3 = 1
            r4 = -1
            if (r1 != 0) goto L1f
            int r5 = r0.getResourceId(r2, r4)
            if (r5 == r4) goto L3a
        L1d:
            r2 = r3
            goto L3a
        L1f:
            android.content.res.TypedArray r5 = r5.obtainStyledAttributes(r6, r7, r8, r9)
            int r6 = r10.length
            r7 = r2
        L25:
            if (r7 >= r6) goto L36
            r8 = r10[r7]
            int r8 = r5.getResourceId(r8, r4)
            if (r8 != r4) goto L33
            r5.recycle()
            goto L3a
        L33:
            int r7 = r7 + 1
            goto L25
        L36:
            r5.recycle()
            goto L1d
        L3a:
            r0.recycle()
            if (r2 == 0) goto L40
            return
        L40:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant)."
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC6490eM.m29078o(android.content.Context, android.util.AttributeSet, int[], int, int, int[]):void");
    }

    /* renamed from: o0 */
    public static final Object m29079o0(C13215tM1 c13215tM1, boolean z, C13215tM1 c13215tM12, Function2 function2) {
        Object c1339ua;
        Object m32624U;
        try {
            if (function2 instanceof AbstractC7556km) {
                Cg2.m1340p(2, function2);
                c1339ua = function2.invoke(c13215tM12, c13215tM1);
            } else {
                c1339ua = AbstractC10369bv2.m10778Q(function2, c13215tM12, c13215tM1);
            }
        } catch (DispatchException e) {
            Throwable th = e.f51160a;
            c13215tM1.m32623T(new C1339UA(false, th));
            throw th;
        } catch (Throwable th2) {
            c1339ua = new C1339UA(false, th2);
        }
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (c1339ua == enumC1281TG || (m32624U = c13215tM1.m32624U(c1339ua)) == AbstractC0677K8.f7678g) {
            return enumC1281TG;
        }
        c13215tM1.mo4764j0();
        if (!(m32624U instanceof C1339UA)) {
            return AbstractC0677K8.m4006C0(m32624U);
        }
        if (!z) {
            Throwable th3 = ((C1339UA) m32624U).f15266a;
            if ((th3 instanceof TimeoutCancellationException) && ((TimeoutCancellationException) th3).f51162a == c13215tM1) {
                if (c1339ua instanceof C1339UA) {
                    throw ((C1339UA) c1339ua).f15266a;
                }
                return c1339ua;
            }
        }
        throw ((C1339UA) m32624U).f15266a;
    }

    /* renamed from: p */
    public static void m29080p(Context context, String str, int[] iArr) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        for (int i = 0; i < iArr.length; i++) {
            if (!obtainStyledAttributes.hasValue(i)) {
                obtainStyledAttributes.recycle();
                throw new IllegalArgumentException(AbstractC8323vk.m35203n("The style on this component requires your app theme to be ", str, " (or a descendant)."));
            }
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: p0 */
    public static int m29081p0(int i, Object obj) {
        return obj instanceof byte[] ? ((byte[]) obj)[i] & 255 : obj instanceof short[] ? ((short[]) obj)[i] & 65535 : ((int[]) obj)[i];
    }

    /* renamed from: q */
    public static final int m29082q(long j, long j2) {
        boolean m29054X = m29054X(j);
        if (m29054X != m29054X(j2)) {
            return m29054X ? -1 : 1;
        }
        return (Math.min(m29042K(j), m29042K(j2)) >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && m29053W(j) != m29053W(j2)) ? m29053W(j) ? -1 : 1 : (int) Math.signum(m29042K(j) - m29042K(j2));
    }

    /* renamed from: q0 */
    public static void m29083q0(int i, int i2, Object obj) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i] = (byte) i2;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i] = (short) i2;
        } else {
            ((int[]) obj)[i] = i2;
        }
    }

    /* renamed from: r */
    public static int m29084r(JE1 je1, AbstractC8194tm abstractC8194tm, View view, View view2, AbstractC1900l abstractC1900l, boolean z) {
        if (abstractC1900l.m10428v() == 0 || je1.m3766b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(AbstractC1900l.m10401H(view) - AbstractC1900l.m10401H(view2)) + 1;
        }
        return Math.min(abstractC8194tm.mo2774l(), abstractC8194tm.mo2764b(view2) - abstractC8194tm.mo2767e(view));
    }

    /* renamed from: r0 */
    public static final String m29085r0(InterfaceC8489yF interfaceC8489yF) {
        Object m34972o;
        if (interfaceC8489yF instanceof C0231DU) {
            return ((C0231DU) interfaceC8489yF).toString();
        }
        try {
            m34972o = interfaceC8489yF + '@' + m29044M(interfaceC8489yF);
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (C11574jI1.m31478a(m34972o) != null) {
            m34972o = interfaceC8489yF.getClass().getName() + '@' + m29044M(interfaceC8489yF);
        }
        return (String) m34972o;
    }

    /* renamed from: s */
    public static int m29086s(JE1 je1, AbstractC8194tm abstractC8194tm, View view, View view2, AbstractC1900l abstractC1900l, boolean z, boolean z2) {
        if (abstractC1900l.m10428v() == 0 || je1.m3766b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int max = z2 ? Math.max(0, (je1.m3766b() - Math.max(AbstractC1900l.m10401H(view), AbstractC1900l.m10401H(view2))) - 1) : Math.max(0, Math.min(AbstractC1900l.m10401H(view), AbstractC1900l.m10401H(view2)));
        if (z) {
            return Math.round((max * (Math.abs(abstractC8194tm.mo2764b(view2) - abstractC8194tm.mo2767e(view)) / (Math.abs(AbstractC1900l.m10401H(view) - AbstractC1900l.m10401H(view2)) + 1))) + (abstractC8194tm.mo2773k() - abstractC8194tm.mo2767e(view)));
        }
        return max;
    }

    /* renamed from: s0 */
    public static int m29087s0(ReadableArray readableArray, float[] fArr, float f) {
        int size = readableArray.size();
        if (size != 6) {
            return size;
        }
        fArr[0] = (float) readableArray.getDouble(0);
        fArr[1] = (float) readableArray.getDouble(2);
        fArr[2] = ((float) readableArray.getDouble(4)) * f;
        fArr[3] = (float) readableArray.getDouble(1);
        fArr[4] = (float) readableArray.getDouble(3);
        fArr[5] = ((float) readableArray.getDouble(5)) * f;
        return 6;
    }

    /* renamed from: t */
    public static int m29088t(JE1 je1, AbstractC8194tm abstractC8194tm, View view, View view2, AbstractC1900l abstractC1900l, boolean z) {
        if (abstractC1900l.m10428v() == 0 || je1.m3766b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return je1.m3766b();
        }
        return (int) (((abstractC8194tm.mo2764b(view2) - abstractC8194tm.mo2767e(view)) / (Math.abs(AbstractC1900l.m10401H(view) - AbstractC1900l.m10401H(view2)) + 1)) * je1.m3766b());
    }

    /* renamed from: t0 */
    public static final void m29089t0(C6706hd c6706hd, C7482jd c7482jd) {
        c7482jd.f50150b.setValue(c6706hd.f46409e.getValue());
        AbstractC7902pd abstractC7902pd = c7482jd.f50151c;
        AbstractC7902pd abstractC7902pd2 = c6706hd.f46410f;
        int mo32239b = abstractC7902pd.mo32239b();
        for (int i = 0; i < mo32239b; i++) {
            abstractC7902pd.mo32242e(abstractC7902pd2.mo32238a(i), i);
        }
        c7482jd.f50153e = c6706hd.f46412h;
        c7482jd.f50152d = c6706hd.f46411g;
        c7482jd.f50154f = ((Boolean) c6706hd.f46413i.getValue()).booleanValue();
    }

    /* renamed from: u */
    public static float[] m29090u(float[] fArr, int i) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (length < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int min = Math.min(i, length);
        float[] fArr2 = new float[i];
        System.arraycopy(fArr, 0, fArr2, 0, min);
        return fArr2;
    }

    /* renamed from: u0 */
    public static final void m29091u0(BottomSheetBehavior bottomSheetBehavior, Integer num, boolean z, Boolean bool) {
        bottomSheetBehavior.f26980K = true;
        bottomSheetBehavior.m16387G(true);
        if (z) {
            bottomSheetBehavior.m16390J(3);
        }
        bottomSheetBehavior.f27018m = num.intValue();
        if (bool != null) {
            bottomSheetBehavior.f27020o = bool.booleanValue();
        }
    }

    /* renamed from: v */
    public static LevelPlayAdSize m29092v(String str) {
        AbstractC10379bz0.m10865q(str, C5126m4.i.f35945R);
        int hashCode = str.hashCode();
        if (hashCode != -96588539) {
            if (hashCode != 72205083) {
                if (hashCode != 446888797) {
                    if (hashCode == 1951953708 && str.equals("BANNER")) {
                        return LevelPlayAdSize.BANNER;
                    }
                } else if (str.equals(C5166j.f36415d)) {
                    return LevelPlayAdSize.LEADERBOARD;
                }
            } else if (str.equals(C5166j.f36413b)) {
                return LevelPlayAdSize.LARGE;
            }
        } else if (str.equals("MEDIUM_RECTANGLE")) {
            return LevelPlayAdSize.MEDIUM_RECTANGLE;
        }
        throw new IllegalArgumentException("Wrong Ad Size");
    }

    /* renamed from: v0 */
    public static final void m29093v0(BottomSheetBehavior bottomSheetBehavior, Integer num, Integer num2, Integer num3, Float f, Integer num4, Boolean bool) {
        bottomSheetBehavior.f26980K = false;
        bottomSheetBehavior.m16387G(false);
        if (num != null) {
            bottomSheetBehavior.m16390J(num.intValue());
        }
        if (num2 != null) {
            bottomSheetBehavior.m16389I(num2.intValue());
        }
        if (f != null) {
            bottomSheetBehavior.m16388H(f.floatValue());
        }
        if (num4 != null) {
            bottomSheetBehavior.m16386F(num4.intValue());
        }
        if (num3 != null) {
            bottomSheetBehavior.f27018m = num3.intValue();
        }
        if (bool != null) {
            bottomSheetBehavior.f27020o = bool.booleanValue();
        }
    }

    /* renamed from: w */
    public static LevelPlayAdSize m29094w(int i, int i2) {
        return new LevelPlayAdSize(i, i2, C5166j.f36417f);
    }

    /* renamed from: w0 */
    public static /* synthetic */ void m29095w0(BottomSheetBehavior bottomSheetBehavior, Integer num, Integer num2, Float f, Integer num3, Boolean bool, int i) {
        Integer num4 = (i & 1) != 0 ? null : 3;
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            num2 = null;
        }
        if ((i & 8) != 0) {
            f = null;
        }
        if ((i & 16) != 0) {
            num3 = null;
        }
        Boolean bool2 = (i & 32) != 0 ? null : bool;
        m29093v0(bottomSheetBehavior, num4, num, num2, f, num3, bool2);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0096 A[Catch: NumberFormatException -> 0x00aa, LOOP:3: B:25:0x0068->B:35:0x0096, LOOP_END, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:35:0x0096, B:39:0x009c, B:44:0x00b1, B:56:0x00b4), top: B:21:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009c A[Catch: NumberFormatException -> 0x00aa, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:35:0x0096, B:39:0x009c, B:44:0x00b1, B:56:0x00b4), top: B:21:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b1 A[Catch: NumberFormatException -> 0x00aa, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:35:0x0096, B:39:0x009c, B:44:0x00b1, B:56:0x00b4), top: B:21:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d7 A[SYNTHETIC] */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p000.C9273Lm1[] m29096x(java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC6490eM.m29096x(java.lang.String):Lm1[]");
    }

    /* renamed from: x0 */
    public static final void m29097x0(BottomSheetBehavior bottomSheetBehavior, Integer num, Integer num2, Integer num3, Boolean bool) {
        bottomSheetBehavior.f26980K = false;
        bottomSheetBehavior.m16387G(true);
        if (num != null) {
            bottomSheetBehavior.m16390J(num.intValue());
        }
        if (num2 != null) {
            bottomSheetBehavior.m16389I(num2.intValue());
        }
        if (num3 != null) {
            bottomSheetBehavior.f27018m = num3.intValue();
        }
        if (bool != null) {
            bottomSheetBehavior.f27020o = bool.booleanValue();
        }
    }

    /* renamed from: y */
    public static Object m29098y(int i) {
        if (i < 2 || i > 1073741824 || Integer.highestOneBit(i) != i) {
            throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "must be power of 2 between 2^1 and 2^30: "));
        }
        return i <= 256 ? new byte[i] : i <= 65536 ? new short[i] : new int[i];
    }

    /* renamed from: y0 */
    public static /* synthetic */ void m29099y0(BottomSheetBehavior bottomSheetBehavior, Integer num, Integer num2, Boolean bool, int i) {
        Integer num3 = (i & 1) != 0 ? null : 3;
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            num2 = null;
        }
        if ((i & 8) != 0) {
            bool = null;
        }
        m29097x0(bottomSheetBehavior, num3, num, num2, bool);
    }

    /* renamed from: z */
    public static C9273Lm1[] m29100z(C9273Lm1[] c9273Lm1Arr) {
        C9273Lm1[] c9273Lm1Arr2 = new C9273Lm1[c9273Lm1Arr.length];
        for (int i = 0; i < c9273Lm1Arr.length; i++) {
            c9273Lm1Arr2[i] = new C9273Lm1(c9273Lm1Arr[i]);
        }
        return c9273Lm1Arr2;
    }

    /* renamed from: G */
    public abstract Method mo4324G(Class cls, Field field);

    /* renamed from: H */
    public abstract Constructor mo4325H(Class cls);

    /* renamed from: P */
    public abstract String[] mo4326P(Class cls);

    /* renamed from: Z */
    public abstract boolean mo4327Z(Class cls);

    @Override // p000.InterfaceC10610dP1
    /* renamed from: a */
    public int mo3198a(int i) {
        int mo29101e0 = mo29101e0(i);
        if (mo29101e0 == -1 || mo29101e0(mo29101e0) == -1) {
            return -1;
        }
        return mo29101e0;
    }

    @Override // p000.InterfaceC10610dP1
    /* renamed from: b */
    public int mo3199b(int i) {
        return mo29102i0(i);
    }

    @Override // p000.InterfaceC10610dP1
    /* renamed from: e */
    public int mo3202e(int i) {
        return mo29101e0(i);
    }

    /* renamed from: e0 */
    public abstract int mo29101e0(int i);

    @Override // p000.InterfaceC10610dP1
    /* renamed from: f */
    public int mo3203f(int i) {
        int mo29102i0 = mo29102i0(i);
        if (mo29102i0 == -1 || mo29102i0(mo29102i0) == -1) {
            return -1;
        }
        return mo29102i0;
    }

    /* renamed from: i0 */
    public abstract int mo29102i0(int i);
}
