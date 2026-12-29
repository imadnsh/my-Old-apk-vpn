package p000;

import android.net.Uri;
import android.util.Log;
import com.unity3d.services.UnityAdsConstants;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class W81 implements Nl2, InterfaceC0409GG, InterfaceC12633po1, W01, InterfaceC0719Kh, InterfaceC7918ps, InterfaceC1199Ry, InterfaceC9469Pc1, InterfaceC13169t40, FX0 {

    /* renamed from: b */
    public static W81 f16750b;

    /* renamed from: c */
    public static final C1305Td f16751c = new C1305Td();

    /* renamed from: d */
    public static final W81 f16752d = new W81(3);

    /* renamed from: e */
    public static final W81 f16753e = new W81(4);

    /* renamed from: f */
    public static final W81 f16754f = new W81(5);

    /* renamed from: g */
    public static final /* synthetic */ W81 f16755g = new W81(6);

    /* renamed from: h */
    public static final W81 f16756h = new W81(7);

    /* renamed from: i */
    public static final W81 f16757i = new W81(8);

    /* renamed from: j */
    public static final /* synthetic */ W81 f16758j = new W81(9);

    /* renamed from: k */
    public static final C8086sC f16759k = new C8086sC();

    /* renamed from: l */
    public static final W81 f16760l = new W81(10);

    /* renamed from: a */
    public final /* synthetic */ int f16761a;

    public /* synthetic */ W81(int i) {
        this.f16761a = i;
    }

    /* renamed from: j */
    public static final float m7855j(float f, float[] fArr, float[] fArr2) {
        float f2;
        float f3;
        float f4;
        float f5;
        float abs = Math.abs(f);
        float signum = Math.signum(f);
        int binarySearch = Arrays.binarySearch(fArr, abs);
        if (binarySearch >= 0) {
            return signum * fArr2[binarySearch];
        }
        int i = -(binarySearch + 1);
        int i2 = i - 1;
        if (i2 >= fArr.length - 1) {
            float f6 = fArr[fArr.length - 1];
            return f6 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : (fArr2[fArr.length - 1] / f6) * f;
        }
        if (i2 == -1) {
            float f7 = fArr[0];
            f4 = fArr2[0];
            f5 = f7;
            f3 = 0.0f;
            f2 = 0.0f;
        } else {
            float f8 = fArr[i2];
            float f9 = fArr[i];
            f2 = fArr2[i2];
            f3 = f8;
            f4 = fArr2[i];
            f5 = f9;
        }
        return (((f4 - f2) * Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Math.min(1.0f, f3 == f5 ? 0.0f : (abs - f3) / (f5 - f3)))) + f2) * signum;
    }

    /* renamed from: k */
    public static C0022AK m7856k(KQ1 kq1, T41 t41, List list, InterfaceC1218SG interfaceC1218SG, InterfaceC13254te0 interfaceC13254te0, int i) {
        InterfaceC1674ZG interfaceC1674ZG = t41;
        if ((i & 2) != 0) {
            interfaceC1674ZG = null;
        }
        if ((i & 4) != 0) {
            list = C12994s00.f56619a;
        }
        if ((i & 8) != 0) {
            C0027AP c0027ap = AbstractC0624JU.f7176a;
            interfaceC1218SG = AbstractC1676ZI.m8923b(ExecutorC0554IO.f6345b.plus(AbstractC1609YI.m8520b()));
        }
        AbstractC10379bz0.m10865q(kq1, "serializer");
        AbstractC10379bz0.m10865q(interfaceC1218SG, "scope");
        C12689q70 c12689q70 = new C12689q70(kq1, interfaceC13254te0);
        InterfaceC1674ZG interfaceC1674ZG2 = interfaceC1674ZG;
        if (interfaceC1674ZG == null) {
            interfaceC1674ZG2 = new C10381bz2(29);
        }
        return new C0022AK(c12689q70, Uv2.m7483R(new C0153CJ(list, null)), interfaceC1674ZG2, interfaceC1218SG);
    }

    /* renamed from: l */
    public static EnumC0452Gp m7857l(String str) {
        AbstractC10379bz0.m10865q(str, "borderStyle");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        AbstractC10379bz0.m10864p(lowerCase, "toLowerCase(...)");
        int hashCode = lowerCase.hashCode();
        if (hashCode == -1338941519) {
            if (lowerCase.equals("dashed")) {
                return EnumC0452Gp.f5281c;
            }
            return null;
        }
        if (hashCode == -1325970902) {
            if (lowerCase.equals("dotted")) {
                return EnumC0452Gp.f5282d;
            }
            return null;
        }
        if (hashCode == 109618859 && lowerCase.equals("solid")) {
            return EnumC0452Gp.f5280b;
        }
        return null;
    }

    /* renamed from: n */
    public static void m7858n(int i, String str, String str2) {
        Log.println(i, "unknown:" + str, str2);
    }

    /* renamed from: o */
    public static void m7859o(String str, int i, String str2, Throwable th) {
        String m35202m = AbstractC8323vk.m35202m("unknown:", str);
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append('\n');
        sb.append(th == null ? "" : Log.getStackTraceString(th));
        Log.println(i, m35202m, sb.toString());
    }

    @Override // p000.W01
    /* renamed from: G */
    public V01 mo8G(C1320Ts c1320Ts) {
        return Ui2.f15678b;
    }

    @Override // p000.InterfaceC1199Ry
    /* renamed from: a */
    public void mo6123a() {
    }

    @Override // p000.InterfaceC7918ps
    /* renamed from: b */
    public byte[] mo7860b(int i, byte[] bArr, int i2) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override // p000.FX0
    /* renamed from: c */
    public long mo2302c() {
        throw new NoSuchElementException();
    }

    @Override // p000.InterfaceC1199Ry
    public void close() {
    }

    @Override // p000.FX0
    /* renamed from: e */
    public long mo2303e() {
        throw new NoSuchElementException();
    }

    @Override // p000.InterfaceC0719Kh
    /* renamed from: f */
    public void mo3276f(InterfaceC2015cR interfaceC2015cR, int i, int[] iArr, int[] iArr2) {
        AbstractC0785Lh.m4467b(iArr, iArr2, false);
    }

    @Override // p000.InterfaceC1199Ry
    /* renamed from: g */
    public void mo6124g() {
    }

    @Override // p000.InterfaceC12633po1
    /* renamed from: h */
    public boolean mo6968h(InterfaceC6464dx interfaceC6464dx, C7535kS c7535kS) {
        AbstractC10379bz0.m10865q(interfaceC6464dx, "classDescriptor");
        return true;
    }

    @Override // p000.Nl2
    /* renamed from: i */
    public Object mo3552i(AbstractC12704qC0 abstractC12704qC0, float f) {
        return Integer.valueOf(Math.round(GC0.m2511d(abstractC12704qC0) * f));
    }

    /* renamed from: m */
    public boolean m7861m(int i) {
        return 5 <= i;
    }

    @Override // p000.FX0
    public boolean next() {
        return false;
    }

    @Override // p000.InterfaceC13169t40
    /* renamed from: q */
    public Object mo6961q(Object obj) {
        switch (this.f16761a) {
            case 21:
                Uri uri = (Uri) obj;
                if (uri == null) {
                    return null;
                }
                String uri2 = uri.toString();
                AbstractC10379bz0.m10864p(uri2, "toString(...)");
                return uri2;
            default:
                float[] fArr = (float[]) obj;
                if (fArr != null) {
                    return AbstractC1609YI.m8509R(fArr, X81.f17440f);
                }
                return null;
        }
    }

    public String toString() {
        switch (this.f16761a) {
            case 12:
                return "Arrangement#Top";
            default:
                return super.toString();
        }
    }

    @Override // p000.InterfaceC9469Pc1
    /* renamed from: w */
    public Object mo5470w() {
        return new ConcurrentHashMap();
    }
}
