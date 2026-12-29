package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: c91, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10410c91 extends C12696q91 {

    /* renamed from: c */
    public final AbstractC11039g11 f22290c;

    /* renamed from: d */
    public final C6454dm f22291d;

    /* renamed from: e */
    public final ST0 f22292e;

    /* renamed from: f */
    public AbstractC11715k91 f22293f;

    /* renamed from: g */
    public C9279Lp1 f22294g;

    /* renamed from: h */
    public boolean f22295h;

    /* renamed from: i */
    public boolean f22296i;

    /* renamed from: j */
    public boolean f22297j;

    public C10410c91(AbstractC11039g11 abstractC11039g11) {
        this.f22290c = abstractC11039g11;
        C6454dm c6454dm = new C6454dm(14, false);
        c6454dm.f43602c = new long[2];
        this.f22291d = c6454dm;
        this.f22292e = new ST0(2);
        this.f22296i = true;
        this.f22297j = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [g11] */
    /* JADX WARN: Type inference failed for: r5v1, types: [g11] */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39, types: [g11] */
    /* JADX WARN: Type inference failed for: r5v40, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16, types: [X31] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19, types: [X31] */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    @Override // p000.C12696q91
    /* renamed from: a */
    public final boolean mo10996a(ST0 st0, YI0 yi0, C11437iV1 c11437iV1, boolean z) {
        ST0 st02;
        C6454dm c6454dm;
        Object obj;
        boolean z2;
        boolean z3;
        C9279Lp1 c9279Lp1;
        int i;
        int i2;
        boolean z4;
        int i3;
        boolean z5;
        int i4;
        C9765Up1 c9765Up1;
        List list;
        YI0 yi02 = yi0;
        boolean mo10996a = super.mo10996a(st0, yi0, c11437iV1, z);
        AbstractC0766LQ abstractC0766LQ = this.f22290c;
        boolean z6 = true;
        if (abstractC0766LQ.isAttached()) {
            ?? r8 = 0;
            while (abstractC0766LQ != 0) {
                if (abstractC0766LQ instanceof InterfaceC9927Xp1) {
                    this.f22293f = IK1.m3492q0((InterfaceC9927Xp1) abstractC0766LQ, 16);
                } else if ((abstractC0766LQ.getKindSet$ui() & 16) != 0 && (abstractC0766LQ instanceof AbstractC0766LQ)) {
                    AbstractC11039g11 abstractC11039g11 = abstractC0766LQ.f8682b;
                    int i5 = 0;
                    abstractC0766LQ = abstractC0766LQ;
                    r8 = r8;
                    while (abstractC11039g11 != null) {
                        if ((abstractC11039g11.getKindSet$ui() & 16) != 0) {
                            i5++;
                            r8 = r8;
                            if (i5 == 1) {
                                abstractC0766LQ = abstractC11039g11;
                            } else {
                                if (r8 == 0) {
                                    r8 = new X31(new AbstractC11039g11[16]);
                                }
                                if (abstractC0766LQ != 0) {
                                    r8.m8107b(abstractC0766LQ);
                                    abstractC0766LQ = 0;
                                }
                                r8.m8107b(abstractC11039g11);
                            }
                        }
                        abstractC11039g11 = abstractC11039g11.getChild$ui();
                        abstractC0766LQ = abstractC0766LQ;
                        r8 = r8;
                    }
                    if (i5 == 1) {
                    }
                }
                abstractC0766LQ = IK1.m3465M(r8);
            }
            if (this.f22293f != null) {
                int m6725g = st0.m6725g();
                int i6 = 0;
                while (true) {
                    st02 = this.f22292e;
                    c6454dm = this.f22291d;
                    if (i6 >= m6725g) {
                        break;
                    }
                    long m6722d = st0.m6722d(i6);
                    C9765Up1 c9765Up12 = (C9765Up1) st0.m6726h(i6);
                    if (c6454dm.m28902t(m6722d)) {
                        boolean z7 = z6;
                        long j = c9765Up12.f15750g;
                        long j2 = c9765Up12.f15746c;
                        if ((((j & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0 && (((j2 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                            z5 = z7;
                            List list2 = c9765Up12.f15754k;
                            List list3 = C12994s00.f56619a;
                            if (list2 == null) {
                                list2 = list3;
                            }
                            ArrayList arrayList = new ArrayList(list2.size());
                            List list4 = c9765Up12.f15754k;
                            if (list4 == null) {
                                list4 = list3;
                            }
                            z4 = mo10996a;
                            int size = list4.size();
                            i3 = m6725g;
                            int i7 = 0;
                            while (i7 < size) {
                                int i8 = size;
                                C11150gk0 c11150gk0 = (C11150gk0) list4.get(i7);
                                long j3 = m6722d;
                                long j4 = c11150gk0.f45793b;
                                if ((((j4 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                                    c9765Up1 = c9765Up12;
                                    list = list4;
                                    long j5 = c11150gk0.f45792a;
                                    i4 = i7;
                                    AbstractC11715k91 abstractC11715k91 = this.f22293f;
                                    AbstractC10379bz0.m10862n(abstractC11715k91);
                                    arrayList.add(new C11150gk0(j5, abstractC11715k91.mo8545A(yi02, j4), c11150gk0.f45794c));
                                } else {
                                    i4 = i7;
                                    c9765Up1 = c9765Up12;
                                    list = list4;
                                }
                                i7 = i4 + 1;
                                list4 = list;
                                size = i8;
                                m6722d = j3;
                                c9765Up12 = c9765Up1;
                            }
                            long j6 = m6722d;
                            AbstractC11715k91 abstractC11715k912 = this.f22293f;
                            AbstractC10379bz0.m10862n(abstractC11715k912);
                            long mo8545A = abstractC11715k912.mo8545A(yi02, j);
                            AbstractC11715k91 abstractC11715k913 = this.f22293f;
                            AbstractC10379bz0.m10862n(abstractC11715k913);
                            C9765Up1 c9765Up13 = new C9765Up1(c9765Up12.f15744a, c9765Up12.f15745b, abstractC11715k913.mo8545A(yi02, j2), c9765Up12.f15747d, c9765Up12.f15748e, c9765Up12.f15749f, mo8545A, c9765Up12.f15751h, c9765Up12.f15752i, arrayList, c9765Up12.f15753j, c9765Up12.f15755l);
                            C9765Up1 c9765Up14 = c9765Up12.f15758o;
                            if (c9765Up14 == null) {
                                c9765Up14 = c9765Up12;
                            }
                            c9765Up13.f15758o = c9765Up14;
                            C9765Up1 c9765Up15 = c9765Up12.f15758o;
                            if (c9765Up15 != null) {
                                c9765Up12 = c9765Up15;
                            }
                            c9765Up13.f15758o = c9765Up12;
                            st02.m6723e(j6, c9765Up13);
                        } else {
                            z4 = mo10996a;
                            i3 = m6725g;
                            z5 = z7;
                        }
                    } else {
                        z4 = mo10996a;
                        i3 = m6725g;
                        z5 = z6;
                    }
                    i6++;
                    yi02 = yi0;
                    z6 = z5;
                    m6725g = i3;
                    mo10996a = z4;
                }
                boolean z8 = mo10996a;
                boolean z9 = z6;
                if (st02.m6725g() == 0) {
                    c6454dm.f43601b = 0;
                    this.f55365a.m8112h();
                    return z9;
                }
                int i9 = c6454dm.f43601b;
                while (true) {
                    i9--;
                    if (-1 >= i9) {
                        break;
                    }
                    if (st0.m6721c(((long[]) c6454dm.f43602c)[i9]) < 0 && i9 < (i2 = c6454dm.f43601b)) {
                        int i10 = i2 - 1;
                        int i11 = i9;
                        while (i11 < i10) {
                            long[] jArr = (long[]) c6454dm.f43602c;
                            int i12 = i11 + 1;
                            jArr[i11] = jArr[i12];
                            i11 = i12;
                        }
                        c6454dm.f43601b--;
                    }
                }
                ArrayList arrayList2 = new ArrayList(st02.m6725g());
                int m6725g2 = st02.m6725g();
                for (int i13 = 0; i13 < m6725g2; i13++) {
                    arrayList2.add(st02.m6726h(i13));
                }
                C9279Lp1 c9279Lp12 = new C9279Lp1(arrayList2, c11437iV1);
                int size2 = arrayList2.size();
                int i14 = 0;
                while (true) {
                    if (i14 >= size2) {
                        obj = null;
                        break;
                    }
                    obj = arrayList2.get(i14);
                    if (c11437iV1.m30296b(((C9765Up1) obj).f15744a)) {
                        break;
                    }
                    i14++;
                }
                C9765Up1 c9765Up16 = (C9765Up1) obj;
                if (c9765Up16 != null) {
                    boolean z10 = c9765Up16.f15747d;
                    if (z) {
                        z2 = false;
                        if (!this.f22296i && (z10 || c9765Up16.f15751h)) {
                            AbstractC11715k91 abstractC11715k914 = this.f22293f;
                            AbstractC10379bz0.m10862n(abstractC11715k914);
                            long j7 = abstractC11715k914.f44411c;
                            long j8 = c9765Up16.f15746c;
                            float intBitsToFloat = Float.intBitsToFloat((int) (j8 >> 32));
                            float intBitsToFloat2 = Float.intBitsToFloat((int) (j8 & 4294967295L));
                            int i15 = (int) (j7 >> 32);
                            this.f22296i = !((intBitsToFloat2 > ((float) ((int) (j7 & 4294967295L))) ? z9 : false) | (intBitsToFloat > ((float) i15) ? z9 : false) | (intBitsToFloat < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? z9 : false) | (intBitsToFloat2 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? z9 : false));
                        }
                    } else {
                        z2 = false;
                        this.f22296i = false;
                    }
                    boolean z11 = this.f22296i;
                    boolean z12 = this.f22295h;
                    if (z11 == z12 || !((i = c9279Lp12.f8969f) == 3 || i == 4 || i == 5)) {
                        int i16 = c9279Lp12.f8969f;
                        if (i16 == 4 && z12 && !this.f22297j) {
                            c9279Lp12.f8969f = 3;
                        } else if (i16 == 5 && z11 && z10) {
                            c9279Lp12.f8969f = 3;
                        }
                    } else {
                        c9279Lp12.f8969f = z11 ? 4 : 5;
                    }
                } else {
                    z2 = false;
                }
                if (!z8 && c9279Lp12.f8969f == 3 && (c9279Lp1 = this.f22294g) != null) {
                    ?? r1 = c9279Lp1.f8964a;
                    int size3 = r1.size();
                    ?? r5 = c9279Lp12.f8964a;
                    if (size3 == r5.size()) {
                        int size4 = r5.size();
                        for (?? r6 = z2; r6 < size4; r6++) {
                            if (C13089sd1.m34277b(((C9765Up1) r1.get(r6)).f15746c, ((C9765Up1) r5.get(r6)).f15746c)) {
                            }
                        }
                        z3 = z2;
                        this.f22294g = c9279Lp12;
                        return z3;
                    }
                }
                z3 = z9;
                this.f22294g = c9279Lp12;
                return z3;
            }
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // p000.C12696q91
    /* renamed from: b */
    public final void mo10997b(C11437iV1 c11437iV1) {
        super.mo10997b(c11437iV1);
        C9279Lp1 c9279Lp1 = this.f22294g;
        if (c9279Lp1 == null) {
            return;
        }
        this.f22295h = this.f22296i;
        ?? r1 = c9279Lp1.f8964a;
        int size = ((Collection) r1).size();
        for (int i = 0; i < size; i++) {
            C9765Up1 c9765Up1 = (C9765Up1) r1.get(i);
            boolean z = c9765Up1.f15747d;
            long j = c9765Up1.f15744a;
            boolean m30296b = c11437iV1.m30296b(j);
            boolean z2 = this.f22296i;
            if ((!z && !m30296b) || (!z && !z2)) {
                this.f22291d.m28891E(j);
            }
        }
        this.f22296i = false;
        this.f22297j = c9279Lp1.f8969f == 5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [g11] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2, types: [g11] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [g11] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [X31] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [X31] */
    /* renamed from: c */
    public final void m10998c() {
        X31 x31 = this.f55365a;
        Object[] objArr = x31.f17378a;
        int i = x31.f17380c;
        for (int i2 = 0; i2 < i; i2++) {
            ((C10410c91) objArr[i2]).m10998c();
        }
        AbstractC0766LQ abstractC0766LQ = this.f22290c;
        ?? r3 = 0;
        while (abstractC0766LQ != 0) {
            if (abstractC0766LQ instanceof InterfaceC9927Xp1) {
                ((InterfaceC9927Xp1) abstractC0766LQ).mo4502V();
            } else if ((abstractC0766LQ.getKindSet$ui() & 16) != 0 && (abstractC0766LQ instanceof AbstractC0766LQ)) {
                AbstractC11039g11 abstractC11039g11 = abstractC0766LQ.f8682b;
                int i3 = 0;
                abstractC0766LQ = abstractC0766LQ;
                r3 = r3;
                while (abstractC11039g11 != null) {
                    if ((abstractC11039g11.getKindSet$ui() & 16) != 0) {
                        i3++;
                        r3 = r3;
                        if (i3 == 1) {
                            abstractC0766LQ = abstractC11039g11;
                        } else {
                            if (r3 == 0) {
                                r3 = new X31(new AbstractC11039g11[16]);
                            }
                            if (abstractC0766LQ != 0) {
                                r3.m8107b(abstractC0766LQ);
                                abstractC0766LQ = 0;
                            }
                            r3.m8107b(abstractC11039g11);
                        }
                    }
                    abstractC11039g11 = abstractC11039g11.getChild$ui();
                    abstractC0766LQ = abstractC0766LQ;
                    r3 = r3;
                }
                if (i3 == 1) {
                }
            }
            abstractC0766LQ = IK1.m3465M(r3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [g11] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [g11] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [X31] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [X31] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* renamed from: d */
    public final boolean m10999d(C11437iV1 c11437iV1) {
        ST0 st0 = this.f22292e;
        boolean z = false;
        z = false;
        if (st0.m6725g() != 0) {
            AbstractC11039g11 abstractC11039g11 = this.f22290c;
            if (abstractC11039g11.isAttached()) {
                C9279Lp1 c9279Lp1 = this.f22294g;
                AbstractC10379bz0.m10862n(c9279Lp1);
                AbstractC11715k91 abstractC11715k91 = this.f22293f;
                AbstractC10379bz0.m10862n(abstractC11715k91);
                long j = abstractC11715k91.f44411c;
                AbstractC0766LQ abstractC0766LQ = abstractC11039g11;
                ?? r8 = 0;
                while (abstractC0766LQ != 0) {
                    if (abstractC0766LQ instanceof InterfaceC9927Xp1) {
                        ((InterfaceC9927Xp1) abstractC0766LQ).mo4505m(c9279Lp1, EnumC9387Np1.f10457c, j);
                    } else if ((abstractC0766LQ.getKindSet$ui() & 16) != 0 && (abstractC0766LQ instanceof AbstractC0766LQ)) {
                        AbstractC11039g11 abstractC11039g112 = abstractC0766LQ.f8682b;
                        int i = 0;
                        abstractC0766LQ = abstractC0766LQ;
                        r8 = r8;
                        while (abstractC11039g112 != null) {
                            if ((abstractC11039g112.getKindSet$ui() & 16) != 0) {
                                i++;
                                r8 = r8;
                                if (i == 1) {
                                    abstractC0766LQ = abstractC11039g112;
                                } else {
                                    if (r8 == 0) {
                                        r8 = new X31(new AbstractC11039g11[16]);
                                    }
                                    if (abstractC0766LQ != 0) {
                                        r8.m8107b(abstractC0766LQ);
                                        abstractC0766LQ = 0;
                                    }
                                    r8.m8107b(abstractC11039g112);
                                }
                            }
                            abstractC11039g112 = abstractC11039g112.getChild$ui();
                            abstractC0766LQ = abstractC0766LQ;
                            r8 = r8;
                        }
                        if (i == 1) {
                        }
                    }
                    abstractC0766LQ = IK1.m3465M(r8);
                }
                if (abstractC11039g11.isAttached()) {
                    X31 x31 = this.f55365a;
                    Object[] objArr = x31.f17378a;
                    int i2 = x31.f17380c;
                    for (int i3 = 0; i3 < i2; i3++) {
                        ((C10410c91) objArr[i3]).m10999d(c11437iV1);
                    }
                }
                z = true;
            }
        }
        mo10997b(c11437iV1);
        st0.m6719a();
        this.f22293f = null;
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2, types: [g11] */
    /* JADX WARN: Type inference failed for: r0v3, types: [g11] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [g11] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [X31] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8, types: [X31] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [g11] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [g11] */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10, types: [X31] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [X31] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* renamed from: e */
    public final boolean m11000e(C11437iV1 c11437iV1, boolean z) {
        if (this.f22292e.m6725g() == 0) {
            return false;
        }
        AbstractC0766LQ abstractC0766LQ = this.f22290c;
        if (!abstractC0766LQ.isAttached()) {
            return false;
        }
        C9279Lp1 c9279Lp1 = this.f22294g;
        AbstractC10379bz0.m10862n(c9279Lp1);
        AbstractC11715k91 abstractC11715k91 = this.f22293f;
        AbstractC10379bz0.m10862n(abstractC11715k91);
        long j = abstractC11715k91.f44411c;
        AbstractC0766LQ abstractC0766LQ2 = abstractC0766LQ;
        ?? r7 = 0;
        while (abstractC0766LQ2 != 0) {
            if (abstractC0766LQ2 instanceof InterfaceC9927Xp1) {
                ((InterfaceC9927Xp1) abstractC0766LQ2).mo4505m(c9279Lp1, EnumC9387Np1.f10455a, j);
            } else if ((abstractC0766LQ2.getKindSet$ui() & 16) != 0 && (abstractC0766LQ2 instanceof AbstractC0766LQ)) {
                AbstractC11039g11 abstractC11039g11 = abstractC0766LQ2.f8682b;
                int i = 0;
                abstractC0766LQ2 = abstractC0766LQ2;
                r7 = r7;
                while (abstractC11039g11 != null) {
                    if ((abstractC11039g11.getKindSet$ui() & 16) != 0) {
                        i++;
                        r7 = r7;
                        if (i == 1) {
                            abstractC0766LQ2 = abstractC11039g11;
                        } else {
                            if (r7 == 0) {
                                r7 = new X31(new AbstractC11039g11[16]);
                            }
                            if (abstractC0766LQ2 != 0) {
                                r7.m8107b(abstractC0766LQ2);
                                abstractC0766LQ2 = 0;
                            }
                            r7.m8107b(abstractC11039g11);
                        }
                    }
                    abstractC11039g11 = abstractC11039g11.getChild$ui();
                    abstractC0766LQ2 = abstractC0766LQ2;
                    r7 = r7;
                }
                if (i == 1) {
                }
            }
            abstractC0766LQ2 = IK1.m3465M(r7);
        }
        if (abstractC0766LQ.isAttached()) {
            X31 x31 = this.f55365a;
            Object[] objArr = x31.f17378a;
            int i2 = x31.f17380c;
            for (int i3 = 0; i3 < i2; i3++) {
                C10410c91 c10410c91 = (C10410c91) objArr[i3];
                AbstractC10379bz0.m10862n(this.f22293f);
                c10410c91.m11000e(c11437iV1, z);
            }
        }
        if (abstractC0766LQ.isAttached()) {
            ?? r14 = 0;
            while (abstractC0766LQ != 0) {
                if (abstractC0766LQ instanceof InterfaceC9927Xp1) {
                    ((InterfaceC9927Xp1) abstractC0766LQ).mo4505m(c9279Lp1, EnumC9387Np1.f10456b, j);
                } else if ((abstractC0766LQ.getKindSet$ui() & 16) != 0 && (abstractC0766LQ instanceof AbstractC0766LQ)) {
                    AbstractC11039g11 abstractC11039g112 = abstractC0766LQ.f8682b;
                    int i4 = 0;
                    abstractC0766LQ = abstractC0766LQ;
                    r14 = r14;
                    while (abstractC11039g112 != null) {
                        if ((abstractC11039g112.getKindSet$ui() & 16) != 0) {
                            i4++;
                            r14 = r14;
                            if (i4 == 1) {
                                abstractC0766LQ = abstractC11039g112;
                            } else {
                                if (r14 == 0) {
                                    r14 = new X31(new AbstractC11039g11[16]);
                                }
                                if (abstractC0766LQ != 0) {
                                    r14.m8107b(abstractC0766LQ);
                                    abstractC0766LQ = 0;
                                }
                                r14.m8107b(abstractC11039g112);
                            }
                        }
                        abstractC11039g112 = abstractC11039g112.getChild$ui();
                        abstractC0766LQ = abstractC0766LQ;
                        r14 = r14;
                    }
                    if (i4 == 1) {
                    }
                }
                abstractC0766LQ = IK1.m3465M(r14);
            }
        }
        return true;
    }

    /* renamed from: f */
    public final void m11001f(long j, E31 e31) {
        C6454dm c6454dm = this.f22291d;
        if (c6454dm.m28902t(j) && e31.m1774g(this) < 0) {
            c6454dm.m28891E(j);
            this.f22292e.m6724f(j);
        }
        X31 x31 = this.f55365a;
        Object[] objArr = x31.f17378a;
        int i = x31.f17380c;
        for (int i2 = 0; i2 < i; i2++) {
            ((C10410c91) objArr[i2]).m11001f(j, e31);
        }
    }

    public final String toString() {
        return "Node(modifierNode=" + this.f22290c + ", children=" + this.f55365a + ", pointerIds=" + this.f22291d + ')';
    }
}
