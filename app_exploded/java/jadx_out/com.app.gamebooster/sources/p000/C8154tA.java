package p000;

import android.view.KeyEvent;

/* renamed from: tA */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8154tA extends AbstractC7442j0 {

    /* renamed from: y */
    public final C13656w31 f57585y;

    /* renamed from: z */
    public final C13656w31 f57586z;

    public C8154tA(InterfaceC13254te0 interfaceC13254te0, InterfaceC13004s31 interfaceC13004s31) {
        super(interfaceC13004s31, null, false, true, null, null, interfaceC13254te0);
        int i = AT0.f223a;
        this.f57585y = new C13656w31(6);
        this.f57586z = new C13656w31(6);
    }

    @Override // p000.AbstractC7442j0
    /* renamed from: C0 */
    public final void mo31398C0() {
        m34605G0();
    }

    @Override // p000.AbstractC7442j0
    /* renamed from: D0 */
    public final boolean mo4859D0(KeyEvent keyEvent) {
        return false;
    }

    @Override // p000.AbstractC7442j0
    /* renamed from: E0 */
    public final void mo4860E0(KeyEvent keyEvent) {
        long m5950D = QF0.m5950D(keyEvent);
        C13656w31 c13656w31 = this.f57585y;
        boolean z = false;
        if (c13656w31.m35311d(m5950D) != null) {
            ZA0 za0 = (ZA0) c13656w31.m35311d(m5950D);
            if (za0 != null) {
                if (za0.isActive()) {
                    za0.mo8854c(null);
                } else {
                    z = true;
                }
            }
            c13656w31.m35313f(m5950D);
        }
        if (z) {
            return;
        }
        this.f49689i.invoke();
    }

    /* renamed from: G0 */
    public final void m34605G0() {
        char c;
        long j;
        long j2;
        long j3;
        char c2;
        long j4;
        C13656w31 c13656w31 = this.f57585y;
        Object[] objArr = c13656w31.f59498c;
        long[] jArr = c13656w31.f59496a;
        int length = jArr.length - 2;
        char c3 = 7;
        long j5 = -9187201950435737472L;
        if (length >= 0) {
            int i = 0;
            j2 = 128;
            while (true) {
                long j6 = jArr[i];
                j3 = 255;
                if ((((~j6) << c3) & j6 & j5) != j5) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    int i3 = 0;
                    while (i3 < i2) {
                        if ((j6 & 255) < 128) {
                            c2 = c3;
                            j4 = j5;
                            ((ZA0) objArr[(i << 3) + i3]).mo8854c(null);
                        } else {
                            c2 = c3;
                            j4 = j5;
                        }
                        j6 >>= 8;
                        i3++;
                        c3 = c2;
                        j5 = j4;
                    }
                    c = c3;
                    j = j5;
                    if (i2 != 8) {
                        break;
                    }
                } else {
                    c = c3;
                    j = j5;
                }
                if (i == length) {
                    break;
                }
                i++;
                c3 = c;
                j5 = j;
            }
        } else {
            c = 7;
            j = -9187201950435737472L;
            j2 = 128;
            j3 = 255;
        }
        c13656w31.m35308a();
        C13656w31 c13656w312 = this.f57586z;
        Object[] objArr2 = c13656w312.f59498c;
        long[] jArr2 = c13656w312.f59496a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i4 = 0;
            while (true) {
                long j7 = jArr2[i4];
                if ((((~j7) << c) & j7 & j) != j) {
                    int i5 = 8 - ((~(i4 - length2)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((j7 & j3) < j2) {
                            ((AbstractC8007rA) objArr2[(i4 << 3) + i6]).getClass();
                            throw null;
                        }
                        j7 >>= 8;
                    }
                    if (i5 != 8) {
                        break;
                    }
                }
                if (i4 == length2) {
                    break;
                } else {
                    i4++;
                }
            }
        }
        c13656w312.m35308a();
    }

    @Override // p000.AbstractC11039g11
    public final void onReset() {
        super.onReset();
        m34605G0();
    }

    @Override // p000.AbstractC7442j0
    /* renamed from: u0 */
    public final void mo31400u0(YP1 yp1) {
    }

    @Override // p000.AbstractC7442j0
    /* renamed from: v0 */
    public final Z32 mo4861v0() {
        C8006r9 c8006r9 = new C8006r9(this, 1);
        C9279Lp1 c9279Lp1 = S32.f13612a;
        return new Z32(null, null, c8006r9);
    }
}
