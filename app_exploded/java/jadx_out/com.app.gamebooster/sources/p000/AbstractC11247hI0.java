package p000;

import com.vungle.ads.internal.protos.Sdk;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: hI0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC11247hI0 {

    /* renamed from: e */
    public static final C12352o41 f46208e = C12352o41.m32910g("<built-ins module>");

    /* renamed from: a */
    public C13161t11 f46209a;

    /* renamed from: b */
    public final C13550vR0 f46210b;

    /* renamed from: c */
    public final C13061sR0 f46211c;

    /* renamed from: d */
    public final C14038yR0 f46212d;

    public AbstractC11247hI0(C14038yR0 c14038yR0) {
        this.f46212d = c14038yR0;
        c14038yR0.m36092a(new C10921fI0(this, 0));
        this.f46210b = new C13550vR0(c14038yR0, new C10921fI0(this, 1));
        this.f46211c = c14038yR0.m36093b(new C1108Qd(this, 1));
    }

    /* renamed from: A */
    public static boolean m29992A(InterfaceC7602lM interfaceC7602lM) {
        if (interfaceC7602lM != null) {
            return AbstractC0420GR.m2607i(interfaceC7602lM, C8596zr.class, false) != null;
        }
        m30002a(9);
        throw null;
    }

    /* renamed from: B */
    public static boolean m29993B(AbstractC13206tI0 abstractC13206tI0, C9630Sc0 c9630Sc0) {
        if (abstractC13206tI0 == null) {
            m30002a(97);
            throw null;
        }
        if (c9630Sc0 != null) {
            return m30000I(abstractC13206tI0.mo362r0(), c9630Sc0);
        }
        m30002a(98);
        throw null;
    }

    /* renamed from: C */
    public static boolean m29994C(AbstractC13206tI0 abstractC13206tI0, C9630Sc0 c9630Sc0) {
        if (c9630Sc0 != null) {
            return m29993B(abstractC13206tI0, c9630Sc0) && !abstractC13206tI0.mo363t0();
        }
        m30002a(Sdk.SDKError.Reason.INVALID_CONFIG_RESPONSE_VALUE);
        throw null;
    }

    /* renamed from: D */
    public static boolean m29995D(InterfaceC9850We0 interfaceC9850We0) {
        if (interfaceC9850We0.mo191a().getAnnotations().mo4981M(FZ1.f4358m)) {
            return true;
        }
        if (!(interfaceC9850We0 instanceof InterfaceC14276zt1)) {
            return false;
        }
        InterfaceC14276zt1 interfaceC14276zt1 = (InterfaceC14276zt1) interfaceC9850We0;
        boolean mo897H = interfaceC14276zt1.mo897H();
        C8801Ct1 getter = interfaceC14276zt1.getGetter();
        C9125It1 setter = interfaceC14276zt1.getSetter();
        if (getter == null || !m29995D(getter)) {
            return false;
        }
        if (mo897H) {
            return setter != null && m29995D(setter);
        }
        return true;
    }

    /* renamed from: E */
    public static boolean m29996E(AbstractC13206tI0 abstractC13206tI0, C9630Sc0 c9630Sc0) {
        if (abstractC13206tI0 == null) {
            m30002a(105);
            throw null;
        }
        if (c9630Sc0 != null) {
            return !abstractC13206tI0.mo363t0() && m29993B(abstractC13206tI0, c9630Sc0);
        }
        m30002a(Sdk.SDKError.Reason.INVALID_REQUEST_BUILDER_ERROR_VALUE);
        throw null;
    }

    /* renamed from: F */
    public static boolean m29997F(AbstractC13206tI0 abstractC13206tI0) {
        if (abstractC13206tI0 == null) {
            m30002a(Sdk.SDKError.Reason.PRIVACY_URL_ERROR_VALUE);
            throw null;
        }
        if (abstractC13206tI0 != null) {
            return m29993B(abstractC13206tI0, FZ1.f4341b) && !Ug2.m7392e(abstractC13206tI0);
        }
        m30002a(Sdk.SDKError.Reason.CONFIG_REFRESH_FAILED_VALUE);
        throw null;
    }

    /* renamed from: G */
    public static boolean m29998G(AbstractC13206tI0 abstractC13206tI0) {
        if (abstractC13206tI0 == null) {
            m30002a(94);
            throw null;
        }
        if (abstractC13206tI0.mo363t0()) {
            return false;
        }
        InterfaceC8602zx mo1043c = abstractC13206tI0.mo362r0().mo1043c();
        if (!(mo1043c instanceof InterfaceC6464dx)) {
            return false;
        }
        InterfaceC6464dx interfaceC6464dx = (InterfaceC6464dx) mo1043c;
        if (interfaceC6464dx != null) {
            return m30005u(interfaceC6464dx) != null;
        }
        m30002a(96);
        throw null;
    }

    /* renamed from: H */
    public static boolean m29999H(AbstractC13206tI0 abstractC13206tI0) {
        return m29996E(abstractC13206tI0, FZ1.f4349f);
    }

    /* renamed from: I */
    public static boolean m30000I(InterfaceC11466ig2 interfaceC11466ig2, C9630Sc0 c9630Sc0) {
        if (interfaceC11466ig2 == null) {
            m30002a(101);
            throw null;
        }
        if (c9630Sc0 != null) {
            InterfaceC8602zx mo1043c = interfaceC11466ig2.mo1043c();
            return (mo1043c instanceof InterfaceC6464dx) && m30003b((InterfaceC6464dx) mo1043c, c9630Sc0);
        }
        m30002a(102);
        throw null;
    }

    /* renamed from: J */
    public static boolean m30001J(InterfaceC8602zx interfaceC8602zx) {
        if (interfaceC8602zx == null) {
            m30002a(10);
            throw null;
        }
        for (InterfaceC8602zx interfaceC8602zx2 = interfaceC8602zx; interfaceC8602zx2 != null; interfaceC8602zx2 = interfaceC8602zx2.mo521f()) {
            if (interfaceC8602zx2 instanceof InterfaceC9753Uj1) {
                return ((AbstractC9807Vj1) ((InterfaceC9753Uj1) interfaceC8602zx2)).f16453f.m6440c(GZ1.f5081k);
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0409 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0058 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0035 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0369  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void m30002a(int r23) {
        /*
            Method dump skipped, instructions count: 2222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC11247hI0.m30002a(int):void");
    }

    /* renamed from: b */
    public static boolean m30003b(InterfaceC6464dx interfaceC6464dx, C9630Sc0 c9630Sc0) {
        if (interfaceC6464dx == null) {
            m30002a(103);
            throw null;
        }
        if (c9630Sc0 != null) {
            return interfaceC6464dx.getName().equals(c9630Sc0.m6762f()) && c9630Sc0.equals(AbstractC0420GR.m2605g(interfaceC6464dx));
        }
        m30002a(104);
        throw null;
    }

    /* renamed from: s */
    public static EnumC9931Xr1 m30004s(InterfaceC8602zx interfaceC8602zx) {
        if (interfaceC8602zx == null) {
            m30002a(77);
            throw null;
        }
        if (FZ1.f4348e0.contains(interfaceC8602zx.getName())) {
            return (EnumC9931Xr1) FZ1.f4352g0.get(AbstractC0420GR.m2605g(interfaceC8602zx));
        }
        return null;
    }

    /* renamed from: u */
    public static EnumC9931Xr1 m30005u(InterfaceC6464dx interfaceC6464dx) {
        if (interfaceC6464dx == null) {
            m30002a(76);
            throw null;
        }
        if (FZ1.f4346d0.contains(interfaceC6464dx.getName())) {
            return (EnumC9931Xr1) FZ1.f4350f0.get(AbstractC0420GR.m2605g(interfaceC6464dx));
        }
        return null;
    }

    /* renamed from: y */
    public static boolean m30006y(AbstractC13206tI0 abstractC13206tI0) {
        if (abstractC13206tI0 != null) {
            return m29993B(abstractC13206tI0, FZ1.f4339a);
        }
        m30002a(139);
        throw null;
    }

    /* renamed from: z */
    public static boolean m30007z(AbstractC13206tI0 abstractC13206tI0) {
        if (abstractC13206tI0 != null) {
            return m29993B(abstractC13206tI0, FZ1.f4351g);
        }
        m30002a(88);
        throw null;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, kotlin.Lazy] */
    /* renamed from: c */
    public final void m30008c() {
        C12352o41 c12352o41 = f46208e;
        AbstractC10379bz0.m10865q(c12352o41, "moduleName");
        C14038yR0 c14038yR0 = this.f46212d;
        C13161t11 c13161t11 = new C13161t11(c12352o41, c14038yR0, this, 48);
        this.f46209a = c13161t11;
        InterfaceC8463xr.f60687a.getClass();
        InterfaceC8463xr interfaceC8463xr = (InterfaceC8463xr) C8394wr.f59993b.getValue();
        C13161t11 c13161t112 = this.f46209a;
        Iterable mo5940m = mo5940m();
        InterfaceC12633po1 mo4628q = mo4628q();
        InterfaceC7654m6 mo5939d = mo5939d();
        C8531yr c8531yr = (C8531yr) interfaceC8463xr;
        c8531yr.getClass();
        AbstractC10379bz0.m10865q(c13161t112, "builtInsModule");
        AbstractC10379bz0.m10865q(mo5940m, "classDescriptorFactories");
        AbstractC10379bz0.m10865q(mo4628q, "platformDependentDeclarationFilter");
        AbstractC10379bz0.m10865q(mo5939d, "additionalClassPartsProvider");
        Set<C9576Rc0> set = GZ1.f5088r;
        C1391V c1391v = new C1391V(1, c8531yr.f61440b, C0121Br.class, "loadResource", "loadResource(Ljava/lang/String;)Ljava/io/InputStream;", 0, 2);
        AbstractC10379bz0.m10865q(set, "packageFqNames");
        ArrayList arrayList = new ArrayList();
        for (C9576Rc0 c9576Rc0 : set) {
            C8263ur.f58678m.getClass();
            InputStream inputStream = (InputStream) c1391v.invoke(C8263ur.m34997a(c9576Rc0));
            C8596zr m10511g = inputStream != null ? AbstractC10216az0.m10511g(c9576Rc0, c14038yR0, c13161t112, inputStream) : null;
            if (m10511g != null) {
                arrayList.add(m10511g);
            }
        }
        C9861Wj1 c9861Wj1 = new C9861Wj1(arrayList);
        C1320Ts c1320Ts = new C1320Ts(c14038yR0, c13161t112);
        C13132sr2 c13132sr2 = new C13132sr2(c9861Wj1, 14);
        C8263ur c8263ur = C8263ur.f58678m;
        C0834MR c0834mr = new C0834MR(c14038yR0, c13161t112, c13132sr2, new C10251bA2(c13161t112, c1320Ts, c8263ur), c9861Wj1, mo5940m, c1320Ts, mo5939d, mo4628q, c8263ur.f9322a, null, new C9701Tk1(c14038yR0), 851968);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((C8596zr) it.next()).m36359I0(c0834mr);
        }
        c13161t11.f57508i = c9861Wj1;
        C13161t11 c13161t113 = this.f46209a;
        c13161t113.getClass();
        c13161t113.f57507h = new C12835r11(AbstractC7626li.m32278P0(new C13161t11[]{c13161t113}));
    }

    /* renamed from: d */
    public InterfaceC7654m6 mo5939d() {
        return C6505eZ.f44218b;
    }

    /* renamed from: e */
    public final KU1 m30009e() {
        KU1 mo2810h = m30015k("Any").mo2810h();
        if (mo2810h != null) {
            return mo2810h;
        }
        m30002a(51);
        throw null;
    }

    /* renamed from: f */
    public final AbstractC13206tI0 m30010f(AbstractC13206tI0 abstractC13206tI0) {
        if (abstractC13206tI0 == null) {
            m30002a(68);
            throw null;
        }
        AbstractC13206tI0 m30011g = m30011g(abstractC13206tI0);
        if (m30011g != null) {
            return m30011g;
        }
        throw new IllegalStateException("not array: " + abstractC13206tI0);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0090 A[RETURN] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.AbstractC13206tI0 m30011g(p000.AbstractC13206tI0 r5) {
        /*
            r4 = this;
            r0 = 0
            if (r5 == 0) goto L92
            boolean r1 = m30007z(r5)
            r2 = 0
            if (r1 == 0) goto L26
            java.util.List r1 = r5.mo360l0()
            int r1 = r1.size()
            r3 = 1
            if (r1 == r3) goto L17
            goto L91
        L17:
            java.util.List r5 = r5.mo360l0()
            java.lang.Object r5 = r5.get(r2)
            Ig2 r5 = (p000.Ig2) r5
            tI0 r5 = r5.mo3231b()
            return r5
        L26:
            lk2 r5 = p000.Ug2.m7394g(r5, r2)
            vR0 r1 = r4.f46210b
            java.lang.Object r1 = r1.invoke()
            gI0 r1 = (p000.C11084gI0) r1
            java.util.HashMap r1 = r1.f45501b
            java.lang.Object r1 = r1.get(r5)
            tI0 r1 = (p000.AbstractC13206tI0) r1
            if (r1 == 0) goto L3d
            return r1
        L3d:
            int r1 = p000.AbstractC0420GR.f4973a
            ig2 r1 = r5.mo362r0()
            zx r1 = r1.mo1043c()
            if (r1 != 0) goto L4b
            r1 = r0
            goto L4f
        L4b:
            s11 r1 = p000.AbstractC0420GR.m2603e(r1)
        L4f:
            if (r1 == 0) goto L91
            ig2 r5 = r5.mo362r0()
            zx r5 = r5.mo1043c()
            if (r5 != 0) goto L5d
        L5b:
            r5 = r0
            goto L8e
        L5d:
            java.util.Set r2 = p000.AbstractC11478ik2.f47292a
            o41 r2 = r5.getName()
            java.lang.String r3 = "name"
            p000.AbstractC10379bz0.m10865q(r2, r3)
            java.util.LinkedHashSet r3 = p000.AbstractC11478ik2.f47295d
            boolean r2 = r3.contains(r2)
            if (r2 != 0) goto L71
            goto L5b
        L71:
            kx r5 = p000.AbstractC0557IR.m3545f(r5)
            if (r5 != 0) goto L78
            goto L5b
        L78:
            java.util.HashMap r2 = p000.AbstractC11478ik2.f47293b
            java.lang.Object r5 = r2.get(r5)
            kx r5 = (p000.C7576kx) r5
            if (r5 != 0) goto L83
            goto L5b
        L83:
            dx r5 = p000.AbstractC12776qh2.m33614H(r1, r5)
            if (r5 != 0) goto L8a
            goto L5b
        L8a:
            KU1 r5 = r5.mo2810h()
        L8e:
            if (r5 == 0) goto L91
            return r5
        L91:
            return r0
        L92:
            r5 = 70
            m30002a(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC11247hI0.m30011g(tI0):tI0");
    }

    /* renamed from: h */
    public final KU1 m30012h(AbstractC11967lk2 abstractC11967lk2) {
        Rl2 rl2 = Rl2.f13333c;
        if (abstractC11967lk2 != null) {
            return m30013i(rl2, abstractC11967lk2, W81.f16751c);
        }
        m30002a(83);
        throw null;
    }

    /* renamed from: i */
    public final KU1 m30013i(Rl2 rl2, AbstractC13206tI0 abstractC13206tI0, InterfaceC1368Ud interfaceC1368Ud) {
        if (abstractC13206tI0 != null) {
            return AbstractC11621je0.m31655P(AbstractC13019s81.m34105k0(interfaceC1368Ud), m30015k("Array"), Collections.singletonList(new IZ1(abstractC13206tI0, rl2)));
        }
        m30002a(79);
        throw null;
    }

    /* renamed from: j */
    public final InterfaceC6464dx m30014j(C9576Rc0 c9576Rc0) {
        if (c9576Rc0 == null) {
            m30002a(12);
            throw null;
        }
        C13161t11 m30016l = m30016l();
        T81 t81 = T81.f14491a;
        InterfaceC6464dx m36020X = AbstractC14007yB2.m36020X(m30016l, c9576Rc0);
        if (m36020X != null) {
            return m36020X;
        }
        m30002a(13);
        throw null;
    }

    /* renamed from: k */
    public final InterfaceC6464dx m30015k(String str) {
        if (str != null) {
            return (InterfaceC6464dx) this.f46211c.invoke(C12352o41.m32908e(str));
        }
        m30002a(14);
        throw null;
    }

    /* renamed from: l */
    public final C13161t11 m30016l() {
        this.f46209a.getClass();
        C13161t11 c13161t11 = this.f46209a;
        if (c13161t11 != null) {
            return c13161t11;
        }
        m30002a(7);
        throw null;
    }

    /* renamed from: m */
    public Iterable mo5940m() {
        List singletonList = Collections.singletonList(new C8199tr(this.f46212d, m30016l()));
        if (singletonList != null) {
            return singletonList;
        }
        m30002a(5);
        throw null;
    }

    /* renamed from: n */
    public final KU1 m30017n() {
        KU1 m30019p = m30019p();
        if (m30019p != null) {
            return m30019p;
        }
        m30002a(53);
        throw null;
    }

    /* renamed from: o */
    public final KU1 m30018o() {
        KU1 mo2810h = m30015k("Nothing").mo2810h();
        if (mo2810h != null) {
            return mo2810h;
        }
        m30002a(49);
        throw null;
    }

    /* renamed from: p */
    public final KU1 m30019p() {
        KU1 mo365w0 = m30009e().mo365w0(true);
        if (mo365w0 != null) {
            return mo365w0;
        }
        m30002a(52);
        throw null;
    }

    /* renamed from: q */
    public InterfaceC12633po1 mo4628q() {
        return X81.f17443i;
    }

    /* renamed from: r */
    public final KU1 m30020r(EnumC9931Xr1 enumC9931Xr1) {
        if (enumC9931Xr1 == null) {
            m30002a(73);
            throw null;
        }
        KU1 ku1 = (KU1) ((C11084gI0) this.f46210b.invoke()).f45500a.get(enumC9931Xr1);
        if (ku1 != null) {
            return ku1;
        }
        m30002a(74);
        throw null;
    }

    /* renamed from: t */
    public final KU1 m30021t(EnumC9931Xr1 enumC9931Xr1) {
        if (enumC9931Xr1 == null) {
            m30002a(54);
            throw null;
        }
        KU1 mo2810h = m30015k(enumC9931Xr1.f18034a.m32911b()).mo2810h();
        if (mo2810h != null) {
            return mo2810h;
        }
        m30002a(55);
        throw null;
    }

    /* renamed from: v */
    public final KU1 m30022v() {
        KU1 mo2810h = m30015k("String").mo2810h();
        if (mo2810h != null) {
            return mo2810h;
        }
        m30002a(66);
        throw null;
    }

    /* renamed from: w */
    public final InterfaceC6464dx m30023w(int i) {
        return m30014j(GZ1.f5076f.m6438a(C12352o41.m32908e(C10972ff0.f45096c.f45728b + i)));
    }

    /* renamed from: x */
    public final KU1 m30024x() {
        KU1 mo2810h = m30015k("Unit").mo2810h();
        if (mo2810h != null) {
            return mo2810h;
        }
        m30002a(65);
        throw null;
    }
}
