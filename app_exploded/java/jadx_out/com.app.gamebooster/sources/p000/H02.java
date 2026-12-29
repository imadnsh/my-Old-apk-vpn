package p000;

import android.content.ClipData;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Parcel;
import android.text.Annotation;
import android.text.Spannable;
import android.text.SpannableString;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.compose.foundation.layout.AbstractC1783b;
import androidx.compose.p003ui.node.LayoutNode;
import androidx.media3.common.C1848C;
import com.facebook.common.file.FileUtils$CreateDirectoryException;
import com.facebook.common.file.FileUtils$FileDeleteException;
import com.facebook.common.file.FileUtils$ParentDirNotFoundException;
import com.facebook.common.file.FileUtils$RenameException;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.C3415H2;
import com.ironsource.C5126m4;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.instrumentation.file.C7208f;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.jvm.internal.impl.p024km.InconsistentKotlinMetadataException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class H02 {

    /* renamed from: a */
    public static boolean f5426a;

    /* renamed from: b */
    public static final C8352wB f5427b = new C8352wB(new C8553zB(), false, -1571120048);

    /* renamed from: c */
    public static final C8352wB f5428c = new C8352wB(new C1665Z8(1), false, -1455401925);

    /* renamed from: d */
    public static final C13245tb0 f5429d = new C13245tb0(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, -1, -1);

    /* renamed from: e */
    public static final Object f5430e = new Object();

    /* renamed from: A */
    public static final AbstractC10129aU0 m2902A(AbstractC10129aU0 abstractC10129aU0) {
        LayoutNode layoutNode = abstractC10129aU0.f20069o.f50653o;
        while (true) {
            LayoutNode m9509w = layoutNode.m9509w();
            LayoutNode layoutNode2 = null;
            if ((m9509w != null ? m9509w.f20671i : null) == null) {
                AbstractC10129aU0 mo1419S0 = layoutNode.getOuterCoordinator$ui().mo1419S0();
                AbstractC10379bz0.m10862n(mo1419S0);
                return mo1419S0;
            }
            LayoutNode m9509w2 = layoutNode.m9509w();
            if (m9509w2 != null) {
                layoutNode2 = m9509w2.f20671i;
            }
            AbstractC10379bz0.m10862n(layoutNode2);
            LayoutNode m9509w3 = layoutNode.m9509w();
            AbstractC10379bz0.m10862n(m9509w3);
            layoutNode = m9509w3.f20671i;
            AbstractC10379bz0.m10862n(layoutNode);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0082  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final p000.C1363UY m2903B(android.view.View r9) {
        /*
            java.lang.String r0 = "view"
            p000.AbstractC10379bz0.m10865q(r9, r0)
            int r0 = r9.getHeight()
            r1 = 0
            if (r0 != 0) goto Le
            goto L81
        Le:
            android.view.View r0 = r9.getRootView()
            p000.AbstractC10379bz0.m10862n(r0)
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 30
            if (r2 < r3) goto L57
            android.view.WindowInsets r2 = r0.getRootWindowInsets()
            if (r2 == 0) goto L55
            int r3 = p000.AbstractC13790wt2.m35519a()
            int r4 = p000.AbstractC13790wt2.m35517C()
            r3 = r3 | r4
            int r4 = p000.AbstractC13790wt2.m35535q()
            r3 = r3 | r4
            int r4 = p000.AbstractC13790wt2.m35539u()
            r3 = r3 | r4
            android.graphics.Insets r2 = p000.AbstractC13790wt2.m35522d(r2, r3)
            if (r2 != 0) goto L3b
            goto L55
        L3b:
            UY r3 = new UY
            int r4 = p000.AbstractC8423xD.m35701y(r2)
            float r4 = (float) r4
            int r5 = p000.AbstractC8423xD.m35674B(r2)
            float r5 = (float) r5
            int r6 = p000.AbstractC8423xD.m35676D(r2)
            float r6 = (float) r6
            int r2 = p000.AbstractC8423xD.m35677a(r2)
            float r2 = (float) r2
            r3.<init>(r4, r5, r6, r2)
            goto L7f
        L55:
            r3 = r1
            goto L7f
        L57:
            android.view.WindowInsets r2 = r0.getRootWindowInsets()
            if (r2 != 0) goto L5e
            goto L55
        L5e:
            UY r3 = new UY
            int r4 = r2.getSystemWindowInsetTop()
            float r4 = (float) r4
            int r5 = r2.getSystemWindowInsetRight()
            float r5 = (float) r5
            int r6 = r2.getSystemWindowInsetBottom()
            int r7 = r2.getStableInsetBottom()
            int r6 = java.lang.Math.min(r6, r7)
            float r6 = (float) r6
            int r2 = r2.getSystemWindowInsetLeft()
            float r2 = (float) r2
            r3.<init>(r4, r5, r6, r2)
        L7f:
            if (r3 != 0) goto L82
        L81:
            return r1
        L82:
            int r1 = r0.getWidth()
            float r1 = (float) r1
            int r0 = r0.getHeight()
            float r0 = (float) r0
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
            r9.getGlobalVisibleRect(r2)
            UY r4 = new UY
            float r5 = r3.f15550a
            int r6 = r2.top
            float r6 = (float) r6
            float r5 = r5 - r6
            r6 = 0
            float r5 = java.lang.Math.max(r5, r6)
            int r7 = r2.left
            int r8 = r9.getWidth()
            int r8 = r8 + r7
            float r7 = (float) r8
            float r7 = r7 - r1
            float r1 = java.lang.Math.min(r7, r6)
            float r7 = r3.f15551b
            float r1 = r1 + r7
            float r1 = java.lang.Math.max(r1, r6)
            int r7 = r2.top
            int r9 = r9.getHeight()
            int r9 = r9 + r7
            float r9 = (float) r9
            float r9 = r9 - r0
            float r9 = java.lang.Math.min(r9, r6)
            float r0 = r3.f15552c
            float r9 = r9 + r0
            float r9 = java.lang.Math.max(r9, r6)
            float r0 = r3.f15553d
            int r2 = r2.left
            float r2 = (float) r2
            float r0 = r0 - r2
            float r0 = java.lang.Math.max(r0, r6)
            r4.<init>(r5, r1, r9, r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.H02.m2903B(android.view.View):UY");
    }

    /* renamed from: C */
    public static boolean m2904C(EditText editText) {
        return editText.getInputType() != 0;
    }

    /* renamed from: D */
    public static final boolean m2905D(InterfaceC11809km1 interfaceC11809km1, float f, float f2) {
        float f3 = f - 0.005f;
        float f4 = f2 - 0.005f;
        float f5 = f + 0.005f;
        float f6 = f2 + 0.005f;
        C6768ia m32011a = AbstractC7544ka.m32011a();
        EnumC11646jm1 enumC11646jm1 = EnumC11646jm1.f50359a;
        if (Float.isNaN(f3) || Float.isNaN(f4) || Float.isNaN(f5) || Float.isNaN(f6)) {
            AbstractC7544ka.m32013c("Invalid rectangle, make sure no value is NaN");
        }
        if (m32011a.f47187b == null) {
            m32011a.f47187b = new RectF();
        }
        RectF rectF = m32011a.f47187b;
        AbstractC10379bz0.m10862n(rectF);
        rectF.set(f3, f4, f5, f6);
        Path path = m32011a.f47186a;
        RectF rectF2 = m32011a.f47187b;
        AbstractC10379bz0.m10862n(rectF2);
        path.addRect(rectF2, AbstractC7544ka.m32012b(enumC11646jm1));
        C6768ia m32011a2 = AbstractC7544ka.m32011a();
        m32011a2.m30347f(interfaceC11809km1, m32011a, 1);
        boolean isEmpty = m32011a2.f47186a.isEmpty();
        m32011a2.m30348g();
        m32011a.m30348g();
        return !isEmpty;
    }

    /* renamed from: E */
    public static final boolean m2906E(float f, float f2, float f3, float f4, long j) {
        float f5 = f - f3;
        float f6 = f2 - f4;
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        return ((f6 * f6) / (intBitsToFloat2 * intBitsToFloat2)) + ((f5 * f5) / (intBitsToFloat * intBitsToFloat)) <= 1.0f;
    }

    /* renamed from: F */
    public static void m2907F(File file) {
        if (file.exists()) {
            if (file.isDirectory()) {
                return;
            }
            if (!file.delete()) {
                String absolutePath = file.getAbsolutePath();
                FileUtils$FileDeleteException fileUtils$FileDeleteException = new FileUtils$FileDeleteException(file.getAbsolutePath());
                FileUtils$CreateDirectoryException fileUtils$CreateDirectoryException = new FileUtils$CreateDirectoryException(absolutePath);
                fileUtils$CreateDirectoryException.initCause(fileUtils$FileDeleteException);
                throw fileUtils$CreateDirectoryException;
            }
        }
        if (!file.mkdirs() && !file.isDirectory()) {
            throw new FileUtils$CreateDirectoryException(file.getAbsolutePath());
        }
    }

    /* renamed from: G */
    public static final InterfaceC11202h11 m2908G(InterfaceC11202h11 interfaceC11202h11, InterfaceC12947rk1 interfaceC12947rk1) {
        return interfaceC11202h11.then(new C13110sk1(interfaceC12947rk1, new C11599jV0(interfaceC12947rk1, 14)));
    }

    /* renamed from: H */
    public static final InterfaceC11202h11 m2909H(InterfaceC11202h11 interfaceC11202h11, float f) {
        return interfaceC11202h11.then(new C12129mk1(f, f, f, f, new C11859l30(f, 10)));
    }

    /* renamed from: I */
    public static final InterfaceC11202h11 m2910I(InterfaceC11202h11 interfaceC11202h11, final float f, final float f2) {
        return interfaceC11202h11.then(new C12129mk1(f, f2, f, f2, new Function1() { // from class: ok1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                C10537cx0 c10537cx0 = (C10537cx0) obj;
                c10537cx0.f42949a = "padding";
                C7826oi c7826oi = c10537cx0.f42951c;
                c7826oi.m33063c(new C0432GV(f), "horizontal");
                c7826oi.m33063c(new C0432GV(f2), "vertical");
                return Ti2.f14964a;
            }
        }));
    }

    /* renamed from: J */
    public static InterfaceC11202h11 m2911J(InterfaceC11202h11 interfaceC11202h11, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = 0;
        }
        if ((i & 2) != 0) {
            f2 = 0;
        }
        return m2910I(interfaceC11202h11, f, f2);
    }

    /* renamed from: K */
    public static final InterfaceC11202h11 m2912K(InterfaceC11202h11 interfaceC11202h11, final float f, final float f2, final float f3, final float f4) {
        return interfaceC11202h11.then(new C12129mk1(f, f2, f3, f4, new Function1() { // from class: nk1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                C10537cx0 c10537cx0 = (C10537cx0) obj;
                c10537cx0.f42949a = "padding";
                C7826oi c7826oi = c10537cx0.f42951c;
                c7826oi.m33063c(new C0432GV(f), "start");
                c7826oi.m33063c(new C0432GV(f2), "top");
                c7826oi.m33063c(new C0432GV(f3), "end");
                c7826oi.m33063c(new C0432GV(f4), "bottom");
                return Ti2.f14964a;
            }
        }));
    }

    /* renamed from: L */
    public static InterfaceC11202h11 m2913L(InterfaceC11202h11 interfaceC11202h11, float f, float f2, float f3, float f4, int i) {
        if ((i & 1) != 0) {
            f = 0;
        }
        if ((i & 2) != 0) {
            f2 = 0;
        }
        if ((i & 4) != 0) {
            f3 = 0;
        }
        if ((i & 8) != 0) {
            f4 = 0;
        }
        return m2912K(interfaceC11202h11, f, f2, f3, f4);
    }

    /* renamed from: M */
    public static final void m2914M(float[] fArr, float[] fArr2, int i, float[] fArr3) {
        if (i == 0) {
            AbstractC13145sw0.m34490a("At least one point must be provided");
        }
        int i2 = 2 >= i ? i - 1 : 2;
        int i3 = i2 + 1;
        float[][] fArr4 = new float[i3][];
        for (int i4 = 0; i4 < i3; i4++) {
            fArr4[i4] = new float[i];
        }
        for (int i5 = 0; i5 < i; i5++) {
            fArr4[0][i5] = 1.0f;
            for (int i6 = 1; i6 < i3; i6++) {
                fArr4[i6][i5] = fArr4[i6 - 1][i5] * fArr[i5];
            }
        }
        float[][] fArr5 = new float[i3][];
        for (int i7 = 0; i7 < i3; i7++) {
            fArr5[i7] = new float[i];
        }
        float[][] fArr6 = new float[i3][];
        for (int i8 = 0; i8 < i3; i8++) {
            fArr6[i8] = new float[i3];
        }
        int i9 = 0;
        while (i9 < i3) {
            float[] fArr7 = fArr5[i9];
            float[] fArr8 = fArr4[i9];
            AbstractC10379bz0.m10865q(fArr8, "<this>");
            AbstractC10379bz0.m10865q(fArr7, FirebaseAnalytics.Param.DESTINATION);
            System.arraycopy(fArr8, 0, fArr7, 0, i);
            for (int i10 = 0; i10 < i9; i10++) {
                float[] fArr9 = fArr5[i10];
                float m2945t = m2945t(fArr7, fArr9);
                for (int i11 = 0; i11 < i; i11++) {
                    fArr7[i11] = fArr7[i11] - (fArr9[i11] * m2945t);
                }
            }
            float sqrt = (float) Math.sqrt(m2945t(fArr7, fArr7));
            if (sqrt < 1.0E-6f) {
                sqrt = 1.0E-6f;
            }
            float f = 1.0f / sqrt;
            for (int i12 = 0; i12 < i; i12++) {
                fArr7[i12] = fArr7[i12] * f;
            }
            float[] fArr10 = fArr6[i9];
            int i13 = 0;
            while (i13 < i3) {
                fArr10[i13] = i13 < i9 ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : m2945t(fArr7, fArr4[i13]);
                i13++;
            }
            i9++;
        }
        for (int i14 = i2; -1 < i14; i14--) {
            float m2945t2 = m2945t(fArr5[i14], fArr2);
            float[] fArr11 = fArr6[i14];
            int i15 = i14 + 1;
            if (i15 <= i2) {
                int i16 = i2;
                while (true) {
                    m2945t2 -= fArr11[i16] * fArr3[i16];
                    if (i16 != i15) {
                        i16--;
                    }
                }
            }
            fArr3[i14] = m2945t2 / fArr11[i14];
        }
    }

    /* renamed from: N */
    public static void m2915N(Spannable spannable, TextView textView) {
        AbstractC10379bz0.m10865q(spannable, "spannable");
        Object[] spans = spannable.getSpans(0, spannable.length(), H82.class);
        AbstractC10379bz0.m10864p(spans, "getSpans(...)");
        for (Object obj : spans) {
            H82 h82 = (H82) obj;
            C1631Ye c1631Ye = ((C11947le0) h82).f51687k;
            ((C1757aX) c1631Ye.f18707c).m9276a(EnumC1690ZW.f19323o);
            c1631Ye.f18709e = true;
            c1631Ye.m8650d();
            ((C11947le0) h82).f51683g = textView;
        }
    }

    /* renamed from: Q */
    public static int m2916Q(File file) {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new C7208f(file));
        } catch (Exception unused) {
        } catch (Throwable th) {
            th = th;
        }
        try {
            String readLine = bufferedReader.readLine();
            AbstractC10379bz0.m10864p(readLine, "readLine(...)");
            int parseInt = Integer.parseInt(AbstractC13814x12.m35628n1(readLine).toString());
            try {
                bufferedReader.close();
                return parseInt;
            } catch (Exception unused2) {
                return parseInt;
            }
        } catch (Exception unused3) {
            bufferedReader2 = bufferedReader;
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (Exception unused4) {
                }
            }
            return 0;
        } catch (Throwable th2) {
            th = th2;
            bufferedReader2 = bufferedReader;
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (Exception unused5) {
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0139  */
    /* renamed from: R */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final p000.C8500yQ m2917R(int r20, p000.C0983Ok r21) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.H02.m2917R(int, Ok):yQ");
    }

    /* renamed from: S */
    public static Executor m2918S(Executor executor, AbstractC8760Ca0 abstractC8760Ca0) {
        executor.getClass();
        return executor == EnumC1490WT.f16950a ? executor : new S11(executor, abstractC8760Ca0);
    }

    /* renamed from: T */
    public static void m2919T(File file, File file2) {
        file.getClass();
        file2.delete();
        if (file.renameTo(file2)) {
            return;
        }
        Throwable fileNotFoundException = !file2.exists() ? file.getParentFile().exists() ? !file.exists() ? new FileNotFoundException(file.getAbsolutePath()) : null : new FileUtils$ParentDirNotFoundException(file.getAbsolutePath()) : new FileUtils$FileDeleteException(file2.getAbsolutePath());
        FileUtils$RenameException fileUtils$RenameException = new FileUtils$RenameException("Unknown error renaming " + file.getAbsolutePath() + " to " + file2.getAbsolutePath());
        fileUtils$RenameException.initCause(fileNotFoundException);
        throw fileUtils$RenameException;
    }

    /* renamed from: U */
    public static final View m2920U(InterfaceC0620JQ interfaceC0620JQ) {
        if (!interfaceC0620JQ.getNode().isAttached()) {
            AbstractC13145sw0.m34491b("Cannot get View because the Modifier node is not currently attached.");
        }
        return (View) AbstractC13860xJ0.m35710a(IK1.m3494s0(interfaceC0620JQ));
    }

    /* renamed from: V */
    public static void m2921V(C12802qq1 c12802qq1, long j) {
        if (!(j >= 0)) {
            throw new IllegalArgumentException();
        }
        while (j > 0) {
            long skip = c12802qq1.skip(j);
            if (skip <= 0) {
                if (c12802qq1.read() == -1) {
                    return;
                } else {
                    skip = 1;
                }
            }
            j -= skip;
        }
    }

    /* renamed from: W */
    public static final C1653Yx m2922W(C8380wd c8380wd) {
        SpannableString spannableString;
        List list = c8380wd.f59824c;
        List list2 = C12994s00.f56619a;
        List list3 = list == null ? list2 : list;
        CharSequence charSequence = c8380wd.f59823b;
        if (!list3.isEmpty()) {
            SpannableString spannableString2 = new SpannableString(charSequence);
            C8363wM c8363wM = new C8363wM();
            c8363wM.f59671a = Parcel.obtain();
            if (list == null) {
                list = list2;
            }
            int size = list.size();
            int i = 0;
            SpannableString spannableString3 = spannableString2;
            while (i < size) {
                C8315vd c8315vd = (C8315vd) list.get(i);
                PX1 px1 = (PX1) c8315vd.f59219a;
                int i2 = c8315vd.f59220b;
                int i3 = c8315vd.f59221c;
                c8363wM.f59671a.recycle();
                c8363wM.f59671a = Parcel.obtain();
                D82 d82 = px1.f11631a;
                long j = px1.f11642l;
                long j2 = px1.f11638h;
                int i4 = i;
                long j3 = px1.f11632b;
                List list4 = list;
                int i5 = size;
                long mo1047b = d82.mo1047b();
                long j4 = C8604zz.f62154g;
                if (C8604zz.m36409c(mo1047b, j4)) {
                    spannableString = spannableString3;
                } else {
                    c8363wM.m35353c((byte) 1);
                    spannableString = spannableString3;
                    c8363wM.f59671a.writeLong(px1.f11631a.mo1047b());
                }
                long j5 = M92.f9203c;
                byte b = 2;
                if (!M92.m4647a(j3, j5)) {
                    c8363wM.m35353c((byte) 2);
                    c8363wM.m35355e(j3);
                }
                C12432oc0 c12432oc0 = px1.f11633c;
                if (c12432oc0 != null) {
                    c8363wM.m35353c((byte) 3);
                    c8363wM.f59671a.writeInt(c12432oc0.f54099a);
                }
                C11289hc0 c11289hc0 = px1.f11634d;
                if (c11289hc0 != null) {
                    int i6 = c11289hc0.f46402a;
                    c8363wM.m35353c((byte) 4);
                    c8363wM.m35353c((i6 != 0 && i6 == 1) ? (byte) 1 : (byte) 0);
                }
                C11452ic0 c11452ic0 = px1.f11635e;
                if (c11452ic0 != null) {
                    int i7 = c11452ic0.f47208a;
                    c8363wM.m35353c((byte) 5);
                    if (i7 != 0) {
                        if (i7 == 65535) {
                            b = 1;
                        } else if (i7 != 1) {
                            if (i7 == 2) {
                                b = 3;
                            }
                        }
                        c8363wM.m35353c(b);
                    }
                    b = 0;
                    c8363wM.m35353c(b);
                }
                String str = px1.f11637g;
                if (str != null) {
                    c8363wM.m35353c((byte) 6);
                    c8363wM.f59671a.writeString(str);
                }
                if (!M92.m4647a(j2, j5)) {
                    c8363wM.m35353c((byte) 7);
                    c8363wM.m35355e(j2);
                }
                C1377Um c1377Um = px1.f11639i;
                if (c1377Um != null) {
                    float f = c1377Um.f15713a;
                    c8363wM.m35353c((byte) 8);
                    c8363wM.m35354d(f);
                }
                E82 e82 = px1.f11640j;
                if (e82 != null) {
                    c8363wM.m35353c((byte) 9);
                    c8363wM.m35354d(e82.f3159a);
                    c8363wM.m35354d(e82.f3160b);
                }
                if (!C8604zz.m36409c(j, j4)) {
                    c8363wM.m35353c((byte) 10);
                    c8363wM.f59671a.writeLong(j);
                }
                C13506v72 c13506v72 = px1.f11643m;
                if (c13506v72 != null) {
                    c8363wM.m35353c((byte) 11);
                    c8363wM.f59671a.writeInt(c13506v72.f58858a);
                }
                C13064sS1 c13064sS1 = px1.f11644n;
                if (c13064sS1 != null) {
                    c8363wM.m35353c((byte) 12);
                    c8363wM.f59671a.writeLong(c13064sS1.f57002a);
                    long j6 = c13064sS1.f57003b;
                    c8363wM.m35354d(Float.intBitsToFloat((int) (j6 >> 32)));
                    c8363wM.m35354d(Float.intBitsToFloat((int) (j6 & 4294967295L)));
                    c8363wM.m35354d(c13064sS1.f57004c);
                }
                SpannableString spannableString4 = spannableString;
                spannableString4.setSpan(new Annotation("androidx.compose.text.SpanStyle", Base64.encodeToString(c8363wM.f59671a.marshall(), 0)), i2, i3, 33);
                i = i4 + 1;
                spannableString3 = spannableString4;
                list = list4;
                size = i5;
            }
            charSequence = spannableString3;
        }
        return new C1653Yx(ClipData.newPlainText("plain text", charSequence));
    }

    /* renamed from: X */
    public static final FH0 m2923X(C11507iu1 c11507iu1, C0983Ok c0983Ok) {
        FH0 fh0 = new FH0(0);
        int i = c11507iu1.f49621c;
        if ((c11507iu1.f49620b & 4) == 4) {
            EnumC11344hu1 enumC11344hu1 = c11507iu1.f49623e;
            if (enumC11344hu1 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            int ordinal = enumC11344hu1.ordinal();
            if (ordinal != 0 && ordinal != 1 && ordinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
        }
        QU1 qu1 = (QU1) c0983Ok.f11081b;
        int i2 = c11507iu1.f49620b;
        C8803Cu1 m6044d = (i2 & 8) == 8 ? c11507iu1.f49624f : (i2 & 16) == 16 ? qu1.m6044d(c11507iu1.f49625g) : null;
        if (m6044d != null) {
            m2925Z(m6044d, c0983Ok);
        }
        List<C11507iu1> list = c11507iu1.f49626h;
        AbstractC10379bz0.m10864p(list, "getAndArgumentList(...)");
        for (C11507iu1 c11507iu12 : list) {
            AbstractC10379bz0.m10862n(c11507iu12);
            fh0.f4129a.add(m2923X(c11507iu12, c0983Ok));
        }
        List<C11507iu1> list2 = c11507iu1.f49627i;
        AbstractC10379bz0.m10864p(list2, "getOrArgumentList(...)");
        for (C11507iu1 c11507iu13 : list2) {
            AbstractC10379bz0.m10862n(c11507iu13);
            fh0.f4130b.add(m2923X(c11507iu13, c0983Ok));
        }
        return fh0;
    }

    /* renamed from: Y */
    public static final OH0 m2924Y(C13140su1 c13140su1, C0983Ok c0983Ok) {
        AbstractC10379bz0.m10865q(c13140su1, "<this>");
        OH0 oh0 = new OH0(c13140su1.f57337d, (c13140su1.f57336c & 256) == 256 ? c13140su1.f57350q : m2950y(c13140su1.f57337d), (c13140su1.f57336c & 512) == 512 ? c13140su1.f57351r : m2950y(c13140su1.f57337d), ((InterfaceC12681q41) c0983Ok.f11080a).getString(c13140su1.f57339f));
        List list = c13140su1.f57342i;
        AbstractC10379bz0.m10864p(list, "getTypeParameterList(...)");
        C0983Ok m5356g = c0983Ok.m5356g(list);
        QU1 qu1 = (QU1) m5356g.f11081b;
        List<C9073Hu1> list2 = c13140su1.f57342i;
        AbstractC10379bz0.m10864p(list2, "getTypeParameterList(...)");
        for (C9073Hu1 c9073Hu1 : list2) {
            AbstractC10379bz0.m10862n(c9073Hu1);
            oh0.f10790d.add(m2927a0(c9073Hu1, m5356g));
        }
        C8803Cu1 m33338M = AbstractC12602pe0.m33338M(c13140su1, qu1);
        if (m33338M != null) {
            m2925Z(m33338M, m5356g);
        }
        Iterator it = AbstractC12602pe0.m33373l(c13140su1, qu1).iterator();
        while (it.hasNext()) {
            oh0.f10792f.add(m2925Z((C8803Cu1) it.next(), m5356g));
        }
        if ((c13140su1.f57336c & 128) == 128) {
            C9235Ku1 c9235Ku1 = c13140su1.f57349p;
            AbstractC10379bz0.m10864p(c9235Ku1, "getSetterValueParameter(...)");
            m2929b0(c9235Ku1, m5356g);
        }
        m2925Z(AbstractC12602pe0.m33345T(c13140su1, qu1), m5356g);
        List<Integer> list3 = c13140su1.f57352s;
        AbstractC10379bz0.m10864p(list3, "getVersionRequirementList(...)");
        for (Integer num : list3) {
            AbstractC10379bz0.m10862n(num);
            oh0.f10793g.add(m2917R(num.intValue(), m5356g));
        }
        Iterator it2 = ((List) m5356g.f11086g).iterator();
        while (it2.hasNext()) {
            ((C11563jD0) ((InterfaceC11036g01) it2.next())).getClass();
            InterfaceC12681q41 interfaceC12681q41 = (InterfaceC12681q41) m5356g.f11080a;
            KH0 kh0 = C12380oD0.f53869a;
            AbstractC10379bz0.m10865q(kh0, "type");
            List<C9611Rt1> list4 = c13140su1.f57354u;
            AbstractC10379bz0.m10864p(list4, "getAnnotationList(...)");
            for (C9611Rt1 c9611Rt1 : list4) {
                AbstractC10379bz0.m10862n(c9611Rt1);
                oh0.f10794h.add(IK1.m3487l0(c9611Rt1, interfaceC12681q41));
            }
            List<C9611Rt1> list5 = c13140su1.f57355v;
            AbstractC10379bz0.m10864p(list5, "getGetterAnnotationList(...)");
            ArrayList arrayList = oh0.f10788b.f11463b;
            for (C9611Rt1 c9611Rt12 : list5) {
                AbstractC10379bz0.m10862n(c9611Rt12);
                arrayList.add(IK1.m3487l0(c9611Rt12, interfaceC12681q41));
            }
            PH0 ph0 = oh0.f10789c;
            if (ph0 != null) {
                List<C9611Rt1> list6 = c13140su1.f57356w;
                AbstractC10379bz0.m10864p(list6, "getSetterAnnotationList(...)");
                ArrayList arrayList2 = ph0.f11463b;
                for (C9611Rt1 c9611Rt13 : list6) {
                    AbstractC10379bz0.m10862n(c9611Rt13);
                    arrayList2.add(IK1.m3487l0(c9611Rt13, interfaceC12681q41));
                }
            }
            List<C9611Rt1> list7 = c13140su1.f57357x;
            AbstractC10379bz0.m10864p(list7, "getExtensionReceiverAnnotationList(...)");
            for (C9611Rt1 c9611Rt14 : list7) {
                AbstractC10379bz0.m10862n(c9611Rt14);
                oh0.f10791e.add(IK1.m3487l0(c9611Rt14, interfaceC12681q41));
            }
            List<C9611Rt1> list8 = c13140su1.f57358y;
            AbstractC10379bz0.m10864p(list8, "getBackingFieldAnnotationList(...)");
            for (C9611Rt1 c9611Rt15 : list8) {
                AbstractC10379bz0.m10862n(c9611Rt15);
                oh0.f10795i.add(IK1.m3487l0(c9611Rt15, interfaceC12681q41));
            }
            List<C9611Rt1> list9 = c13140su1.f57359z;
            AbstractC10379bz0.m10864p(list9, "getDelegateFieldAnnotationList(...)");
            for (C9611Rt1 c9611Rt16 : list9) {
                AbstractC10379bz0.m10862n(c9611Rt16);
                oh0.f10796j.add(IK1.m3487l0(c9611Rt16, interfaceC12681q41));
            }
            X40 x40 = FD0.f4107a;
            C11237hD0 m2246b = FD0.m2246b(c13140su1, interfaceC12681q41, qu1, true);
            C9582Rf0 c9582Rf0 = ED0.f3236d;
            AbstractC10379bz0.m10864p(c9582Rf0, "propertySignature");
            C14010yD0 c14010yD0 = (C14010yD0) C90.m1060L(c13140su1, c9582Rf0);
            C13685wD0 c13685wD0 = null;
            C13685wD0 c13685wD02 = (c14010yD0 == null || !c14010yD0.m36050g()) ? null : c14010yD0.f60976e;
            C13685wD0 c13685wD03 = (c14010yD0 == null || (c14010yD0.f60973b & 8) != 8) ? null : c14010yD0.f60977f;
            Object m5308i = c13140su1.m5308i(ED0.f3237e);
            AbstractC10379bz0.m10864p(m5308i, "getExtension(...)");
            ((Number) m5308i).intValue();
            if (m2246b != null) {
                String str = m2246b.f46169f;
                String str2 = m2246b.f46170g;
                AbstractC10379bz0.m10865q(str, "name");
                AbstractC10379bz0.m10865q(str2, "descriptor");
            }
            if (c13685wD02 != null) {
                interfaceC12681q41.getString(c13685wD02.f59604c);
                interfaceC12681q41.getString(c13685wD02.f59605d);
            }
            if (c13685wD03 != null) {
                interfaceC12681q41.getString(c13685wD03.f59604c);
                interfaceC12681q41.getString(c13685wD03.f59605d);
            }
            C13685wD0 c13685wD04 = (c14010yD0 == null || (c14010yD0.f60973b & 2) != 2) ? null : c14010yD0.f60975d;
            if (c13685wD04 != null) {
                interfaceC12681q41.getString(c13685wD04.f59604c);
                interfaceC12681q41.getString(c13685wD04.f59605d);
            }
            if (c14010yD0 != null && (c14010yD0.f60973b & 16) == 16) {
                c13685wD0 = c14010yD0.f60978g;
            }
            if (c13685wD0 != null) {
                interfaceC12681q41.getString(c13685wD0.f59604c);
                interfaceC12681q41.getString(c13685wD0.f59605d);
            }
        }
        return oh0;
    }

    /* renamed from: Z */
    public static final RH0 m2925Z(C8803Cu1 c8803Cu1, C0983Ok c0983Ok) {
        AbstractC6490eM bh0;
        QU1 qu1 = (QU1) c0983Ok.f11081b;
        InterfaceC12681q41 interfaceC12681q41 = (InterfaceC12681q41) c0983Ok.f11080a;
        RH0 rh0 = new RH0((c8803Cu1.f2274e ? 1 : 0) + (c8803Cu1.f2286q << 1));
        if (c8803Cu1.m1415n()) {
            bh0 = new C14180zH0(IK1.m3478c0(interfaceC12681q41, c8803Cu1.f2278i));
        } else {
            int i = c8803Cu1.f2272c;
            if ((i & 128) == 128) {
                bh0 = new AH0(IK1.m3478c0(interfaceC12681q41, c8803Cu1.f2281l));
            } else if ((i & 32) == 32) {
                bh0 = new BH0(c8803Cu1.f2279j);
            } else {
                if ((i & 64) != 64) {
                    throw new InconsistentKotlinMetadataException("No classifier (class, type alias or type parameter) recorded for Type");
                }
                Integer m5353d = c0983Ok.m5353d(c8803Cu1.f2280k);
                if (m5353d == null) {
                    throw new InconsistentKotlinMetadataException("No type parameter id for ".concat(interfaceC12681q41.getString(c8803Cu1.f2280k)));
                }
                bh0 = new BH0(m5353d.intValue());
            }
        }
        rh0.f13013b = bh0;
        Iterator it = c8803Cu1.f2273d.iterator();
        while (true) {
            LH0 lh0 = null;
            XH0 xh0 = null;
            if (!it.hasNext()) {
                C8803Cu1 m33357d = AbstractC12602pe0.m33357d(c8803Cu1, qu1);
                rh0.f13015d = m33357d != null ? m2925Z(m33357d, c0983Ok) : null;
                C8803Cu1 m33335J = AbstractC12602pe0.m33335J(c8803Cu1, qu1);
                rh0.f13016e = m33335J != null ? m2925Z(m33335J, c0983Ok) : null;
                C8803Cu1 m33385x = AbstractC12602pe0.m33385x(c8803Cu1, qu1);
                if (m33385x != null) {
                    RH0 m2925Z = m2925Z(m33385x, c0983Ok);
                    String string = (c8803Cu1.f2272c & 2) == 2 ? interfaceC12681q41.getString(c8803Cu1.f2275f) : null;
                    LH0 lh02 = new LH0();
                    lh02.f8596a = m2925Z;
                    lh02.f8597b = string;
                    lh0 = lh02;
                }
                rh0.f13017f = lh0;
                Iterator it2 = ((List) c0983Ok.f11086g).iterator();
                while (it2.hasNext()) {
                    ((C11563jD0) ((InterfaceC11036g01) it2.next())).getClass();
                    KH0 kh0 = LD0.f8521c;
                    AbstractC10379bz0.m10865q(kh0, "type");
                    LD0 ld0 = (LD0) ((TH0) Y51.m8410Q(rh0.f13018g, kh0));
                    Object m5308i = c8803Cu1.m5308i(ED0.f3239g);
                    AbstractC10379bz0.m10864p(m5308i, "getExtension(...)");
                    ld0.f8522a = ((Boolean) m5308i).booleanValue();
                    for (C9611Rt1 c9611Rt1 : (List) c8803Cu1.m5308i(ED0.f3238f)) {
                        ArrayList arrayList = ld0.f8523b;
                        AbstractC10379bz0.m10862n(c9611Rt1);
                        arrayList.add(IK1.m3487l0(c9611Rt1, interfaceC12681q41));
                    }
                }
                return rh0;
            }
            C8695Au1 c8695Au1 = (C8695Au1) it.next();
            EnumC14279zu1 enumC14279zu1 = c8695Au1.f647c;
            if (enumC14279zu1 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            int ordinal = enumC14279zu1.ordinal();
            if (ordinal == 0) {
                xh0 = XH0.f17545b;
            } else if (ordinal == 1) {
                xh0 = XH0.f17546c;
            } else if (ordinal == 2) {
                xh0 = XH0.f17544a;
            } else if (ordinal != 3) {
                throw new NoWhenBranchMatchedException();
            }
            ArrayList arrayList2 = rh0.f13014c;
            if (xh0 != null) {
                C8803Cu1 m33349Y = AbstractC12602pe0.m33349Y(c8695Au1, qu1);
                if (m33349Y == null) {
                    throw new InconsistentKotlinMetadataException("No type argument for non-STAR projection in Type");
                }
                arrayList2.add(new VH0(xh0, m2925Z(m33349Y, c0983Ok)));
            } else {
                arrayList2.add(VH0.f16180c);
            }
        }
    }

    /* renamed from: a */
    public static final void m2926a(final String str, final int i, final int i2, final int i3, final Function1 function1, final InterfaceC13254te0 interfaceC13254te0, InterfaceC1537XB interfaceC1537XB, final int i4) {
        C6548fC c6548fC;
        AbstractC10379bz0.m10865q(str, C5126m4.i.f35925G0);
        AbstractC10379bz0.m10865q(function1, "onValueChange");
        AbstractC10379bz0.m10865q(interfaceC13254te0, "onBackClick");
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        c6548fC2.m29340a0(286429373);
        int i5 = i4 | (c6548fC2.m29349f(str) ? 4 : 2) | (c6548fC2.m29345d(i) ? 32 : 16) | (c6548fC2.m29353h(function1) ? 16384 : 8192) | (c6548fC2.m29353h(interfaceC13254te0) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE);
        if (c6548fC2.m29327O(i5 & 1, (i5 & 74899) != 74898)) {
            C10713e11 c10713e11 = C10713e11.f43760a;
            InterfaceC11202h11 m9437p = AbstractC1783b.m9437p(c10713e11, 258);
            InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, C14046yV0.f61191b);
            int hashCode = Long.hashCode(c6548fC2.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC2, m9437p);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            c6548fC2.m29344c0();
            if (c6548fC2.f44762S) {
                c6548fC2.m29359k(c1081qc);
            } else {
                c6548fC2.m29364m0();
            }
            C0039Ab c0039Ab = C1276TB.f14537f;
            C90.m1074Z(c6548fC2, m10735d, c0039Ab);
            C0039Ab c0039Ab2 = C1276TB.f14536e;
            C90.m1074Z(c6548fC2, m29361l, c0039Ab2);
            Integer valueOf = Integer.valueOf(hashCode);
            C0039Ab c0039Ab3 = C1276TB.f14538g;
            C90.m1064P(c6548fC2, valueOf, c0039Ab3);
            C6734i3 c6734i3 = C1276TB.f14539h;
            C90.m1070V(c6548fC2, c6734i3);
            C0039Ab c0039Ab4 = C1276TB.f14535d;
            C90.m1074Z(c6548fC2, m34941E, c0039Ab4);
            float f = 12;
            InterfaceC11202h11 m2911J = m2911J(AbstractC9028Gz0.m2901z(AbstractC1783b.m9425d(c10713e11, 1.0f), AbstractC14007yB2.m36029f(2149523231L), TJ1.m6991a(f)), f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2);
            C11578jK1 m30281a = AbstractC11415iK1.m30281a(AbstractC0785Lh.m4472g(f), C14046yV0.f61201l, c6548fC2, 54);
            int hashCode2 = Long.hashCode(c6548fC2.f44763T);
            InterfaceC13119sn1 m29361l2 = c6548fC2.m29361l();
            InterfaceC11202h11 m34941E2 = AbstractC13426uh0.m34941E(c6548fC2, m2911J);
            c6548fC2.m29344c0();
            if (c6548fC2.f44762S) {
                c6548fC2.m29359k(c1081qc);
            } else {
                c6548fC2.m29364m0();
            }
            C90.m1074Z(c6548fC2, m30281a, c0039Ab);
            C90.m1074Z(c6548fC2, m29361l2, c0039Ab2);
            AbstractC8323vk.m35207r(hashCode2, c6548fC2, c0039Ab3, c6548fC2, c6734i3);
            C90.m1074Z(c6548fC2, m34941E2, c0039Ab4);
            long j = C8604zz.f62150c;
            Typeface create = Typeface.create("Ubuntu-Regular", 0);
            AbstractC10379bz0.m10864p(create, "create(...)");
            V82.m7584b(str, AbstractC13019s81.m34117r(c10713e11, false, null, null, interfaceC13254te0, 15), j, AbstractC14007yB2.m36001E(12), new C10284bQ0(new K71(create, 4)), 0L, null, null, 0L, 0, false, 0, 0, null, c6548fC2, (i5 & 14) | 3456, 0, 130992);
            if (1.0f <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                AbstractC12819qw0.m33730a("invalid weight; must be greater than zero");
            }
            AbstractC13426uh0.m34961b(i, function1, i2, i3, new C10762eK0(1.0f, true), c6548fC2, ((i5 >> 3) & 14) | ((i5 >> 9) & 112) | 3456);
            String m35198i = AbstractC8323vk.m35198i(i, "%");
            Typeface create2 = Typeface.create("Ubuntu-Regular", 1);
            AbstractC10379bz0.m10864p(create2, "create(...)");
            V82.m7584b(m35198i, null, j, AbstractC14007yB2.m36001E(14), new C10284bQ0(new K71(create2, 4)), 0L, null, null, 0L, 0, false, 0, 0, null, c6548fC2, 3456, 0, 130994);
            c6548fC = c6548fC2;
            c6548fC.m29367p(true);
            c6548fC.m29367p(true);
        } else {
            c6548fC = c6548fC2;
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new Function2(str, i, i2, i3, function1, interfaceC13254te0, i4) { // from class: Wi1

                /* renamed from: a */
                public final /* synthetic */ String f17146a;

                /* renamed from: b */
                public final /* synthetic */ int f17147b;

                /* renamed from: c */
                public final /* synthetic */ int f17148c;

                /* renamed from: d */
                public final /* synthetic */ int f17149d;

                /* renamed from: e */
                public final /* synthetic */ Function1 f17150e;

                /* renamed from: f */
                public final /* synthetic */ InterfaceC13254te0 f17151f;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m1345r0 = Cg2.m1345r0(3457);
                    H02.m2926a(this.f17146a, this.f17147b, this.f17148c, this.f17149d, this.f17150e, this.f17151f, (InterfaceC1537XB) obj, m1345r0);
                    return Ti2.f14964a;
                }
            };
        }
    }

    /* renamed from: a0 */
    public static final C9568Qz0 m2927a0(C9073Hu1 c9073Hu1, C0983Ok c0983Ok) {
        InterfaceC12681q41 interfaceC12681q41 = (InterfaceC12681q41) c0983Ok.f11080a;
        EnumC9019Gu1 enumC9019Gu1 = c9073Hu1.f6074g;
        if (enumC9019Gu1 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        int ordinal = enumC9019Gu1.ordinal();
        if (ordinal == 0) {
            XH0 xh0 = XH0.f17545b;
        } else if (ordinal == 1) {
            XH0 xh02 = XH0.f17546c;
        } else {
            if (ordinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            XH0 xh03 = XH0.f17544a;
        }
        boolean z = c9073Hu1.f6073f;
        AbstractC10379bz0.m10865q(interfaceC12681q41.getString(c9073Hu1.f6072e), "name");
        C9568Qz0 c9568Qz0 = new C9568Qz0();
        c9568Qz0.f12837a = new ArrayList(1);
        InterfaceC11036g01.f45334a.getClass();
        List m29273a = C10873f01.m29273a();
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m29273a, 10));
        Iterator it = m29273a.iterator();
        while (it.hasNext()) {
            ((C11563jD0) ((InterfaceC11036g01) it.next())).getClass();
            arrayList.add(new MD0());
        }
        c9568Qz0.f12838b = arrayList;
        List m33360e0 = AbstractC12602pe0.m33360e0(c9073Hu1, (QU1) c0983Ok.f11081b);
        ArrayList arrayList2 = (ArrayList) c9568Qz0.f12837a;
        Iterator it2 = m33360e0.iterator();
        while (it2.hasNext()) {
            arrayList2.add(m2925Z((C8803Cu1) it2.next(), c0983Ok));
        }
        Iterator it3 = ((List) c0983Ok.f11086g).iterator();
        while (it3.hasNext()) {
            ((C11563jD0) ((InterfaceC11036g01) it3.next())).getClass();
            KH0 kh0 = MD0.f9234b;
            AbstractC10379bz0.m10865q(kh0, "type");
            MD0 md0 = (MD0) ((UH0) Y51.m8410Q((ArrayList) c9568Qz0.f12838b, kh0));
            for (C9611Rt1 c9611Rt1 : (List) c9073Hu1.m5308i(ED0.f3240h)) {
                ArrayList arrayList3 = md0.f9235a;
                AbstractC10379bz0.m10862n(c9611Rt1);
                arrayList3.add(IK1.m3487l0(c9611Rt1, interfaceC12681q41));
            }
        }
        return c9568Qz0;
    }

    /* renamed from: b */
    public static C13273tk1 m2928b(float f, int i) {
        float f2 = 0;
        if ((i & 2) != 0) {
            f = 0;
        }
        return new C13273tk1(f2, f, f2, f);
    }

    /* renamed from: b0 */
    public static final WH0 m2929b0(C9235Ku1 c9235Ku1, C0983Ok c0983Ok) {
        int i = c9235Ku1.f8265d;
        int i2 = c9235Ku1.f8266e;
        InterfaceC12681q41 interfaceC12681q41 = (InterfaceC12681q41) c0983Ok.f11080a;
        WH0 wh0 = new WH0(i, interfaceC12681q41.getString(i2));
        QU1 qu1 = (QU1) c0983Ok.f11081b;
        m2925Z(AbstractC12602pe0.m33350Z(c9235Ku1, qu1), c0983Ok);
        C8803Cu1 m33370j0 = AbstractC12602pe0.m33370j0(c9235Ku1, qu1);
        if (m33370j0 != null) {
            m2925Z(m33370j0, c0983Ok);
        }
        if ((c9235Ku1.f8264c & 64) == 64) {
            C9449Ot1 c9449Ot1 = c9235Ku1.f8272k;
            AbstractC10379bz0.m10864p(c9449Ot1, "getAnnotationParameterDefaultValue(...)");
            IK1.m3488m0(c9449Ot1, interfaceC12681q41);
        }
        Iterator it = ((List) c0983Ok.f11086g).iterator();
        while (it.hasNext()) {
            ((C11563jD0) ((InterfaceC11036g01) it.next())).getClass();
            List<C9611Rt1> list = c9235Ku1.f8271j;
            AbstractC10379bz0.m10864p(list, "getAnnotationList(...)");
            for (C9611Rt1 c9611Rt1 : list) {
                AbstractC10379bz0.m10862n(c9611Rt1);
                wh0.f16833b.add(IK1.m3487l0(c9611Rt1, interfaceC12681q41));
            }
        }
        return wh0;
    }

    /* renamed from: c */
    public static final C13273tk1 m2930c(float f, float f2, float f3, float f4) {
        return new C13273tk1(f, f2, f3, f4);
    }

    /* renamed from: c0 */
    public static final long m2931c0(long j) {
        return (Float.floatToRawIntBits((int) (j & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (j >> 32)) << 32);
    }

    /* renamed from: d */
    public static C13273tk1 m2932d(float f, float f2, float f3, float f4, int i) {
        if ((i & 1) != 0) {
            f = 0;
        }
        if ((i & 2) != 0) {
            f2 = 0;
        }
        if ((i & 4) != 0) {
            f3 = 0;
        }
        if ((i & 8) != 0) {
            f4 = 0;
        }
        return new C13273tk1(f, f2, f3, f4);
    }

    /* renamed from: e */
    public static final C1760aa m2933e() {
        return new C1760aa(new Paint(7));
    }

    /* renamed from: f */
    public static final void m2934f(CY1 cy1, C9765Up1 c9765Up1, long j) {
        C8170tQ c8170tQ = (C8170tQ) cy1.f2029a;
        c8170tQ.getClass();
        C13769wm2 c13769wm2 = (C13769wm2) c8170tQ.f57689c;
        C13769wm2 c13769wm22 = (C13769wm2) c8170tQ.f57688b;
        boolean m33279g = AbstractC12586pY0.m33279g(c9765Up1);
        long j2 = c9765Up1.f15745b;
        if (m33279g) {
            AbstractC7626li.m32298q0(0, r6.length, null, c13769wm22.f59959d);
            c13769wm22.f59960e = 0;
            AbstractC7626li.m32298q0(0, r6.length, null, c13769wm2.f59959d);
            c13769wm2.f59960e = 0;
            c8170tQ.f57687a = 0L;
        }
        if (!AbstractC12586pY0.m33281i(c9765Up1)) {
            List list = c9765Up1.f15754k;
            if (list == null) {
                list = C12994s00.f56619a;
            }
            int i = 0;
            for (int size = list.size(); i < size; size = size) {
                C11150gk0 c11150gk0 = (C11150gk0) list.get(i);
                c8170tQ.m34644a(c11150gk0.f45792a, C13089sd1.m34282g(c11150gk0.f45794c, j));
                i++;
            }
            c8170tQ.m34644a(j2, C13089sd1.m34282g(c9765Up1.f15755l, j));
        }
        if (AbstractC12586pY0.m33281i(c9765Up1) && j2 - c8170tQ.f57687a > 40) {
            AbstractC7626li.m32298q0(0, r0.length, null, c13769wm22.f59959d);
            c13769wm22.f59960e = 0;
            AbstractC7626li.m32298q0(0, r2.length, null, c13769wm2.f59959d);
            c13769wm2.f59960e = 0;
            c8170tQ.f57687a = 0L;
        }
        c8170tQ.f57687a = j2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0011, code lost:
    
        if (r5 == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0015, code lost:
    
        return r2 - r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0026 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0027  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int m2935g(int r2, int r3, int r4, boolean r5) {
        /*
            r0 = 0
            if (r3 < r4) goto L8
            if (r5 == 0) goto L6
            return r0
        L6:
            int r4 = r4 - r3
            return r4
        L8:
            if (r5 != 0) goto Ld
            if (r3 > r2) goto L16
            goto L11
        Ld:
            int r1 = r4 - r3
            if (r1 <= r2) goto L16
        L11:
            if (r5 == 0) goto L14
            goto L21
        L14:
            int r2 = r2 - r3
            return r2
        L16:
            if (r5 == 0) goto L1b
            if (r3 > r2) goto L24
            goto L1f
        L1b:
            int r1 = r4 - r3
            if (r1 <= r2) goto L24
        L1f:
            if (r5 != 0) goto L22
        L21:
            return r2
        L22:
            int r2 = r2 - r3
            return r2
        L24:
            if (r5 != 0) goto L27
            return r0
        L27:
            int r4 = r4 - r3
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.H02.m2935g(int, int, int, boolean):int");
    }

    /* renamed from: h */
    public static InterfaceC10978fh0 m2936h(InterfaceC10978fh0 interfaceC10978fh0, C0171Ca c0171Ca) {
        return interfaceC10978fh0.mo28858b(new C0377Fl(c0171Ca));
    }

    /* renamed from: i */
    public static final float m2937i(InterfaceC12947rk1 interfaceC12947rk1, EnumC10270bJ0 enumC10270bJ0) {
        return enumC10270bJ0 == EnumC10270bJ0.f21742a ? ((C13273tk1) interfaceC12947rk1).m34738b(enumC10270bJ0) : ((C13273tk1) interfaceC12947rk1).m34737a(enumC10270bJ0);
    }

    /* renamed from: j */
    public static final float m2938j(InterfaceC12947rk1 interfaceC12947rk1, EnumC10270bJ0 enumC10270bJ0) {
        return enumC10270bJ0 == EnumC10270bJ0.f21742a ? ((C13273tk1) interfaceC12947rk1).m34737a(enumC10270bJ0) : ((C13273tk1) interfaceC12947rk1).m34738b(enumC10270bJ0);
    }

    /* renamed from: n */
    public static void m2939n(boolean z, String str) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }

    /* renamed from: o */
    public static void m2940o(Object obj) {
        m2941p(obj, "Argument must not be null");
    }

    /* renamed from: p */
    public static void m2941p(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* renamed from: q */
    public static C10012Ze0 m2942q(C9634Se0 c9634Se0, boolean z) {
        String lowerCase;
        AbstractC10379bz0.m10865q(c9634Se0, "functionClass");
        List list = c9634Se0.f14043k;
        C10012Ze0 c10012Ze0 = new C10012Ze0(c9634Se0, null, 1, z);
        C11251hK0 mo4961s0 = c9634Se0.mo4961s0();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Eg2) obj).mo1944s() != Rl2.f13334d) {
                break;
            }
            arrayList.add(obj);
        }
        C7755ni m34830z1 = AbstractC8207tz.m34830z1(arrayList);
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(m34830z1, 10));
        Iterator it = m34830z1.iterator();
        while (true) {
            C0363FX c0363fx = (C0363FX) it;
            if (!c0363fx.f4295b.hasNext()) {
                KU1 mo2810h = ((Eg2) AbstractC8207tz.m34804Z0(list)).mo2810h();
                N01 n01 = N01.f9828e;
                C0621JR c0621jr = AbstractC0696KR.f7910e;
                C12994s00 c12994s00 = C12994s00.f56619a;
                c10012Ze0.mo187M0(null, mo4961s0, c12994s00, c12994s00, arrayList2, mo2810h, n01, c0621jr);
                C10012Ze0 c10012Ze02 = c10012Ze0;
                c10012Ze02.f18734x = true;
                return c10012Ze02;
            }
            C9018Gu0 c9018Gu0 = (C9018Gu0) c0363fx.next();
            int i = c9018Gu0.f5343a;
            Eg2 eg2 = (Eg2) c9018Gu0.f5344b;
            String m32911b = eg2.getName().m32911b();
            AbstractC10379bz0.m10864p(m32911b, "asString(...)");
            if (m32911b.equals(RequestConfiguration.MAX_AD_CONTENT_RATING_T)) {
                lowerCase = C3415H2.f28555p;
            } else if (m32911b.equals("E")) {
                lowerCase = "receiver";
            } else {
                lowerCase = m32911b.toLowerCase(Locale.ROOT);
                AbstractC10379bz0.m10864p(lowerCase, "toLowerCase(...)");
            }
            C10012Ze0 c10012Ze03 = c10012Ze0;
            C1305Td c1305Td = W81.f16751c;
            C12352o41 m32908e = C12352o41.m32908e(lowerCase);
            KU1 mo2810h2 = eg2.mo2810h();
            AbstractC10379bz0.m10864p(mo2810h2, "getDefaultType(...)");
            arrayList2.add(new Ml2(c10012Ze03, null, i, c1305Td, m32908e, mo2810h2, false, false, false, null, IX1.f6443j9));
            c10012Ze0 = c10012Ze03;
        }
    }

    /* renamed from: r */
    public static InterfaceC10139aZ0 m2943r(String str, Collection collection) {
        AbstractC10379bz0.m10865q(str, "message");
        AbstractC10379bz0.m10865q(collection, "types");
        Collection collection2 = collection;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(collection2, 10));
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            arrayList.add(((AbstractC13206tI0) it.next()).mo367y());
        }
        C13887xW1 m36009M = AbstractC14007yB2.m36009M(arrayList);
        int i = m36009M.f60421a;
        InterfaceC10139aZ0 c6725hv = i != 0 ? i != 1 ? new C6725hv(str, (InterfaceC10139aZ0[]) m36009M.toArray(new InterfaceC10139aZ0[0])) : (InterfaceC10139aZ0) m36009M.get(0) : ZY0.f19402b;
        return m36009M.f60421a <= 1 ? c6725hv : new DM0(c6725hv);
    }

    /* renamed from: s */
    public static AbstractC12305no2 m2944s(Class cls) {
        AbstractC10379bz0.m10865q(cls, "modelClass");
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            if (!Modifier.isPublic(declaredConstructor.getModifiers())) {
                throw new RuntimeException(AbstractC9327Mm1.m4809p(cls, "Cannot create an instance of "));
            }
            try {
                Object newInstance = declaredConstructor.newInstance(null);
                AbstractC10379bz0.m10862n(newInstance);
                return (AbstractC12305no2) newInstance;
            } catch (IllegalAccessException e) {
                throw new RuntimeException(AbstractC9327Mm1.m4809p(cls, "Cannot create an instance of "), e);
            } catch (InstantiationException e2) {
                throw new RuntimeException(AbstractC9327Mm1.m4809p(cls, "Cannot create an instance of "), e2);
            }
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException(AbstractC9327Mm1.m4809p(cls, "Cannot create an instance of "), e3);
        }
    }

    /* renamed from: t */
    public static final float m2945t(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        for (int i = 0; i < length; i++) {
            f += fArr[i] * fArr2[i];
        }
        return f;
    }

    /* renamed from: u */
    public static /* synthetic */ void m2946u(InterfaceC9976Yn0 interfaceC9976Yn0, AbstractC9637Sf1 abstractC9637Sf1) {
        ((C9799Vf1) interfaceC9976Yn0).m7713e(abstractC9637Sf1, false);
    }

    /* renamed from: v */
    public static synchronized void m2947v() {
        synchronized (H02.class) {
            if (!f5426a) {
                AbstractC10075a61.m9192o0("static-webp");
                f5426a = true;
            }
        }
    }

    /* renamed from: w */
    public static final int m2948w(EL0 el0, Object obj, int i) {
        int mo1855d;
        return (obj == null || el0.mo1852a() == 0 || (i < el0.mo1852a() && obj.equals(el0.mo1856e(i))) || (mo1855d = el0.mo1855d(obj)) == -1) ? i : mo1855d;
    }

    /* renamed from: x */
    public static final long m2949x(long j) {
        return (((j << 32) >> 33) & 4294967295L) | ((j >> 33) << 32);
    }

    /* renamed from: y */
    public static final int m2950y(int i) {
        return T80.m6941b(T80.f14467c.mo5911d(i).booleanValue(), (EnumC9559Qu1) T80.f14468d.mo5911d(i), (EnumC12159mu1) T80.f14469e.mo5911d(i));
    }

    /* renamed from: z */
    public static final C11240hE1 m2951z(ViewGroup viewGroup, View view) {
        if (view.getParent() == null) {
            return null;
        }
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        try {
            viewGroup.offsetDescendantRectToMyCoords(view, rect);
            return new C11240hE1(rect.left, rect.top, view.getWidth(), view.getHeight());
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: O */
    public abstract void mo2952O(C1590Y0 c1590y0, C1590Y0 c1590y02);

    /* renamed from: P */
    public abstract void mo2953P(C1590Y0 c1590y0, Thread thread);

    /* renamed from: k */
    public abstract boolean mo2954k(AbstractC1724a1 abstractC1724a1, C0593J0 c0593j0, C0593J0 c0593j02);

    /* renamed from: l */
    public abstract boolean mo2955l(AbstractC1724a1 abstractC1724a1, Object obj, Object obj2);

    /* renamed from: m */
    public abstract boolean mo2956m(AbstractC1724a1 abstractC1724a1, C1590Y0 c1590y0, C1590Y0 c1590y02);
}
