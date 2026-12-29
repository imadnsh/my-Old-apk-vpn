package p000;

/* renamed from: dO0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10607dO0 extends AbstractC12305no2 {

    /* renamed from: a */
    public final C12515p31 f43329a;

    public C10607dO0() {
        C12515p31 c12515p31 = AbstractC13963xx0.f60838a;
        this.f43329a = new C12515p31();
    }

    @Override // p000.AbstractC12305no2
    public final void onCleared() {
        C12515p31 c12515p31 = this.f43329a;
        int[] iArr = c12515p31.f60032b;
        Object[] objArr = c12515p31.f60033c;
        long[] jArr = c12515p31.f60031a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8;
                int i3 = 8 - ((~(i - length)) >>> 31);
                int i4 = 0;
                while (i4 < i3) {
                    if ((255 & j) < 128) {
                        int i5 = (i << 3) + i4;
                        int i6 = iArr[i5];
                        E31 e31 = (E31) objArr[i5];
                        Object[] objArr2 = e31.f3111a;
                        int i7 = e31.f3112b;
                        int i8 = 0;
                        while (i8 < i7) {
                            C10443cO0 c10443cO0 = (C10443cO0) objArr2[i8];
                            int i9 = i2;
                            InterfaceC7855ou interfaceC7855ou = c10443cO0.f22479d;
                            if (interfaceC7855ou != null) {
                                interfaceC7855ou.cancel();
                            }
                            c10443cO0.f22479d = null;
                            C13069sV0 c13069sV0 = (C13069sV0) c10443cO0.f22476a.f58126a;
                            c13069sV0.f57032b = true;
                            c13069sV0.f57031a = false;
                            c13069sV0.m34261c();
                            i8++;
                            i2 = i9;
                        }
                    }
                    int i10 = i2;
                    j >>= i10;
                    i4++;
                    i2 = i10;
                }
                if (i3 != i2) {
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
