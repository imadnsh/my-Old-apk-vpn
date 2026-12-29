package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: rR */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8024rR extends AbstractC12670q02 implements InterfaceC10548d02 {

    /* renamed from: b */
    public final InterfaceC13254te0 f56152b;

    /* renamed from: c */
    public final InterfaceC10299bX1 f56153c;

    /* renamed from: d */
    public C7958qR f56154d = new C7958qR(VW1.m7650j().mo5219g());

    public C8024rR(InterfaceC13254te0 interfaceC13254te0, InterfaceC10299bX1 interfaceC10299bX1) {
        this.f56152b = interfaceC13254te0;
        this.f56153c = interfaceC10299bX1;
    }

    @Override // p000.InterfaceC12507p02
    /* renamed from: b */
    public final void mo4177b(AbstractC12833r02 abstractC12833r02) {
        AbstractC10379bz0.m10863o(abstractC12833r02, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState>");
        this.f56154d = (C7958qR) abstractC12833r02;
    }

    @Override // p000.InterfaceC12507p02
    /* renamed from: d */
    public final AbstractC12833r02 mo4179d() {
        return this.f56154d;
    }

    @Override // p000.InterfaceC10548d02
    public final Object getValue() {
        Function1 mo5217e = VW1.m7650j().mo5217e();
        if (mo5217e != null) {
            mo5217e.invoke(this);
        }
        OW1 m7650j = VW1.m7650j();
        return m33819h((C7958qR) VW1.m7649i(this.f56154d, m7650j), m7650j, true, this.f56152b).f55522f;
    }

    /* renamed from: h */
    public final C7958qR m33819h(C7958qR c7958qR, OW1 ow1, boolean z, InterfaceC13254te0 interfaceC13254te0) {
        X31 m31690s;
        C7958qR c7958qR2;
        InterfaceC10299bX1 interfaceC10299bX1;
        int i;
        if (c7958qR.m33533c(this, ow1)) {
            if (z) {
                m31690s = AbstractC11621je0.m31690s();
                Object[] objArr = m31690s.f17378a;
                int i2 = m31690s.f17380c;
                for (int i3 = 0; i3 < i2; i3++) {
                    ((C6480eC) objArr[i3]).m29024b();
                }
                try {
                    A31 a31 = c7958qR.f55521e;
                    C12555pI1 c12555pI1 = AbstractC10462cX1.f22580a;
                    C8862Dx0 c8862Dx0 = (C8862Dx0) c12555pI1.get();
                    if (c8862Dx0 == null) {
                        c8862Dx0 = new C8862Dx0();
                        c12555pI1.m33205q(c8862Dx0);
                    }
                    int i4 = c8862Dx0.f3025a;
                    Object[] objArr2 = a31.f38b;
                    int[] iArr = a31.f39c;
                    long[] jArr = a31.f37a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i5 = 0;
                        while (true) {
                            long j = jArr[i5];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i6 = 8;
                                int i7 = 8 - ((~(i5 - length)) >>> 31);
                                int i8 = 0;
                                while (i8 < i7) {
                                    if ((j & 255) < 128) {
                                        int i9 = (i5 << 3) + i8;
                                        i = i6;
                                        InterfaceC12507p02 interfaceC12507p02 = (InterfaceC12507p02) objArr2[i9];
                                        c8862Dx0.f3025a = i4 + iArr[i9];
                                        Function1 mo5217e = ow1.mo5217e();
                                        if (mo5217e != null) {
                                            mo5217e.invoke(interfaceC12507p02);
                                        }
                                    } else {
                                        i = i6;
                                    }
                                    j >>= i;
                                    i8++;
                                    i6 = i;
                                }
                                if (i7 != i6) {
                                    break;
                                }
                            }
                            if (i5 == length) {
                                break;
                            }
                            i5++;
                        }
                    }
                    c8862Dx0.f3025a = i4;
                    Object[] objArr3 = m31690s.f17378a;
                    int i10 = m31690s.f17380c;
                    for (int i11 = 0; i11 < i10; i11++) {
                        ((C6480eC) objArr3[i11]).m29023a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return c7958qR;
        }
        A31 a312 = new A31();
        C12555pI1 c12555pI12 = AbstractC10462cX1.f22580a;
        C8862Dx0 c8862Dx02 = (C8862Dx0) c12555pI12.get();
        if (c8862Dx02 == null) {
            c8862Dx02 = new C8862Dx0();
            c12555pI12.m33205q(c8862Dx02);
        }
        C8862Dx0 c8862Dx03 = c8862Dx02;
        int i12 = c8862Dx03.f3025a;
        m31690s = AbstractC11621je0.m31690s();
        Object[] objArr4 = m31690s.f17378a;
        int i13 = m31690s.f17380c;
        for (int i14 = 0; i14 < i13; i14++) {
            ((C6480eC) objArr4[i14]).m29024b();
        }
        try {
            c8862Dx03.f3025a = i12 + 1;
            Object m29062f0 = AbstractC6490eM.m29062f0(new C7889pR(i12, 0, this, c8862Dx03, a312), interfaceC13254te0);
            c8862Dx03.f3025a = i12;
            Object[] objArr5 = m31690s.f17378a;
            int i15 = m31690s.f17380c;
            for (int i16 = 0; i16 < i15; i16++) {
                ((C6480eC) objArr5[i16]).m29023a();
            }
            Object obj = VW1.f16303c;
            synchronized (obj) {
                try {
                    OW1 m7650j = VW1.m7650j();
                    Object obj2 = c7958qR.f55522f;
                    if (obj2 == C7958qR.f55518h || (interfaceC10299bX1 = this.f56153c) == null || !interfaceC10299bX1.mo7277l(m29062f0, obj2)) {
                        C7958qR c7958qR3 = this.f56154d;
                        synchronized (obj) {
                            AbstractC12833r02 m7653m = VW1.m7653m(c7958qR3, this);
                            m7653m.mo7955a(c7958qR3);
                            m7653m.f55899a = m7650j.mo5219g();
                            c7958qR2 = (C7958qR) m7653m;
                            c7958qR2.f55521e = a312;
                            c7958qR2.f55523g = c7958qR2.m33534d(this, m7650j);
                            c7958qR2.f55522f = m29062f0;
                        }
                        return c7958qR2;
                    }
                    c7958qR.f55521e = a312;
                    c7958qR.f55523g = c7958qR.m33534d(this, m7650j);
                    c7958qR2 = c7958qR;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            C8862Dx0 c8862Dx04 = (C8862Dx0) AbstractC10462cX1.f22580a.get();
            if (c8862Dx04 == null || c8862Dx04.f3025a != 0) {
                return c7958qR2;
            }
            VW1.m7650j().mo3869m();
            synchronized (obj) {
                OW1 m7650j2 = VW1.m7650j();
                c7958qR2.f55519c = m7650j2.mo5219g();
                c7958qR2.f55520d = m7650j2.mo5220h();
                return c7958qR2;
            }
        } finally {
            Object[] objArr6 = m31690s.f17378a;
            int i17 = m31690s.f17380c;
            for (int i18 = 0; i18 < i17; i18++) {
                ((C6480eC) objArr6[i18]).m29023a();
            }
        }
    }

    /* renamed from: i */
    public final C7958qR m33820i() {
        OW1 m7650j = VW1.m7650j();
        return m33819h((C7958qR) VW1.m7649i(this.f56154d, m7650j), m7650j, false, this.f56152b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DerivedState(value=");
        C7958qR c7958qR = (C7958qR) VW1.m7648h(this.f56154d);
        sb.append(c7958qR.m33533c(this, VW1.m7650j()) ? String.valueOf(c7958qR.f55522f) : "<Not calculated>");
        sb.append(")@");
        sb.append(hashCode());
        return sb.toString();
    }
}
