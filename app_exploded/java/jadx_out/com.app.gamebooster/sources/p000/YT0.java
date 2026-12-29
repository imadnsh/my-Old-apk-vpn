package p000;

import androidx.compose.p003ui.node.LayoutNode;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class YT0 extends AbstractC10837eo1 implements InterfaceC10553d21, InterfaceC12584pX0 {

    /* renamed from: f */
    public VT0 f18582f;

    /* renamed from: g */
    public Function1 f18583g;

    /* renamed from: h */
    public C11163go1 f18584h;

    /* renamed from: i */
    public boolean f18585i;

    /* renamed from: j */
    public boolean f18586j;

    /* renamed from: k */
    public boolean f18587k;

    /* renamed from: l */
    public final ZT0 f18588l = new ZT0(this, 0);

    /* renamed from: m */
    public C1306Te f18589m;

    /* renamed from: n */
    public O31 f18590n;

    /* renamed from: G0 */
    public static void m8607G0(AbstractC11715k91 abstractC11715k91) {
        C13534vJ0 c13534vJ0;
        AbstractC11715k91 abstractC11715k912 = abstractC11715k91.f50654p;
        LayoutNode layoutNode = abstractC11715k91.f50653o;
        if (!AbstractC10379bz0.m10859k(abstractC11715k912 != null ? abstractC11715k912.f50653o : null, layoutNode)) {
            layoutNode.f20652H.f61021p.f52534w.m35115f();
            return;
        }
        InterfaceC8216u7 mo29122j = layoutNode.f20652H.f61021p.mo29122j();
        if (mo29122j == null || (c13534vJ0 = ((C12092mX0) mo29122j).f52534w) == null) {
            return;
        }
        c13534vJ0.m35115f();
    }

    /* renamed from: A0 */
    public abstract boolean mo8608A0();

    /* renamed from: B0 */
    public abstract LayoutNode mo8609B0();

    /* renamed from: C0 */
    public abstract InterfaceC12420oX0 mo8610C0();

    /* renamed from: D0 */
    public abstract YT0 mo8611D0();

    /* renamed from: E0 */
    public abstract long mo8612E0();

    /* renamed from: F0 */
    public final VT0 m8613F0() {
        VT0 vt0 = this.f18582f;
        if (vt0 != null) {
            return vt0;
        }
        VT0 vt02 = new VT0(this);
        this.f18582f = vt02;
        return vt02;
    }

    /* renamed from: H0 */
    public final void m8614H0(P31 p31) {
        LayoutNode layoutNode;
        Object[] objArr = p31.f11324b;
        long[] jArr = p31.f11323a;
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
                    if ((255 & j) < 128 && (layoutNode = (LayoutNode) ((C11662jr2) objArr[(i << 3) + i3]).get()) != null) {
                        if (mo1144z()) {
                            layoutNode.m9480V(false);
                        } else {
                            layoutNode.m9481X(false);
                        }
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

    /* renamed from: I0 */
    public abstract void mo8615I0();

    @Override // p000.InterfaceC12584pX0
    /* renamed from: j0 */
    public final InterfaceC12420oX0 mo1143j0(int i, int i2, Map map, Function1 function1, Function1 function12) {
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            AbstractC13145sw0.m34491b("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new XT0(i, i2, map, function1, function12, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0175  */
    /* renamed from: t0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m8616t0(androidx.compose.p003ui.node.LayoutNode r32, p000.C10174al0 r33) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.YT0.m8616t0(androidx.compose.ui.node.LayoutNode, al0):void");
    }

    /* renamed from: u0 */
    public abstract int mo938u0(C9916Xk0 c9916Xk0);

    @Override // p000.InterfaceC10553d21
    /* renamed from: v */
    public final void mo8617v(boolean z) {
        YT0 mo8611D0 = mo8611D0();
        LayoutNode mo8609B0 = mo8611D0 != null ? mo8611D0.mo8609B0() : null;
        if (AbstractC10379bz0.m10859k(mo8609B0, mo8609B0())) {
            this.f18585i = z;
            return;
        }
        if ((mo8609B0 != null ? mo8609B0.f20652H.f61009d : null) != EnumC12882rJ0.f56055c) {
            if ((mo8609B0 != null ? mo8609B0.f20652H.f61009d : null) != EnumC12882rJ0.f56056d) {
                return;
            }
        }
        this.f18585i = z;
    }

    /* renamed from: v0 */
    public final void m8618v0(C11163go1 c11163go1, long j, long j2) {
        boolean z;
        char c;
        long j3;
        long j4;
        long j5;
        LayoutNode layoutNode;
        boolean z2;
        int i;
        char c2;
        long j6;
        C9321Mj1 snapshotObserver;
        O31 o31 = this.f18590n;
        C1306Te c1306Te = this.f18589m;
        if (c1306Te == null) {
            c1306Te = new C1306Te();
            this.f18589m = c1306Te;
        }
        C1306Te c1306Te2 = c1306Te;
        InterfaceC9159Jj1 interfaceC9159Jj1 = mo8609B0().f20677o;
        if (interfaceC9159Jj1 != null && (snapshotObserver = interfaceC9159Jj1.getSnapshotObserver()) != null) {
            snapshotObserver.f9584a.m32751c(c11163go1, C7952qL.f55451B, new WT0(this, j, j2, c11163go1));
        }
        boolean mo1144z = mo1144z();
        P31 p31 = (P31) c1306Te2.f14877e;
        P31 p312 = (P31) c1306Te2.f14878f;
        int i2 = c1306Te2.f14873a;
        for (int i3 = 0; i3 < i2; i3++) {
            byte b = ((byte[]) c1306Te2.f14876d)[i3];
            if (b == 3) {
                C10174al0 c10174al0 = ((C10174al0[]) c1306Te2.f14874b)[i3];
                AbstractC10379bz0.m10862n(c10174al0);
                p312.m5529k(c10174al0);
            } else if (b != 0 && o31 != null) {
                C10174al0 c10174al02 = ((C10174al0[]) c1306Te2.f14874b)[i3];
                AbstractC10379bz0.m10862n(c10174al02);
                P31 p313 = (P31) o31.m5139k(c10174al02);
                if (p313 != null) {
                    p31.m5528j(p313);
                }
            }
        }
        int i4 = c1306Te2.f14873a;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            byte[] bArr = (byte[]) c1306Te2.f14876d;
            if (bArr[i6] == 2) {
                i5++;
            } else if (i5 > 0) {
                C10174al0[] c10174al0Arr = (C10174al0[]) c1306Te2.f14874b;
                c10174al0Arr[i6 - i5] = c10174al0Arr[i6];
            }
            bArr[i6] = 2;
        }
        int i7 = c1306Te2.f14873a;
        for (int i8 = i7 - i5; i8 < i7; i8++) {
            ((C10174al0[]) c1306Te2.f14874b)[i8] = null;
        }
        c1306Te2.f14873a -= i5;
        YT0 mo8611D0 = mo8611D0();
        Object[] objArr = p312.f11324b;
        long[] jArr = p312.f11323a;
        int length = jArr.length - 2;
        char c3 = 7;
        long j7 = -9187201950435737472L;
        int i9 = 8;
        if (length >= 0) {
            j4 = 128;
            int i10 = 0;
            while (true) {
                long j8 = jArr[i10];
                j5 = 255;
                if ((((~j8) << c3) & j8 & j7) != j7) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j8 & 255) < 128) {
                            c2 = c3;
                            C10174al0 c10174al03 = (C10174al0) objArr[(i10 << 3) + i12];
                            j6 = j7;
                            YT0 yt0 = mo8611D0 == null ? this : mo8611D0;
                            i = i9;
                            YT0 yt02 = yt0;
                            while (true) {
                                C1306Te c1306Te3 = yt02.f18589m;
                                if (c1306Te3 != null) {
                                    z2 = mo1144z;
                                    if (AbstractC7626li.m32285d0((C10174al0[]) c1306Te3.f14874b, c10174al03)) {
                                        break;
                                    }
                                } else {
                                    z2 = mo1144z;
                                }
                                YT0 mo8611D02 = yt02.mo8611D0();
                                if (mo8611D02 == null) {
                                    break;
                                }
                                yt02 = mo8611D02;
                                mo1144z = z2;
                            }
                            O31 o312 = yt02.f18590n;
                            P31 p314 = o312 != null ? (P31) o312.m5139k(c10174al03) : null;
                            if (p314 != null) {
                                yt0.m8614H0(p314);
                            }
                        } else {
                            z2 = mo1144z;
                            i = i9;
                            c2 = c3;
                            j6 = j7;
                        }
                        j8 >>= i;
                        i12++;
                        c3 = c2;
                        j7 = j6;
                        i9 = i;
                        mo1144z = z2;
                    }
                    z = mo1144z;
                    c = c3;
                    j3 = j7;
                    if (i11 != i9) {
                        break;
                    }
                } else {
                    z = mo1144z;
                    c = c3;
                    j3 = j7;
                }
                if (i10 == length) {
                    break;
                }
                i10++;
                c3 = c;
                j7 = j3;
                mo1144z = z;
                i9 = 8;
            }
        } else {
            z = mo1144z;
            c = 7;
            j3 = -9187201950435737472L;
            j4 = 128;
            j5 = 255;
        }
        p312.m5520b();
        Object[] objArr2 = p31.f11324b;
        long[] jArr2 = p31.f11323a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i13 = 0;
            while (true) {
                long j9 = jArr2[i13];
                if ((((~j9) << c) & j9 & j3) != j3) {
                    int i14 = 8 - ((~(i13 - length2)) >>> 31);
                    for (int i15 = 0; i15 < i14; i15++) {
                        if ((j9 & j5) < j4 && (layoutNode = (LayoutNode) ((C11662jr2) objArr2[(i13 << 3) + i15]).get()) != null) {
                            if (z) {
                                layoutNode.m9480V(false);
                            } else {
                                layoutNode.m9481X(false);
                            }
                        }
                        j9 >>= 8;
                    }
                    if (i14 != 8) {
                        break;
                    }
                }
                if (i13 == length2) {
                    break;
                } else {
                    i13++;
                }
            }
        }
        p31.m5520b();
    }

    /* renamed from: w0 */
    public final void m8619w0(InterfaceC12420oX0 interfaceC12420oX0) {
        long j;
        long j2;
        O31 o31 = this.f18590n;
        if (!this.f18587k) {
            Function1 mo512c = interfaceC12420oX0.mo512c();
            if (mo512c != null) {
                boolean z = this.f18583g != mo512c;
                if (z || !m8613F0().f16266a) {
                    j = 0;
                    j2 = 9223372034707292159L;
                } else {
                    YI0 mo8622z0 = mo8622z0();
                    long m2126A0 = FB1.m2126A0(mo8622z0.mo8549O(0L));
                    long mo8555o = mo8622z0.mo8555o();
                    j2 = m2126A0;
                    j = mo8555o;
                    z = (C14125yx0.m36232a(m2126A0, m8613F0().f16267b) && C9024Gx0.m2832a(mo8555o, m8613F0().f16268c)) ? false : true;
                }
                if (z) {
                    C11163go1 c11163go1 = this.f18584h;
                    if (c11163go1 != null) {
                        c11163go1.f45849a = interfaceC12420oX0;
                    } else {
                        c11163go1 = new C11163go1(interfaceC12420oX0, this);
                        this.f18584h = c11163go1;
                    }
                    m8618v0(c11163go1, j2, j);
                    this.f18583g = interfaceC12420oX0.mo512c();
                }
            } else if (o31 != null) {
                Object[] objArr = o31.f10620c;
                long[] jArr = o31.f10618a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j3 = jArr[i];
                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j3) < 128) {
                                    m8614H0((P31) objArr[(i << 3) + i3]);
                                }
                                j3 >>= 8;
                            }
                            if (i2 != 8) {
                                break;
                            }
                        }
                        if (i == length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                o31.m5129a();
            }
        }
    }

    /* renamed from: x0 */
    public final int m8620x0(C9916Xk0 c9916Xk0) {
        int mo938u0;
        if (mo8608A0() && (mo938u0 = mo938u0(c9916Xk0)) != Integer.MIN_VALUE) {
            return mo938u0 + ((int) (this.f44413e & 4294967295L));
        }
        return Integer.MIN_VALUE;
    }

    /* renamed from: y0 */
    public abstract YT0 mo8621y0();

    @Override // p000.InterfaceC9728Ty0
    /* renamed from: z */
    public boolean mo1144z() {
        return false;
    }

    /* renamed from: z0 */
    public abstract YI0 mo8622z0();
}
