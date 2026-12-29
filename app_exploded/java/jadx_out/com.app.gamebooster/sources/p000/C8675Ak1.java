package p000;

import java.util.List;

/* renamed from: Ak1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C8675Ak1 {

    /* renamed from: a */
    public final C12515p31 f483a;

    /* renamed from: b */
    public final C12515p31 f484b;

    /* renamed from: c */
    public int f485c;

    /* renamed from: d */
    public int f486d;

    public C8675Ak1(C9701Tk1 c9701Tk1, SL0 sl0, KL0 kl0) {
        C12515p31 c12515p31 = AbstractC13963xx0.f60838a;
        this.f483a = new C12515p31();
        new C12678q31();
        this.f484b = new C12515p31();
        this.f485c = Integer.MAX_VALUE;
        this.f486d = Integer.MIN_VALUE;
    }

    /* renamed from: a */
    public final boolean m294a() {
        return (this.f485c == Integer.MAX_VALUE || this.f486d == Integer.MIN_VALUE) ? false : true;
    }

    /* renamed from: b */
    public final void m295b() {
        this.f485c = Integer.MAX_VALUE;
        this.f486d = Integer.MIN_VALUE;
        this.f484b.m33131c();
        C12515p31 c12515p31 = this.f483a;
        long[] jArr = c12515p31.f60031a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        int i5 = c12515p31.f60032b[i4];
                        List list = (List) c12515p31.f60033c[i4];
                        int size = list.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            ((RL0) list.get(i6)).cancel();
                        }
                        c12515p31.m33136h(i4);
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }
}
