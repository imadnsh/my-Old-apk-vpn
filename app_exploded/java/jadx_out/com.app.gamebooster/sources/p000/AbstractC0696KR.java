package p000;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.ServiceConfigurationError;

/* renamed from: KR */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0696KR {

    /* renamed from: a */
    public static final C0621JR f7906a;

    /* renamed from: b */
    public static final C0621JR f7907b;

    /* renamed from: c */
    public static final C0621JR f7908c;

    /* renamed from: d */
    public static final C0621JR f7909d;

    /* renamed from: e */
    public static final C0621JR f7910e;

    /* renamed from: f */
    public static final C0621JR f7911f;

    /* renamed from: g */
    public static final C0621JR f7912g;

    /* renamed from: h */
    public static final C0621JR f7913h;

    /* renamed from: i */
    public static final C0621JR f7914i;

    /* renamed from: j */
    public static final C0621JR f7915j;

    /* renamed from: k */
    public static final C14046yV0 f7916k;

    /* renamed from: l */
    public static final U81 f7917l;

    /* renamed from: m */
    public static final V81 f7918m;

    /* renamed from: n */
    public static final G11 f7919n;

    /* renamed from: o */
    public static final HashMap f7920o;

    static {
        Cp2 cp2 = Cp2.f2233d;
        C0621JR c0621jr = new C0621JR(cp2, 0);
        f7906a = c0621jr;
        Dp2 dp2 = Dp2.f2947d;
        C0621JR c0621jr2 = new C0621JR(dp2, 1);
        f7907b = c0621jr2;
        Ep2 ep2 = Ep2.f3748d;
        C0621JR c0621jr3 = new C0621JR(ep2, 2);
        f7908c = c0621jr3;
        C14265zp2 c14265zp2 = C14265zp2.f62049d;
        C0621JR c0621jr4 = new C0621JR(c14265zp2, 3);
        f7909d = c0621jr4;
        Fp2 fp2 = Fp2.f4538d;
        C0621JR c0621jr5 = new C0621JR(fp2, 4);
        f7910e = c0621jr5;
        Bp2 bp2 = Bp2.f1311d;
        C0621JR c0621jr6 = new C0621JR(bp2, 5);
        f7911f = c0621jr6;
        C14103yp2 c14103yp2 = C14103yp2.f61435d;
        C0621JR c0621jr7 = new C0621JR(c14103yp2, 6);
        f7912g = c0621jr7;
        Ap2 ap2 = Ap2.f528d;
        C0621JR c0621jr8 = new C0621JR(ap2, 7);
        f7913h = c0621jr8;
        Gp2 gp2 = Gp2.f5295d;
        C0621JR c0621jr9 = new C0621JR(gp2, 8);
        f7914i = c0621jr9;
        Collections.unmodifiableSet(AbstractC7626li.m32280R0(new C0621JR[]{c0621jr, c0621jr2, c0621jr4, c0621jr6}));
        HashMap hashMap = new HashMap(6);
        hashMap.put(c0621jr2, 0);
        hashMap.put(c0621jr, 0);
        hashMap.put(c0621jr4, 1);
        hashMap.put(c0621jr3, 1);
        hashMap.put(c0621jr5, 2);
        Collections.unmodifiableMap(hashMap);
        f7915j = c0621jr5;
        int i = 19;
        f7916k = new C14046yV0(i);
        f7917l = new U81(i);
        f7918m = new V81(i);
        try {
            Iterator it = Arrays.asList(new G11[0]).iterator();
            f7919n = it.hasNext() ? (G11) it.next() : G11.f4732a;
            HashMap hashMap2 = new HashMap();
            f7920o = hashMap2;
            hashMap2.put(cp2, c0621jr);
            hashMap2.put(dp2, c0621jr2);
            hashMap2.put(ep2, c0621jr3);
            hashMap2.put(c14265zp2, c0621jr4);
            hashMap2.put(fp2, c0621jr5);
            hashMap2.put(bp2, c0621jr6);
            hashMap2.put(c14103yp2, c0621jr7);
            hashMap2.put(ap2, c0621jr8);
            hashMap2.put(gp2, c0621jr9);
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0045  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void m4119a(int r8) {
        /*
            r0 = 16
            if (r8 == r0) goto L7
            java.lang.String r1 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto L9
        L7:
            java.lang.String r1 = "@NotNull method %s.%s must not return null"
        L9:
            r2 = 3
            r3 = 2
            if (r8 == r0) goto Lf
            r4 = r2
            goto L10
        Lf:
            r4 = r3
        L10:
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.lang.String r5 = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities"
            r6 = 1
            r7 = 0
            if (r8 == r6) goto L3a
            if (r8 == r2) goto L3a
            r2 = 5
            if (r8 == r2) goto L3a
            r2 = 7
            if (r8 == r2) goto L3a
            switch(r8) {
                case 9: goto L3a;
                case 10: goto L35;
                case 11: goto L30;
                case 12: goto L35;
                case 13: goto L30;
                case 14: goto L2b;
                case 15: goto L2b;
                case 16: goto L28;
                default: goto L23;
            }
        L23:
            java.lang.String r2 = "what"
            r4[r7] = r2
            goto L3e
        L28:
            r4[r7] = r5
            goto L3e
        L2b:
            java.lang.String r2 = "visibility"
            r4[r7] = r2
            goto L3e
        L30:
            java.lang.String r2 = "second"
            r4[r7] = r2
            goto L3e
        L35:
            java.lang.String r2 = "first"
            r4[r7] = r2
            goto L3e
        L3a:
            java.lang.String r2 = "from"
            r4[r7] = r2
        L3e:
            java.lang.String r2 = "toDescriptorVisibility"
            if (r8 == r0) goto L45
            r4[r6] = r5
            goto L47
        L45:
            r4[r6] = r2
        L47:
            switch(r8) {
                case 2: goto L70;
                case 3: goto L70;
                case 4: goto L6b;
                case 5: goto L6b;
                case 6: goto L66;
                case 7: goto L66;
                case 8: goto L61;
                case 9: goto L61;
                case 10: goto L5c;
                case 11: goto L5c;
                case 12: goto L57;
                case 13: goto L57;
                case 14: goto L52;
                case 15: goto L4f;
                case 16: goto L74;
                default: goto L4a;
            }
        L4a:
            java.lang.String r2 = "isVisible"
            r4[r3] = r2
            goto L74
        L4f:
            r4[r3] = r2
            goto L74
        L52:
            java.lang.String r2 = "isPrivate"
            r4[r3] = r2
            goto L74
        L57:
            java.lang.String r2 = "compare"
            r4[r3] = r2
            goto L74
        L5c:
            java.lang.String r2 = "compareLocal"
            r4[r3] = r2
            goto L74
        L61:
            java.lang.String r2 = "findInvisibleMember"
            r4[r3] = r2
            goto L74
        L66:
            java.lang.String r2 = "inSameFile"
            r4[r3] = r2
            goto L74
        L6b:
            java.lang.String r2 = "isVisibleWithAnyReceiver"
            r4[r3] = r2
            goto L74
        L70:
            java.lang.String r2 = "isVisibleIgnoringReceiver"
            r4[r3] = r2
        L74:
            java.lang.String r1 = java.lang.String.format(r1, r4)
            if (r8 == r0) goto L80
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            r8.<init>(r1)
            goto L85
        L80:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>(r1)
        L85:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC0696KR.m4119a(int):void");
    }

    /* renamed from: b */
    public static Integer m4120b(C0621JR c0621jr, C0621JR c0621jr2) {
        if (c0621jr == null) {
            m4119a(12);
            throw null;
        }
        AbstractC0939O3 abstractC0939O3 = c0621jr.f7134a;
        if (c0621jr2 == null) {
            m4119a(13);
            throw null;
        }
        AbstractC0939O3 abstractC0939O32 = c0621jr2.f7134a;
        Integer mo5113a = abstractC0939O3.mo5113a(abstractC0939O32);
        if (mo5113a != null) {
            return mo5113a;
        }
        Integer mo5113a2 = abstractC0939O32.mo5113a(abstractC0939O3);
        if (mo5113a2 != null) {
            return Integer.valueOf(-mo5113a2.intValue());
        }
        return null;
    }

    /* renamed from: c */
    public static InterfaceC7953qM m4121c(DD1 dd1, InterfaceC7953qM interfaceC7953qM, InterfaceC7602lM interfaceC7602lM) {
        InterfaceC7953qM m4121c;
        if (interfaceC7953qM == null) {
            m4119a(8);
            throw null;
        }
        if (interfaceC7602lM == null) {
            m4119a(9);
            throw null;
        }
        for (InterfaceC7953qM interfaceC7953qM2 = (InterfaceC7953qM) interfaceC7953qM.mo191a(); interfaceC7953qM2 != null && interfaceC7953qM2.getVisibility() != f7911f; interfaceC7953qM2 = (InterfaceC7953qM) AbstractC0420GR.m2607i(interfaceC7953qM2, InterfaceC7953qM.class, true)) {
            if (!interfaceC7953qM2.getVisibility().m3796a(dd1, interfaceC7953qM2, interfaceC7602lM)) {
                return interfaceC7953qM2;
            }
        }
        if (!(interfaceC7953qM instanceof Yf2) || (m4121c = m4121c(dd1, ((Zf2) ((Yf2) interfaceC7953qM)).f19483G, interfaceC7602lM)) == null) {
            return null;
        }
        return m4121c;
    }

    /* renamed from: d */
    public static boolean m4122d(InterfaceC7953qM interfaceC7953qM, InterfaceC7602lM interfaceC7602lM) {
        if (interfaceC7602lM == null) {
            m4119a(7);
            throw null;
        }
        C14046yV0 m2604f = AbstractC0420GR.m2604f(interfaceC7602lM);
        if (m2604f != C14046yV0.f61214y) {
            return m2604f.equals(AbstractC0420GR.m2604f(interfaceC7953qM));
        }
        return false;
    }

    /* renamed from: e */
    public static boolean m4123e(C0621JR c0621jr) {
        if (c0621jr != null) {
            return c0621jr == f7906a || c0621jr == f7907b;
        }
        m4119a(14);
        throw null;
    }

    /* renamed from: f */
    public static C0621JR m4124f(AbstractC0939O3 abstractC0939O3) {
        if (abstractC0939O3 == null) {
            m4119a(15);
            throw null;
        }
        C0621JR c0621jr = (C0621JR) f7920o.get(abstractC0939O3);
        if (c0621jr != null) {
            return c0621jr;
        }
        throw new IllegalArgumentException("Inapplicable visibility: " + abstractC0939O3);
    }
}
