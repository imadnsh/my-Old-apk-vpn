package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: jR */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7470jR {

    /* renamed from: a */
    public C7725nE f49993a;

    /* renamed from: b */
    public boolean f49994b;

    /* renamed from: c */
    public boolean f49995c;

    /* renamed from: d */
    public C7725nE f49996d;

    /* renamed from: e */
    public ArrayList f49997e;

    /* renamed from: f */
    public C1671ZD f49998f;

    /* renamed from: g */
    public C1574Xm f49999g;

    /* renamed from: h */
    public ArrayList f50000h;

    /* renamed from: a */
    public final void m31488a(C7534kR c7534kR, int i, ArrayList arrayList, C12395oK1 c12395oK1) {
        Ws2 ws2 = c7534kR.f50840d;
        C12395oK1 c12395oK12 = ws2.f17224c;
        C7534kR c7534kR2 = ws2.f17230i;
        C7534kR c7534kR3 = ws2.f17229h;
        if (c12395oK12 == null) {
            C7725nE c7725nE = this.f49993a;
            if (ws2 == c7725nE.f52242d || ws2 == c7725nE.f52244e) {
                return;
            }
            if (c12395oK1 == null) {
                c12395oK1 = new C12395oK1();
                c12395oK1.f53919a = null;
                c12395oK1.f53920b = new ArrayList();
                c12395oK1.f53919a = ws2;
                arrayList.add(c12395oK1);
            }
            ws2.f17224c = c12395oK1;
            c12395oK1.f53920b.add(ws2);
            Iterator it = c7534kR3.f50847k.iterator();
            while (it.hasNext()) {
                InterfaceC6628gR interfaceC6628gR = (InterfaceC6628gR) it.next();
                if (interfaceC6628gR instanceof C7534kR) {
                    m31488a((C7534kR) interfaceC6628gR, i, arrayList, c12395oK1);
                }
            }
            Iterator it2 = c7534kR2.f50847k.iterator();
            while (it2.hasNext()) {
                InterfaceC6628gR interfaceC6628gR2 = (InterfaceC6628gR) it2.next();
                if (interfaceC6628gR2 instanceof C7534kR) {
                    m31488a((C7534kR) interfaceC6628gR2, i, arrayList, c12395oK1);
                }
            }
            if (i == 1 && (ws2 instanceof Km2)) {
                Iterator it3 = ((Km2) ws2).f8192k.f50847k.iterator();
                while (it3.hasNext()) {
                    InterfaceC6628gR interfaceC6628gR3 = (InterfaceC6628gR) it3.next();
                    if (interfaceC6628gR3 instanceof C7534kR) {
                        m31488a((C7534kR) interfaceC6628gR3, i, arrayList, c12395oK1);
                    }
                }
            }
            Iterator it4 = c7534kR3.f50848l.iterator();
            while (it4.hasNext()) {
                m31488a((C7534kR) it4.next(), i, arrayList, c12395oK1);
            }
            Iterator it5 = c7534kR2.f50848l.iterator();
            while (it5.hasNext()) {
                m31488a((C7534kR) it5.next(), i, arrayList, c12395oK1);
            }
            if (i == 1 && (ws2 instanceof Km2)) {
                Iterator it6 = ((Km2) ws2).f8192k.f50848l.iterator();
                while (it6.hasNext()) {
                    m31488a((C7534kR) it6.next(), i, arrayList, c12395oK1);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x028c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x019d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0293 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x000a A[ADDED_TO_REGION, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m31489b(p000.C7725nE r25) {
        /*
            Method dump skipped, instructions count: 845
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C7470jR.m31489b(nE):void");
    }

    /* renamed from: c */
    public final void m31490c() {
        C7725nE c7725nE = this.f49993a;
        ArrayList arrayList = this.f50000h;
        ArrayList arrayList2 = this.f49997e;
        arrayList2.clear();
        C7725nE c7725nE2 = this.f49996d;
        c7725nE2.f52242d.mo4186f();
        c7725nE2.f52244e.mo4186f();
        arrayList2.add(c7725nE2.f52242d);
        arrayList2.add(c7725nE2.f52244e);
        Iterator it = c7725nE2.f53061q0.iterator();
        HashSet hashSet = null;
        while (it.hasNext()) {
            C7662mE c7662mE = (C7662mE) it.next();
            if (c7662mE instanceof C9858Wi0) {
                C9912Xi0 c9912Xi0 = new C9912Xi0(c7662mE);
                c7662mE.f52242d.mo4186f();
                c7662mE.f52244e.mo4186f();
                c9912Xi0.f17227f = ((C9858Wi0) c7662mE).f17144u0;
                arrayList2.add(c9912Xi0);
            } else {
                if (c7662mE.m32438x()) {
                    if (c7662mE.f52238b == null) {
                        c7662mE.f52238b = new C6660gv(c7662mE, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(c7662mE.f52238b);
                } else {
                    arrayList2.add(c7662mE.f52242d);
                }
                if (c7662mE.m32439y()) {
                    if (c7662mE.f52240c == null) {
                        c7662mE.f52240c = new C6660gv(c7662mE, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(c7662mE.f52240c);
                } else {
                    arrayList2.add(c7662mE.f52244e);
                }
                if (c7662mE instanceof AbstractC9860Wj0) {
                    arrayList2.add(new C9806Vj0(c7662mE));
                }
            }
        }
        if (hashSet != null) {
            arrayList2.addAll(hashSet);
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ((Ws2) it2.next()).mo4186f();
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            Ws2 ws2 = (Ws2) it3.next();
            if (ws2.f17223b != c7725nE2) {
                ws2.mo4184d();
            }
        }
        arrayList.clear();
        m31492e(c7725nE.f52242d, 0, arrayList);
        m31492e(c7725nE.f52244e, 1, arrayList);
        this.f49994b = false;
    }

    /* renamed from: d */
    public final int m31491d(C7725nE c7725nE, int i) {
        ArrayList arrayList;
        int i2;
        long max;
        float f;
        C7725nE c7725nE2 = c7725nE;
        ArrayList arrayList2 = this.f50000h;
        int size = arrayList2.size();
        long j = 0;
        int i3 = 0;
        long j2 = 0;
        while (i3 < size) {
            Ws2 ws2 = ((C12395oK1) arrayList2.get(i3)).f53919a;
            if (!(ws2 instanceof C6660gv) ? !(i != 0 ? (ws2 instanceof Km2) : (ws2 instanceof C10664dl0)) : ((C6660gv) ws2).f17227f != i) {
                C7534kR c7534kR = (i == 0 ? c7725nE2.f52242d : c7725nE2.f52244e).f17229h;
                C7534kR c7534kR2 = (i == 0 ? c7725nE2.f52242d : c7725nE2.f52244e).f17230i;
                C7534kR c7534kR3 = ws2.f17229h;
                C7534kR c7534kR4 = ws2.f17230i;
                boolean contains = c7534kR3.f50848l.contains(c7534kR);
                boolean contains2 = c7534kR4.f50848l.contains(c7534kR2);
                long mo8025j = ws2.mo8025j();
                if (contains && contains2) {
                    long m32961b = C12395oK1.m32961b(c7534kR3, j);
                    long m32960a = C12395oK1.m32960a(c7534kR4, j);
                    long j3 = m32961b - mo8025j;
                    int i4 = c7534kR4.f50842f;
                    arrayList = arrayList2;
                    i2 = size;
                    if (j3 >= (-i4)) {
                        j3 += i4;
                    }
                    long j4 = c7534kR3.f50842f;
                    long j5 = ((-m32960a) - mo8025j) - j4;
                    if (j5 >= j4) {
                        j5 -= j4;
                    }
                    C7662mE c7662mE = ws2.f17223b;
                    if (i == 0) {
                        f = c7662mE.f52243d0;
                    } else if (i == 1) {
                        f = c7662mE.f52245e0;
                    } else {
                        c7662mE.getClass();
                        f = -1.0f;
                    }
                    float f2 = f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? (long) ((j3 / (1.0f - f)) + (j5 / f)) : 0L;
                    max = (c7534kR3.f50842f + ((((long) ((f2 * f) + 0.5f)) + mo8025j) + ((long) AbstractC0804Lz.m4586c(1.0f, f, f2, 0.5f)))) - c7534kR4.f50842f;
                } else {
                    arrayList = arrayList2;
                    i2 = size;
                    max = contains ? Math.max(C12395oK1.m32961b(c7534kR3, c7534kR3.f50842f), c7534kR3.f50842f + mo8025j) : contains2 ? Math.max(-C12395oK1.m32960a(c7534kR4, c7534kR4.f50842f), (-c7534kR4.f50842f) + mo8025j) : (ws2.mo8025j() + c7534kR3.f50842f) - c7534kR4.f50842f;
                }
            } else {
                arrayList = arrayList2;
                i2 = size;
                max = j;
            }
            j2 = Math.max(j2, max);
            i3++;
            c7725nE2 = c7725nE;
            arrayList2 = arrayList;
            size = i2;
            j = 0;
        }
        return (int) j2;
    }

    /* renamed from: e */
    public final void m31492e(Ws2 ws2, int i, ArrayList arrayList) {
        C7534kR c7534kR = ws2.f17229h;
        C7534kR c7534kR2 = ws2.f17230i;
        Iterator it = c7534kR.f50847k.iterator();
        while (it.hasNext()) {
            InterfaceC6628gR interfaceC6628gR = (InterfaceC6628gR) it.next();
            if (interfaceC6628gR instanceof C7534kR) {
                m31488a((C7534kR) interfaceC6628gR, i, arrayList, null);
            } else if (interfaceC6628gR instanceof Ws2) {
                m31488a(((Ws2) interfaceC6628gR).f17229h, i, arrayList, null);
            }
        }
        Iterator it2 = c7534kR2.f50847k.iterator();
        while (it2.hasNext()) {
            InterfaceC6628gR interfaceC6628gR2 = (InterfaceC6628gR) it2.next();
            if (interfaceC6628gR2 instanceof C7534kR) {
                m31488a((C7534kR) interfaceC6628gR2, i, arrayList, null);
            } else if (interfaceC6628gR2 instanceof Ws2) {
                m31488a(((Ws2) interfaceC6628gR2).f17230i, i, arrayList, null);
            }
        }
        if (i == 1) {
            Iterator it3 = ((Km2) ws2).f8192k.f50847k.iterator();
            while (it3.hasNext()) {
                InterfaceC6628gR interfaceC6628gR3 = (InterfaceC6628gR) it3.next();
                if (interfaceC6628gR3 instanceof C7534kR) {
                    m31488a((C7534kR) interfaceC6628gR3, i, arrayList, null);
                }
            }
        }
    }

    /* renamed from: f */
    public final void m31493f(int i, int i2, int i3, int i4, C7662mE c7662mE) {
        C1574Xm c1574Xm = this.f49999g;
        c1574Xm.f17977a = i;
        c1574Xm.f17978b = i3;
        c1574Xm.f17979c = i2;
        c1574Xm.f17980d = i4;
        this.f49998f.m8860b(c7662mE, c1574Xm);
        c7662mE.m32418O(c1574Xm.f17981e);
        c7662mE.m32415L(c1574Xm.f17982f);
        c7662mE.f52214E = c1574Xm.f17984h;
        c7662mE.m32412I(c1574Xm.f17983g);
    }

    /* renamed from: g */
    public final void m31494g() {
        C1314Tm c1314Tm;
        Iterator it = this.f49993a.f53061q0.iterator();
        while (it.hasNext()) {
            C7662mE c7662mE = (C7662mE) it.next();
            if (!c7662mE.f52236a) {
                int[] iArr = c7662mE.f52267p0;
                boolean z = false;
                int i = iArr[0];
                int i2 = iArr[1];
                int i3 = c7662mE.f52269r;
                int i4 = c7662mE.f52270s;
                boolean z2 = i == 2 || (i == 3 && i3 == 1);
                if (i2 == 2 || (i2 == 3 && i4 == 1)) {
                    z = true;
                }
                C0965OT c0965ot = c7662mE.f52242d.f17226e;
                boolean z3 = c0965ot.f50846j;
                C0965OT c0965ot2 = c7662mE.f52244e.f17226e;
                boolean z4 = c0965ot2.f50846j;
                boolean z5 = z2;
                if (z3 && z4) {
                    m31493f(1, c0965ot.f50843g, 1, c0965ot2.f50843g, c7662mE);
                    c7662mE.f52236a = true;
                } else if (z3 && z) {
                    m31493f(1, c0965ot.f50843g, 2, c0965ot2.f50843g, c7662mE);
                    if (i2 == 3) {
                        c7662mE.f52244e.f17226e.f10906m = c7662mE.m32427k();
                    } else {
                        c7662mE.f52244e.f17226e.mo5207d(c7662mE.m32427k());
                        c7662mE.f52236a = true;
                    }
                } else if (z4 && z5) {
                    m31493f(2, c0965ot.f50843g, 1, c0965ot2.f50843g, c7662mE);
                    if (i == 3) {
                        c7662mE.f52242d.f17226e.f10906m = c7662mE.m32431q();
                    } else {
                        c7662mE.f52242d.f17226e.mo5207d(c7662mE.m32431q());
                        c7662mE.f52236a = true;
                    }
                }
                if (c7662mE.f52236a && (c1314Tm = c7662mE.f52244e.f8193l) != null) {
                    c1314Tm.mo5207d(c7662mE.f52237a0);
                }
            }
        }
    }
}
