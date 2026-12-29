package p000;

/* renamed from: qR */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7958qR extends AbstractC12833r02 {

    /* renamed from: h */
    public static final Object f55518h = new Object();

    /* renamed from: c */
    public long f55519c;

    /* renamed from: d */
    public int f55520d;

    /* renamed from: e */
    public A31 f55521e;

    /* renamed from: f */
    public Object f55522f;

    /* renamed from: g */
    public int f55523g;

    public C7958qR(long j) {
        super(j);
        A31 a31 = AbstractC9631Sc1.f14005a;
        AbstractC10379bz0.m10863o(a31, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>");
        this.f55521e = a31;
        this.f55522f = f55518h;
    }

    @Override // p000.AbstractC12833r02
    /* renamed from: a */
    public final void mo7955a(AbstractC12833r02 abstractC12833r02) {
        AbstractC10379bz0.m10863o(abstractC12833r02, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState.ResultRecord>");
        C7958qR c7958qR = (C7958qR) abstractC12833r02;
        this.f55521e = c7958qR.f55521e;
        this.f55522f = c7958qR.f55522f;
        this.f55523g = c7958qR.f55523g;
    }

    @Override // p000.AbstractC12833r02
    /* renamed from: b */
    public final AbstractC12833r02 mo7956b(long j) {
        return new C7958qR(j);
    }

    /* renamed from: c */
    public final boolean m33533c(C8024rR c8024rR, OW1 ow1) {
        boolean z;
        boolean z2;
        Object obj = VW1.f16303c;
        synchronized (obj) {
            z = true;
            if (this.f55519c == ow1.mo5219g()) {
                if (this.f55520d == ow1.mo5220h()) {
                    z2 = false;
                }
            }
            z2 = true;
        }
        if (this.f55522f == f55518h || (z2 && this.f55523g != m33534d(c8024rR, ow1))) {
            z = false;
        }
        if (!z || !z2) {
            return z;
        }
        synchronized (obj) {
            this.f55519c = ow1.mo5219g();
            this.f55520d = ow1.mo5220h();
        }
        return z;
    }

    /* renamed from: d */
    public final int m33534d(C8024rR c8024rR, OW1 ow1) {
        A31 a31;
        int i;
        long[] jArr;
        int i2;
        long[] jArr2;
        int i3;
        int i4;
        AbstractC12833r02 m33819h;
        synchronized (VW1.f16303c) {
            a31 = this.f55521e;
        }
        int i5 = 7;
        if (a31.f41e == 0) {
            return 7;
        }
        X31 m31690s = AbstractC11621je0.m31690s();
        Object[] objArr = m31690s.f17378a;
        int i6 = m31690s.f17380c;
        for (int i7 = 0; i7 < i6; i7++) {
            ((C6480eC) objArr[i7]).m29024b();
        }
        try {
            Object[] objArr2 = a31.f38b;
            int[] iArr = a31.f39c;
            long[] jArr3 = a31.f37a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                i = 7;
                int i8 = 0;
                while (true) {
                    long j = jArr3[i8];
                    if ((((~j) << i5) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i9 = 8;
                        int i10 = 8 - ((~(i8 - length)) >>> 31);
                        int i11 = 0;
                        while (i11 < i10) {
                            if ((j & 255) < 128) {
                                int i12 = (i8 << 3) + i11;
                                Object obj = objArr2[i12];
                                i3 = i5;
                                int i13 = iArr[i12];
                                i4 = i9;
                                InterfaceC12507p02 interfaceC12507p02 = (InterfaceC12507p02) obj;
                                if (i13 != 1) {
                                    jArr2 = jArr3;
                                } else {
                                    if (interfaceC12507p02 instanceof C8024rR) {
                                        try {
                                            C8024rR c8024rR2 = (C8024rR) interfaceC12507p02;
                                            m33819h = c8024rR2.m33819h((C7958qR) VW1.m7649i(c8024rR2.f56154d, ow1), ow1, false, c8024rR2.f56152b);
                                        } catch (Throwable th) {
                                            th = th;
                                            Object[] objArr3 = m31690s.f17378a;
                                            int i14 = m31690s.f17380c;
                                            for (int i15 = 0; i15 < i14; i15++) {
                                                ((C6480eC) objArr3[i15]).m29023a();
                                            }
                                            throw th;
                                        }
                                    } else {
                                        m33819h = VW1.m7649i(interfaceC12507p02.mo4179d(), ow1);
                                    }
                                    jArr2 = jArr3;
                                    i = (((i * 31) + System.identityHashCode(m33819h)) * 31) + Long.hashCode(m33819h.f55899a);
                                }
                            } else {
                                jArr2 = jArr3;
                                i3 = i5;
                                i4 = i9;
                            }
                            j >>= i4;
                            i11++;
                            i5 = i3;
                            jArr3 = jArr2;
                            i9 = i4;
                        }
                        jArr = jArr3;
                        i2 = i5;
                        if (i10 != i9) {
                            break;
                        }
                    } else {
                        jArr = jArr3;
                        i2 = i5;
                    }
                    if (i8 == length) {
                        i5 = i;
                        break;
                    }
                    i8++;
                    i5 = i2;
                    jArr3 = jArr;
                }
            }
            i = i5;
            Object[] objArr4 = m31690s.f17378a;
            int i16 = m31690s.f17380c;
            for (int i17 = 0; i17 < i16; i17++) {
                ((C6480eC) objArr4[i17]).m29023a();
            }
            return i;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
