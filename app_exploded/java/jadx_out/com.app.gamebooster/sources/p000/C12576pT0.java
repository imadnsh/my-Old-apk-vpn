package p000;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: pT0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12576pT0 implements InterfaceC9922Xn0 {

    /* renamed from: m */
    public static final /* synthetic */ int f54820m = 0;

    /* renamed from: a */
    public final C9388Nq0 f54821a;

    /* renamed from: b */
    public final InterfaceC9864Wl0 f54822b;

    /* renamed from: c */
    public final InterfaceC12297nm0 f54823c;

    /* renamed from: d */
    public final InterfaceC12306np0 f54824d;

    /* renamed from: e */
    public final C9280Lq0 f54825e;

    /* renamed from: f */
    public final C12811qt1 f54826f;

    /* renamed from: g */
    public final C13980y22 f54827g;

    /* renamed from: h */
    public final C7875pD f54828h;

    /* renamed from: i */
    public final InterfaceC9974Ym0 f54829i;

    /* renamed from: j */
    public final QD0 f54830j;

    /* renamed from: k */
    public final C9550Qq0 f54831k;

    /* renamed from: l */
    public final InterfaceC10503cm0 f54832l;

    /* renamed from: pT0$a */
    public static final class C7892a {
        public /* synthetic */ C7892a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C7892a() {
        }
    }

    static {
        new C7892a(null);
    }

    public C12576pT0(C9388Nq0 c9388Nq0, InterfaceC9864Wl0 interfaceC9864Wl0, InterfaceC12297nm0 interfaceC12297nm0, InterfaceC12306np0 interfaceC12306np0, C9280Lq0 c9280Lq0, C12811qt1 c12811qt1, C13980y22 c13980y22, C7875pD c7875pD, InterfaceC9974Ym0 interfaceC9974Ym0, QD0 qd0, C9550Qq0 c9550Qq0, InterfaceC10503cm0 interfaceC10503cm0) {
        AbstractC10379bz0.m10865q(c9388Nq0, "_identityOperationExecutor");
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "_application");
        AbstractC10379bz0.m10865q(interfaceC12297nm0, "_deviceService");
        AbstractC10379bz0.m10865q(interfaceC12306np0, "_userBackend");
        AbstractC10379bz0.m10865q(c9280Lq0, "_identityModelStore");
        AbstractC10379bz0.m10865q(c12811qt1, "_propertiesModelStore");
        AbstractC10379bz0.m10865q(c13980y22, "_subscriptionsModelStore");
        AbstractC10379bz0.m10865q(c7875pD, "_configModelStore");
        AbstractC10379bz0.m10865q(interfaceC9974Ym0, "_languageContext");
        AbstractC10379bz0.m10865q(qd0, "_jwtTokenStore");
        AbstractC10379bz0.m10865q(c9550Qq0, "_identityVerificationService");
        AbstractC10379bz0.m10865q(interfaceC10503cm0, "_consistencyManager");
        this.f54821a = c9388Nq0;
        this.f54822b = interfaceC9864Wl0;
        this.f54823c = interfaceC12297nm0;
        this.f54824d = interfaceC12306np0;
        this.f54825e = c9280Lq0;
        this.f54826f = c12811qt1;
        this.f54827g = c13980y22;
        this.f54828h = c7875pD;
        this.f54829i = interfaceC9974Ym0;
        this.f54830j = qd0;
        this.f54831k = c9550Qq0;
        this.f54832l = interfaceC10503cm0;
    }

    @Override // p000.InterfaceC9922Xn0
    /* renamed from: a */
    public final Object mo1452a(List list, InterfaceC8489yF interfaceC8489yF) {
        PS0.m5634a("LoginUserOperationExecutor(operation: " + list + ')', null);
        AbstractC9637Sf1 abstractC9637Sf1 = (AbstractC9637Sf1) AbstractC8207tz.m34795Q0(list);
        if (abstractC9637Sf1 instanceof C12412oT0) {
            return m33233d((C12412oT0) abstractC9637Sf1, AbstractC8207tz.m34792N0(list), (AbstractC0017AF) interfaceC8489yF);
        }
        throw new Exception("Unrecognized operation: " + abstractC9637Sf1);
    }

    @Override // p000.InterfaceC9922Xn0
    /* renamed from: b */
    public final List mo1453b() {
        return Uv2.m7483R("login-user");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0556 A[Catch: BackendException -> 0x0046, TryCatch #0 {BackendException -> 0x0046, blocks: (B:13:0x0040, B:16:0x0550, B:18:0x0556, B:19:0x0569, B:27:0x0061, B:29:0x03db, B:31:0x0416, B:32:0x0419, B:34:0x0427, B:35:0x042c, B:36:0x0438, B:38:0x043e, B:39:0x0448, B:41:0x044e, B:46:0x0466, B:48:0x046a, B:49:0x046e, B:51:0x0474, B:53:0x048b, B:55:0x048f, B:58:0x0499, B:66:0x049e, B:67:0x04a2, B:69:0x04a8, B:73:0x04bb, B:78:0x04c0, B:80:0x04da, B:81:0x04e3, B:83:0x04ef, B:86:0x0516, B:88:0x04fb, B:93:0x0521, B:95:0x052a, B:97:0x052e, B:151:0x038c, B:152:0x03b0, B:154:0x03b6, B:156:0x03c4), top: B:8:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0568  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0416 A[Catch: BackendException -> 0x0046, TryCatch #0 {BackendException -> 0x0046, blocks: (B:13:0x0040, B:16:0x0550, B:18:0x0556, B:19:0x0569, B:27:0x0061, B:29:0x03db, B:31:0x0416, B:32:0x0419, B:34:0x0427, B:35:0x042c, B:36:0x0438, B:38:0x043e, B:39:0x0448, B:41:0x044e, B:46:0x0466, B:48:0x046a, B:49:0x046e, B:51:0x0474, B:53:0x048b, B:55:0x048f, B:58:0x0499, B:66:0x049e, B:67:0x04a2, B:69:0x04a8, B:73:0x04bb, B:78:0x04c0, B:80:0x04da, B:81:0x04e3, B:83:0x04ef, B:86:0x0516, B:88:0x04fb, B:93:0x0521, B:95:0x052a, B:97:0x052e, B:151:0x038c, B:152:0x03b0, B:154:0x03b6, B:156:0x03c4), top: B:8:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0427 A[Catch: BackendException -> 0x0046, TryCatch #0 {BackendException -> 0x0046, blocks: (B:13:0x0040, B:16:0x0550, B:18:0x0556, B:19:0x0569, B:27:0x0061, B:29:0x03db, B:31:0x0416, B:32:0x0419, B:34:0x0427, B:35:0x042c, B:36:0x0438, B:38:0x043e, B:39:0x0448, B:41:0x044e, B:46:0x0466, B:48:0x046a, B:49:0x046e, B:51:0x0474, B:53:0x048b, B:55:0x048f, B:58:0x0499, B:66:0x049e, B:67:0x04a2, B:69:0x04a8, B:73:0x04bb, B:78:0x04c0, B:80:0x04da, B:81:0x04e3, B:83:0x04ef, B:86:0x0516, B:88:0x04fb, B:93:0x0521, B:95:0x052a, B:97:0x052e, B:151:0x038c, B:152:0x03b0, B:154:0x03b6, B:156:0x03c4), top: B:8:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x043e A[Catch: BackendException -> 0x0046, TryCatch #0 {BackendException -> 0x0046, blocks: (B:13:0x0040, B:16:0x0550, B:18:0x0556, B:19:0x0569, B:27:0x0061, B:29:0x03db, B:31:0x0416, B:32:0x0419, B:34:0x0427, B:35:0x042c, B:36:0x0438, B:38:0x043e, B:39:0x0448, B:41:0x044e, B:46:0x0466, B:48:0x046a, B:49:0x046e, B:51:0x0474, B:53:0x048b, B:55:0x048f, B:58:0x0499, B:66:0x049e, B:67:0x04a2, B:69:0x04a8, B:73:0x04bb, B:78:0x04c0, B:80:0x04da, B:81:0x04e3, B:83:0x04ef, B:86:0x0516, B:88:0x04fb, B:93:0x0521, B:95:0x052a, B:97:0x052e, B:151:0x038c, B:152:0x03b0, B:154:0x03b6, B:156:0x03c4), top: B:8:0x002a }] */
    /* JADX WARN: Type inference failed for: r13v37, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v39 */
    /* JADX WARN: Type inference failed for: r13v40 */
    /* JADX WARN: Type inference failed for: r13v41, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.util.Map] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m33232c(p000.C12412oT0 r30, java.util.List r31, p000.AbstractC0017AF r32) {
        /*
            Method dump skipped, instructions count: 1475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12576pT0.m33232c(oT0, java.util.List, AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m33233d(p000.C12412oT0 r22, java.util.List r23, p000.AbstractC0017AF r24) {
        /*
            Method dump skipped, instructions count: 456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12576pT0.m33233d(oT0, java.util.List, AF):java.lang.Object");
    }
}
