package p000;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class CM0 implements InterfaceC13213tL1, InterfaceC12724qL1 {

    /* renamed from: a */
    public final C13376uL1 f1815a;

    /* renamed from: b */
    public final C12887rL1 f1816b;

    /* renamed from: c */
    public final P31 f1817c;

    public CM0(InterfaceC13213tL1 interfaceC13213tL1, Map map, C12887rL1 c12887rL1) {
        C7507k0 c7507k0 = new C7507k0(interfaceC13213tL1, 27);
        D02 d02 = AbstractC13539vL1.f58995a;
        this.f1815a = new C13376uL1(map, c7507k0);
        this.f1816b = c12887rL1;
        P31 p31 = YL1.f18506a;
        this.f1817c = new P31();
    }

    @Override // p000.InterfaceC13213tL1
    /* renamed from: a */
    public final InterfaceC13050sL1 mo1164a(String str, InterfaceC13254te0 interfaceC13254te0) {
        return this.f1815a.mo1164a(str, interfaceC13254te0);
    }

    @Override // p000.InterfaceC12724qL1
    /* renamed from: b */
    public final void mo1165b(Object obj, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-858296452);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29353h(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29353h(c8352wB) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC.m29353h(this) ? 256 : 128;
        }
        if (c6548fC.m29327O(i2 & 1, (i2 & 147) != 146)) {
            this.f1816b.mo1165b(obj, c8352wB, c6548fC, i2 & 126);
            boolean m29353h = c6548fC.m29353h(this) | c6548fC.m29353h(obj);
            Object m29325L = c6548fC.m29325L();
            if (m29353h || m29325L == C1472WB.f16785a) {
                m29325L = new C1201S(17, this, obj);
                c6548fC.m29358j0(m29325L);
            }
            AbstractC9028Gz0.m2877e(obj, (Function1) m29325L, c6548fC);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C0712Ka(this, obj, c8352wB, i, 7);
        }
    }

    @Override // p000.InterfaceC13213tL1
    /* renamed from: c */
    public final boolean mo1166c(Object obj) {
        return this.f1815a.mo1166c(obj);
    }

    @Override // p000.InterfaceC13213tL1
    /* renamed from: d */
    public final Map mo1167d() {
        P31 p31 = this.f1817c;
        Object[] objArr = p31.f11324b;
        long[] jArr = p31.f11323a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            Object obj = objArr[(i << 3) + i3];
                            C12887rL1 c12887rL1 = this.f1816b;
                            if (c12887rL1.f56082b.m5139k(obj) == null) {
                                c12887rL1.f56081a.remove(obj);
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                }
                if (i == length) {
                    break;
                }
                i++;
            }
        }
        return this.f1815a.mo1167d();
    }

    @Override // p000.InterfaceC13213tL1
    /* renamed from: e */
    public final Object mo1168e(String str) {
        return this.f1815a.mo1168e(str);
    }
}
