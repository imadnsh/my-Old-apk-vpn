package p000;

/* renamed from: Jb0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9141Jb0 implements InterfaceC9033Hb0 {

    /* renamed from: a */
    public final C0077B9 f7252a;

    /* renamed from: b */
    public final C0142C9 f7253b;

    /* renamed from: c */
    public final C11254hL1 f7254c;

    /* renamed from: d */
    public final C9465Pb0 f7255d;

    /* renamed from: e */
    public final C13893xZ1 f7256e;

    /* renamed from: f */
    public final C7507k0 f7257f;

    public C9141Jb0(C0077B9 c0077b9, C0142C9 c0142c9) {
        C11254hL1 c11254hL1 = AbstractC9195Kb0.f8062a;
        C9465Pb0 c9465Pb0 = new C9465Pb0(AbstractC9195Kb0.f8063b);
        C13893xZ1 c13893xZ1 = new C13893xZ1(24);
        this.f7252a = c0077b9;
        this.f7253b = c0142c9;
        this.f7254c = c11254hL1;
        this.f7255d = c9465Pb0;
        this.f7256e = c13893xZ1;
        this.f7257f = new C7507k0(this, 19);
    }

    /* renamed from: a */
    public final InterfaceC12121mh2 m3834a(C11632jh2 c11632jh2) {
        C11254hL1 c11254hL1 = this.f7254c;
        C1201S c1201s = new C1201S(11, this, c11632jh2);
        synchronized (((C10900f91) c11254hL1.f46234a)) {
            InterfaceC12121mh2 interfaceC12121mh2 = (InterfaceC12121mh2) ((YU0) c11254hL1.f46235b).get(c11632jh2);
            if (interfaceC12121mh2 != null) {
                if (interfaceC12121mh2.mo32018a()) {
                    return interfaceC12121mh2;
                }
            }
            try {
                InterfaceC12121mh2 interfaceC12121mh22 = (InterfaceC12121mh2) c1201s.invoke(new UN1(11, c11254hL1, c11632jh2));
                synchronized (((C10900f91) c11254hL1.f46234a)) {
                    if (((YU0) c11254hL1.f46235b).get(c11632jh2) == null && interfaceC12121mh22.mo32018a()) {
                        ((YU0) c11254hL1.f46235b).put(c11632jh2, interfaceC12121mh22);
                    }
                }
                return interfaceC12121mh22;
            } catch (Exception e) {
                throw new IllegalStateException("Could not load font", e);
            }
        }
    }

    /* renamed from: b */
    public final InterfaceC12121mh2 m3835b(AbstractC9087Ib0 abstractC9087Ib0, C12432oc0 c12432oc0, int i, int i2) {
        C0142C9 c0142c9 = this.f7253b;
        c0142c9.getClass();
        int i3 = c0142c9.f1657a;
        C12432oc0 c12432oc02 = (i3 == 0 || i3 == Integer.MAX_VALUE) ? c12432oc0 : new C12432oc0(C10987fk0.m29587r(c12432oc0.f54099a + i3, 1, 1000));
        this.f7252a.getClass();
        return m3834a(new C11632jh2(abstractC9087Ib0, c12432oc02, i, i2, null));
    }
}
