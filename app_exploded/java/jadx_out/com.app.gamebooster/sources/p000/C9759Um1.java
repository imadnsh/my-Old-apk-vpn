package p000;

import java.util.ArrayList;

/* renamed from: Um1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9759Um1 {

    /* renamed from: a */
    public final ArrayList f15715a;

    /* renamed from: b */
    public final int f15716b;

    /* renamed from: c */
    public int f15717c;

    /* renamed from: d */
    public final ArrayList f15718d;

    /* renamed from: e */
    public final C12515p31 f15719e;

    /* renamed from: f */
    public final C13497v42 f15720f;

    public C9759Um1(int i, ArrayList arrayList) {
        this.f15715a = arrayList;
        this.f15716b = i;
        if (i < 0) {
            AbstractC9119Iq1.m3678a("Invalid start index");
        }
        this.f15718d = new ArrayList();
        C12515p31 c12515p31 = new C12515p31();
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            RF0 rf0 = (RF0) this.f15715a.get(i3);
            int i4 = rf0.f12968c;
            int i5 = rf0.f12969d;
            c12515p31.m33137i(i4, new C9264Li0(i3, i2, i5));
            i2 += i5;
        }
        this.f15719e = c12515p31;
        this.f15720f = AbstractC13019s81.m34078U(new C6733i2(this, 29));
    }

    /* renamed from: a */
    public final boolean m7409a(int i, int i2) {
        int i3;
        C12515p31 c12515p31 = this.f15719e;
        C9264Li0 c9264Li0 = (C9264Li0) c12515p31.m35548b(i);
        if (c9264Li0 == null) {
            return false;
        }
        int i4 = c9264Li0.f8829b;
        int i5 = i2 - c9264Li0.f8830c;
        c9264Li0.f8830c = i2;
        if (i5 == 0) {
            return true;
        }
        Object[] objArr = c12515p31.f60033c;
        long[] jArr = c12515p31.f60031a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i6 = 0;
        while (true) {
            long j = jArr[i6];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i7 = 8 - ((~(i6 - length)) >>> 31);
                for (int i8 = 0; i8 < i7; i8++) {
                    if ((255 & j) < 128) {
                        C9264Li0 c9264Li02 = (C9264Li0) objArr[(i6 << 3) + i8];
                        if (c9264Li02.f8829b >= i4 && !c9264Li02.equals(c9264Li0) && (i3 = c9264Li02.f8829b + i5) >= 0) {
                            c9264Li02.f8829b = i3;
                        }
                    }
                    j >>= 8;
                }
                if (i7 != 8) {
                    return true;
                }
            }
            if (i6 == length) {
                return true;
            }
            i6++;
        }
    }
}
