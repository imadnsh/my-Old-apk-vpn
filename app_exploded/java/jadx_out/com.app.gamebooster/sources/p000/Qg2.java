package p000;

import com.ironsource.C5126m4;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Qg2 {

    /* renamed from: b */
    public static final Qg2 f12593b = new Qg2(Og2.f11047a);

    /* renamed from: a */
    public final Og2 f12594a;

    public Qg2(Og2 og2) {
        this.f12594a = og2;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00fc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x003b A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0021 A[FALL_THROUGH] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void m6072a(int r13) {
        /*
            Method dump skipped, instructions count: 660
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Qg2.m6072a(int):void");
    }

    /* renamed from: b */
    public static Rl2 m6073b(Rl2 rl2, Rl2 rl22) {
        if (rl2 == null) {
            m6072a(38);
            throw null;
        }
        if (rl22 == null) {
            m6072a(39);
            throw null;
        }
        Rl2 rl23 = Rl2.f13333c;
        if (rl2 == rl23) {
            if (rl22 != null) {
                return rl22;
            }
            m6072a(40);
            throw null;
        }
        if (rl22 == rl23) {
            if (rl2 != null) {
                return rl2;
            }
            m6072a(41);
            throw null;
        }
        if (rl2 == rl22) {
            if (rl22 != null) {
                return rl22;
            }
            m6072a(42);
            throw null;
        }
        throw new AssertionError("Variance conflict: type parameter variance '" + rl2 + "' and projection kind '" + rl22 + "' cannot be combined");
    }

    /* renamed from: c */
    public static int m6074c(Rl2 rl2, Rl2 rl22) {
        Rl2 rl23 = Rl2.f13334d;
        if (rl2 == rl23 && rl22 == Rl2.f13335e) {
            return 3;
        }
        return (rl2 == Rl2.f13335e && rl22 == rl23) ? 2 : 1;
    }

    /* renamed from: d */
    public static Qg2 m6075d(AbstractC13206tI0 abstractC13206tI0) {
        if (abstractC13206tI0 == null) {
            m6072a(6);
            throw null;
        }
        return new Qg2(AbstractC11792kg2.f51061b.m36206f(abstractC13206tI0.mo362r0(), abstractC13206tI0.mo360l0()));
    }

    /* renamed from: e */
    public static Qg2 m6076e(Og2 og2, Og2 og22) {
        if (og2 == null) {
            m6072a(3);
            throw null;
        }
        if (og22 == null) {
            m6072a(4);
            throw null;
        }
        if (og2.mo2027e()) {
            og2 = og22;
        } else if (!og22.mo2027e()) {
            og2 = new C6631gU(og2, og22);
        }
        return new Qg2(og2);
    }

    /* renamed from: h */
    public static String m6077h(Object obj) {
        try {
            return obj.toString();
        } catch (Throwable th) {
            if (AbstractC6490eM.m29055Y(th)) {
                throw th;
            }
            return "[Exception while computing toString(): " + th + C5126m4.j.f36039e;
        }
    }

    /* renamed from: f */
    public final Og2 m6078f() {
        Og2 og2 = this.f12594a;
        if (og2 != null) {
            return og2;
        }
        m6072a(8);
        throw null;
    }

    /* renamed from: g */
    public final AbstractC13206tI0 m6079g(AbstractC13206tI0 abstractC13206tI0, Rl2 rl2) {
        if (abstractC13206tI0 == null) {
            m6072a(9);
            throw null;
        }
        if (this.f12594a.mo2027e()) {
            return abstractC13206tI0;
        }
        try {
            AbstractC13206tI0 mo3231b = m6081j(new IZ1(abstractC13206tI0, rl2), null, 0).mo3231b();
            if (mo3231b != null) {
                return mo3231b;
            }
            m6072a(12);
            throw null;
        } catch (Pg2 e) {
            return X10.m8101c(W10.f16659k, e.getMessage());
        }
    }

    /* renamed from: i */
    public final AbstractC13206tI0 m6080i(AbstractC13206tI0 abstractC13206tI0, Rl2 rl2) {
        if (abstractC13206tI0 == null) {
            m6072a(14);
            throw null;
        }
        if (rl2 == null) {
            m6072a(15);
            throw null;
        }
        Ig2 iz1 = new IZ1(m6078f().mo2028f(abstractC13206tI0, rl2), rl2);
        Og2 og2 = this.f12594a;
        if (!og2.mo2027e()) {
            try {
                iz1 = m6081j(iz1, null, 0);
            } catch (Pg2 unused) {
                iz1 = null;
            }
        }
        if (og2.mo2023a() || og2.mo2024b()) {
            boolean mo2024b = og2.mo2024b();
            if (iz1 != null) {
                if (!iz1.mo3232c()) {
                    AbstractC13206tI0 mo3231b = iz1.mo3231b();
                    AbstractC10379bz0.m10864p(mo3231b, "getType(...)");
                    if (Ug2.m7390c(mo3231b, C0506Hd.f5894j, null)) {
                        Rl2 mo3230a = iz1.mo3230a();
                        AbstractC10379bz0.m10864p(mo3230a, "getProjectionKind(...)");
                        if (mo3230a == Rl2.f13335e) {
                            iz1 = new IZ1((AbstractC13206tI0) C90.m1093j(mo3231b).f2142b, mo3230a);
                        } else if (mo2024b) {
                            iz1 = new IZ1((AbstractC13206tI0) C90.m1093j(mo3231b).f2141a, mo3230a);
                        } else {
                            C0124Bu c0124Bu = new C0124Bu();
                            Qg2 qg2 = new Qg2(c0124Bu);
                            if (!c0124Bu.mo2027e()) {
                                try {
                                    iz1 = qg2.m6081j(iz1, null, 0);
                                } catch (Pg2 unused2) {
                                }
                            }
                        }
                    }
                }
            }
            iz1 = null;
        }
        if (iz1 == null) {
            return null;
        }
        return iz1.mo3231b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x0290, code lost:
    
        if (r1 != 2) goto L138;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.Ig2 m6081j(p000.Ig2 r17, p000.Eg2 r18, int r19) {
        /*
            Method dump skipped, instructions count: 793
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Qg2.m6081j(Ig2, Eg2, int):Ig2");
    }
}
