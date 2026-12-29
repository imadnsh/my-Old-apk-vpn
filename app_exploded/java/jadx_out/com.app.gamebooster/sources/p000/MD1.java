package p000;

import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class MD1 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f9236a;

    /* renamed from: b */
    public final /* synthetic */ int f9237b;

    /* renamed from: c */
    public final /* synthetic */ Object f9238c;

    /* renamed from: d */
    public final /* synthetic */ Object f9239d;

    public /* synthetic */ MD1(Jm2 jm2, AbstractC10837eo1 abstractC10837eo1, int i) {
        this.f9236a = 2;
        this.f9238c = jm2;
        this.f9239d = abstractC10837eo1;
        this.f9237b = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC0276EC interfaceC0276EC;
        InterfaceC0276EC interfaceC0276EC2;
        int i;
        switch (this.f9236a) {
            case 0:
                ND1 nd1 = (ND1) this.f9238c;
                A31 a31 = (A31) this.f9239d;
                InterfaceC0276EC interfaceC0276EC3 = (InterfaceC0276EC) obj;
                int i2 = nd1.f9986e;
                int i3 = this.f9237b;
                if (i2 == i3 && AbstractC10379bz0.m10859k(a31, nd1.f9987f) && (interfaceC0276EC3 instanceof C0752LC)) {
                    long[] jArr = a31.f37a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i4 = 0;
                        while (true) {
                            long j = jArr[i4];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i5 = 8;
                                int i6 = 8 - ((~(i4 - length)) >>> 31);
                                int i7 = 0;
                                while (i7 < i6) {
                                    if ((255 & j) < 128) {
                                        int i8 = (i4 << 3) + i7;
                                        Object obj2 = a31.f38b[i8];
                                        boolean z = a31.f39c[i8] != i3;
                                        if (z) {
                                            i = i5;
                                            C0752LC c0752lc = (C0752LC) interfaceC0276EC3;
                                            AbstractC11188gw2.m29882P(c0752lc.f8487g, obj2, nd1);
                                            if (obj2 instanceof C8024rR) {
                                                C8024rR c8024rR = (C8024rR) obj2;
                                                interfaceC0276EC2 = interfaceC0276EC3;
                                                if (!c0752lc.f8487g.m5131c(c8024rR)) {
                                                    AbstractC11188gw2.m29884R(c0752lc.f8490j, c8024rR);
                                                }
                                                O31 o31 = nd1.f9988g;
                                                if (o31 != null) {
                                                    o31.m5139k(obj2);
                                                }
                                            } else {
                                                interfaceC0276EC2 = interfaceC0276EC3;
                                            }
                                        } else {
                                            interfaceC0276EC2 = interfaceC0276EC3;
                                            i = i5;
                                        }
                                        if (z) {
                                            a31.m73f(i8);
                                        }
                                    } else {
                                        interfaceC0276EC2 = interfaceC0276EC3;
                                        i = i5;
                                    }
                                    j >>= i;
                                    i7++;
                                    i5 = i;
                                    interfaceC0276EC3 = interfaceC0276EC2;
                                }
                                interfaceC0276EC = interfaceC0276EC3;
                                if (i6 != i5) {
                                }
                            } else {
                                interfaceC0276EC = interfaceC0276EC3;
                            }
                            if (i4 != length) {
                                i4++;
                                interfaceC0276EC3 = interfaceC0276EC;
                            }
                        }
                    }
                }
                return Ti2.f14964a;
            case 1:
                DN1 dn1 = (DN1) this.f9238c;
                AbstractC10837eo1 abstractC10837eo1 = (AbstractC10837eo1) this.f9239d;
                AbstractC10674do1 abstractC10674do1 = (AbstractC10674do1) obj;
                int m4510h = dn1.f2631a.f5679a.m4510h();
                if (m4510h < 0) {
                    m4510h = 0;
                }
                int i9 = this.f9237b;
                if (m4510h > i9) {
                    m4510h = i9;
                }
                int i10 = dn1.f2632b ? m4510h - i9 : -m4510h;
                boolean z2 = dn1.f2633c;
                int i11 = z2 ? 0 : i10;
                if (!z2) {
                    i10 = 0;
                }
                abstractC10674do1.f43640a = true;
                AbstractC10674do1.m28914t(abstractC10674do1, abstractC10837eo1, i11, i10);
                abstractC10674do1.f43640a = false;
                break;
            default:
                Jm2 jm2 = (Jm2) this.f9238c;
                AbstractC10837eo1 abstractC10837eo12 = (AbstractC10837eo1) this.f9239d;
                AbstractC10674do1 abstractC10674do12 = (AbstractC10674do1) obj;
                int i12 = jm2.f7420b;
                C10735e82 c10735e82 = jm2.f7419a;
                Md2 md2 = jm2.f7421c;
                C10901f92 c10901f92 = (C10901f92) jm2.f7422d.invoke();
                c10735e82.m29002a(EnumC8937Fg1.f4454a, U51.m7250i(abstractC10674do12, i12, md2, c10901f92 != null ? c10901f92.f44681a : null, false, abstractC10837eo12.f44409a), this.f9237b, abstractC10837eo12.f44410b);
                AbstractC10674do1.m28913q(abstractC10674do12, abstractC10837eo12, 0, Math.round(-c10735e82.f43847a.m4181h()));
                break;
        }
        return Ti2.f14964a;
    }

    public /* synthetic */ MD1(Object obj, int i, Object obj2, int i2) {
        this.f9236a = i2;
        this.f9238c = obj;
        this.f9237b = i;
        this.f9239d = obj2;
    }
}
