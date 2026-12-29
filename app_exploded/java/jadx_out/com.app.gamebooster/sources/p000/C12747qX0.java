package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.List;

/* renamed from: qX0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12747qX0 {

    /* renamed from: a */
    public final int f55634a;

    /* renamed from: b */
    public final List f55635b;

    /* renamed from: c */
    public final long f55636c;

    /* renamed from: d */
    public final Object f55637d;

    /* renamed from: e */
    public final C0184Cn f55638e;

    /* renamed from: f */
    public final EnumC10270bJ0 f55639f;

    /* renamed from: g */
    public final boolean f55640g;

    /* renamed from: h */
    public final int f55641h;

    /* renamed from: i */
    public final int[] f55642i;

    /* renamed from: j */
    public int f55643j;

    /* renamed from: k */
    public int f55644k;

    public C12747qX0(int i, int i2, List list, long j, Object obj, C0184Cn c0184Cn, EnumC10270bJ0 enumC10270bJ0) {
        EnumC8937Fg1 enumC8937Fg1 = EnumC8937Fg1.f4454a;
        this.f55634a = i;
        this.f55635b = list;
        this.f55636c = j;
        this.f55637d = obj;
        this.f55638e = c0184Cn;
        this.f55639f = enumC10270bJ0;
        EnumC8937Fg1 enumC8937Fg12 = EnumC8937Fg1.f4454a;
        this.f55640g = false;
        int size = list.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            AbstractC10837eo1 abstractC10837eo1 = (AbstractC10837eo1) list.get(i4);
            i3 = Math.max(i3, !this.f55640g ? abstractC10837eo1.f44410b : abstractC10837eo1.f44409a);
        }
        this.f55641h = i3;
        this.f55642i = new int[this.f55635b.size() * 2];
        this.f55644k = Integer.MIN_VALUE;
    }

    /* renamed from: a */
    public final void m33543a(int i) {
        this.f55643j += i;
        int[] iArr = this.f55642i;
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            boolean z = this.f55640g;
            if ((z && i2 % 2 == 1) || (!z && i2 % 2 == 0)) {
                iArr[i2] = iArr[i2] + i;
            }
        }
    }

    /* renamed from: b */
    public final void m33544b(int i, int i2, int i3) {
        int i4;
        this.f55643j = i;
        boolean z = this.f55640g;
        this.f55644k = z ? i3 : i2;
        List list = this.f55635b;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            AbstractC10837eo1 abstractC10837eo1 = (AbstractC10837eo1) list.get(i5);
            int i6 = i5 * 2;
            int[] iArr = this.f55642i;
            if (z) {
                float f = (i2 - abstractC10837eo1.f44409a) / 2.0f;
                EnumC10270bJ0 enumC10270bJ0 = EnumC10270bJ0.f21742a;
                EnumC10270bJ0 enumC10270bJ02 = this.f55639f;
                float f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                if (enumC10270bJ02 != enumC10270bJ0) {
                    f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT * (-1);
                }
                iArr[i6] = Math.round((1 + f2) * f);
                iArr[i6 + 1] = i;
                i4 = abstractC10837eo1.f44410b;
            } else {
                iArr[i6] = i;
                iArr[i6 + 1] = this.f55638e.m1393a(abstractC10837eo1.f44410b, i3);
                i4 = abstractC10837eo1.f44409a;
            }
            i += i4;
        }
    }
}
