package p000;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class DJ0 implements InterfaceC12420oX0 {

    /* renamed from: a */
    public final /* synthetic */ int f2571a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC12420oX0 f2572b;

    /* renamed from: c */
    public final /* synthetic */ HJ0 f2573c;

    /* renamed from: d */
    public final /* synthetic */ int f2574d;

    /* renamed from: e */
    public final /* synthetic */ InterfaceC12420oX0 f2575e;

    public /* synthetic */ DJ0(InterfaceC12420oX0 interfaceC12420oX0, HJ0 hj0, int i, InterfaceC12420oX0 interfaceC12420oX02, int i2) {
        this.f2571a = i2;
        this.f2573c = hj0;
        this.f2574d = i;
        this.f2575e = interfaceC12420oX02;
        this.f2572b = interfaceC12420oX0;
    }

    @Override // p000.InterfaceC12420oX0
    /* renamed from: a */
    public final Map mo510a() {
        switch (this.f2571a) {
        }
        return this.f2572b.mo510a();
    }

    @Override // p000.InterfaceC12420oX0
    /* renamed from: b */
    public final void mo511b() {
        int i;
        switch (this.f2571a) {
            case 0:
                int i2 = this.f2574d;
                HJ0 hj0 = this.f2573c;
                hj0.f5615e = i2;
                this.f2575e.mo511b();
                X31 x31 = hj0.f5623m;
                O31 o31 = hj0.f5622l;
                long[] jArr = o31.f10618a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j = jArr[i3];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i4 = 8;
                            int i5 = 8 - ((~(i3 - length)) >>> 31);
                            int i6 = 0;
                            while (i6 < i5) {
                                if ((255 & j) < 128) {
                                    int i7 = (i3 << 3) + i6;
                                    Object obj = o31.f10619b[i7];
                                    W12 w12 = (W12) o31.f10620c[i7];
                                    int m8114j = x31.m8114j(obj);
                                    i = i4;
                                    if (m8114j < 0 || m8114j >= hj0.f5615e) {
                                        if (m8114j >= 0) {
                                            Object obj2 = AbstractC10369bv2.f22159j;
                                            Object[] objArr = x31.f17378a;
                                            Object obj3 = objArr[m8114j];
                                            objArr[m8114j] = obj2;
                                        }
                                        if (hj0.f5620j.m5130b(obj)) {
                                            w12.dispose();
                                        }
                                        o31.m5140l(i7);
                                    }
                                } else {
                                    i = i4;
                                }
                                j >>= i;
                                i6++;
                                i4 = i;
                            }
                            if (i5 != i4) {
                            }
                        }
                        if (i3 != length) {
                            i3++;
                        }
                    }
                }
                hj0.m3043g(hj0.f5614d);
                break;
            default:
                int i8 = this.f2574d;
                HJ0 hj02 = this.f2573c;
                hj02.f5614d = i8;
                this.f2575e.mo511b();
                if (hj02.f5611a.f20671i == null) {
                    hj02.m3043g(hj02.f5614d);
                    break;
                }
                break;
        }
    }

    @Override // p000.InterfaceC12420oX0
    /* renamed from: c */
    public final Function1 mo512c() {
        switch (this.f2571a) {
        }
        return this.f2572b.mo512c();
    }

    @Override // p000.InterfaceC12420oX0
    public final int getHeight() {
        switch (this.f2571a) {
        }
        return this.f2572b.getHeight();
    }

    @Override // p000.InterfaceC12420oX0
    public final int getWidth() {
        switch (this.f2571a) {
        }
        return this.f2572b.getWidth();
    }
}
