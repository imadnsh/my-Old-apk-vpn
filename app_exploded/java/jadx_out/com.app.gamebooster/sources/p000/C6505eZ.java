package p000;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: eZ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C6505eZ implements InterfaceC7654m6, InterfaceC10299bX1, MW1, InterfaceC8819Db2, InterfaceC0573Ih, InterfaceC0988On, J00, InterfaceC0409GG, InterfaceC9469Pc1, InterfaceC2003cF, InterfaceC6424dJ, InterfaceC9740Ud0, InterfaceC13169t40, ZH1, InterfaceC11192gy0 {

    /* renamed from: b */
    public static final C6505eZ f44218b = new C6505eZ(1);

    /* renamed from: c */
    public static final C6505eZ f44219c = new C6505eZ(3);

    /* renamed from: d */
    public static final /* synthetic */ C6505eZ f44220d = new C6505eZ(4);

    /* renamed from: e */
    public static final C6505eZ f44221e = new C6505eZ(5);

    /* renamed from: f */
    public static final C6505eZ f44222f = new C6505eZ(6);

    /* renamed from: g */
    public static final C6505eZ f44223g = new C6505eZ(7);

    /* renamed from: h */
    public static final C6505eZ f44224h = new C6505eZ(8);

    /* renamed from: i */
    public static final C6505eZ f44225i = new C6505eZ(9);

    /* renamed from: j */
    public static final C6505eZ f44226j = new C6505eZ(10);

    /* renamed from: k */
    public static final C6505eZ f44227k = new C6505eZ(11);

    /* renamed from: a */
    public final /* synthetic */ int f44228a;

    public /* synthetic */ C6505eZ(int i) {
        this.f44228a = i;
    }

    /* renamed from: s */
    public static void m29148s(WebView webView, String str) {
        if (webView == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            try {
                webView.evaluateJavascript(str, null);
            } catch (IllegalStateException unused) {
                webView.loadUrl("javascript: " + str);
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    /* renamed from: t */
    public static C7552ki m29149t(List list, InterfaceC12998s11 interfaceC12998s11, EnumC9931Xr1 enumC9931Xr1) {
        List m34825u1 = AbstractC8207tz.m34825u1(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = m34825u1.iterator();
        while (it.hasNext()) {
            AbstractC0682KD m29150u = m29150u(null, it.next());
            if (m29150u != null) {
                arrayList.add(m29150u);
            }
        }
        return interfaceC12998s11 != null ? new C10327bh2(arrayList, interfaceC12998s11.mo3720e().m30020r(enumC9931Xr1)) : new C7552ki(arrayList, new C0463H(enumC9931Xr1, 11));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [s00] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v16, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v20, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v21, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.ArrayList] */
    /* renamed from: u */
    public static AbstractC0682KD m29150u(C13161t11 c13161t11, Object obj) {
        if (obj instanceof Byte) {
            return new C8395ws(((Number) obj).byteValue());
        }
        if (obj instanceof Short) {
            return new ST1(((Number) obj).shortValue());
        }
        if (obj instanceof Integer) {
            return new C9132Ix0(((Number) obj).intValue());
        }
        if (obj instanceof Long) {
            return new TT0(((Number) obj).longValue());
        }
        if (obj instanceof Character) {
            Character ch = (Character) obj;
            ch.getClass();
            return new C6463dw(ch);
        }
        if (obj instanceof Float) {
            return new C8197tp(((Number) obj).floatValue());
        }
        if (obj instanceof Double) {
            return new C8197tp(((Number) obj).doubleValue());
        }
        if (obj instanceof Boolean) {
            Boolean bool = (Boolean) obj;
            bool.getClass();
            return new C8197tp(bool);
        }
        if (obj instanceof String) {
            String str = (String) obj;
            AbstractC10379bz0.m10865q(str, "value");
            return new C13651w12(str);
        }
        if (obj instanceof byte[]) {
            return m29149t(AbstractC7626li.m32277O0((byte[]) obj), c13161t11, EnumC9931Xr1.f18027h);
        }
        boolean z = obj instanceof short[];
        ?? r1 = C12994s00.f56619a;
        int i = 0;
        if (z) {
            short[] sArr = (short[]) obj;
            AbstractC10379bz0.m10865q(sArr, "<this>");
            int length = sArr.length;
            if (length != 0) {
                if (length != 1) {
                    r1 = new ArrayList(sArr.length);
                    int length2 = sArr.length;
                    while (i < length2) {
                        r1.add(Short.valueOf(sArr[i]));
                        i++;
                    }
                } else {
                    r1 = Uv2.m7483R(Short.valueOf(sArr[0]));
                }
            }
            return m29149t(r1, c13161t11, EnumC9931Xr1.f18028i);
        }
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            AbstractC10379bz0.m10865q(iArr, "<this>");
            int length3 = iArr.length;
            if (length3 != 0) {
                if (length3 != 1) {
                    r1 = new ArrayList(iArr.length);
                    int length4 = iArr.length;
                    while (i < length4) {
                        r1.add(Integer.valueOf(iArr[i]));
                        i++;
                    }
                } else {
                    r1 = Uv2.m7483R(Integer.valueOf(iArr[0]));
                }
            }
            return m29149t(r1, c13161t11, EnumC9931Xr1.f18029j);
        }
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            AbstractC10379bz0.m10865q(jArr, "<this>");
            int length5 = jArr.length;
            if (length5 != 0) {
                if (length5 != 1) {
                    r1 = new ArrayList(jArr.length);
                    int length6 = jArr.length;
                    while (i < length6) {
                        r1.add(Long.valueOf(jArr[i]));
                        i++;
                    }
                } else {
                    r1 = Uv2.m7483R(Long.valueOf(jArr[0]));
                }
            }
            return m29149t(r1, c13161t11, EnumC9931Xr1.f18031l);
        }
        if (obj instanceof char[]) {
            char[] cArr = (char[]) obj;
            AbstractC10379bz0.m10865q(cArr, "<this>");
            int length7 = cArr.length;
            if (length7 != 0) {
                if (length7 != 1) {
                    r1 = new ArrayList(cArr.length);
                    int length8 = cArr.length;
                    while (i < length8) {
                        r1.add(Character.valueOf(cArr[i]));
                        i++;
                    }
                } else {
                    r1 = Uv2.m7483R(Character.valueOf(cArr[0]));
                }
            }
            return m29149t(r1, c13161t11, EnumC9931Xr1.f18026g);
        }
        if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            AbstractC10379bz0.m10865q(fArr, "<this>");
            int length9 = fArr.length;
            if (length9 != 0) {
                if (length9 != 1) {
                    r1 = new ArrayList(fArr.length);
                    int length10 = fArr.length;
                    while (i < length10) {
                        r1.add(Float.valueOf(fArr[i]));
                        i++;
                    }
                } else {
                    r1 = Uv2.m7483R(Float.valueOf(fArr[0]));
                }
            }
            return m29149t(r1, c13161t11, EnumC9931Xr1.f18030k);
        }
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            AbstractC10379bz0.m10865q(dArr, "<this>");
            int length11 = dArr.length;
            if (length11 != 0) {
                if (length11 != 1) {
                    r1 = new ArrayList(dArr.length);
                    int length12 = dArr.length;
                    while (i < length12) {
                        r1.add(Double.valueOf(dArr[i]));
                        i++;
                    }
                } else {
                    r1 = Uv2.m7483R(Double.valueOf(dArr[0]));
                }
            }
            return m29149t(r1, c13161t11, EnumC9931Xr1.f18032m);
        }
        if (!(obj instanceof boolean[])) {
            if (obj == null) {
                return new C13412uc1(null);
            }
            return null;
        }
        boolean[] zArr = (boolean[]) obj;
        AbstractC10379bz0.m10865q(zArr, "<this>");
        int length13 = zArr.length;
        if (length13 != 0) {
            if (length13 != 1) {
                r1 = new ArrayList(zArr.length);
                int length14 = zArr.length;
                while (i < length14) {
                    r1.add(Boolean.valueOf(zArr[i]));
                    i++;
                }
            } else {
                r1 = Uv2.m7483R(Boolean.valueOf(zArr[0]));
            }
        }
        return m29149t(r1, c13161t11, EnumC9931Xr1.f18025f);
    }

    @Override // p000.InterfaceC7654m6
    /* renamed from: a */
    public Collection mo6964a(InterfaceC6464dx interfaceC6464dx) {
        return C12994s00.f56619a;
    }

    @Override // p000.InterfaceC0988On
    /* renamed from: b */
    public long mo5377b(long j) {
        return j;
    }

    @Override // p000.InterfaceC2003cF
    /* renamed from: c */
    public long mo6958c(long j, long j2) {
        if (Float.intBitsToFloat((int) (j >> 32)) <= Float.intBitsToFloat((int) (j2 >> 32)) && Float.intBitsToFloat((int) (j & 4294967295L)) <= Float.intBitsToFloat((int) (j2 & 4294967295L))) {
            long floatToRawIntBits = (Float.floatToRawIntBits(1.0f) << 32) | (Float.floatToRawIntBits(1.0f) & 4294967295L);
            int i = QL1.f12418a;
            return floatToRawIntBits;
        }
        float m9173f = AbstractC10075a61.m9173f(j, j2);
        long floatToRawIntBits2 = (Float.floatToRawIntBits(m9173f) << 32) | (Float.floatToRawIntBits(m9173f) & 4294967295L);
        int i2 = QL1.f12418a;
        return floatToRawIntBits2;
    }

    @Override // p000.InterfaceC11192gy0
    public Object convert(Object obj) {
        EnumC7960qT m33536a = EnumC7960qT.m33536a(((Integer) obj).intValue());
        return m33536a == null ? EnumC7960qT.UNRECOGNIZED : m33536a;
    }

    @Override // p000.InterfaceC0573Ih
    /* renamed from: e */
    public void mo3275e(InterfaceC2015cR interfaceC2015cR, int i, int[] iArr, EnumC10270bJ0 enumC10270bJ0, int[] iArr2) {
        AbstractC0785Lh.m4468c(i, iArr, iArr2, false);
    }

    @Override // p000.InterfaceC7654m6
    /* renamed from: f */
    public Collection mo6967f(InterfaceC6464dx interfaceC6464dx) {
        AbstractC10379bz0.m10865q(interfaceC6464dx, "classDescriptor");
        return C12994s00.f56619a;
    }

    @Override // p000.InterfaceC9740Ud0
    /* renamed from: g */
    public void mo7368g(FragmentActivity fragmentActivity) {
    }

    @Override // p000.MW1
    /* renamed from: h */
    public int mo4738h(int i, int i2, int i3, int i4) {
        return 0;
    }

    @Override // p000.InterfaceC7654m6
    /* renamed from: i */
    public Collection mo6969i(C12352o41 c12352o41, InterfaceC6464dx interfaceC6464dx) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        AbstractC10379bz0.m10865q(interfaceC6464dx, "classDescriptor");
        return C12994s00.f56619a;
    }

    @Override // p000.InterfaceC7654m6
    /* renamed from: j */
    public Collection mo6970j(InterfaceC6464dx interfaceC6464dx) {
        return C12994s00.f56619a;
    }

    @Override // p000.ZH1
    /* renamed from: k */
    public JH1 mo3984k(JH1 jh1, C8721Bg1 c8721Bg1) {
        byte[] bArr;
        ByteBuffer asReadOnlyBuffer = ((C8666Ag0) ((C13260tg0) jh1.get()).f57889a.f5867b).f417a.f2733d.asReadOnlyBuffer();
        AtomicReference atomicReference = AbstractC6656gs.f45876a;
        Sl2 sl2 = (asReadOnlyBuffer.isReadOnly() || !asReadOnlyBuffer.hasArray()) ? null : new Sl2(asReadOnlyBuffer.array(), asReadOnlyBuffer.arrayOffset(), asReadOnlyBuffer.limit());
        if (sl2 != null && sl2.f14113a == 0 && sl2.f14114b == sl2.f14115c.length) {
            bArr = asReadOnlyBuffer.array();
        } else {
            ByteBuffer asReadOnlyBuffer2 = asReadOnlyBuffer.asReadOnlyBuffer();
            byte[] bArr2 = new byte[asReadOnlyBuffer2.limit()];
            asReadOnlyBuffer2.get(bArr2);
            bArr = bArr2;
        }
        return new C8581zc(bArr);
    }

    @Override // p000.InterfaceC10299bX1
    /* renamed from: l */
    public boolean mo7277l(Object obj, Object obj2) {
        return obj == obj2;
    }

    @Override // p000.J00
    /* renamed from: m */
    public boolean mo3362m(Object obj, File file, C8721Bg1 c8721Bg1) {
        try {
            AbstractC6656gs.m29853d((ByteBuffer) obj, file);
            return true;
        } catch (IOException e) {
            if (!Log.isLoggable("ByteBufferEncoder", 3)) {
                return false;
            }
            Log.d("ByteBufferEncoder", "Failed to write data", e);
            return false;
        }
    }

    @Override // p000.InterfaceC8819Db2
    /* renamed from: n */
    public C8765Cb2 mo1548n() {
        return new C8765Cb2(P11.m5486a());
    }

    @Override // p000.InterfaceC6424dJ
    /* renamed from: o */
    public Iterable mo5464o(Object obj) {
        Collection mo913g;
        InterfaceC7703mt interfaceC7703mt = (InterfaceC7703mt) obj;
        return (interfaceC7703mt == null || (mo913g = interfaceC7703mt.mo913g()) == null) ? C12994s00.f56619a : mo913g;
    }

    @Override // p000.InterfaceC13169t40
    /* renamed from: q */
    public Object mo6961q(Object obj) {
        switch (this.f44228a) {
            case 22:
                double[] dArr = (double[]) obj;
                if (dArr != null) {
                    return AbstractC1609YI.m8508Q(dArr, X81.f17440f);
                }
                return null;
            default:
                XD1 xd1 = (XD1) obj;
                if (xd1 != null) {
                    return AbstractC1609YI.m8513V(xd1, X81.f17440f);
                }
                return null;
        }
    }

    /* renamed from: r */
    public void m29151r(WebView webView, String str, Object... objArr) {
        String obj;
        if (webView != null) {
            StringBuilder sb = new StringBuilder(128);
            sb.append("if(window.omidBridge!==undefined){omidBridge.");
            sb.append(str);
            sb.append("(");
            if (objArr.length > 0) {
                for (Object obj2 : objArr) {
                    if (obj2 == null) {
                        obj = "null";
                    } else {
                        if (obj2 instanceof String) {
                            obj = obj2.toString();
                            if (!obj.startsWith("{")) {
                                sb.append('\"');
                                sb.append(obj);
                                sb.append('\"');
                            }
                        } else {
                            sb.append(obj2);
                        }
                        sb.append(",");
                    }
                    sb.append(obj);
                    sb.append(",");
                }
                sb.setLength(sb.length() - 1);
            }
            sb.append(")}");
            String sb2 = sb.toString();
            Handler handler = webView.getHandler();
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
            }
            if (Looper.myLooper() == handler.getLooper()) {
                m29148s(webView, sb2);
            } else {
                handler.post(new RunnableC13971xz2(this, webView, sb2, 1));
            }
        }
    }

    public String toString() {
        switch (this.f44228a) {
            case 8:
                return "ReferentialEqualityPolicy";
            case 9:
                return "Start";
            case 10:
                int i = P11.f11316b;
                return "TimeSource(System.nanoTime())";
            case 11:
            default:
                return super.toString();
            case 12:
                return "AbsoluteArrangement#Right";
        }
    }

    /* renamed from: v */
    public void m29152v(int i, String str) {
        AtomicReference atomicReference = AbstractC12108md1.f52614a;
        InterfaceC11782kd1[] interfaceC11782kd1Arr = (InterfaceC11782kd1[]) atomicReference.get();
        if (interfaceC11782kd1Arr != null && interfaceC11782kd1Arr.length > 0) {
            InterfaceC11782kd1 interfaceC11782kd1 = interfaceC11782kd1Arr[0];
            throw null;
        }
        try {
            System.load(str);
            InterfaceC11782kd1[] interfaceC11782kd1Arr2 = (InterfaceC11782kd1[]) atomicReference.get();
            if (interfaceC11782kd1Arr2 == null || interfaceC11782kd1Arr2.length <= 0) {
                return;
            }
            InterfaceC11782kd1 interfaceC11782kd12 = interfaceC11782kd1Arr2[0];
            throw null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                InterfaceC11782kd1[] interfaceC11782kd1Arr3 = (InterfaceC11782kd1[]) AbstractC12108md1.f52614a.get();
                if (interfaceC11782kd1Arr3 == null || interfaceC11782kd1Arr3.length <= 0) {
                    throw th2;
                }
                InterfaceC11782kd1 interfaceC11782kd13 = interfaceC11782kd1Arr3[0];
                throw null;
            }
        }
    }

    @Override // p000.InterfaceC9469Pc1
    /* renamed from: w */
    public Object mo5470w() {
        return new LinkedHashSet();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:0|1|(2:3|(13:5|6|7|(1:(2:10|11)(2:26|27))(3:28|29|(1:31))|12|13|14|(1:16)|17|(2:20|18)|21|22|23))|38|6|7|(0)(0)|12|13|14|(0)|17|(1:18)|21|22|23) */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0030, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0078, code lost:
    
        io.sentry.android.core.AbstractC6925S.m30752i("GlanceAppWidget", "Set of layout structures for App Widget id " + r9 + " is corrupted", r0);
        r10 = p000.NJ0.m4924n();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x002d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0062, code lost:
    
        io.sentry.android.core.AbstractC6925S.m30752i("GlanceAppWidget", "I/O error reading set of layout structures for App Widget id " + r9, r0);
        r10 = p000.NJ0.m4924n();
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b5 A[LOOP:0: B:18:0x00af->B:20:0x00b5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object m29153x(android.content.Context r8, int r9, p000.AbstractC0017AF r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof p000.VI0
            if (r0 == 0) goto L13
            r0 = r10
            VI0 r0 = (p000.VI0) r0
            int r1 = r0.f16189j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16189j = r1
            goto L18
        L13:
            VI0 r0 = new VI0
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.f16187h
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f16189j
            java.lang.String r3 = "GlanceAppWidget"
            r4 = 1
            if (r2 == 0) goto L3b
            if (r2 != r4) goto L33
            int r9 = r0.f16186g
            android.content.Context r8 = r0.f16185f
            p000.AbstractC13426uh0.m34954S(r10)     // Catch: java.io.IOException -> L2d androidx.datastore.core.CorruptionException -> L30
            goto L5d
        L2d:
            r0 = move-exception
            r10 = r0
            goto L62
        L30:
            r0 = move-exception
            r10 = r0
            goto L78
        L33:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3b:
            p000.AbstractC13426uh0.m34954S(r10)
            oh0 r10 = p000.C12447oh0.f54207a     // Catch: java.io.IOException -> L2d androidx.datastore.core.CorruptionException -> L30
            bK0 r2 = p000.C10272bK0.f21751b     // Catch: java.io.IOException -> L2d androidx.datastore.core.CorruptionException -> L30
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L2d androidx.datastore.core.CorruptionException -> L30
            java.lang.String r6 = "appWidgetLayout-"
            r5.<init>(r6)     // Catch: java.io.IOException -> L2d androidx.datastore.core.CorruptionException -> L30
            r5.append(r9)     // Catch: java.io.IOException -> L2d androidx.datastore.core.CorruptionException -> L30
            java.lang.String r5 = r5.toString()     // Catch: java.io.IOException -> L2d androidx.datastore.core.CorruptionException -> L30
            r0.f16185f = r8     // Catch: java.io.IOException -> L2d androidx.datastore.core.CorruptionException -> L30
            r0.f16186g = r9     // Catch: java.io.IOException -> L2d androidx.datastore.core.CorruptionException -> L30
            r0.f16189j = r4     // Catch: java.io.IOException -> L2d androidx.datastore.core.CorruptionException -> L30
            java.lang.Object r10 = r10.m33056c(r8, r2, r5, r0)     // Catch: java.io.IOException -> L2d androidx.datastore.core.CorruptionException -> L30
            if (r10 != r1) goto L5d
            return r1
        L5d:
            NJ0 r10 = (p000.NJ0) r10     // Catch: java.io.IOException -> L2d androidx.datastore.core.CorruptionException -> L30
        L5f:
            r1 = r8
            r4 = r9
            goto L93
        L62:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "I/O error reading set of layout structures for App Widget id "
            r0.<init>(r1)
            r0.append(r9)
            java.lang.String r0 = r0.toString()
            io.sentry.android.core.AbstractC6925S.m30752i(r3, r0, r10)
            NJ0 r10 = p000.NJ0.m4924n()
            goto L5f
        L78:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Set of layout structures for App Widget id "
            r0.<init>(r1)
            r0.append(r9)
            java.lang.String r1 = " is corrupted"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            io.sentry.android.core.AbstractC6925S.m30752i(r3, r0, r10)
            NJ0 r10 = p000.NJ0.m4924n()
            goto L5f
        L93:
            jy0 r8 = r10.m4927o()
            r9 = 10
            int r9 = p000.AbstractC8272uz.m35021t0(r8, r9)
            int r9 = p000.AbstractC11112gW0.m29786e0(r9)
            r0 = 16
            if (r9 >= r0) goto La6
            r9 = r0
        La6:
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>(r9)
            java.util.Iterator r8 = r8.iterator()
        Laf:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto Lcc
            java.lang.Object r9 = r8.next()
            PJ0 r9 = (p000.PJ0) r9
            RJ0 r2 = r9.m5595m()
            int r9 = r9.m5596n()
            java.lang.Integer r3 = new java.lang.Integer
            r3.<init>(r9)
            r0.put(r2, r3)
            goto Laf
        Lcc:
            java.util.LinkedHashMap r2 = p000.AbstractC10949fW0.m29450w0(r0)
            XI0 r0 = new XI0
            int r3 = r10.m4928p()
            java.util.Collection r8 = r2.values()
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.Set r5 = p000.AbstractC8207tz.m34828x1(r8)
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C6505eZ.m29153x(android.content.Context, int, AF):java.lang.Object");
    }

    public C6505eZ(C9523Qc1 c9523Qc1) {
        this.f44228a = 26;
    }
}
