package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class Ws2 implements InterfaceC6628gR {

    /* renamed from: a */
    public int f17222a;

    /* renamed from: b */
    public C7662mE f17223b;

    /* renamed from: c */
    public C12395oK1 f17224c;

    /* renamed from: d */
    public int f17225d;

    /* renamed from: e */
    public final C0965OT f17226e = new C0965OT(this);

    /* renamed from: f */
    public int f17227f = 0;

    /* renamed from: g */
    public boolean f17228g = false;

    /* renamed from: h */
    public final C7534kR f17229h = new C7534kR(this);

    /* renamed from: i */
    public final C7534kR f17230i = new C7534kR(this);

    /* renamed from: j */
    public int f17231j = 1;

    public Ws2(C7662mE c7662mE) {
        this.f17223b = c7662mE;
    }

    /* renamed from: b */
    public static void m8020b(C7534kR c7534kR, C7534kR c7534kR2, int i) {
        c7534kR.f50848l.add(c7534kR2);
        c7534kR.f50842f = i;
        c7534kR2.f50847k.add(c7534kR);
    }

    /* renamed from: h */
    public static C7534kR m8021h(C1150RD c1150rd) {
        C1150RD c1150rd2 = c1150rd.f12952f;
        if (c1150rd2 == null) {
            return null;
        }
        C7662mE c7662mE = c1150rd2.f12950d;
        int m4582A = AbstractC0804Lz.m4582A(c1150rd2.f12951e);
        if (m4582A == 1) {
            return c7662mE.f52242d.f17229h;
        }
        if (m4582A == 2) {
            return c7662mE.f52244e.f17229h;
        }
        if (m4582A == 3) {
            return c7662mE.f52242d.f17230i;
        }
        if (m4582A == 4) {
            return c7662mE.f52244e.f17230i;
        }
        if (m4582A != 5) {
            return null;
        }
        return c7662mE.f52244e.f8192k;
    }

    /* renamed from: i */
    public static C7534kR m8022i(C1150RD c1150rd, int i) {
        C1150RD c1150rd2 = c1150rd.f12952f;
        if (c1150rd2 == null) {
            return null;
        }
        C7662mE c7662mE = c1150rd2.f12950d;
        Ws2 ws2 = i == 0 ? c7662mE.f52242d : c7662mE.f52244e;
        int m4582A = AbstractC0804Lz.m4582A(c1150rd2.f12951e);
        if (m4582A == 1 || m4582A == 2) {
            return ws2.f17229h;
        }
        if (m4582A == 3 || m4582A == 4) {
            return ws2.f17230i;
        }
        return null;
    }

    /* renamed from: c */
    public final void m8023c(C7534kR c7534kR, C7534kR c7534kR2, int i, C0965OT c0965ot) {
        c7534kR.f50848l.add(c7534kR2);
        c7534kR.f50848l.add(this.f17226e);
        c7534kR.f50844h = i;
        c7534kR.f50845i = c0965ot;
        c7534kR2.f50847k.add(c7534kR);
        c0965ot.f50847k.add(c7534kR);
    }

    /* renamed from: d */
    public abstract void mo4184d();

    /* renamed from: e */
    public abstract void mo4185e();

    /* renamed from: f */
    public abstract void mo4186f();

    /* renamed from: g */
    public final int m8024g(int i, int i2) {
        if (i2 == 0) {
            C7662mE c7662mE = this.f17223b;
            int i3 = c7662mE.f52273v;
            int max = Math.max(c7662mE.f52272u, i);
            if (i3 > 0) {
                max = Math.min(i3, i);
            }
            if (max != i) {
                return max;
            }
        } else {
            C7662mE c7662mE2 = this.f17223b;
            int i4 = c7662mE2.f52276y;
            int max2 = Math.max(c7662mE2.f52275x, i);
            if (i4 > 0) {
                max2 = Math.min(i4, i);
            }
            if (max2 != i) {
                return max2;
            }
        }
        return i;
    }

    /* renamed from: j */
    public long mo8025j() {
        if (this.f17226e.f50846j) {
            return r0.f50843g;
        }
        return 0L;
    }

    /* renamed from: k */
    public abstract boolean mo4187k();

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
    
        if (r9.f17222a == 3) goto L50;
     */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m8026l(p000.C1150RD r12, p000.C1150RD r13, int r14) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Ws2.m8026l(RD, RD, int):void");
    }
}
