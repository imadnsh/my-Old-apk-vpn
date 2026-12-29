package p000;

import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class WG0 implements InterfaceC1758aY {

    /* renamed from: a */
    public final C6454dm f16829a;

    public WG0(C6454dm c6454dm) {
        this.f16829a = c6454dm;
    }

    @Override // p000.InterfaceC1758aY, p000.InterfaceC6771id
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final C13117sm2 mo4748a(InterfaceC12115mf2 interfaceC12115mf2) {
        int[] iArr;
        Object[] objArr;
        int[] iArr2;
        Object[] objArr2;
        int i;
        C6454dm c6454dm = this.f16829a;
        C12515p31 c12515p31 = (C12515p31) c6454dm.f43602c;
        C12349o31 c12349o31 = new C12349o31(c12515p31.f60035e + 2);
        C12515p31 c12515p312 = new C12515p31(c12515p31.f60035e);
        int[] iArr3 = c12515p31.f60032b;
        Object[] objArr3 = c12515p31.f60033c;
        long[] jArr = c12515p31.f60031a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8;
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    int i5 = 0;
                    while (i5 < i4) {
                        if ((j & 255) < 128) {
                            int i6 = (i2 << 3) + i5;
                            int i7 = iArr3[i6];
                            i = i3;
                            VG0 vg0 = (VG0) objArr3[i6];
                            c12349o31.m32900a(i7);
                            iArr2 = iArr3;
                            objArr2 = objArr3;
                            c12515p312.m33137i(i7, new C12954rm2((AbstractC7902pd) ((C12278nf2) interfaceC12115mf2).f53374a.invoke(vg0.f16172a), vg0.f16173b));
                        } else {
                            iArr2 = iArr3;
                            objArr2 = objArr3;
                            i = i3;
                        }
                        j >>= i;
                        i5++;
                        iArr3 = iArr2;
                        i3 = i;
                        objArr3 = objArr2;
                    }
                    iArr = iArr3;
                    objArr = objArr3;
                    if (i4 != i3) {
                        break;
                    }
                } else {
                    iArr = iArr3;
                    objArr = objArr3;
                }
                if (i2 == length) {
                    break;
                }
                i2++;
                iArr3 = iArr;
                objArr3 = objArr;
            }
        }
        if (!c12515p31.m35547a(0)) {
            int i8 = c12349o31.f53714b;
            if (i8 < 0) {
                FB1.m2133G0("Index must be between 0 and size");
                throw null;
            }
            c12349o31.m32901b(i8 + 1);
            int[] iArr4 = c12349o31.f53713a;
            int i9 = c12349o31.f53714b;
            if (i9 != 0) {
                AbstractC7626li.m32288g0(1, 0, i9, iArr4, iArr4);
            }
            iArr4[0] = 0;
            c12349o31.f53714b++;
        }
        if (!c12515p31.m35547a(c6454dm.f43601b)) {
            c12349o31.m32900a(c6454dm.f43601b);
        }
        int i10 = c12349o31.f53714b;
        if (i10 != 0) {
            int[] iArr5 = c12349o31.f53713a;
            AbstractC10379bz0.m10865q(iArr5, "<this>");
            Arrays.sort(iArr5, 0, i10);
        }
        return new C13117sm2(c12349o31, c12515p312, c6454dm.f43601b, AbstractC1037PY.f11648b);
    }
}
