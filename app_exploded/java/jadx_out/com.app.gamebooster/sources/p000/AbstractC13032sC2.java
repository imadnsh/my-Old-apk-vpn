package p000;

import android.adservices.topics.EncryptedTopic;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.Topic;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.icu.text.DecimalFormatSymbols;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StrictMode;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.SparseArray;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.work.impl.WorkDatabase;
import com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl;
import com.ironsource.C5115lf;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.core.AbstractC6925S;
import io.sentry.config.AbstractC7152a;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: sC2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC13032sC2 {

    /* renamed from: a */
    public static C13029sB2 f56797a;

    /* renamed from: b */
    public static final C7894pV f56798b = new C7894pV("CLOSED", 2);

    /* renamed from: c */
    public static final C9514Pz0 f56799c = new C9514Pz0();

    /* renamed from: d */
    public static final C9460Oz0 f56800d = new C9460Oz0();

    /* renamed from: e */
    public static final SB0 f56801e = new SB0(21);

    /* renamed from: f */
    public static final C0079BB f56802f = new C0079BB(2);

    /* renamed from: g */
    public static boolean f56803g;

    /* renamed from: h */
    public static AnimatedFactoryV2Impl f56804h;

    /* renamed from: i */
    public static boolean f56805i;

    /* renamed from: j */
    public static Method f56806j;

    /* renamed from: k */
    public static boolean f56807k;

    /* renamed from: l */
    public static Field f56808l;

    /* renamed from: A */
    public static final int m34147A(InterfaceC0059At interfaceC0059At) {
        AbstractC10379bz0.m10865q(interfaceC0059At, "<this>");
        return interfaceC0059At.mo348a().size();
    }

    /* renamed from: B */
    public static final double m34148B(float f) {
        return f / Resources.getSystem().getDisplayMetrics().density;
    }

    /* renamed from: C */
    public static Object m34149C(Iterable iterable) {
        Object next;
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                throw new NoSuchElementException();
            }
            return AbstractC8323vk.m35197h(1, list);
        }
        Iterator it = iterable.iterator();
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    /* renamed from: D */
    public static File m34150D(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        for (int i = 0; i < 100; i++) {
            File file = new File(cacheDir, str + i);
            if (file.createNewFile()) {
                return file;
            }
        }
        return null;
    }

    /* renamed from: E */
    public static C9011Gq1 m34151E(C1634Yf c1634Yf) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return new C9011Gq1(AbstractC7595lF.m32178n(c1634Yf));
        }
        TextPaint textPaint = new TextPaint(c1634Yf.getPaint());
        TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        int breakStrategy = c1634Yf.getBreakStrategy();
        int hyphenationFrequency = c1634Yf.getHyphenationFrequency();
        if (c1634Yf.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else {
            if (i < 28 || (c1634Yf.getInputType() & 15) != 3) {
                boolean z = c1634Yf.getLayoutDirection() == 1;
                switch (c1634Yf.getTextDirection()) {
                    case 2:
                        textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                        break;
                    case 3:
                        textDirectionHeuristic = TextDirectionHeuristics.LTR;
                        break;
                    case 4:
                        textDirectionHeuristic = TextDirectionHeuristics.RTL;
                        break;
                    case 5:
                        textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                        break;
                    case 6:
                        break;
                    case 7:
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                        break;
                    default:
                        if (z) {
                            textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                            break;
                        }
                        break;
                }
            } else {
                byte directionality = Character.getDirectionality(AbstractC7595lF.m32169e(DecimalFormatSymbols.getInstance(c1634Yf.getTextLocale()))[0].codePointAt(0));
                textDirectionHeuristic = (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
            }
        }
        return new C9011Gq1(textPaint, textDirectionHeuristic, breakStrategy, hyphenationFrequency);
    }

    /* renamed from: F */
    public static final float[] m34152F(float[] fArr) {
        float f = fArr[0];
        float f2 = fArr[3];
        float f3 = fArr[6];
        float f4 = fArr[1];
        float f5 = fArr[4];
        float f6 = fArr[7];
        float f7 = fArr[2];
        float f8 = fArr[5];
        float f9 = fArr[8];
        float f10 = (f5 * f9) - (f6 * f8);
        float f11 = (f6 * f7) - (f4 * f9);
        float f12 = (f4 * f8) - (f5 * f7);
        float f13 = (f3 * f12) + (f2 * f11) + (f * f10);
        float[] fArr2 = new float[fArr.length];
        fArr2[0] = f10 / f13;
        fArr2[1] = f11 / f13;
        fArr2[2] = f12 / f13;
        fArr2[3] = ((f3 * f8) - (f2 * f9)) / f13;
        fArr2[4] = ((f9 * f) - (f3 * f7)) / f13;
        fArr2[5] = ((f7 * f2) - (f8 * f)) / f13;
        fArr2[6] = ((f2 * f6) - (f3 * f5)) / f13;
        fArr2[7] = ((f3 * f4) - (f6 * f)) / f13;
        fArr2[8] = ((f * f5) - (f2 * f4)) / f13;
        return fArr2;
    }

    /* renamed from: G */
    public static final boolean m34153G(AbstractC9917Xk1 abstractC9917Xk1, float f) {
        abstractC9917Xk1.m8257l().getClass();
        return !(((abstractC9917Xk1.m8262q() ? -f : m34196t(abstractC9917Xk1)) > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 1 : ((abstractC9917Xk1.m8262q() ? -f : m34196t(abstractC9917Xk1)) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 0 : -1)) > 0);
    }

    /* renamed from: H */
    public static InterfaceC0481HG m34154H(InterfaceC0344FG interfaceC0344FG, InterfaceC0409GG interfaceC0409GG) {
        AbstractC10379bz0.m10865q(interfaceC0409GG, "key");
        return AbstractC10379bz0.m10859k(interfaceC0344FG.getKey(), interfaceC0409GG) ? C12505p00.f54523a : interfaceC0344FG;
    }

    /* renamed from: I */
    public static MappedByteBuffer m34155I(Context context, Uri uri) {
        ParcelFileDescriptor openFileDescriptor;
        try {
            openFileDescriptor = context.getContentResolver().openFileDescriptor(uri, AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ, null);
        } catch (IOException unused) {
        }
        if (openFileDescriptor == null) {
            if (openFileDescriptor != null) {
                openFileDescriptor.close();
                return null;
            }
            return null;
        }
        try {
            FileDescriptor fileDescriptor = openFileDescriptor.getFileDescriptor();
            FileInputStream m31038h = AbstractC7152a.m31038h(new FileInputStream(fileDescriptor), fileDescriptor);
            try {
                FileChannel channel = m31038h.getChannel();
                MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                m31038h.close();
                openFileDescriptor.close();
                return map;
            } finally {
            }
        } finally {
        }
    }

    /* renamed from: J */
    public static final float[] m34156J(float[] fArr, float[] fArr2) {
        float[] fArr3 = new float[9];
        if (fArr.length < 9 || fArr2.length < 9) {
            return fArr3;
        }
        float f = fArr[0] * fArr2[0];
        float f2 = fArr[3];
        float f3 = fArr2[1];
        float f4 = fArr[6];
        float f5 = fArr2[2];
        fArr3[0] = (f4 * f5) + (f2 * f3) + f;
        float f6 = fArr[1];
        float f7 = fArr2[0];
        float f8 = fArr[4];
        float f9 = fArr[7];
        float f10 = f9 * f5;
        fArr3[1] = f10 + (f3 * f8) + (f6 * f7);
        float f11 = fArr[2] * f7;
        float f12 = fArr[5];
        float f13 = (fArr2[1] * f12) + f11;
        float f14 = fArr[8];
        fArr3[2] = (f5 * f14) + f13;
        float f15 = fArr[0];
        float f16 = fArr2[3] * f15;
        float f17 = fArr2[4];
        float f18 = (f2 * f17) + f16;
        float f19 = fArr2[5];
        fArr3[3] = (f4 * f19) + f18;
        float f20 = fArr[1];
        float f21 = fArr2[3];
        float f22 = f8 * f17;
        fArr3[4] = (f9 * f19) + f22 + (f20 * f21);
        float f23 = fArr[2];
        float f24 = f19 * f14;
        fArr3[5] = f24 + (f12 * fArr2[4]) + (f21 * f23);
        float f25 = f15 * fArr2[6];
        float f26 = fArr[3];
        float f27 = fArr2[7];
        float f28 = (f26 * f27) + f25;
        float f29 = fArr2[8];
        fArr3[6] = (f4 * f29) + f28;
        float f30 = fArr2[6];
        float f31 = f9 * f29;
        fArr3[7] = f31 + (fArr[4] * f27) + (f20 * f30);
        float f32 = f14 * f29;
        fArr3[8] = f32 + (fArr[5] * fArr2[7]) + (f23 * f30);
        return fArr3;
    }

    /* renamed from: K */
    public static final float[] m34157K(float[] fArr, float[] fArr2) {
        if (fArr.length < 9 || fArr2.length < 3) {
            return fArr2;
        }
        float f = fArr2[0];
        float f2 = fArr2[1];
        float f3 = fArr2[2];
        fArr2[0] = (fArr[6] * f3) + (fArr[3] * f2) + (fArr[0] * f);
        fArr2[1] = (fArr[7] * f3) + (fArr[4] * f2) + (fArr[1] * f);
        fArr2[2] = (fArr[8] * f3) + (fArr[5] * f2) + (fArr[2] * f);
        return fArr2;
    }

    /* renamed from: L */
    public static InterfaceC0481HG m34158L(InterfaceC0344FG interfaceC0344FG, InterfaceC0481HG interfaceC0481HG) {
        AbstractC10379bz0.m10865q(interfaceC0481HG, "context");
        return interfaceC0481HG == C12505p00.f54523a ? interfaceC0344FG : (InterfaceC0481HG) interfaceC0481HG.fold(interfaceC0344FG, new C0307Eg(28));
    }

    /* renamed from: M */
    public static byte[] m34159M(int i, InputStream inputStream) {
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int read = inputStream.read(bArr, i2, i - i2);
            if (read < 0) {
                throw new IllegalStateException(AbstractC9327Mm1.m4805l(i, "Not enough bytes to read: "));
            }
            i2 += read;
        }
        return bArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005d, code lost:
    
        if (r0.finished() == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0062, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
    
        throw new java.lang.IllegalStateException("Inflater did not finish");
     */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] m34160N(java.io.FileInputStream r8, int r9, int r10) {
        /*
            java.util.zip.Inflater r0 = new java.util.zip.Inflater
            r0.<init>()
            byte[] r1 = new byte[r10]     // Catch: java.lang.Throwable -> L2e
            r2 = 2048(0x800, float:2.87E-42)
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L2e
            r3 = 0
            r4 = r3
            r5 = r4
        Le:
            boolean r6 = r0.finished()     // Catch: java.lang.Throwable -> L2e
            if (r6 != 0) goto L57
            boolean r6 = r0.needsDictionary()     // Catch: java.lang.Throwable -> L2e
            if (r6 != 0) goto L57
            if (r4 >= r9) goto L57
            int r6 = r8.read(r2)     // Catch: java.lang.Throwable -> L2e
            if (r6 < 0) goto L3b
            r0.setInput(r2, r3, r6)     // Catch: java.lang.Throwable -> L2e
            int r7 = r10 - r5
            int r7 = r0.inflate(r1, r5, r7)     // Catch: java.lang.Throwable -> L2e java.util.zip.DataFormatException -> L30
            int r5 = r5 + r7
            int r4 = r4 + r6
            goto Le
        L2e:
            r8 = move-exception
            goto L8a
        L30:
            r8 = move-exception
            java.lang.String r8 = r8.getMessage()     // Catch: java.lang.Throwable -> L2e
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2e
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L2e
            throw r9     // Catch: java.lang.Throwable -> L2e
        L3b:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2e
            r8.<init>()     // Catch: java.lang.Throwable -> L2e
            java.lang.String r10 = "Invalid zip data. Stream ended after $totalBytesRead bytes. Expected "
            r8.append(r10)     // Catch: java.lang.Throwable -> L2e
            r8.append(r9)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r9 = " bytes"
            r8.append(r9)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L2e
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2e
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L2e
            throw r9     // Catch: java.lang.Throwable -> L2e
        L57:
            if (r4 != r9) goto L6b
            boolean r8 = r0.finished()     // Catch: java.lang.Throwable -> L2e
            if (r8 == 0) goto L63
            r0.end()
            return r1
        L63:
            java.lang.String r8 = "Inflater did not finish"
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2e
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L2e
            throw r9     // Catch: java.lang.Throwable -> L2e
        L6b:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2e
            r8.<init>()     // Catch: java.lang.Throwable -> L2e
            java.lang.String r10 = "Didn't read enough bytes during decompression. expected="
            r8.append(r10)     // Catch: java.lang.Throwable -> L2e
            r8.append(r9)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r9 = " actual="
            r8.append(r9)     // Catch: java.lang.Throwable -> L2e
            r8.append(r4)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L2e
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2e
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L2e
            throw r9     // Catch: java.lang.Throwable -> L2e
        L8a:
            r0.end()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC13032sC2.m34160N(java.io.FileInputStream, int, int):byte[]");
    }

    /* renamed from: O */
    public static long m34161O(int i, InputStream inputStream) {
        byte[] m34159M = m34159M(i, inputStream);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j += (m34159M[i2] & 255) << (i2 * 8);
        }
        return j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0044, code lost:
    
        if (r17.getClass().getName().startsWith(com.horcrux.svg.BuildConfig.LIBRARY_PACKAGE_NAME) != false) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0096  */
    /* renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m34162P(final android.graphics.Canvas r16, android.view.View r17, final android.graphics.Paint r18, float r19) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC13032sC2.m34162P(android.graphics.Canvas, android.view.View, android.graphics.Paint, float):void");
    }

    /* renamed from: Q */
    public static void m34163Q(TextView textView, int i) {
        AbstractC12776qh2.m33654p(i);
        if (Build.VERSION.SDK_INT >= 28) {
            AbstractC7595lF.m32182r(textView, i);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i2 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i > Math.abs(i2)) {
            textView.setPadding(textView.getPaddingLeft(), i + i2, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    /* renamed from: R */
    public static void m34164R(TextView textView, int i) {
        AbstractC12776qh2.m33654p(i);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i2 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i > Math.abs(i2)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i - i2);
        }
    }

    /* renamed from: S */
    public static void m34165S(TextView textView, int i) {
        AbstractC12776qh2.m33654p(i);
        if (i != textView.getPaint().getFontMetricsInt(null)) {
            textView.setLineSpacing(i - r0, 1.0f);
        }
    }

    /* renamed from: T */
    public static final InterfaceC11202h11 m34166T(C10898f82 c10898f82) {
        return new C10732e72(c10898f82);
    }

    /* renamed from: U */
    public static final InterfaceC10978fh0 m34167U(float f) {
        return new Xs2(new C0623JT(f)).mo28858b(new C9752Uj0(new C0623JT(f)));
    }

    /* renamed from: V */
    public static void m34168V(List list, InterfaceC9551Qq1 interfaceC9551Qq1, int i, int i2) {
        for (int size = list.size() - 1; size > i2; size--) {
            if (interfaceC9551Qq1.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            list.remove(i3);
        }
    }

    /* renamed from: W */
    public static final int m34169W(C12349o31 c12349o31) {
        int m32902c;
        int i = c12349o31.f53714b;
        int m32902c2 = c12349o31.m32902c(0);
        while (c12349o31.f53714b != 0 && c12349o31.m32902c(0) == m32902c2) {
            c12349o31.m32905f(0, c12349o31.m32903d());
            c12349o31.m32904e(c12349o31.f53714b - 1);
            int i2 = c12349o31.f53714b;
            int i3 = i2 >>> 1;
            int i4 = 0;
            while (i4 < i3) {
                int m32902c3 = c12349o31.m32902c(i4);
                int i5 = (i4 + 1) * 2;
                int i6 = i5 - 1;
                int m32902c4 = c12349o31.m32902c(i6);
                if (i5 >= i2 || (m32902c = c12349o31.m32902c(i5)) <= m32902c4) {
                    if (m32902c4 > m32902c3) {
                        c12349o31.m32905f(i4, m32902c4);
                        c12349o31.m32905f(i6, m32902c3);
                        i4 = i6;
                    }
                } else if (m32902c > m32902c3) {
                    c12349o31.m32905f(i4, m32902c);
                    c12349o31.m32905f(i5, m32902c3);
                    i4 = i5;
                }
            }
        }
        return m32902c2;
    }

    /* renamed from: X */
    public static final Class m34170X(String str, ClassLoader classLoader) {
        AbstractC10379bz0.m10865q(str, "fqName");
        try {
            return Class.forName(str, false, classLoader);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    /* renamed from: Y */
    public static ActionMode.Callback m34171Y(ActionMode.Callback callback) {
        return callback instanceof O92 ? ((O92) callback).f10697a : callback;
    }

    /* renamed from: Z */
    public static ActionMode.Callback m34172Z(ActionMode.Callback callback, TextView textView) {
        return (Build.VERSION.SDK_INT > 27 || (callback instanceof O92) || callback == null) ? callback : new O92(callback, textView);
    }

    /* renamed from: a */
    public static /* synthetic */ void m34173a(int i) {
        Object[] objArr = new Object[3];
        if (i == 1 || i == 2) {
            objArr[0] = "companionObject";
        } else if (i != 3) {
            objArr[0] = "propertyDescriptor";
        } else {
            objArr[0] = "memberDescriptor";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/DescriptorsJvmAbiUtil";
        if (i == 1) {
            objArr[2] = "isClassCompanionObjectWithBackingFieldsInOuter";
        } else if (i == 2) {
            objArr[2] = "isMappedIntrinsicCompanionObject";
        } else if (i != 3) {
            objArr[2] = "isPropertyWithBackingFieldInOuterClass";
        } else {
            objArr[2] = "hasJvmFieldAnnotation";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    /* renamed from: a0 */
    public static void m34174a0(ByteArrayOutputStream byteArrayOutputStream, long j, int i) {
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) ((j >> (i2 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    /* renamed from: b */
    public static Object m34175b(Object obj, String str) {
        HashMap hashMap = (HashMap) obj;
        if (!hashMap.containsKey(str)) {
            return f56799c;
        }
        Object obj2 = hashMap.get(str);
        return obj2 == null ? f56800d : obj2;
    }

    /* renamed from: b0 */
    public static void m34176b0(ByteArrayOutputStream byteArrayOutputStream, int i) {
        m34174a0(byteArrayOutputStream, i, 2);
    }

    /* renamed from: c */
    public static final void m34177c(C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-709502251);
        if (c6548fC.m29327O(i & 1, (i & 3) != 2)) {
            D02 d02 = AbstractC13539vL1.f58995a;
            InterfaceC13213tL1 interfaceC13213tL1 = (InterfaceC13213tL1) c6548fC.m29357j(d02);
            c6548fC.m29337Y(1967007413);
            Object[] objArr = new Object[0];
            Object m29325L = c6548fC.m29325L();
            Z81 z81 = C1472WB.f16785a;
            if (m29325L == z81) {
                m29325L = new R71(16);
                c6548fC.m29358j0(m29325L);
            }
            C12887rL1 c12887rL1 = (C12887rL1) C90.m1071W(objArr, C12887rL1.f56080e, (InterfaceC13254te0) m29325L, c6548fC, 384);
            c12887rL1.f56083c = (InterfaceC13213tL1) c6548fC.m29357j(d02);
            c6548fC.m29367p(false);
            Object[] objArr2 = {interfaceC13213tL1};
            PH1 ph1 = new PH1(new C0546IG(16, (byte) 0), new C1201S(18, interfaceC13213tL1, c12887rL1));
            boolean m29353h = c6548fC.m29353h(interfaceC13213tL1) | c6548fC.m29353h(c12887rL1);
            Object m29325L2 = c6548fC.m29325L();
            if (m29353h || m29325L2 == z81) {
                m29325L2 = new C1401V9(18, interfaceC13213tL1, c12887rL1);
                c6548fC.m29358j0(m29325L2);
            }
            CM0 cm0 = (CM0) C90.m1071W(objArr2, ph1, (InterfaceC13254te0) m29325L2, c6548fC, 0);
            AbstractC9028Gz0.m2871b(d02.mo1432a(cm0), FB1.m2174x0(-412824043, new C6719hq(c8352wB, cm0, 10), c6548fC), c6548fC, 56);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C13405ua0(c8352wB, i);
        }
    }

    /* renamed from: c0 */
    public static final int m34178c0(float f, float[] fArr, int i) {
        float f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (f >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            f2 = f;
        }
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        if (Math.abs(f2 - f) > 1.05E-6f) {
            f2 = Float.NaN;
        }
        fArr[i] = f2;
        return !Float.isNaN(f2) ? 1 : 0;
    }

    /* renamed from: d */
    public static final int m34179d(WorkDatabase workDatabase, String str) {
        Long m6145o = ((C9568Qz0) workDatabase.preferenceDao()).m6145o(str);
        int longValue = m6145o != null ? (int) m6145o.longValue() : 0;
        ((C9568Qz0) workDatabase.preferenceDao()).m6149t(new C9713Tq1(str, Long.valueOf(longValue != Integer.MAX_VALUE ? longValue + 1 : 0)));
        return longValue;
    }

    /* renamed from: d0 */
    public static synchronized InterfaceC12706qC2 m34180d0(Context context, Intent intent) {
        C13029sB2 c13029sB2;
        synchronized (AbstractC13032sC2.class) {
            try {
                if (f56797a == null) {
                    C13029sB2 c13029sB22 = new C13029sB2(context.getApplicationContext(), intent);
                    c13029sB22.f56795d = new BinderC12048mB2(c13029sB22);
                    c13029sB22.f56793b.f4828e.add(c13029sB22);
                    f56797a = c13029sB22;
                }
                c13029sB2 = f56797a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c13029sB2;
    }

    /* renamed from: e */
    public static final AbstractC11039g11 m34181e(InterfaceC0620JQ interfaceC0620JQ, int i) {
        AbstractC11039g11 child$ui = interfaceC0620JQ.getNode().getChild$ui();
        if (child$ui == null || (child$ui.getAggregateChildKindSet$ui() & i) == 0) {
            return null;
        }
        while (child$ui != null) {
            int kindSet$ui = child$ui.getKindSet$ui();
            if ((kindSet$ui & 2) != 0) {
                return null;
            }
            if ((kindSet$ui & i) != 0) {
                return child$ui;
            }
            child$ui = child$ui.getChild$ui();
        }
        return null;
    }

    /* renamed from: f */
    public static AbstractC0934Nz m34182f(AbstractC0934Nz abstractC0934Nz) {
        Gs2 gs2 = AbstractC10369bv2.f22153d;
        C0941O5 c0941o5 = C0941O5.f10637c;
        if (AbstractC0462Gz.m2841a(abstractC0934Nz.f10560b, AbstractC0462Gz.f5398a)) {
            XI1 xi1 = (XI1) abstractC0934Nz;
            Gs2 gs22 = xi1.f17566d;
            if (!m34188l(gs22, gs2)) {
                return new XI1(xi1.f10559a, xi1.f17570h, gs2, m34156J(m34186j((float[]) c0941o5.f10640b, gs22.m2804a(), gs2.m2804a()), xi1.f17571i), xi1.f17573k, xi1.f17576n, xi1.f17567e, xi1.f17568f, xi1.f17569g, -1);
            }
        }
        return abstractC0934Nz;
    }

    /* renamed from: g */
    public static final void m34183g(C12349o31 c12349o31, int i) {
        if (c12349o31.f53714b == 0 || !(c12349o31.m32902c(0) == i || c12349o31.m32902c(c12349o31.f53714b - 1) == i)) {
            int i2 = c12349o31.f53714b;
            c12349o31.m32900a(i);
            while (i2 > 0) {
                int i3 = ((i2 + 1) >>> 1) - 1;
                int m32902c = c12349o31.m32902c(i3);
                if (i <= m32902c) {
                    break;
                }
                c12349o31.m32905f(i2, m32902c);
                i2 = i3;
            }
            c12349o31.m32905f(i2, i);
        }
    }

    /* renamed from: h */
    public static void m34184h(Appendable appendable, Object obj, Function1 function1) {
        AbstractC10379bz0.m10865q(appendable, "<this>");
        if (function1 != null) {
            appendable.append((CharSequence) function1.invoke(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            appendable.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            appendable.append(((Character) obj).charValue());
        } else {
            appendable.append(obj.toString());
        }
    }

    /* renamed from: i */
    public static void m34185i(View view, Canvas canvas) {
        Matrix matrix = view.getMatrix();
        Matrix matrix2 = new Matrix();
        matrix2.setTranslate((view.getPaddingLeft() + view.getLeft()) - view.getScrollX(), (view.getPaddingTop() + view.getTop()) - view.getScrollY());
        canvas.concat(matrix2);
        canvas.concat(matrix);
    }

    /* renamed from: j */
    public static final float[] m34186j(float[] fArr, float[] fArr2, float[] fArr3) {
        m34157K(fArr, fArr2);
        m34157K(fArr, fArr3);
        float[] fArr4 = {fArr3[0] / fArr2[0], fArr3[1] / fArr2[1], fArr3[2] / fArr2[2]};
        float[] m34152F = m34152F(fArr);
        float f = fArr4[0];
        float f2 = fArr[0] * f;
        float f3 = fArr4[1];
        float f4 = fArr[1] * f3;
        float f5 = fArr4[2];
        return m34156J(m34152F, new float[]{f2, f4, fArr[2] * f5, fArr[3] * f, fArr[4] * f3, fArr[5] * f5, f * fArr[6], f3 * fArr[7], f5 * fArr[8]});
    }

    /* renamed from: k */
    public static void m34187k(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: l */
    public static final boolean m34188l(Gs2 gs2, Gs2 gs22) {
        if (gs2 == gs22) {
            return true;
        }
        return Math.abs(gs2.f5331a - gs22.f5331a) < 0.001f && Math.abs(gs2.f5332b - gs22.f5332b) < 0.001f;
    }

    /* renamed from: m */
    public static byte[] m34189m(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } finally {
            }
        } catch (Throwable th) {
            deflater.end();
            throw th;
        }
    }

    /* renamed from: n */
    public static C12934rg0 m34190n(GetTopicsResponse getTopicsResponse) {
        List topics;
        List encryptedTopics;
        byte[] encryptedTopic;
        String keyIdentifier;
        byte[] encapsulatedKey;
        long taxonomyVersion;
        long modelVersion;
        int topicId;
        AbstractC10379bz0.m10865q(getTopicsResponse, C5115lf.f35640n);
        ArrayList arrayList = new ArrayList();
        topics = getTopicsResponse.getTopics();
        Iterator it = topics.iterator();
        while (it.hasNext()) {
            Topic m33582g = AbstractC12771qg0.m33582g(it.next());
            taxonomyVersion = m33582g.getTaxonomyVersion();
            modelVersion = m33582g.getModelVersion();
            topicId = m33582g.getTopicId();
            arrayList.add(new C13902xc2(taxonomyVersion, modelVersion, topicId));
        }
        ArrayList arrayList2 = new ArrayList();
        encryptedTopics = getTopicsResponse.getEncryptedTopics();
        Iterator it2 = encryptedTopics.iterator();
        while (it2.hasNext()) {
            EncryptedTopic m34288b = AbstractC13097sg0.m34288b(it2.next());
            encryptedTopic = m34288b.getEncryptedTopic();
            AbstractC10379bz0.m10864p(encryptedTopic, "encryptedTopic.encryptedTopic");
            keyIdentifier = m34288b.getKeyIdentifier();
            AbstractC10379bz0.m10864p(keyIdentifier, "encryptedTopic.keyIdentifier");
            encapsulatedKey = m34288b.getEncapsulatedKey();
            AbstractC10379bz0.m10864p(encapsulatedKey, "encryptedTopic.encapsulatedKey");
            arrayList2.add(new M00(encryptedTopic, keyIdentifier, encapsulatedKey));
        }
        return new C12934rg0(arrayList, arrayList2);
    }

    /* renamed from: o */
    public static boolean m34191o(File file, Resources resources, int i) {
        InputStream inputStream;
        try {
            inputStream = resources.openRawResource(i);
            try {
                boolean m34192p = m34192p(inputStream, file);
                m34187k(inputStream);
                return m34192p;
            } catch (Throwable th) {
                th = th;
                m34187k(inputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
        }
    }

    /* renamed from: p */
    public static boolean m34192p(InputStream inputStream, File file) {
        StrictMode.ThreadPolicy allowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream = null;
        try {
            try {
                fileOutputStream = AbstractC7152a.m31040j(file, new FileOutputStream(file, false), false);
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read == -1) {
                        m34187k(fileOutputStream);
                        StrictMode.setThreadPolicy(allowThreadDiskWrites);
                        return true;
                    }
                    fileOutputStream.write(bArr, 0, read);
                }
            } catch (IOException e) {
                AbstractC6925S.m30751h("TypefaceCompatUtil", "Error copying resource contents to temp file: " + e.getMessage());
                m34187k(fileOutputStream);
                StrictMode.setThreadPolicy(allowThreadDiskWrites);
                return false;
            }
        } catch (Throwable th) {
            m34187k(fileOutputStream);
            StrictMode.setThreadPolicy(allowThreadDiskWrites);
            throw th;
        }
    }

    /* renamed from: q */
    public static final C0146CD m34193q(AbstractC0934Nz abstractC0934Nz, AbstractC0934Nz abstractC0934Nz2) {
        if (abstractC0934Nz == abstractC0934Nz2) {
            return new C0015AD(abstractC0934Nz, abstractC0934Nz, 1);
        }
        long j = abstractC0934Nz.f10560b;
        long j2 = AbstractC0462Gz.f5398a;
        return (AbstractC0462Gz.m2841a(j, j2) && AbstractC0462Gz.m2841a(abstractC0934Nz2.f10560b, j2)) ? new C0081BD((XI1) abstractC0934Nz, (XI1) abstractC0934Nz2) : new C0146CD(abstractC0934Nz, abstractC0934Nz2, 0);
    }

    /* renamed from: r */
    public static boolean m34194r(View view, KeyEvent keyEvent) {
        ArrayList arrayList;
        int size;
        int indexOfKey;
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList2 = C13772wn2.f59970d;
        C13772wn2 c13772wn2 = (C13772wn2) view.getTag(2131362593);
        WeakReference weakReference = null;
        if (c13772wn2 == null) {
            c13772wn2 = new C13772wn2();
            c13772wn2.f59971a = null;
            c13772wn2.f59972b = null;
            c13772wn2.f59973c = null;
            view.setTag(2131362593, c13772wn2);
        }
        WeakReference weakReference2 = c13772wn2.f59973c;
        if (weakReference2 != null && weakReference2.get() == keyEvent) {
            return false;
        }
        c13772wn2.f59973c = new WeakReference(keyEvent);
        if (c13772wn2.f59972b == null) {
            c13772wn2.f59972b = new SparseArray();
        }
        SparseArray sparseArray = c13772wn2.f59972b;
        if (keyEvent.getAction() == 1 && (indexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) >= 0) {
            weakReference = (WeakReference) sparseArray.valueAt(indexOfKey);
            sparseArray.removeAt(indexOfKey);
        }
        if (weakReference == null) {
            weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
        }
        if (weakReference == null) {
            return false;
        }
        View view2 = (View) weakReference.get();
        if (view2 == null || !view2.isAttachedToWindow() || (arrayList = (ArrayList) view2.getTag(2131362594)) == null || (size = arrayList.size() - 1) < 0) {
            return true;
        }
        throw AbstractC13186t92.m34590h(size, arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean m34195s(p000.PF0 r6, android.view.View r7, android.view.Window.Callback r8, android.view.KeyEvent r9) {
        /*
            r0 = 0
            if (r6 != 0) goto L5
            goto Le4
        L5:
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 28
            if (r1 < r2) goto L10
            boolean r6 = r6.superDispatchKeyEvent(r9)
            return r6
        L10:
            boolean r1 = r8 instanceof android.app.Activity
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L82
            android.app.Activity r8 = (android.app.Activity) r8
            r8.onUserInteraction()
            android.view.Window r6 = r8.getWindow()
            r7 = 8
            boolean r7 = r6.hasFeature(r7)
            if (r7 == 0) goto L65
            android.app.ActionBar r7 = r8.getActionBar()
            int r1 = r9.getKeyCode()
            r4 = 82
            if (r1 != r4) goto L65
            if (r7 == 0) goto L65
            boolean r1 = p000.AbstractC13032sC2.f56805i
            if (r1 != 0) goto L4d
            java.lang.Class r1 = r7.getClass()     // Catch: java.lang.NoSuchMethodException -> L4b
            java.lang.String r4 = "onMenuKeyEvent"
            java.lang.Class<android.view.KeyEvent> r5 = android.view.KeyEvent.class
            java.lang.Class[] r5 = new java.lang.Class[]{r5}     // Catch: java.lang.NoSuchMethodException -> L4b
            java.lang.reflect.Method r1 = r1.getMethod(r4, r5)     // Catch: java.lang.NoSuchMethodException -> L4b
            p000.AbstractC13032sC2.f56806j = r1     // Catch: java.lang.NoSuchMethodException -> L4b
        L4b:
            p000.AbstractC13032sC2.f56805i = r3
        L4d:
            java.lang.reflect.Method r1 = p000.AbstractC13032sC2.f56806j
            if (r1 == 0) goto L62
            java.lang.Object[] r4 = new java.lang.Object[]{r9}     // Catch: java.lang.Throwable -> L62
            java.lang.Object r7 = r1.invoke(r7, r4)     // Catch: java.lang.Throwable -> L62
            if (r7 != 0) goto L5c
            goto L62
        L5c:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L62
            boolean r0 = r7.booleanValue()     // Catch: java.lang.Throwable -> L62
        L62:
            if (r0 == 0) goto L65
            goto L81
        L65:
            boolean r7 = r6.superDispatchKeyEvent(r9)
            if (r7 == 0) goto L6c
            goto L81
        L6c:
            android.view.View r6 = r6.getDecorView()
            boolean r7 = p000.AbstractC13935xn2.m35844d(r6, r9)
            if (r7 == 0) goto L77
            goto L81
        L77:
            if (r6 == 0) goto L7d
            android.view.KeyEvent$DispatcherState r2 = r6.getKeyDispatcherState()
        L7d:
            boolean r3 = r9.dispatch(r8, r2, r8)
        L81:
            return r3
        L82:
            boolean r1 = r8 instanceof android.app.Dialog
            if (r1 == 0) goto Ld5
            android.app.Dialog r8 = (android.app.Dialog) r8
            boolean r6 = p000.AbstractC13032sC2.f56807k
            if (r6 != 0) goto L9b
            java.lang.Class<android.app.Dialog> r6 = android.app.Dialog.class
            java.lang.String r7 = "mOnKeyListener"
            java.lang.reflect.Field r6 = r6.getDeclaredField(r7)     // Catch: java.lang.NoSuchFieldException -> L99
            p000.AbstractC13032sC2.f56808l = r6     // Catch: java.lang.NoSuchFieldException -> L99
            r6.setAccessible(r3)     // Catch: java.lang.NoSuchFieldException -> L99
        L99:
            p000.AbstractC13032sC2.f56807k = r3
        L9b:
            java.lang.reflect.Field r6 = p000.AbstractC13032sC2.f56808l
            if (r6 == 0) goto La6
            java.lang.Object r6 = r6.get(r8)     // Catch: java.lang.IllegalAccessException -> La6
            android.content.DialogInterface$OnKeyListener r6 = (android.content.DialogInterface.OnKeyListener) r6     // Catch: java.lang.IllegalAccessException -> La6
            goto La7
        La6:
            r6 = r2
        La7:
            if (r6 == 0) goto Lb4
            int r7 = r9.getKeyCode()
            boolean r6 = r6.onKey(r8, r7, r9)
            if (r6 == 0) goto Lb4
            goto Ld4
        Lb4:
            android.view.Window r6 = r8.getWindow()
            boolean r7 = r6.superDispatchKeyEvent(r9)
            if (r7 == 0) goto Lbf
            goto Ld4
        Lbf:
            android.view.View r6 = r6.getDecorView()
            boolean r7 = p000.AbstractC13935xn2.m35844d(r6, r9)
            if (r7 == 0) goto Lca
            goto Ld4
        Lca:
            if (r6 == 0) goto Ld0
            android.view.KeyEvent$DispatcherState r2 = r6.getKeyDispatcherState()
        Ld0:
            boolean r3 = r9.dispatch(r8, r2, r8)
        Ld4:
            return r3
        Ld5:
            if (r7 == 0) goto Ldd
            boolean r7 = p000.AbstractC13935xn2.m35844d(r7, r9)
            if (r7 != 0) goto Le3
        Ldd:
            boolean r6 = r6.superDispatchKeyEvent(r9)
            if (r6 == 0) goto Le4
        Le3:
            return r3
        Le4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC13032sC2.m34195s(PF0, android.view.View, android.view.Window$Callback, android.view.KeyEvent):boolean");
    }

    /* renamed from: t */
    public static final float m34196t(AbstractC9917Xk1 abstractC9917Xk1) {
        return abstractC9917Xk1.m8257l().f8162e == EnumC8937Fg1.f4455b ? Float.intBitsToFloat((int) (abstractC9917Xk1.m8261p() >> 32)) : Float.intBitsToFloat((int) (abstractC9917Xk1.m8261p() & 4294967295L));
    }

    /* renamed from: u */
    public static final InterfaceC10978fh0 m34197u(InterfaceC10978fh0 interfaceC10978fh0) {
        return m34198v(interfaceC10978fh0).mo28858b(new C9752Uj0(C0769LT.f8696a));
    }

    /* renamed from: v */
    public static final InterfaceC10978fh0 m34198v(InterfaceC10978fh0 interfaceC10978fh0) {
        return interfaceC10978fh0.mo28858b(new Xs2(C0769LT.f8696a));
    }

    /* renamed from: w */
    public static final Object m34199w(AbstractC10446cP1 abstractC10446cP1, long j, Function2 function2) {
        while (true) {
            if (abstractC10446cP1.f22495c >= j && !abstractC10446cP1.mo11035d()) {
                return abstractC10446cP1;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = AbstractC6549fD.f44819a;
            Object obj = atomicReferenceFieldUpdater.get(abstractC10446cP1);
            C7894pV c7894pV = f56798b;
            if (obj == c7894pV) {
                return c7894pV;
            }
            AbstractC10446cP1 abstractC10446cP12 = (AbstractC10446cP1) ((AbstractC6549fD) obj);
            if (abstractC10446cP12 == null) {
                abstractC10446cP12 = (AbstractC10446cP1) function2.invoke(Long.valueOf(abstractC10446cP1.f22495c + 1), abstractC10446cP1);
                while (!atomicReferenceFieldUpdater.compareAndSet(abstractC10446cP1, null, abstractC10446cP12)) {
                    if (atomicReferenceFieldUpdater.get(abstractC10446cP1) != null) {
                        break;
                    }
                }
                if (abstractC10446cP1.mo11035d()) {
                    abstractC10446cP1.m29401e();
                }
            }
            abstractC10446cP1 = abstractC10446cP12;
        }
    }

    /* renamed from: x */
    public static TextView m34200x(Toolbar toolbar) {
        AbstractC10379bz0.m10865q(toolbar, "toolbar");
        int childCount = toolbar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = toolbar.getChildAt(i);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if (TextUtils.equals(textView.getText(), toolbar.getTitle())) {
                    return textView;
                }
            }
        }
        return null;
    }

    /* renamed from: y */
    public static Object m34201y(InterfaceC0344FG interfaceC0344FG, Object obj, Function2 function2) {
        AbstractC10379bz0.m10865q(function2, "operation");
        return function2.invoke(obj, interfaceC0344FG);
    }

    /* renamed from: z */
    public static InterfaceC0344FG m34202z(InterfaceC0344FG interfaceC0344FG, InterfaceC0409GG interfaceC0409GG) {
        AbstractC10379bz0.m10865q(interfaceC0409GG, "key");
        if (AbstractC10379bz0.m10859k(interfaceC0344FG.getKey(), interfaceC0409GG)) {
            return interfaceC0344FG;
        }
        return null;
    }
}
