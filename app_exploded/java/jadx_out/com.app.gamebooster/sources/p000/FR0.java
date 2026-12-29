package p000;

import java.util.ArrayList;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class FR0 {

    /* renamed from: a */
    public final int f4237a;

    /* renamed from: b */
    public final int f4238b;

    /* renamed from: c */
    public final long f4239c;

    /* renamed from: d */
    public final Function2 f4240d;

    /* renamed from: e */
    public final C11537j41 f4241e;

    /* renamed from: f */
    public final ArrayList f4242f;

    /* renamed from: g */
    public final C11537j41 f4243g;

    /* renamed from: h */
    public final C7496jr f4244h;

    /* renamed from: FR0$a */
    public static final class C0357a extends P32 implements Function2 {

        /* renamed from: f */
        public int f4245f;

        /* renamed from: g */
        public /* synthetic */ Object f4246g;

        public C0357a(InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            C0357a c0357a = FR0.this.new C0357a(interfaceC8489yF);
            c0357a.f4246g = obj;
            return c0357a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C0357a) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:17:0x0015
            	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1179)
            	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
            	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
            */
        /* JADX WARN: Removed duplicated region for block: B:11:0x0036  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0052 -> B:8:0x0015). Please report as a decompilation issue!!! */
        @Override // p000.AbstractC7556km
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                TG r0 = p000.EnumC1281TG.f14601a
                int r1 = r8.f4245f
                FR0 r2 = p000.FR0.this
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L29
                if (r1 == r4) goto L21
                if (r1 != r3) goto L19
                java.lang.Object r1 = r8.f4246g
                SG r1 = (p000.InterfaceC1218SG) r1
                p000.AbstractC13426uh0.m34954S(r9)     // Catch: java.lang.Exception -> L15 java.util.concurrent.CancellationException -> L17
            L15:
                r9 = r1
                goto L30
            L17:
                r9 = move-exception
                goto L55
            L19:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L21:
                java.lang.Object r1 = r8.f4246g
                SG r1 = (p000.InterfaceC1218SG) r1
                p000.AbstractC13426uh0.m34954S(r9)
                goto L4a
            L29:
                p000.AbstractC13426uh0.m34954S(r9)
                java.lang.Object r9 = r8.f4246g
                SG r9 = (p000.InterfaceC1218SG) r9
            L30:
                boolean r1 = p000.AbstractC1676ZI.m8906F(r9)
                if (r1 == 0) goto L56
                long r5 = r2.f4239c
                ER0 r1 = new ER0
                r7 = 0
                r1.<init>(r2, r7)
                r8.f4246g = r9
                r8.f4245f = r4
                java.lang.Object r1 = p000.C90.m1100m0(r5, r1, r8)
                if (r1 != r0) goto L49
                goto L54
            L49:
                r1 = r9
            L4a:
                r8.f4246g = r1     // Catch: java.lang.Exception -> L15 java.util.concurrent.CancellationException -> L17
                r8.f4245f = r3     // Catch: java.lang.Exception -> L15 java.util.concurrent.CancellationException -> L17
                java.lang.Object r9 = r2.m2282a(r8)     // Catch: java.lang.Exception -> L15 java.util.concurrent.CancellationException -> L17
                if (r9 != r0) goto L15
            L54:
                return r0
            L55:
                throw r9
            L56:
                Ti2 r9 = p000.Ti2.f14964a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: p000.FR0.C0357a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public FR0(InterfaceC1218SG interfaceC1218SG, int i, int i2, long j, Function2 function2) {
        AbstractC10379bz0.m10865q(interfaceC1218SG, "scope");
        AbstractC10379bz0.m10865q(function2, "onExport");
        this.f4237a = i;
        this.f4238b = i2;
        this.f4239c = j;
        this.f4240d = function2;
        this.f4241e = new C11537j41();
        this.f4242f = new ArrayList();
        this.f4243g = new C11537j41();
        this.f4244h = AbstractC13426uh0.m34960a(-1, 6, null);
        AbstractC13263th0.m34687G(interfaceC1218SG, null, null, new C0357a(null), 3);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(5:5|6|(1:(3:(1:(6:11|12|13|14|15|16)(2:22|23))(11:24|25|26|27|28|29|(1:31)(2:38|39)|32|(3:34|(2:37|14)|36)|15|16)|20|21)(1:49))(3:53|(1:55)|36)|50|51))|56|6|(0)(0)|50|51|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b0, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b1, code lost:
    
        r0 = r10;
        r10 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x007b, code lost:
    
        if (r2.m31419e(r0) != r1) goto L58;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v14, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r2v6, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r4v6, types: [kotlinx.coroutines.sync.Mutex] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m2282a(p000.AbstractC0017AF r10) {
        /*
            Method dump skipped, instructions count: 199
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.FR0.m2282a(AF):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0059 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005d A[Catch: all -> 0x0075, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0075, blocks: (B:12:0x004d, B:18:0x005d), top: B:11:0x004d }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m2283b(p000.D00 r8, p000.AbstractC0017AF r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof p000.HR0
            if (r0 == 0) goto L13
            r0 = r9
            HR0 r0 = (p000.HR0) r0
            int r1 = r0.f5776k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5776k = r1
            goto L18
        L13:
            HR0 r0 = new HR0
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f5774i
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f5776k
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            j41 r8 = r0.f5773h
            java.lang.Object r1 = r0.f5772g
            FR0 r0 = r0.f5771f
            p000.AbstractC13426uh0.m34954S(r9)
            r9 = r8
            r8 = r1
            goto L4c
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L37:
            p000.AbstractC13426uh0.m34954S(r9)
            r0.f5771f = r7
            r0.f5772g = r8
            j41 r9 = r7.f4241e
            r0.f5773h = r9
            r0.f5776k = r3
            java.lang.Object r0 = r9.m31419e(r0)
            if (r0 != r1) goto L4b
            return r1
        L4b:
            r0 = r7
        L4c:
            r1 = 0
            java.util.ArrayList r2 = r0.f4242f     // Catch: java.lang.Throwable -> L75
            int r4 = r2.size()     // Catch: java.lang.Throwable -> L75
            int r5 = r0.f4237a     // Catch: java.lang.Throwable -> L75
            Ti2 r6 = p000.Ti2.f14964a
            if (r4 < r5) goto L5d
            r9.m31421g(r1)
            return r6
        L5d:
            r2.add(r8)     // Catch: java.lang.Throwable -> L75
            int r8 = r2.size()     // Catch: java.lang.Throwable -> L75
            int r2 = r0.f4238b     // Catch: java.lang.Throwable -> L75
            if (r8 < r2) goto L69
            goto L6a
        L69:
            r3 = 0
        L6a:
            r9.m31421g(r1)
            if (r3 == 0) goto L74
            jr r8 = r0.f4244h
            r8.mo30060l(r6)
        L74:
            return r6
        L75:
            r8 = move-exception
            r9.m31421g(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.FR0.m2283b(D00, AF):java.lang.Object");
    }
}
