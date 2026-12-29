package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class QX1 {

    /* renamed from: a */
    public static final long f12523a = AbstractC14007yB2.m36001E(14);

    /* renamed from: b */
    public static final long f12524b = AbstractC14007yB2.m36001E(0);

    /* renamed from: c */
    public static final long f12525c = C8604zz.f62153f;

    /* renamed from: d */
    public static final D82 f12526d;

    static {
        long j = C8604zz.f62149b;
        f12526d = j != 16 ? new C1263Sz(j) : C82.f1656a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x00b6, code lost:
    
        if (r15.equals(r24.f11639i) != false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x00c5, code lost:
    
        if (r39.equals(r24.f11640j) == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x00d4, code lost:
    
        if (r40.equals(r24.f11641k) == false) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0143  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final p000.PX1 m6058a(p000.PX1 r24, long r25, p000.AbstractC1191Rq r27, float r28, long r29, p000.C12432oc0 r31, p000.C11289hc0 r32, p000.C11452ic0 r33, p000.AbstractC9087Ib0 r34, java.lang.String r35, long r36, p000.C1377Um r38, p000.E82 r39, p000.JQ0 r40, long r41, p000.C13506v72 r43, p000.C13064sS1 r44, p000.C9547Qo1 r45, p000.AbstractC0626JW r46) {
        /*
            Method dump skipped, instructions count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.QX1.m6058a(PX1, long, Rq, float, long, oc0, hc0, ic0, Ib0, java.lang.String, long, Um, E82, JQ0, long, v72, sS1, Qo1, JW):PX1");
    }

    /* renamed from: b */
    public static final Object m6059b(float f, Object obj, Object obj2) {
        return ((double) f) < 0.5d ? obj : obj2;
    }

    /* renamed from: c */
    public static final long m6060c(long j, long j2, float f) {
        N92[] n92Arr = M92.f9202b;
        long j3 = j & 1095216660480L;
        if (j3 != 0) {
            long j4 = 1095216660480L & j2;
            if (j4 != 0) {
                if (j3 == 0 || j4 == 0) {
                    AbstractC13471uw0.m35010a("Cannot perform operation for Unspecified type.");
                }
                if (!N92.m4900a(M92.m4648b(j), M92.m4648b(j2))) {
                    AbstractC13471uw0.m35010a("Cannot perform operation for " + ((Object) N92.m4901b(M92.m4648b(j))) + " and " + ((Object) N92.m4901b(M92.m4648b(j2))));
                }
                return AbstractC14007yB2.m36013Q(AbstractC6490eM.m29056a0(M92.m4649c(j), M92.m4649c(j2), f), j3);
            }
        }
        return ((M92) m6059b(f, new M92(j), new M92(j2))).f9204a;
    }
}
