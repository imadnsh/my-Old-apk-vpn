package p000;

import com.unity3d.services.UnityAdsConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import org.apache.commons.net.ftp.FTPReply;
import org.apache.commons.p027io.IOUtils;

/* renamed from: nE */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7725nE extends C7662mE {

    /* renamed from: A0 */
    public int f53049A0;

    /* renamed from: B0 */
    public C6594fv[] f53050B0;

    /* renamed from: C0 */
    public C6594fv[] f53051C0;

    /* renamed from: D0 */
    public int f53052D0;

    /* renamed from: E0 */
    public boolean f53053E0;

    /* renamed from: F0 */
    public boolean f53054F0;

    /* renamed from: G0 */
    public WeakReference f53055G0;

    /* renamed from: H0 */
    public WeakReference f53056H0;

    /* renamed from: I0 */
    public WeakReference f53057I0;

    /* renamed from: J0 */
    public WeakReference f53058J0;

    /* renamed from: K0 */
    public final HashSet f53059K0;

    /* renamed from: L0 */
    public final C1574Xm f53060L0;

    /* renamed from: q0 */
    public ArrayList f53061q0 = new ArrayList();

    /* renamed from: r0 */
    public final C0495HS f53062r0;

    /* renamed from: s0 */
    public final C7470jR f53063s0;

    /* renamed from: t0 */
    public int f53064t0;

    /* renamed from: u0 */
    public C1671ZD f53065u0;

    /* renamed from: v0 */
    public boolean f53066v0;

    /* renamed from: w0 */
    public final GO0 f53067w0;

    /* renamed from: x0 */
    public int f53068x0;

    /* renamed from: y0 */
    public int f53069y0;

    /* renamed from: z0 */
    public int f53070z0;

    public C7725nE() {
        C0495HS c0495hs = new C0495HS();
        c0495hs.f5793a = new ArrayList();
        c0495hs.f5794b = new C1574Xm();
        c0495hs.f5795c = this;
        this.f53062r0 = c0495hs;
        C7470jR c7470jR = new C7470jR();
        c7470jR.f49994b = true;
        c7470jR.f49995c = true;
        c7470jR.f49997e = new ArrayList();
        new ArrayList();
        c7470jR.f49998f = null;
        c7470jR.f49999g = new C1574Xm();
        c7470jR.f50000h = new ArrayList();
        c7470jR.f49993a = this;
        c7470jR.f49996d = this;
        this.f53063s0 = c7470jR;
        this.f53065u0 = null;
        this.f53066v0 = false;
        this.f53067w0 = new GO0();
        this.f53070z0 = 0;
        this.f53049A0 = 0;
        this.f53050B0 = new C6594fv[4];
        this.f53051C0 = new C6594fv[4];
        this.f53052D0 = FTPReply.PATHNAME_CREATED;
        this.f53053E0 = false;
        this.f53054F0 = false;
        this.f53055G0 = null;
        this.f53056H0 = null;
        this.f53057I0 = null;
        this.f53058J0 = null;
        this.f53059K0 = new HashSet();
        this.f53060L0 = new C1574Xm();
    }

    /* renamed from: V */
    public static void m32652V(C7662mE c7662mE, C1671ZD c1671zd, C1574Xm c1574Xm) {
        int i;
        int i2;
        if (c1671zd == null) {
            return;
        }
        int i3 = c7662mE.f52249g0;
        int[] iArr = c7662mE.f52271t;
        if (i3 == 8 || (c7662mE instanceof C9858Wi0) || (c7662mE instanceof C2040cm)) {
            c1574Xm.f17981e = 0;
            c1574Xm.f17982f = 0;
            return;
        }
        int[] iArr2 = c7662mE.f52267p0;
        c1574Xm.f17977a = iArr2[0];
        c1574Xm.f17978b = iArr2[1];
        c1574Xm.f17979c = c7662mE.m32431q();
        c1574Xm.f17980d = c7662mE.m32427k();
        c1574Xm.f17985i = false;
        c1574Xm.f17986j = 0;
        boolean z = c1574Xm.f17977a == 3;
        boolean z2 = c1574Xm.f17978b == 3;
        boolean z3 = z && c7662mE.f52232W > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        boolean z4 = z2 && c7662mE.f52232W > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (z && c7662mE.m32434t(0) && c7662mE.f52269r == 0 && !z3) {
            c1574Xm.f17977a = 2;
            if (z2 && c7662mE.f52270s == 0) {
                c1574Xm.f17977a = 1;
            }
            z = false;
        }
        if (z2 && c7662mE.m32434t(1) && c7662mE.f52270s == 0 && !z4) {
            c1574Xm.f17978b = 2;
            if (z && c7662mE.f52269r == 0) {
                c1574Xm.f17978b = 1;
            }
            z2 = false;
        }
        if (c7662mE.mo7993A()) {
            c1574Xm.f17977a = 1;
            z = false;
        }
        if (c7662mE.mo7994B()) {
            c1574Xm.f17978b = 1;
            z2 = false;
        }
        if (z3) {
            if (iArr[0] == 4) {
                c1574Xm.f17977a = 1;
            } else if (!z2) {
                if (c1574Xm.f17978b == 1) {
                    i2 = c1574Xm.f17980d;
                } else {
                    c1574Xm.f17977a = 2;
                    c1671zd.m8860b(c7662mE, c1574Xm);
                    i2 = c1574Xm.f17982f;
                }
                c1574Xm.f17977a = 1;
                c1574Xm.f17979c = (int) (c7662mE.f52232W * i2);
            }
        }
        if (z4) {
            if (iArr[1] == 4) {
                c1574Xm.f17978b = 1;
            } else if (!z) {
                if (c1574Xm.f17977a == 1) {
                    i = c1574Xm.f17979c;
                } else {
                    c1574Xm.f17978b = 2;
                    c1671zd.m8860b(c7662mE, c1574Xm);
                    i = c1574Xm.f17981e;
                }
                c1574Xm.f17978b = 1;
                if (c7662mE.f52233X == -1) {
                    c1574Xm.f17980d = (int) (i / c7662mE.f52232W);
                } else {
                    c1574Xm.f17980d = (int) (c7662mE.f52232W * i);
                }
            }
        }
        c1671zd.m8860b(c7662mE, c1574Xm);
        c7662mE.m32418O(c1574Xm.f17981e);
        c7662mE.m32415L(c1574Xm.f17982f);
        c7662mE.f52214E = c1574Xm.f17984h;
        c7662mE.m32412I(c1574Xm.f17983g);
        c1574Xm.f17986j = 0;
    }

    @Override // p000.C7662mE
    /* renamed from: C */
    public final void mo32408C() {
        this.f53067w0.m2594t();
        this.f53068x0 = 0;
        this.f53069y0 = 0;
        this.f53061q0.clear();
        super.mo32408C();
    }

    @Override // p000.C7662mE
    /* renamed from: F */
    public final void mo32411F(C0495HS c0495hs) {
        super.mo32411F(c0495hs);
        int size = this.f53061q0.size();
        for (int i = 0; i < size; i++) {
            ((C7662mE) this.f53061q0.get(i)).mo32411F(c0495hs);
        }
    }

    @Override // p000.C7662mE
    /* renamed from: P */
    public final void mo32419P(boolean z, boolean z2) {
        super.mo32419P(z, z2);
        int size = this.f53061q0.size();
        for (int i = 0; i < size; i++) {
            ((C7662mE) this.f53061q0.get(i)).mo32419P(z, z2);
        }
    }

    /* renamed from: R */
    public final void m32653R(C7662mE c7662mE, int i) {
        if (i == 0) {
            int i2 = this.f53070z0 + 1;
            C6594fv[] c6594fvArr = this.f53051C0;
            if (i2 >= c6594fvArr.length) {
                this.f53051C0 = (C6594fv[]) Arrays.copyOf(c6594fvArr, c6594fvArr.length * 2);
            }
            C6594fv[] c6594fvArr2 = this.f53051C0;
            int i3 = this.f53070z0;
            c6594fvArr2[i3] = new C6594fv(c7662mE, 0, this.f53066v0);
            this.f53070z0 = i3 + 1;
            return;
        }
        if (i == 1) {
            int i4 = this.f53049A0 + 1;
            C6594fv[] c6594fvArr3 = this.f53050B0;
            if (i4 >= c6594fvArr3.length) {
                this.f53050B0 = (C6594fv[]) Arrays.copyOf(c6594fvArr3, c6594fvArr3.length * 2);
            }
            C6594fv[] c6594fvArr4 = this.f53050B0;
            int i5 = this.f53049A0;
            c6594fvArr4[i5] = new C6594fv(c7662mE, 1, this.f53066v0);
            this.f53049A0 = i5 + 1;
        }
    }

    /* renamed from: S */
    public final void m32654S(GO0 go0) {
        C7725nE c7725nE;
        GO0 go02;
        boolean m32657W = m32657W(64);
        mo7998b(go0, m32657W);
        int size = this.f53061q0.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            C7662mE c7662mE = (C7662mE) this.f53061q0.get(i);
            boolean[] zArr = c7662mE.f52228S;
            zArr[0] = false;
            zArr[1] = false;
            if (c7662mE instanceof C2040cm) {
                z = true;
            }
        }
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                C7662mE c7662mE2 = (C7662mE) this.f53061q0.get(i2);
                if (c7662mE2 instanceof C2040cm) {
                    C2040cm c2040cm = (C2040cm) c7662mE2;
                    for (int i3 = 0; i3 < c2040cm.f17154r0; i3++) {
                        C7662mE c7662mE3 = c2040cm.f17153q0[i3];
                        if (c2040cm.f22764t0 || c7662mE3.mo7999c()) {
                            int i4 = c2040cm.f22763s0;
                            if (i4 == 0 || i4 == 1) {
                                c7662mE3.f52228S[0] = true;
                            } else if (i4 == 2 || i4 == 3) {
                                c7662mE3.f52228S[1] = true;
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = this.f53059K0;
        hashSet.clear();
        for (int i5 = 0; i5 < size; i5++) {
            C7662mE c7662mE4 = (C7662mE) this.f53061q0.get(i5);
            c7662mE4.getClass();
            boolean z2 = c7662mE4 instanceof C14161z90;
            if (z2 || (c7662mE4 instanceof C9858Wi0)) {
                if (z2) {
                    hashSet.add(c7662mE4);
                } else {
                    c7662mE4.mo7998b(go0, m32657W);
                }
            }
        }
        while (hashSet.size() > 0) {
            int size2 = hashSet.size();
            Iterator it = hashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C14161z90 c14161z90 = (C14161z90) ((C7662mE) it.next());
                for (int i6 = 0; i6 < c14161z90.f17154r0; i6++) {
                    if (hashSet.contains(c14161z90.f17153q0[i6])) {
                        c14161z90.mo7998b(go0, m32657W);
                        hashSet.remove(c14161z90);
                        break;
                    }
                }
            }
            if (size2 == hashSet.size()) {
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((C7662mE) it2.next()).mo7998b(go0, m32657W);
                }
                hashSet.clear();
            }
        }
        if (GO0.f4930q) {
            HashSet hashSet2 = new HashSet();
            for (int i7 = 0; i7 < size; i7++) {
                C7662mE c7662mE5 = (C7662mE) this.f53061q0.get(i7);
                c7662mE5.getClass();
                if (!(c7662mE5 instanceof C14161z90) && !(c7662mE5 instanceof C9858Wi0)) {
                    hashSet2.add(c7662mE5);
                }
            }
            c7725nE = this;
            go02 = go0;
            c7725nE.m32420a(this, go02, hashSet2, this.f52267p0[0] == 2 ? 0 : 1, false);
            Iterator it3 = hashSet2.iterator();
            while (it3.hasNext()) {
                C7662mE c7662mE6 = (C7662mE) it3.next();
                IK1.m3470S(this, go02, c7662mE6);
                c7662mE6.mo7998b(go02, m32657W);
            }
        } else {
            c7725nE = this;
            go02 = go0;
            for (int i8 = 0; i8 < size; i8++) {
                C7662mE c7662mE7 = (C7662mE) c7725nE.f53061q0.get(i8);
                if (c7662mE7 instanceof C7725nE) {
                    int[] iArr = c7662mE7.f52267p0;
                    int i9 = iArr[0];
                    int i10 = iArr[1];
                    if (i9 == 2) {
                        c7662mE7.m32416M(1);
                    }
                    if (i10 == 2) {
                        c7662mE7.m32417N(1);
                    }
                    c7662mE7.mo7998b(go02, m32657W);
                    if (i9 == 2) {
                        c7662mE7.m32416M(i9);
                    }
                    if (i10 == 2) {
                        c7662mE7.m32417N(i10);
                    }
                } else {
                    IK1.m3470S(this, go02, c7662mE7);
                    if (!(c7662mE7 instanceof C14161z90) && !(c7662mE7 instanceof C9858Wi0)) {
                        c7662mE7.mo7998b(go02, m32657W);
                    }
                }
            }
        }
        if (c7725nE.f53070z0 > 0) {
            AbstractC12937rh0.m33917k(this, go02, null, 0);
        }
        if (c7725nE.f53049A0 > 0) {
            AbstractC12937rh0.m33917k(this, go02, null, 1);
        }
    }

    /* renamed from: T */
    public final boolean m32655T(int i, boolean z) {
        boolean z2;
        boolean z3;
        C7470jR c7470jR = this.f53063s0;
        ArrayList arrayList = c7470jR.f49997e;
        C7725nE c7725nE = c7470jR.f49993a;
        boolean z4 = false;
        int m32426j = c7725nE.m32426j(0);
        int[] iArr = c7725nE.f52267p0;
        int m32426j2 = c7725nE.m32426j(1);
        int m32432r = c7725nE.m32432r();
        int m32433s = c7725nE.m32433s();
        if (z && (m32426j == 2 || m32426j2 == 2)) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z3 = z;
                    break;
                }
                Ws2 ws2 = (Ws2) it.next();
                if (ws2.f17227f == i && !ws2.mo4187k()) {
                    z3 = false;
                    break;
                }
            }
            if (i == 0) {
                if (z3 && m32426j == 2) {
                    c7725nE.m32416M(1);
                    c7725nE.m32418O(c7470jR.m31491d(c7725nE, 0));
                    c7725nE.f52242d.f17226e.mo5207d(c7725nE.m32431q());
                }
            } else if (z3 && m32426j2 == 2) {
                c7725nE.m32417N(1);
                c7725nE.m32415L(c7470jR.m31491d(c7725nE, 1));
                c7725nE.f52244e.f17226e.mo5207d(c7725nE.m32427k());
            }
        }
        if (i == 0) {
            int i2 = iArr[0];
            if (i2 == 1 || i2 == 4) {
                int m32431q = c7725nE.m32431q() + m32432r;
                c7725nE.f52242d.f17230i.mo5207d(m32431q);
                c7725nE.f52242d.f17226e.mo5207d(m32431q - m32432r);
                z2 = true;
            }
            z2 = false;
        } else {
            int i3 = iArr[1];
            if (i3 == 1 || i3 == 4) {
                int m32427k = c7725nE.m32427k() + m32433s;
                c7725nE.f52244e.f17230i.mo5207d(m32427k);
                c7725nE.f52244e.f17226e.mo5207d(m32427k - m32433s);
                z2 = true;
            }
            z2 = false;
        }
        c7470jR.m31494g();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Ws2 ws22 = (Ws2) it2.next();
            if (ws22.f17227f == i && (ws22.f17223b != c7725nE || ws22.f17228g)) {
                ws22.mo4185e();
            }
        }
        Iterator it3 = arrayList.iterator();
        while (true) {
            if (!it3.hasNext()) {
                z4 = true;
                break;
            }
            Ws2 ws23 = (Ws2) it3.next();
            if (ws23.f17227f == i && (z2 || ws23.f17223b != c7725nE)) {
                if (!ws23.f17229h.f50846j) {
                    break;
                }
                if (!ws23.f17230i.f50846j) {
                    break;
                }
                if (!(ws23 instanceof C6660gv) && !ws23.f17226e.f50846j) {
                    break;
                }
            }
        }
        c7725nE.m32416M(m32426j);
        c7725nE.m32417N(m32426j2);
        return z4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:262:0x07e7  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x083e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:281:0x084b A[LOOP:14: B:280:0x0849->B:281:0x084b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x08b0  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x08cf  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x08db  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0914  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0915 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0910  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x08d7  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x08bc  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0824  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:602:0x0625  */
    /* JADX WARN: Removed duplicated region for block: B:620:0x0651 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:623:0x0656  */
    /* JADX WARN: Removed duplicated region for block: B:630:0x066c  */
    /* JADX WARN: Type inference failed for: r10v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* renamed from: U */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m32656U() {
        /*
            Method dump skipped, instructions count: 2352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C7725nE.m32656U():void");
    }

    /* renamed from: W */
    public final boolean m32657W(int i) {
        return (this.f53052D0 & i) == i;
    }

    @Override // p000.C7662mE
    /* renamed from: n */
    public final void mo32430n(StringBuilder sb) {
        sb.append(this.f52254j + ":{\n");
        StringBuilder sb2 = new StringBuilder("  actualWidth:");
        sb2.append(this.f52230U);
        sb.append(sb2.toString());
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        sb.append("  actualHeight:" + this.f52231V);
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        Iterator it = this.f53061q0.iterator();
        while (it.hasNext()) {
            ((C7662mE) it.next()).mo32430n(sb);
            sb.append(",\n");
        }
        sb.append("}");
    }
}
