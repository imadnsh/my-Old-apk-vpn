package p000;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.res.AssetManager;
import android.content.res.XmlResourceParser;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.os.storage.StorageManager;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.foundation.layout.AbstractC1783b;
import androidx.compose.p003ui.graphics.vector.VectorPainter;
import androidx.compose.p003ui.input.pointer.PointerInputEventHandler;
import androidx.fragment.app.AbstractC1831x;
import androidx.fragment.app.AbstractComponentCallbacksC1822o;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.common.C1848C;
import com.adjust.sdk.Constants;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.ironsource.C5126m4;
import com.safedk.android.internal.C5651d;
import com.safedk.android.p017a.AbstractC5514g;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import expo.modules.clipboard.ClipboardFileProvider;
import io.sentry.android.core.AbstractC6925S;
import io.sentry.config.AbstractC7152a;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.serialization.SerializationException;
import org.apache.commons.p027io.IOUtils;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class FB1 implements InterfaceC0415GM, InterfaceC7519kC {

    /* renamed from: b */
    public static int f4073b = 1;

    /* renamed from: c */
    public static final Object f4074c = new Object();

    /* renamed from: d */
    public static final Y92 f4075d = new Y92(0, new long[0], new Object[0]);

    /* renamed from: e */
    public static WeakReference f4076e;

    /* renamed from: a */
    public final /* synthetic */ int f4077a;

    public /* synthetic */ FB1(int i) {
        this.f4077a = i;
    }

    /* renamed from: A0 */
    public static final long m2126A0(long j) {
        return (Math.round(Float.intBitsToFloat((int) (j & 4294967295L))) & 4294967295L) | (Math.round(Float.intBitsToFloat((int) (j >> 32))) << 32);
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x010c, code lost:
    
        if ((java.lang.Integer.signum(r7) * java.lang.Long.signum(r21)) > 0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0135, code lost:
    
        r13 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0133, code lost:
    
        if ((java.lang.Integer.signum(r7) * java.lang.Long.signum(r21)) > 0) goto L57;
     */
    /* renamed from: B0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long m2127B0(long r33, long r35, p000.EnumC6439dY r37) {
        /*
            Method dump skipped, instructions count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.FB1.m2127B0(long, long, dY):long");
    }

    /* renamed from: C0 */
    public static final long m2128C0(long j, long j2, EnumC6439dY enumC6439dY) {
        long j3 = j - j2;
        if (((j3 ^ j) & (~(j3 ^ j2))) >= 0) {
            return Y51.m8414U(j3, enumC6439dY);
        }
        EnumC6439dY enumC6439dY2 = EnumC6439dY.f43421d;
        if (enumC6439dY.compareTo(enumC6439dY2) >= 0) {
            return C1691ZX.m9007m(m2162l0(j3));
        }
        long m9126A = AbstractC10075a61.m9126A(1L, enumC6439dY2, enumC6439dY);
        long j4 = (j / m9126A) - (j2 / m9126A);
        long j5 = (j % m9126A) - (j2 % m9126A);
        C1624YX c1624yx = C1691ZX.f19391b;
        return C1691ZX.m9003i(Y51.m8414U(j4, enumC6439dY2), Y51.m8414U(j5, enumC6439dY));
    }

    /* renamed from: D0 */
    public static final void m2129D0(Matrix matrix, float[] fArr) {
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float f7 = fArr[6];
        float f8 = fArr[7];
        float f9 = fArr[8];
        float f10 = fArr[12];
        float f11 = fArr[13];
        float f12 = fArr[15];
        fArr[0] = f;
        fArr[1] = f5;
        fArr[2] = f10;
        fArr[3] = f2;
        fArr[4] = f6;
        fArr[5] = f11;
        fArr[6] = f4;
        fArr[7] = f8;
        fArr[8] = f12;
        matrix.setValues(fArr);
        fArr[0] = f;
        fArr[1] = f2;
        fArr[2] = f3;
        fArr[3] = f4;
        fArr[4] = f5;
        fArr[5] = f6;
        fArr[6] = f7;
        fArr[7] = f8;
        fArr[8] = f9;
    }

    /* renamed from: E0 */
    public static final void m2130E0(Matrix matrix, float[] fArr) {
        matrix.getValues(fArr);
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float f7 = fArr[6];
        float f8 = fArr[7];
        float f9 = fArr[8];
        fArr[0] = f;
        fArr[1] = f4;
        fArr[2] = 0.0f;
        fArr[3] = f7;
        fArr[4] = f2;
        fArr[5] = f5;
        fArr[6] = 0.0f;
        fArr[7] = f8;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = f3;
        fArr[13] = f6;
        fArr[14] = 0.0f;
        fArr[15] = f9;
    }

    /* renamed from: F0 */
    public static final void m2131F0(String str) {
        AbstractC10379bz0.m10865q(str, "message");
        throw new IllegalArgumentException(str);
    }

    /* renamed from: G */
    public static final LinearGradient m2132G(long j, long j2, List list, List list2) {
        AbstractC12776qh2.m33664v0(list, list2);
        return new LinearGradient(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), AbstractC12776qh2.m33629Y(list), AbstractC12776qh2.m33630Z(list2, list), Shader.TileMode.CLAMP);
    }

    /* renamed from: G0 */
    public static final void m2133G0(String str) {
        AbstractC10379bz0.m10865q(str, "message");
        throw new IndexOutOfBoundsException(str);
    }

    /* renamed from: H */
    public static final void m2134H(final float f, final InterfaceC13254te0 interfaceC13254te0, final InterfaceC13254te0 interfaceC13254te02, final Function2 function2, final C8604zz c8604zz, InterfaceC1537XB interfaceC1537XB, final int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(486356289);
        int i2 = i | (c6548fC.m29343c(f) ? 4 : 2) | (c6548fC.m29353h(interfaceC13254te0) ? 32 : 16) | (c6548fC.m29353h(interfaceC13254te02) ? 256 : 128) | (c6548fC.m29353h(function2) ? 2048 : 1024) | (c6548fC.m29349f(c8604zz) ? 16384 : 8192);
        if (c6548fC.m29327O(i2 & 1, (i2 & 9363) != 9362)) {
            float f2 = c8604zz != null ? 10 : 0;
            float f3 = c8604zz != null ? 6 : 0;
            long j = c8604zz != null ? c8604zz.f62156a : C8604zz.f62153f;
            SJ1 m6991a = TJ1.m6991a(32);
            C10713e11 c10713e11 = C10713e11.f43760a;
            InterfaceC11202h11 m2910I = H02.m2910I(AbstractC9028Gz0.m2901z(c10713e11, j, m6991a), f2, f3);
            boolean z = (i2 & 7168) == 2048;
            Object m29325L = c6548fC.m29325L();
            Z81 z81 = C1472WB.f16785a;
            if (z || m29325L == z81) {
                m29325L = new C13267ti1(function2, 0);
                c6548fC.m29358j0(m29325L);
            }
            Ti2 ti2 = Ti2.f14964a;
            InterfaceC11202h11 m6632a = S32.m6632a(m2910I, ti2, (PointerInputEventHandler) m29325L);
            boolean z2 = ((i2 & 112) == 32) | ((i2 & 896) == 256);
            Object m29325L2 = c6548fC.m29325L();
            if (z2 || m29325L2 == z81) {
                m29325L2 = new C8225uG(1, interfaceC13254te02, interfaceC13254te0);
                c6548fC.m29358j0(m29325L2);
            }
            InterfaceC11202h11 m6632a2 = S32.m6632a(m6632a, ti2, (PointerInputEventHandler) m29325L2);
            C0250Dn c0250Dn = C14046yV0.f61191b;
            InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, c0250Dn);
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, m6632a2);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C0039Ab c0039Ab = C1276TB.f14537f;
            C90.m1074Z(c6548fC, m10735d, c0039Ab);
            C0039Ab c0039Ab2 = C1276TB.f14536e;
            C90.m1074Z(c6548fC, m29361l, c0039Ab2);
            Integer valueOf = Integer.valueOf(hashCode);
            C0039Ab c0039Ab3 = C1276TB.f14538g;
            C90.m1064P(c6548fC, valueOf, c0039Ab3);
            C6734i3 c6734i3 = C1276TB.f14539h;
            C90.m1070V(c6548fC, c6734i3);
            C0039Ab c0039Ab4 = C1276TB.f14535d;
            C90.m1074Z(c6548fC, m34941E, c0039Ab4);
            InterfaceC11202h11 m9433l = AbstractC1783b.m9433l(c10713e11, f);
            InterfaceC12255nX0 m10735d2 = AbstractC1977bq.m10735d(false, c0250Dn);
            int hashCode2 = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l2 = c6548fC.m29361l();
            InterfaceC11202h11 m34941E2 = AbstractC13426uh0.m34941E(c6548fC, m9433l);
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, m10735d2, c0039Ab);
            C90.m1074Z(c6548fC, m29361l2, c0039Ab2);
            AbstractC8323vk.m35207r(hashCode2, c6548fC, c0039Ab3, c6548fC, c6734i3);
            C90.m1074Z(c6548fC, m34941E2, c0039Ab4);
            C90.m1081d(AbstractC1609YI.m8497F(2131231126, c6548fC, 0), null, AbstractC1783b.m9433l(c10713e11, f), null, null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, c6548fC, 56, 120);
            c6548fC.m29367p(true);
            c6548fC.m29367p(true);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new Function2(f, interfaceC13254te0, interfaceC13254te02, function2, c8604zz, i) { // from class: qi1

                /* renamed from: a */
                public final /* synthetic */ float f55720a;

                /* renamed from: b */
                public final /* synthetic */ InterfaceC13254te0 f55721b;

                /* renamed from: c */
                public final /* synthetic */ InterfaceC13254te0 f55722c;

                /* renamed from: d */
                public final /* synthetic */ Function2 f55723d;

                /* renamed from: e */
                public final /* synthetic */ C8604zz f55724e;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m1345r0 = Cg2.m1345r0(1);
                    FB1.m2134H(this.f55720a, this.f55721b, this.f55722c, this.f55723d, this.f55724e, (InterfaceC1537XB) obj, m1345r0);
                    return Ti2.f14964a;
                }
            };
        }
    }

    /* renamed from: H0 */
    public static final void m2135H0(String str) {
        AbstractC10379bz0.m10865q(str, "message");
        throw new NoSuchElementException(str);
    }

    /* renamed from: I */
    public static final void m2136I(InterfaceC11202h11 interfaceC11202h11, final C11637jj1 c11637jj1, final ArrayList arrayList, final boolean z, final boolean z2, final int i, final float f, final String str, final float f2, final InterfaceC13254te0 interfaceC13254te0, final Function2 function2, final InterfaceC13254te0 interfaceC13254te02, InterfaceC1537XB interfaceC1537XB, final int i2, final int i3) {
        InterfaceC11202h11 interfaceC11202h112;
        int i4;
        C6548fC c6548fC;
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        c6548fC2.m29340a0(-461066604);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
            interfaceC11202h112 = interfaceC11202h11;
        } else {
            interfaceC11202h112 = interfaceC11202h11;
            i4 = i2 | (c6548fC2.m29349f(interfaceC11202h112) ? 4 : 2);
        }
        int i6 = i4 | (c6548fC2.m29353h(c11637jj1) ? 32 : 16) | (c6548fC2.m29353h(arrayList) ? 256 : 128) | (c6548fC2.m29351g(z2) ? 16384 : 8192) | (c6548fC2.m29345d(i) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6548fC2.m29343c(f) ? 1048576 : 524288) | (c6548fC2.m29349f(str) ? 8388608 : 4194304) | (c6548fC2.m29343c(f2) ? 67108864 : 33554432) | (c6548fC2.m29353h(interfaceC13254te0) ? C1848C.BUFFER_FLAG_LAST_SAMPLE : 268435456);
        if (c6548fC2.m29327O(i6 & 1, ((i6 & 306783379) == 306783378 && (((c6548fC2.m29353h(function2) ? (char) 4 : (char) 2) | (c6548fC2.m29353h(interfaceC13254te02) ? ' ' : (char) 16)) & 19) == 18) ? false : true)) {
            InterfaceC11202h11 interfaceC11202h113 = i5 != 0 ? C10713e11.f43760a : interfaceC11202h112;
            final Context context = (Context) c6548fC2.m29357j(AbstractC1010P8.f11357b);
            final V31 m31687n = AbstractC11621je0.m31687n(c11637jj1.f50285c, c6548fC2);
            InterfaceC11202h11 interfaceC11202h114 = interfaceC11202h113;
            C8352wB m2174x0 = m2174x0(317381107, new Function2() { // from class: ri1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    boolean z3;
                    boolean z4;
                    int i7;
                    C13596vj1 c13596vj1;
                    C13596vj1 c13596vj12;
                    C12941ri1 c12941ri1 = this;
                    InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj;
                    int intValue = ((Integer) obj2).intValue();
                    boolean z5 = true;
                    boolean z6 = false;
                    int i8 = 2;
                    C6548fC c6548fC3 = (C6548fC) interfaceC1537XB2;
                    if (c6548fC3.m29327O(intValue & 1, (intValue & 3) != 2)) {
                        boolean z7 = z2;
                        int i9 = i;
                        float f3 = f;
                        String str2 = str;
                        float f4 = f2;
                        InterfaceC10548d02 interfaceC10548d02 = m31687n;
                        if (!z7 || ((C9911Xh1) interfaceC10548d02.getValue()).f17897h) {
                            c6548fC3.m29337Y(1863505327);
                        } else {
                            c6548fC3.m29337Y(1877605615);
                            AbstractC9805Vi1.m7729a(null, new C13596vj1(null, null, null, null, null, null, null, 127), EnumC12289nj1.f53417i, i9, f3, str2, f4, false, c6548fC3, 384, Sdk.SDKError.Reason.EMPTY_TPAT_ERROR_VALUE);
                        }
                        c6548fC3.m29367p(false);
                        for (EnumC12289nj1 enumC12289nj1 : arrayList) {
                            c11637jj1.m31744h(enumC12289nj1, context);
                            boolean m29345d = c6548fC3.m29345d(enumC12289nj1.ordinal());
                            Object m29325L = c6548fC3.m29325L();
                            Z81 z81 = C1472WB.f16785a;
                            if (m29345d || m29325L == z81) {
                                m29325L = AbstractC11621je0.m31648I(Boolean.FALSE);
                                c6548fC3.m29358j0(m29325L);
                            }
                            V31 v31 = (V31) m29325L;
                            int ordinal = enumC12289nj1.ordinal();
                            if ((ordinal == 0 || ordinal == i8) ? (z7 && ((C9911Xh1) interfaceC10548d02.getValue()).f17897h) ? z5 : z6 : z7) {
                                c6548fC3.m29337Y(-601788889);
                                Function2 function22 = function2;
                                boolean m29349f = c6548fC3.m29349f(function22);
                                Object m29325L2 = c6548fC3.m29325L();
                                if (m29349f || m29325L2 == z81) {
                                    m29325L2 = new C13267ti1(function22, 1);
                                    c6548fC3.m29358j0(m29325L2);
                                }
                                InterfaceC11202h11 m6632a = S32.m6632a(C10713e11.f43760a, enumC12289nj1, (PointerInputEventHandler) m29325L2);
                                boolean m29349f2 = c6548fC3.m29349f(v31);
                                InterfaceC13254te0 interfaceC13254te03 = interfaceC13254te0;
                                boolean m29349f3 = m29349f2 | c6548fC3.m29349f(interfaceC13254te03);
                                InterfaceC13254te0 interfaceC13254te04 = interfaceC13254te02;
                                boolean m29349f4 = m29349f3 | c6548fC3.m29349f(interfaceC13254te04);
                                Object m29325L3 = c6548fC3.m29325L();
                                if (m29349f4 || m29325L3 == z81) {
                                    m29325L3 = new C13430ui1(interfaceC13254te03, v31, interfaceC13254te04);
                                    c6548fC3.m29358j0(m29325L3);
                                }
                                InterfaceC11202h11 m6632a2 = S32.m6632a(m6632a, enumC12289nj1, (PointerInputEventHandler) m29325L3);
                                InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, C14046yV0.f61191b);
                                int hashCode = Long.hashCode(c6548fC3.f44763T);
                                InterfaceC13119sn1 m29361l = c6548fC3.m29361l();
                                InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC3, m6632a2);
                                InterfaceC1340UB.f15274S8.getClass();
                                C1081QC c1081qc = C1276TB.f14533b;
                                c6548fC3.m29344c0();
                                if (c6548fC3.f44762S) {
                                    c6548fC3.m29359k(c1081qc);
                                } else {
                                    c6548fC3.m29364m0();
                                }
                                C90.m1074Z(c6548fC3, m10735d, C1276TB.f14537f);
                                C90.m1074Z(c6548fC3, m29361l, C1276TB.f14536e);
                                C90.m1064P(c6548fC3, Integer.valueOf(hashCode), C1276TB.f14538g);
                                C90.m1070V(c6548fC3, C1276TB.f14539h);
                                C90.m1074Z(c6548fC3, m34941E, C1276TB.f14535d);
                                C9911Xh1 c9911Xh1 = (C9911Xh1) interfaceC10548d02.getValue();
                                c9911Xh1.getClass();
                                int ordinal2 = enumC12289nj1.ordinal();
                                if (ordinal2 == 0) {
                                    i7 = 2;
                                    c13596vj1 = c9911Xh1.f17893d;
                                } else if (ordinal2 != 1) {
                                    i7 = 2;
                                    if (ordinal2 == 2) {
                                        c13596vj1 = c9911Xh1.f17890a;
                                    } else if (ordinal2 == 4) {
                                        c13596vj1 = c9911Xh1.f17895f;
                                    } else if (ordinal2 == 5) {
                                        c13596vj1 = c9911Xh1.f17891b;
                                    } else if (ordinal2 == 6) {
                                        c13596vj1 = c9911Xh1.f17896g;
                                    } else if (ordinal2 != 8) {
                                        c13596vj12 = new C13596vj1(null, null, null, null, null, null, null, 127);
                                        AbstractC9805Vi1.m7729a(null, c13596vj12, enumC12289nj1, i9, f3, str2, f4, ((Boolean) v31.getValue()).booleanValue(), c6548fC3, 0, 1);
                                        z3 = true;
                                        c6548fC3.m29367p(true);
                                        z4 = false;
                                    } else {
                                        c13596vj1 = c9911Xh1.f17892c;
                                    }
                                } else {
                                    i7 = 2;
                                    c13596vj1 = c9911Xh1.f17894e;
                                }
                                c13596vj12 = c13596vj1;
                                AbstractC9805Vi1.m7729a(null, c13596vj12, enumC12289nj1, i9, f3, str2, f4, ((Boolean) v31.getValue()).booleanValue(), c6548fC3, 0, 1);
                                z3 = true;
                                c6548fC3.m29367p(true);
                                z4 = false;
                            } else {
                                z3 = z5;
                                z4 = z6;
                                i7 = i8;
                                c6548fC3.m29337Y(-616654629);
                            }
                            c6548fC3.m29367p(z4);
                            i8 = i7;
                            z6 = z4;
                            z5 = z3;
                            c12941ri1 = this;
                        }
                    } else {
                        c6548fC3.m29330R();
                    }
                    return Ti2.f14964a;
                }
            }, c6548fC2);
            if (z) {
                c6548fC2.m29337Y(-326901395);
                C1734aA m8779a = AbstractC1655Yz.m8779a(AbstractC0785Lh.m4472g(5), C14046yV0.f61203n, c6548fC2, 6);
                int hashCode = Long.hashCode(c6548fC2.f44763T);
                InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
                InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC2, interfaceC11202h114);
                InterfaceC1340UB.f15274S8.getClass();
                C1081QC c1081qc = C1276TB.f14533b;
                c6548fC2.m29344c0();
                if (c6548fC2.f44762S) {
                    c6548fC2.m29359k(c1081qc);
                } else {
                    c6548fC2.m29364m0();
                }
                C90.m1074Z(c6548fC2, m8779a, C1276TB.f14537f);
                C90.m1074Z(c6548fC2, m29361l, C1276TB.f14536e);
                C90.m1064P(c6548fC2, Integer.valueOf(hashCode), C1276TB.f14538g);
                C90.m1070V(c6548fC2, C1276TB.f14539h);
                C90.m1074Z(c6548fC2, m34941E, C1276TB.f14535d);
                m2174x0.invoke(c6548fC2, 6);
                c6548fC2.m29367p(true);
                c6548fC2.m29367p(false);
                c6548fC = c6548fC2;
                interfaceC11202h112 = interfaceC11202h114;
            } else {
                c6548fC2.m29337Y(-326733716);
                float f3 = 5;
                c6548fC = c6548fC2;
                AbstractC11621je0.m31666a(interfaceC11202h114, AbstractC0785Lh.m4472g(f3), AbstractC0785Lh.m4472g(f3), null, 0, 0, m2174x0(2047332587, new C8490yG(m2174x0, 3), c6548fC2), c6548fC, (i6 & 14) | 1573296);
                interfaceC11202h112 = interfaceC11202h114;
                c6548fC.m29367p(false);
            }
        } else {
            c6548fC = c6548fC2;
            c6548fC.m29330R();
        }
        final InterfaceC11202h11 interfaceC11202h115 = interfaceC11202h112;
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new Function2(c11637jj1, arrayList, z, z2, i, f, str, f2, interfaceC13254te0, function2, interfaceC13254te02, i2, i3) { // from class: si1

                /* renamed from: b */
                public final /* synthetic */ C11637jj1 f57161b;

                /* renamed from: c */
                public final /* synthetic */ ArrayList f57162c;

                /* renamed from: d */
                public final /* synthetic */ boolean f57163d;

                /* renamed from: e */
                public final /* synthetic */ boolean f57164e;

                /* renamed from: f */
                public final /* synthetic */ int f57165f;

                /* renamed from: g */
                public final /* synthetic */ float f57166g;

                /* renamed from: h */
                public final /* synthetic */ String f57167h;

                /* renamed from: i */
                public final /* synthetic */ float f57168i;

                /* renamed from: j */
                public final /* synthetic */ InterfaceC13254te0 f57169j;

                /* renamed from: k */
                public final /* synthetic */ Function2 f57170k;

                /* renamed from: l */
                public final /* synthetic */ InterfaceC13254te0 f57171l;

                /* renamed from: m */
                public final /* synthetic */ int f57172m;

                {
                    this.f57172m = i3;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m1345r0 = Cg2.m1345r0(3073);
                    FB1.m2136I(InterfaceC11202h11.this, this.f57161b, this.f57162c, this.f57163d, this.f57164e, this.f57165f, this.f57166g, this.f57167h, this.f57168i, this.f57169j, this.f57170k, this.f57171l, (InterfaceC1537XB) obj, m1345r0, this.f57172m);
                    return Ti2.f14964a;
                }
            };
        }
    }

    /* renamed from: I0 */
    public static final long m2137I0(long j) {
        C1624YX c1624yx = C1691ZX.f19391b;
        boolean z = j > 0;
        if (z) {
            return C1691ZX.m9000f(C1691ZX.m9003i(j, Y51.m8414U(999999L, EnumC6439dY.f43419b)));
        }
        if (z) {
            throw new NoWhenBranchMatchedException();
        }
        return 0L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:134:0x01d9, code lost:
    
        r18 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x01e0, code lost:
    
        if (r10 == p000.EnumC9766Uq0.f15765c) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01d4, code lost:
    
        if (r10 != p000.EnumC9766Uq0.f15764b) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01d6, code lost:
    
        r18 = true;
     */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m2138J(p000.InterfaceC11202h11 r44, final p000.C9913Xi1 r45, final p000.C11637jj1 r46, final int r47, final int r48, final kotlin.jvm.functions.Function2 r49, final p000.InterfaceC13254te0 r50, final p000.InterfaceC13254te0 r51, final p000.InterfaceC13254te0 r52, final p000.InterfaceC13254te0 r53, final p000.InterfaceC13254te0 r54, final p000.InterfaceC13254te0 r55, final kotlin.jvm.functions.Function1 r56, final kotlin.jvm.functions.Function1 r57, final p000.InterfaceC13254te0 r58, final p000.InterfaceC13254te0 r59, final p000.InterfaceC13254te0 r60, final p000.InterfaceC13254te0 r61, p000.InterfaceC1537XB r62, final int r63) {
        /*
            Method dump skipped, instructions count: 1268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.FB1.m2138J(h11, Xi1, jj1, int, int, kotlin.jvm.functions.Function2, te0, te0, te0, te0, te0, te0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, te0, te0, te0, te0, XB, int):void");
    }

    /* renamed from: K */
    public static RadialGradient m2139K(long j, float f, ArrayList arrayList, ArrayList arrayList2) {
        AbstractC12776qh2.m33664v0(arrayList, arrayList2);
        return new RadialGradient(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), f, AbstractC12776qh2.m33629Y(arrayList), AbstractC12776qh2.m33630Z(arrayList2, arrayList), Shader.TileMode.CLAMP);
    }

    /* renamed from: K0 */
    public static final void m2140K0(String str, String str2) {
        AbstractC10379bz0.m10865q(str2, "output");
        File file = new File(str);
        BufferedInputStream bufferedInputStream = new BufferedInputStream(AbstractC7152a.m31037g(new FileInputStream(file), file), 4096);
        try {
            File file2 = new File(str2);
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(AbstractC7152a.m31041k(new FileOutputStream(file2), file2), 8192));
            try {
                zipOutputStream.putNextEntry(new ZipEntry(AbstractC13814x12.m35618d1(IOUtils.DIR_SEPARATOR_UNIX, str, str)));
                m2148T(bufferedInputStream, zipOutputStream, 4096);
                zipOutputStream.closeEntry();
                zipOutputStream.close();
                bufferedInputStream.close();
            } finally {
            }
        } finally {
        }
    }

    /* renamed from: L */
    public static final SweepGradient m2141L(long j, ArrayList arrayList, ArrayList arrayList2) {
        AbstractC12776qh2.m33664v0(arrayList, arrayList2);
        return new SweepGradient(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), AbstractC12776qh2.m33629Y(arrayList), AbstractC12776qh2.m33630Z(arrayList2, arrayList));
    }

    /* renamed from: M */
    public static final Typeface m2142M(Typeface typeface, int i, int i2, String str, AssetManager assetManager) {
        Typeface create;
        AbstractC10379bz0.m10865q(assetManager, "assetManager");
        C13807wz1 c13807wz1 = new C13807wz1(i, i2);
        if (str != null) {
            return C13970xz1.f60856e.m35965a(str, c13807wz1, assetManager);
        }
        if (typeface == null) {
            typeface = Typeface.DEFAULT;
        }
        int i3 = Build.VERSION.SDK_INT;
        int i4 = c13807wz1.f60059b;
        boolean z = c13807wz1.f60058a;
        if (i3 < 28) {
            Typeface create2 = Typeface.create(typeface, i4 < 700 ? z ? 2 : 0 : z ? 3 : 1);
            AbstractC10379bz0.m10862n(create2);
            return create2;
        }
        create = Typeface.create(typeface, i4, z);
        AbstractC10379bz0.m10862n(create);
        return create;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m2143O(p000.AbstractC0017AF r4) {
        /*
            boolean r0 = r4 instanceof p000.C0227DQ
            if (r0 == 0) goto L13
            r0 = r4
            DQ r0 = (p000.C0227DQ) r0
            int r1 = r0.f2661g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2661g = r1
            goto L18
        L13:
            DQ r0 = new DQ
            r0.<init>(r4)
        L18:
            java.lang.Object r4 = r0.f2660f
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f2661g
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L2b:
            p000.AbstractC13426uh0.m34954S(r4)
            goto L47
        L2f:
            p000.AbstractC13426uh0.m34954S(r4)
            r0.f2661g = r3
            nu r4 = new nu
            yF r0 = p000.AbstractC10369bv2.m10803y(r0)
            r4.<init>(r3, r0)
            r4.m32863t()
            java.lang.Object r4 = r4.m32862s()
            if (r4 != r1) goto L47
            return
        L47:
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.FB1.m2143O(AF):void");
    }

    /* renamed from: P */
    public static final int m2144P(int i, int i2) {
        return i << (((i2 % 10) * 3) + 1);
    }

    /* renamed from: Q */
    public static final void m2145Q(View view) {
        AbstractC10379bz0.m10865q(view, "<this>");
        C12734qQ1 m10831N = AbstractC10379bz0.m10831N(new Nn2(view, null));
        while (m10831N.hasNext()) {
            ArrayList arrayList = m2161k0((View) m10831N.next()).f57269a;
            for (int m7475H = Uv2.m7475H(arrayList); -1 < m7475H; m7475H--) {
                ((C14259zn2) arrayList.get(m7475H)).f62031a.disposeComposition();
            }
        }
    }

    /* renamed from: R */
    public static C1320Ts m2146R(C1320Ts c1320Ts, InterfaceC7927px interfaceC7927px, C12220nF1 c12220nF1, int i) {
        if ((i & 2) != 0) {
            c12220nF1 = null;
        }
        AbstractC10379bz0.m10865q(c1320Ts, "<this>");
        return new C1320Ts((C13024sA0) c1320Ts.f15038b, c12220nF1 != null ? new CK0(c1320Ts, interfaceC7927px, c12220nF1, 0) : (Gg2) c1320Ts.f15039c, AbstractC13019s81.m34079V(OM0.f10863c, new C7713n2(2, c1320Ts, interfaceC7927px)));
    }

    /* renamed from: S */
    public static final C8352wB m2147S(InterfaceC1537XB interfaceC1537XB, int i, EI0 ei0) {
        C8352wB c8352wB;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29334V(Integer.rotateLeft(i, 1), f4074c);
        Object m29325L = c6548fC.m29325L();
        if (m29325L == C1472WB.f16785a) {
            c8352wB = new C8352wB(ei0, true, i);
            c6548fC.m29358j0(c8352wB);
        } else {
            AbstractC10379bz0.m10863o(m29325L, "null cannot be cast to non-null type androidx.compose.runtime.internal.ComposableLambdaImpl");
            c8352wB = (C8352wB) m29325L;
            c8352wB.m35339i(ei0);
        }
        c6548fC.m29367p(false);
        return c8352wB;
    }

    /* renamed from: T */
    public static final long m2148T(InputStream inputStream, OutputStream outputStream, int i) {
        AbstractC10379bz0.m10865q(inputStream, "<this>");
        AbstractC10379bz0.m10865q(outputStream, "out");
        byte[] bArr = new byte[i];
        int read = inputStream.read(bArr);
        long j = 0;
        while (read >= 0) {
            outputStream.write(bArr, 0, read);
            j += read;
            read = inputStream.read(bArr);
        }
        return j;
    }

    /* renamed from: U */
    public static final C1320Ts m2149U(C1320Ts c1320Ts, InterfaceC1368Ud interfaceC1368Ud) {
        AbstractC10379bz0.m10865q(c1320Ts, "<this>");
        AbstractC10379bz0.m10865q(interfaceC1368Ud, "additionalAnnotations");
        return interfaceC1368Ud.isEmpty() ? c1320Ts : new C1320Ts((C13024sA0) c1320Ts.f15038b, (Gg2) c1320Ts.f15039c, AbstractC13019s81.m34079V(OM0.f10863c, new C7713n2(3, c1320Ts, interfaceC1368Ud)));
    }

    /* renamed from: V */
    public static final void m2150V(C9210Ki0 c9210Ki0, C11484im2 c11484im2) {
        int size = c11484im2.f47315j.size();
        for (int i = 0; i < size; i++) {
            AbstractC11810km2 abstractC11810km2 = (AbstractC11810km2) c11484im2.f47315j.get(i);
            if (abstractC11810km2 instanceof C11973lm2) {
                C12135mm1 c12135mm1 = new C12135mm1();
                C11973lm2 c11973lm2 = (C11973lm2) abstractC11810km2;
                c12135mm1.f52731d = c11973lm2.f51809b;
                c12135mm1.f52741n = true;
                c12135mm1.m34414c();
                c12135mm1.f52746s.f47186a.setFillType(c11973lm2.f51810c == 1 ? Path.FillType.EVEN_ODD : Path.FillType.WINDING);
                c12135mm1.m34414c();
                c12135mm1.m34414c();
                c12135mm1.f52729b = c11973lm2.f51811d;
                c12135mm1.m34414c();
                c12135mm1.f52730c = c11973lm2.f51812e;
                c12135mm1.m34414c();
                c12135mm1.f52734g = c11973lm2.f51813f;
                c12135mm1.m34414c();
                c12135mm1.f52732e = c11973lm2.f51814g;
                c12135mm1.m34414c();
                c12135mm1.f52733f = c11973lm2.f51815h;
                c12135mm1.f52742o = true;
                c12135mm1.m34414c();
                c12135mm1.f52735h = c11973lm2.f51816i;
                c12135mm1.f52742o = true;
                c12135mm1.m34414c();
                c12135mm1.f52736i = c11973lm2.f51817j;
                c12135mm1.f52742o = true;
                c12135mm1.m34414c();
                c12135mm1.f52737j = c11973lm2.f51818k;
                c12135mm1.f52742o = true;
                c12135mm1.m34414c();
                c12135mm1.f52738k = c11973lm2.f51819l;
                c12135mm1.f52743p = true;
                c12135mm1.m34414c();
                c12135mm1.f52739l = c11973lm2.f51820m;
                c12135mm1.f52743p = true;
                c12135mm1.m34414c();
                c12135mm1.f52740m = c11973lm2.f51821n;
                c12135mm1.f52743p = true;
                c12135mm1.m34414c();
                c9210Ki0.m4166e(i, c12135mm1);
            } else if (abstractC11810km2 instanceof C11484im2) {
                C9210Ki0 c9210Ki02 = new C9210Ki0();
                C11484im2 c11484im22 = (C11484im2) abstractC11810km2;
                c9210Ki02.f8130k = c11484im22.f47306a;
                c9210Ki02.m34414c();
                c9210Ki02.f8131l = c11484im22.f47307b;
                c9210Ki02.f8138s = true;
                c9210Ki02.m34414c();
                c9210Ki02.f8134o = c11484im22.f47310e;
                c9210Ki02.f8138s = true;
                c9210Ki02.m34414c();
                c9210Ki02.f8135p = c11484im22.f47311f;
                c9210Ki02.f8138s = true;
                c9210Ki02.m34414c();
                c9210Ki02.f8136q = c11484im22.f47312g;
                c9210Ki02.f8138s = true;
                c9210Ki02.m34414c();
                c9210Ki02.f8137r = c11484im22.f47313h;
                c9210Ki02.f8138s = true;
                c9210Ki02.m34414c();
                c9210Ki02.f8132m = c11484im22.f47308c;
                c9210Ki02.f8138s = true;
                c9210Ki02.m34414c();
                c9210Ki02.f8133n = c11484im22.f47309d;
                c9210Ki02.f8138s = true;
                c9210Ki02.m34414c();
                c9210Ki02.f8125f = c11484im22.f47314i;
                c9210Ki02.f8126g = true;
                c9210Ki02.m34414c();
                m2150V(c9210Ki02, c11484im22);
                c9210Ki0.m4166e(i, c9210Ki02);
            }
        }
    }

    /* renamed from: W */
    public static final U02 m2151W(ReactApplicationContext reactApplicationContext) {
        long j;
        StorageManager storageManager;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockSizeLong = statFs.getBlockSizeLong() * statFs.getBlockCountLong();
        long blockSizeLong2 = statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong();
        try {
            storageManager = (StorageManager) reactApplicationContext.getSystemService(C5126m4.a.f35770k);
        } catch (Exception e) {
            AbstractC6925S.m30751h("StorageMonitor", "Error getting allocatable bytes: " + e.getMessage());
        }
        if (storageManager != null) {
            long allocatableBytes = storageManager.getAllocatableBytes(StorageManager.UUID_DEFAULT);
            if (allocatableBytes > blockSizeLong2) {
                j = allocatableBytes;
                return new U02(blockSizeLong, j, blockSizeLong - j);
            }
        }
        j = blockSizeLong2;
        return new U02(blockSizeLong, j, blockSizeLong - j);
    }

    /* renamed from: Y */
    public static final Object m2152Y(long j, InterfaceC8489yF interfaceC8489yF) {
        if (j > 0) {
            C7770nu c7770nu = new C7770nu(1, AbstractC10369bv2.m10803y(interfaceC8489yF));
            c7770nu.m32863t();
            if (j < Long.MAX_VALUE) {
                m2158f0(c7770nu.f53604e).mo1181p(j, c7770nu);
            }
            Object m32862s = c7770nu.m32862s();
            if (m32862s == EnumC1281TG.f14601a) {
                return m32862s;
            }
        }
        return Ti2.f14964a;
    }

    /* renamed from: Z */
    public static String m2153Z(AbstractC8264us abstractC8264us) {
        StringBuilder sb = new StringBuilder(abstractC8264us.size());
        for (int i = 0; i < abstractC8264us.size(); i++) {
            byte mo32544b = abstractC8264us.mo32544b(i);
            if (mo32544b == 34) {
                sb.append("\\\"");
            } else if (mo32544b == 39) {
                sb.append("\\'");
            } else if (mo32544b != 92) {
                switch (mo32544b) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (mo32544b < 32 || mo32544b > 126) {
                            sb.append(IOUtils.DIR_SEPARATOR_WINDOWS);
                            sb.append((char) (((mo32544b >>> 6) & 3) + 48));
                            sb.append((char) (((mo32544b >>> 3) & 7) + 48));
                            sb.append((char) ((mo32544b & 7) + 48));
                            break;
                        } else {
                            sb.append((char) mo32544b);
                            break;
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    /* renamed from: a0 */
    public static AbstractC1831x m2154a0(ViewGroup viewGroup) {
        boolean z;
        boolean z2;
        ViewGroup viewGroup2 = viewGroup;
        while (true) {
            z = viewGroup2 instanceof EB1;
            if (z || (viewGroup2 instanceof InterfaceC13088sd0) || viewGroup2.getParent() == null) {
                break;
            }
            ViewParent parent = viewGroup2.getParent();
            AbstractC10379bz0.m10864p(parent, "getParent(...)");
            viewGroup2 = parent;
        }
        if (viewGroup2 instanceof InterfaceC13088sd0) {
            AbstractComponentCallbacksC1822o associatedFragment = ((InterfaceC13088sd0) viewGroup2).getAssociatedFragment();
            if (associatedFragment != null) {
                return associatedFragment.getChildFragmentManager();
            }
            throw new IllegalStateException(("[RNScreens] Parent fragment providing view " + viewGroup2 + " returned nullish fragment").toString());
        }
        if (!z) {
            throw new IllegalStateException("[RNScreens] Expected parent to be a ReactRootView, instead found: ".concat(viewGroup2.getClass().getName()).toString());
        }
        EB1 eb1 = (EB1) viewGroup2;
        Context context = eb1.getContext();
        while (true) {
            z2 = context instanceof FragmentActivity;
            if (z2 || !(context instanceof ContextWrapper)) {
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (!z2) {
            throw new IllegalStateException("[RNScreens] In order to use react-native-screens components your app's activity need to extend ReactActivity");
        }
        FragmentActivity fragmentActivity = (FragmentActivity) context;
        if (fragmentActivity.getSupportFragmentManager().f21046c.m9787f().isEmpty()) {
            return fragmentActivity.getSupportFragmentManager();
        }
        try {
            return AbstractC1831x.m9838C(eb1).getChildFragmentManager();
        } catch (IllegalStateException unused) {
            return fragmentActivity.getSupportFragmentManager();
        }
    }

    /* renamed from: b0 */
    public static final InterfaceC11202h11 m2155b0(InterfaceC11202h11 interfaceC11202h11, C10002Za0 c10002Za0) {
        return interfaceC11202h11.then(new C10144ab0(c10002Za0));
    }

    /* renamed from: c0 */
    public static final long m2156c0(ReactApplicationContext reactApplicationContext) {
        try {
            StorageManager storageManager = (StorageManager) reactApplicationContext.getSystemService(C5126m4.a.f35770k);
            if (storageManager != null) {
                return storageManager.getAllocatableBytes(StorageManager.UUID_DEFAULT);
            }
        } catch (Exception e) {
            AbstractC6925S.m30751h("StorageMonitor", "Error getting allocatable bytes: " + e.getMessage());
        }
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong();
    }

    /* renamed from: f0 */
    public static final InterfaceC0160CQ m2158f0(InterfaceC0481HG interfaceC0481HG) {
        InterfaceC0344FG interfaceC0344FG = interfaceC0481HG.get(V81.f16064e);
        InterfaceC0160CQ interfaceC0160CQ = interfaceC0344FG instanceof InterfaceC0160CQ ? (InterfaceC0160CQ) interfaceC0344FG : null;
        return interfaceC0160CQ == null ? AbstractC6691hO.f46244a : interfaceC0160CQ;
    }

    /* renamed from: i0 */
    public static final synchronized int m2159i0() {
        int i;
        synchronized (FB1.class) {
            i = f4073b;
            f4073b = i + 10;
        }
        return i;
    }

    /* renamed from: j0 */
    public static C6400cy m2160j0(Context context, String str) {
        C6400cy c6400cy;
        HashMap hashMap = ClipboardFileProvider.f44496d;
        synchronized (hashMap) {
            try {
                c6400cy = (C6400cy) hashMap.get(str);
                if (c6400cy == null) {
                    try {
                        try {
                            c6400cy = m2169s0(context, str);
                            hashMap.put(str, c6400cy);
                        } catch (IOException e) {
                            throw new IllegalArgumentException("Failed to parse expo.modules.clipboard.CLIPBOARD_FILE_PROVIDER_PATHS meta-data", e);
                        }
                    } catch (XmlPullParserException e2) {
                        throw new IllegalArgumentException("Failed to parse expo.modules.clipboard.CLIPBOARD_FILE_PROVIDER_PATHS meta-data", e2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c6400cy;
    }

    /* renamed from: k0 */
    public static final C13128sq1 m2161k0(View view) {
        C13128sq1 c13128sq1 = (C13128sq1) view.getTag(2131362446);
        if (c13128sq1 != null) {
            return c13128sq1;
        }
        C13128sq1 c13128sq12 = new C13128sq1();
        view.setTag(2131362446, c13128sq12);
        return c13128sq12;
    }

    /* renamed from: l0 */
    public static final long m2162l0(long j) {
        if (j < 0) {
            C1624YX c1624yx = C1691ZX.f19391b;
            return C1691ZX.f19393d;
        }
        C1624YX c1624yx2 = C1691ZX.f19391b;
        return C1691ZX.f19392c;
    }

    /* renamed from: m0 */
    public static boolean m2163m0(int i) {
        return (i & 32768) != 0;
    }

    /* renamed from: n0 */
    public static boolean m2164n0(int i) {
        if (i != 15 && i != 255) {
            if (i == 32768) {
                return Build.VERSION.SDK_INT >= 30;
            }
            if (i != 32783) {
                return i == 33023 || i == 0;
            }
            int i2 = Build.VERSION.SDK_INT;
            return i2 < 28 || i2 > 29;
        }
        return true;
    }

    /* renamed from: o0 */
    public static final InterfaceC11202h11 m2165o0(InterfaceC11202h11 interfaceC11202h11, Function1 function1) {
        return interfaceC11202h11.then(new C11622je1(function1));
    }

    /* renamed from: p0 */
    public static final int m2166p0(String str) {
        if (AbstractC10379bz0.m10859k(str, "italic")) {
            return 2;
        }
        return AbstractC10379bz0.m10859k(str, Constants.NORMAL) ? 0 : -1;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* renamed from: q0 */
    public static final String m2167q0(ReadableArray readableArray) {
        if (readableArray == null || readableArray.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int size = readableArray.size();
        for (int i = 0; i < size; i++) {
            String string = readableArray.getString(i);
            if (string != null) {
                switch (string.hashCode()) {
                    case -1983120972:
                        if (string.equals("stylistic-thirteen")) {
                            arrayList.add("'ss13'");
                            break;
                        } else {
                            break;
                        }
                    case -1933522176:
                        if (string.equals("stylistic-fifteen")) {
                            arrayList.add("'ss15'");
                            break;
                        } else {
                            break;
                        }
                    case -1534462052:
                        if (string.equals("stylistic-eighteen")) {
                            arrayList.add("'ss18'");
                            break;
                        } else {
                            break;
                        }
                    case -1195362251:
                        if (string.equals("proportional-nums")) {
                            arrayList.add("'pnum'");
                            break;
                        } else {
                            break;
                        }
                    case -1061392823:
                        if (string.equals("lining-nums")) {
                            arrayList.add("'lnum'");
                            break;
                        } else {
                            break;
                        }
                    case -899039099:
                        if (string.equals("historical-ligatures")) {
                            arrayList.add("'hlig'");
                            break;
                        } else {
                            break;
                        }
                    case -771984547:
                        if (string.equals("tabular-nums")) {
                            arrayList.add("'tnum'");
                            break;
                        } else {
                            break;
                        }
                    case -672279417:
                        if (string.equals("discretionary-ligatures")) {
                            arrayList.add("'dlig'");
                            break;
                        } else {
                            break;
                        }
                    case -659678800:
                        if (string.equals("oldstyle-nums")) {
                            arrayList.add("'onum'");
                            break;
                        } else {
                            break;
                        }
                    case 249095901:
                        if (string.equals("no-contextual")) {
                            arrayList.add("'calt' off");
                            break;
                        } else {
                            break;
                        }
                    case 273808209:
                        if (string.equals("contextual")) {
                            arrayList.add("'calt'");
                            break;
                        } else {
                            break;
                        }
                    case 289909490:
                        if (string.equals("no-common-ligatures")) {
                            arrayList.add("'liga' off");
                            arrayList.add("'clig' off");
                            break;
                        } else {
                            break;
                        }
                    case 296506098:
                        if (string.equals("stylistic-eight")) {
                            arrayList.add("'ss08'");
                            break;
                        } else {
                            break;
                        }
                    case 309330544:
                        if (string.equals("stylistic-seven")) {
                            arrayList.add("'ss07'");
                            break;
                        } else {
                            break;
                        }
                    case 310339585:
                        if (string.equals("stylistic-three")) {
                            arrayList.add("'ss03'");
                            break;
                        } else {
                            break;
                        }
                    case 604478526:
                        if (string.equals("stylistic-eleven")) {
                            arrayList.add("'ss11'");
                            break;
                        } else {
                            break;
                        }
                    case 915975441:
                        if (string.equals("no-historical-ligatures")) {
                            arrayList.add("'hlig' off");
                            break;
                        } else {
                            break;
                        }
                    case 979426287:
                        if (string.equals("stylistic-five")) {
                            arrayList.add("'ss05'");
                            break;
                        } else {
                            break;
                        }
                    case 979432035:
                        if (string.equals("stylistic-four")) {
                            arrayList.add("'ss04'");
                            break;
                        } else {
                            break;
                        }
                    case 979664367:
                        if (string.equals("stylistic-nine")) {
                            arrayList.add("'ss09'");
                            break;
                        } else {
                            break;
                        }
                    case 1001434505:
                        if (string.equals("stylistic-one")) {
                            arrayList.add("'ss01'");
                            break;
                        } else {
                            break;
                        }
                    case 1001438213:
                        if (string.equals("stylistic-six")) {
                            arrayList.add("'ss06'");
                            break;
                        } else {
                            break;
                        }
                    case 1001439040:
                        if (string.equals("stylistic-ten")) {
                            arrayList.add("'ss10'");
                            break;
                        } else {
                            break;
                        }
                    case 1001439599:
                        if (string.equals("stylistic-two")) {
                            arrayList.add("'ss02'");
                            break;
                        } else {
                            break;
                        }
                    case 1030714463:
                        if (string.equals("stylistic-sixteen")) {
                            arrayList.add("'ss16'");
                            break;
                        } else {
                            break;
                        }
                    case 1044065430:
                        if (string.equals("stylistic-twelve")) {
                            arrayList.add("'ss12'");
                            break;
                        } else {
                            break;
                        }
                    case 1044067310:
                        if (string.equals("stylistic-twenty")) {
                            arrayList.add("'ss20'");
                            break;
                        } else {
                            break;
                        }
                    case 1082592379:
                        if (string.equals("no-discretionary-ligatures")) {
                            arrayList.add("'dlig' off");
                            break;
                        } else {
                            break;
                        }
                    case 1183323111:
                        if (string.equals("small-caps")) {
                            arrayList.add("'smcp'");
                            break;
                        } else {
                            break;
                        }
                    case 1223989350:
                        if (string.equals("common-ligatures")) {
                            arrayList.add("'liga'");
                            arrayList.add("'clig'");
                            break;
                        } else {
                            break;
                        }
                    case 1463562569:
                        if (string.equals("stylistic-nineteen")) {
                            arrayList.add("'ss19'");
                            break;
                        } else {
                            break;
                        }
                    case 1648446397:
                        if (string.equals("stylistic-fourteen")) {
                            arrayList.add("'ss14'");
                            break;
                        } else {
                            break;
                        }
                    case 2097122634:
                        if (string.equals("stylistic-seventeen")) {
                            arrayList.add("'ss17'");
                            break;
                        } else {
                            break;
                        }
                }
            }
        }
        return TextUtils.join(", ", arrayList);
    }

    /* renamed from: r0 */
    public static final int m2168r0(String str) {
        if (str == null) {
            return -1;
        }
        switch (str.hashCode()) {
            case -1039745817:
                return !str.equals(Constants.NORMAL) ? -1 : 400;
            case 48625:
                return !str.equals("100") ? -1 : 100;
            case 49586:
                return !str.equals("200") ? -1 : 200;
            case 50547:
                if (str.equals("300")) {
                    return C5651d.f40912a;
                }
                return -1;
            case 51508:
                return !str.equals("400") ? -1 : 400;
            case 52469:
                return !str.equals("500") ? -1 : 500;
            case 53430:
                return !str.equals("600") ? -1 : 600;
            case 54391:
                return !str.equals("700") ? -1 : 700;
            case 55352:
                return !str.equals("800") ? -1 : 800;
            case 56313:
                return !str.equals("900") ? -1 : 900;
            case 3029637:
                return !str.equals("bold") ? -1 : 700;
            default:
                return -1;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: s0 */
    public static C6400cy m2169s0(Context context, String str) {
        File file;
        C6400cy c6400cy = new C6400cy(str);
        PackageManager packageManager = context.getPackageManager();
        ProviderInfo resolveContentProvider = packageManager.resolveContentProvider(str, 128);
        if (resolveContentProvider == null) {
            throw new IllegalArgumentException("Couldn't find meta-data for provider with authority ".concat(str));
        }
        XmlResourceParser loadXmlMetaData = resolveContentProvider.loadXmlMetaData(packageManager, "expo.modules.clipboard.CLIPBOARD_FILE_PROVIDER_PATHS");
        if (loadXmlMetaData == null) {
            throw new IllegalArgumentException("Missing expo.modules.clipboard.CLIPBOARD_FILE_PROVIDER_PATHS meta-data");
        }
        while (true) {
            int next = loadXmlMetaData.next();
            if (next == 1) {
                return c6400cy;
            }
            if (next == 2) {
                String name = loadXmlMetaData.getName();
                AbstractC10379bz0.m10862n(name);
                switch (name.hashCode()) {
                    case -1642807877:
                        if (name.equals("files-path")) {
                            file = context.getFilesDir();
                            break;
                        }
                        file = null;
                        break;
                    case -1360690478:
                        if (name.equals("external-cache-path")) {
                            File[] externalCacheDirs = context.getExternalCacheDirs();
                            AbstractC10379bz0.m10864p(externalCacheDirs, "getExternalCacheDirs(...)");
                            if (externalCacheDirs.length == 0) {
                                externalCacheDirs = null;
                            }
                            if (externalCacheDirs != null) {
                                file = externalCacheDirs[0];
                                break;
                            }
                        }
                        file = null;
                        break;
                    case -913292752:
                        if (name.equals("root-path")) {
                            file = ClipboardFileProvider.f44495c;
                            break;
                        }
                        file = null;
                        break;
                    case -50149145:
                        if (name.equals("external-path")) {
                            file = Environment.getExternalStorageDirectory();
                            break;
                        }
                        file = null;
                        break;
                    case -17221744:
                        if (name.equals("cache-path")) {
                            file = context.getCacheDir();
                            break;
                        }
                        file = null;
                        break;
                    case 1308690685:
                        if (name.equals("external-files-path")) {
                            File[] externalFilesDirs = context.getExternalFilesDirs(null);
                            AbstractC10379bz0.m10864p(externalFilesDirs, "getExternalFilesDirs(...)");
                            if (externalFilesDirs.length == 0) {
                                externalFilesDirs = null;
                            }
                            if (externalFilesDirs != null) {
                                file = externalFilesDirs[0];
                                break;
                            }
                        }
                        file = null;
                        break;
                    default:
                        file = null;
                        break;
                }
                if (file != null) {
                    String attributeValue = loadXmlMetaData.getAttributeValue(null, "name");
                    String attributeValue2 = loadXmlMetaData.getAttributeValue(null, "path");
                    File file2 = ClipboardFileProvider.f44495c;
                    String str2 = new String[]{attributeValue2}[0];
                    if (str2 != null) {
                        file = new File(file, str2);
                    }
                    if (attributeValue != null && !TextUtils.isEmpty(attributeValue)) {
                        try {
                            c6400cy.f42955b.put(attributeValue, file.getCanonicalFile());
                        } catch (IOException e) {
                            throw new IllegalArgumentException(AbstractC8432xM.m35718d(file, "Failed to resolve canonical path for "), e);
                        }
                    }
                } else {
                    continue;
                }
            }
        }
        throw new IllegalArgumentException("Name must not be empty");
    }

    /* renamed from: t0 */
    public static final long m2170t0(long j, long j2) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) + ((int) (j2 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) + ((int) (j2 & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
    }

    /* renamed from: v0 */
    public static Object m2172v0(InterfaceC14092ym0 interfaceC14092ym0, String str, JSONObject jSONObject, AbstractC0017AF abstractC0017AF) {
        C13275tl0 c13275tl0 = (C13275tl0) interfaceC14092ym0;
        return c13275tl0.m34743e(str, AbstractC5514g.f38588f, jSONObject, ((C7791oD) c13275tl0.f57975c.m32482a()).getHttpTimeout(), null, abstractC0017AF);
    }

    /* renamed from: w0 */
    public static final byte[] m2173w0(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
        m2148T(inputStream, byteArrayOutputStream, 8192);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        AbstractC10379bz0.m10864p(byteArray, "toByteArray(...)");
        return byteArray;
    }

    /* renamed from: x0 */
    public static final C8352wB m2174x0(int i, InterfaceC8986Ge0 interfaceC8986Ge0, InterfaceC1537XB interfaceC1537XB) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        Object m29325L = c6548fC.m29325L();
        if (m29325L == C1472WB.f16785a) {
            m29325L = new C8352wB(interfaceC8986Ge0, true, i);
            c6548fC.m29358j0(m29325L);
        }
        C8352wB c8352wB = (C8352wB) m29325L;
        c8352wB.m35339i(interfaceC8986Ge0);
        return c8352wB;
    }

    /* renamed from: y0 */
    public static final VectorPainter m2175y0(C9714Tr0 c9714Tr0, InterfaceC1537XB interfaceC1537XB) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        InterfaceC2015cR interfaceC2015cR = (InterfaceC2015cR) c6548fC.m29357j(AbstractC1277TC.f14551h);
        float f = c9714Tr0.f15031j;
        boolean m29347e = c6548fC.m29347e((Float.floatToRawIntBits(interfaceC2015cR.getDensity()) & 4294967295L) | (Float.floatToRawIntBits(f) << 32));
        Object m29325L = c6548fC.m29325L();
        if (m29347e || m29325L == C1472WB.f16785a) {
            C9210Ki0 c9210Ki0 = new C9210Ki0();
            m2150V(c9210Ki0, c9714Tr0.f15027f);
            float f2 = c9714Tr0.f15023b;
            float f3 = c9714Tr0.f15024c;
            long floatToRawIntBits = (Float.floatToRawIntBits(interfaceC2015cR.mo1656f0(f2)) << 32) | (Float.floatToRawIntBits(interfaceC2015cR.mo1656f0(f3)) & 4294967295L);
            float f4 = c9714Tr0.f15025d;
            float f5 = c9714Tr0.f15026e;
            if (Float.isNaN(f4)) {
                f4 = Float.intBitsToFloat((int) (floatToRawIntBits >> 32));
            }
            if (Float.isNaN(f5)) {
                f5 = Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L));
            }
            long floatToRawIntBits2 = (Float.floatToRawIntBits(f4) << 32) | (4294967295L & Float.floatToRawIntBits(f5));
            VectorPainter vectorPainter = new VectorPainter(c9210Ki0);
            String str = c9714Tr0.f15022a;
            long j = c9714Tr0.f15028g;
            C1054Po c1054Po = j != 16 ? new C1054Po(j, c9714Tr0.f15029h) : null;
            boolean z = c9714Tr0.f15030i;
            vectorPainter.f20635e.setValue(new C12417oV1(floatToRawIntBits));
            vectorPainter.f20636f.setValue(Boolean.valueOf(z));
            Wl2 wl2 = vectorPainter.f20637g;
            wl2.f17171g.setValue(c1054Po);
            wl2.f17173i.setValue(new C12417oV1(floatToRawIntBits2));
            wl2.f17167c = str;
            c6548fC.m29358j0(vectorPainter);
            m29325L = vectorPainter;
        }
        return (VectorPainter) m29325L;
    }

    /* renamed from: z0 */
    public static final boolean m2176z0(ND1 nd1, ND1 nd12) {
        if (nd1 == null) {
            return true;
        }
        if (nd1 instanceof ND1) {
            return !nd1.m4904b() || nd1.equals(nd12) || AbstractC10379bz0.m10859k(nd1.f9984c, nd12.f9984c);
        }
        return false;
    }

    @Override // p000.InterfaceC0415GM
    /* renamed from: A */
    public String mo2177A() {
        m2185X();
        throw null;
    }

    @Override // p000.InterfaceC0415GM
    /* renamed from: B */
    public int mo2178B(AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "enumDescriptor");
        m2185X();
        throw null;
    }

    @Override // p000.InterfaceC0415GM
    /* renamed from: C */
    public boolean mo2179C() {
        return true;
    }

    @Override // p000.InterfaceC7519kC
    /* renamed from: D */
    public boolean mo2180D(AQ1 aq1, int i) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        return mo2205u();
    }

    @Override // p000.InterfaceC0415GM
    /* renamed from: E */
    public abstract byte mo2181E();

    @Override // p000.InterfaceC7519kC
    /* renamed from: F */
    public double mo2182F(AQ1 aq1, int i) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        return mo2203s();
    }

    /* renamed from: J0 */
    public abstract InterfaceC10108aJ1 mo2183J0(C11140gg2 c11140gg2, InterfaceC13858xI0 interfaceC13858xI0);

    /* renamed from: N */
    public abstract String mo2184N();

    /* renamed from: X */
    public void m2185X() {
        throw new SerializationException(IF1.f6249a.mo3768b(getClass()) + " can't retrieve untyped values");
    }

    @Override // p000.InterfaceC7519kC
    /* renamed from: b */
    public void mo2186b(AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
    }

    @Override // p000.InterfaceC0415GM
    /* renamed from: c */
    public InterfaceC7519kC mo2187c(AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        return this;
    }

    @Override // p000.InterfaceC7519kC
    /* renamed from: e */
    public InterfaceC0415GM mo2188e(C9445Or1 c9445Or1, int i) {
        AbstractC10379bz0.m10865q(c9445Or1, "descriptor");
        return mo2196k(c9445Or1.mo112h(i));
    }

    /* renamed from: e0 */
    public Object m2189e0(int i) {
        C9512Py0 m2990h = mo2191g0().m2990h(i);
        return m2990h.f12071c.getType().invoke(Integer.valueOf(i - m2990h.f12069a));
    }

    @Override // p000.InterfaceC7519kC
    /* renamed from: f */
    public char mo2190f(C9445Or1 c9445Or1, int i) {
        AbstractC10379bz0.m10865q(c9445Or1, "descriptor");
        return mo2206v();
    }

    /* renamed from: g0 */
    public abstract C0473H9 mo2191g0();

    @Override // p000.InterfaceC7519kC
    /* renamed from: h */
    public byte mo2192h(C9445Or1 c9445Or1, int i) {
        AbstractC10379bz0.m10865q(c9445Or1, "descriptor");
        return mo2181E();
    }

    /* renamed from: h0 */
    public Object m2193h0(int i) {
        Object invoke;
        C9512Py0 m2990h = mo2191g0().m2990h(i);
        int i2 = i - m2990h.f12069a;
        Function1 key = m2990h.f12071c.getKey();
        return (key == null || (invoke = key.invoke(Integer.valueOf(i2))) == null) ? new C1161RO(i) : invoke;
    }

    @Override // p000.InterfaceC7519kC
    /* renamed from: i */
    public String mo2194i(AQ1 aq1, int i) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        return mo2177A();
    }

    @Override // p000.InterfaceC0415GM
    /* renamed from: j */
    public abstract int mo2195j();

    @Override // p000.InterfaceC0415GM
    /* renamed from: k */
    public InterfaceC0415GM mo2196k(AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        return this;
    }

    @Override // p000.InterfaceC7519kC
    /* renamed from: l */
    public int mo2197l(AQ1 aq1, int i) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        return mo2195j();
    }

    @Override // p000.InterfaceC0415GM
    /* renamed from: m */
    public abstract long mo2198m();

    @Override // p000.InterfaceC7519kC
    /* renamed from: o */
    public Object mo2199o(AQ1 aq1, int i, InterfaceC14014yF0 interfaceC14014yF0, Object obj) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        AbstractC10379bz0.m10865q(interfaceC14014yF0, "deserializer");
        if (interfaceC14014yF0.getDescriptor().mo107c() || mo2179C()) {
            return mo2204t(interfaceC14014yF0);
        }
        return null;
    }

    @Override // p000.InterfaceC0415GM
    /* renamed from: p */
    public abstract short mo2200p();

    @Override // p000.InterfaceC0415GM
    /* renamed from: q */
    public float mo2201q() {
        m2185X();
        throw null;
    }

    @Override // p000.InterfaceC7519kC
    /* renamed from: r */
    public long mo2202r(AQ1 aq1, int i) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        return mo2198m();
    }

    @Override // p000.InterfaceC0415GM
    /* renamed from: s */
    public double mo2203s() {
        m2185X();
        throw null;
    }

    @Override // p000.InterfaceC0415GM
    /* renamed from: t */
    public Object mo2204t(InterfaceC14014yF0 interfaceC14014yF0) {
        AbstractC10379bz0.m10865q(interfaceC14014yF0, "deserializer");
        return interfaceC14014yF0.deserialize(this);
    }

    public String toString() {
        switch (this.f4077a) {
            case 17:
                return mo2184N();
            default:
                return super.toString();
        }
    }

    @Override // p000.InterfaceC0415GM
    /* renamed from: u */
    public boolean mo2205u() {
        m2185X();
        throw null;
    }

    @Override // p000.InterfaceC0415GM
    /* renamed from: v */
    public char mo2206v() {
        m2185X();
        throw null;
    }

    @Override // p000.InterfaceC7519kC
    /* renamed from: w */
    public float mo2207w(AQ1 aq1, int i) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        return mo2201q();
    }

    @Override // p000.InterfaceC7519kC
    /* renamed from: y */
    public short mo2208y(C9445Or1 c9445Or1, int i) {
        AbstractC10379bz0.m10865q(c9445Or1, "descriptor");
        return mo2200p();
    }

    @Override // p000.InterfaceC7519kC
    /* renamed from: z */
    public Object mo2209z(AQ1 aq1, int i, InterfaceC14014yF0 interfaceC14014yF0, Object obj) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        AbstractC10379bz0.m10865q(interfaceC14014yF0, "deserializer");
        return mo2204t(interfaceC14014yF0);
    }
}
