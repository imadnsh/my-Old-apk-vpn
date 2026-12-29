package p000;

import androidx.media3.common.C1848C;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.apache.commons.p027io.IOUtils;

/* renamed from: oS0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12410oS0 implements InterfaceC11648jn0 {

    /* renamed from: m */
    public static final /* synthetic */ int f53999m = 0;

    /* renamed from: a */
    public final InterfaceC11974ln0 f54000a;

    /* renamed from: b */
    public final InterfaceC11159gn0 f54001b;

    /* renamed from: c */
    public final C10288bS0 f54002c;

    /* renamed from: d */
    public final ZR0 f54003d;

    /* renamed from: e */
    public final InterfaceC1218SG f54004e;

    /* renamed from: f */
    public final J40 f54005f;

    /* renamed from: g */
    public final C13497v42 f54006g;

    /* renamed from: h */
    public final C13497v42 f54007h;

    /* renamed from: i */
    public final C11537j41 f54008i;

    /* renamed from: j */
    public Map f54009j;

    /* renamed from: k */
    public final C1079QA f54010k;

    /* renamed from: l */
    public final FR0 f54011l;

    /* renamed from: oS0$a */
    public static final class C7807a {
        public /* synthetic */ C7807a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C7807a() {
        }
    }

    /* renamed from: oS0$b */
    public /* synthetic */ class C7808b extends C10319bf0 implements Function2 {
        public C7808b(Object obj) {
            super(2, 0, C12410oS0.class, obj, "exportBatch", "exportBatch(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return C12410oS0.m32995c((C12410oS0) this.receiver, (List) obj, (InterfaceC8489yF) obj2);
        }
    }

    /* renamed from: oS0$c */
    public static final class C7809c extends EI0 implements InterfaceC13254te0 {
        public C7809c() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final Object invoke() {
            TR0 tr0 = TR0.f14705a;
            KS0 ks0 = (KS0) C12410oS0.this.f54000a;
            String str = ks0.f7948y;
            String str2 = (String) ks0.f7941r.getValue();
            if (str2 == null) {
                str2 = "";
            }
            tr0.getClass();
            AbstractC10379bz0.m10865q(str, "apiBaseUrl");
            return AbstractC8323vk.m35212w(AbstractC13814x12.m35630p1(str, IOUtils.DIR_SEPARATOR_UNIX), "/sdk/log?app_id=", str2);
        }
    }

    /* renamed from: oS0$d */
    public static final class C7810d extends EI0 implements InterfaceC13254te0 {
        public C7810d() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final Object invoke() {
            StringBuilder sb = new StringBuilder("onesignal/");
            C12410oS0 c12410oS0 = C12410oS0.this;
            sb.append(((KS0) c12410oS0.f54000a).f7930g);
            sb.append(IOUtils.DIR_SEPARATOR_UNIX);
            sb.append(((KS0) c12410oS0.f54000a).f7931h);
            return AbstractC0804Lz.m4599p("SDK-Version", sb.toString());
        }
    }

    static {
        new C7807a(null);
    }

    public C12410oS0(InterfaceC11974ln0 interfaceC11974ln0, InterfaceC11159gn0 interfaceC11159gn0, C10288bS0 c10288bS0, ZR0 zr0, InterfaceC1218SG interfaceC1218SG, J40 j40) {
        AbstractC10379bz0.m10865q(interfaceC11974ln0, "platformProvider");
        AbstractC10379bz0.m10865q(interfaceC11159gn0, "httpSender");
        AbstractC10379bz0.m10865q(c10288bS0, "topLevelFields");
        AbstractC10379bz0.m10865q(zr0, "perEventFields");
        AbstractC10379bz0.m10865q(interfaceC1218SG, "scope");
        AbstractC10379bz0.m10865q(j40, "retrier");
        this.f54000a = interfaceC11974ln0;
        this.f54001b = interfaceC11159gn0;
        this.f54002c = c10288bS0;
        this.f54003d = zr0;
        this.f54004e = interfaceC1218SG;
        this.f54005f = j40;
        this.f54006g = AbstractC13019s81.m34078U(new C7809c());
        this.f54007h = AbstractC13019s81.m34078U(new C7810d());
        this.f54008i = new C11537j41();
        this.f54010k = C90.m1075a();
        this.f54011l = new FR0(interfaceC1218SG, 100, 100, 1000L, new C7808b(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Enum m32994b(p000.C12410oS0 r6, byte[] r7, p000.AbstractC0017AF r8) {
        /*
            r6.getClass()
            boolean r0 = r8 instanceof p000.C12574pS0
            if (r0 == 0) goto L16
            r0 = r8
            pS0 r0 = (p000.C12574pS0) r0
            int r1 = r0.f54817h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f54817h = r1
            goto L1b
        L16:
            pS0 r0 = new pS0
            r0.<init>(r6, r8)
        L1b:
            java.lang.Object r8 = r0.f54815f
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f54817h
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            p000.AbstractC13426uh0.m34954S(r8)     // Catch: java.lang.Exception -> L71 java.util.concurrent.CancellationException -> L74
            goto L66
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            p000.AbstractC13426uh0.m34954S(r8)
            gn0 r8 = r6.f54001b     // Catch: java.lang.Exception -> L71 java.util.concurrent.CancellationException -> L74
            dS0 r2 = new dS0     // Catch: java.lang.Exception -> L71 java.util.concurrent.CancellationException -> L74
            v42 r4 = r6.f54006g     // Catch: java.lang.Exception -> L71 java.util.concurrent.CancellationException -> L74
            java.lang.Object r4 = r4.getValue()     // Catch: java.lang.Exception -> L71 java.util.concurrent.CancellationException -> L74
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Exception -> L71 java.util.concurrent.CancellationException -> L74
            v42 r6 = r6.f54007h     // Catch: java.lang.Exception -> L71 java.util.concurrent.CancellationException -> L74
            java.lang.Object r6 = r6.getValue()     // Catch: java.lang.Exception -> L71 java.util.concurrent.CancellationException -> L74
            java.util.Map r6 = (java.util.Map) r6     // Catch: java.lang.Exception -> L71 java.util.concurrent.CancellationException -> L74
            java.lang.String r5 = "application/x-protobuf"
            r2.<init>(r4, r6, r5, r7)     // Catch: java.lang.Exception -> L71 java.util.concurrent.CancellationException -> L74
            r0.f54817h = r3     // Catch: java.lang.Exception -> L71 java.util.concurrent.CancellationException -> L74
            Ye1 r8 = (p000.C9959Ye1) r8     // Catch: java.lang.Exception -> L71 java.util.concurrent.CancellationException -> L74
            r8.getClass()     // Catch: java.lang.Exception -> L71 java.util.concurrent.CancellationException -> L74
            AP r6 = p000.AbstractC0624JU.f7176a     // Catch: java.lang.Exception -> L71 java.util.concurrent.CancellationException -> L74
            IO r6 = p000.ExecutorC0554IO.f6345b     // Catch: java.lang.Exception -> L71 java.util.concurrent.CancellationException -> L74
            Ze1 r7 = new Ze1     // Catch: java.lang.Exception -> L71 java.util.concurrent.CancellationException -> L74
            r3 = 0
            r7.<init>(r2, r8, r3)     // Catch: java.lang.Exception -> L71 java.util.concurrent.CancellationException -> L74
            java.lang.Object r8 = p000.AbstractC13263th0.m34711c0(r6, r7, r0)     // Catch: java.lang.Exception -> L71 java.util.concurrent.CancellationException -> L74
            if (r8 != r1) goto L66
            return r1
        L66:
            eS0 r8 = (p000.C10778eS0) r8     // Catch: java.lang.Exception -> L71 java.util.concurrent.CancellationException -> L74
            boolean r6 = r8.f44096a     // Catch: java.lang.Exception -> L71 java.util.concurrent.CancellationException -> L74
            int r7 = r8.f44097b     // Catch: java.lang.Exception -> L71 java.util.concurrent.CancellationException -> L74
            I40 r6 = p000.XR0.m8213a(r7, r6)     // Catch: java.lang.Exception -> L71 java.util.concurrent.CancellationException -> L74
            return r6
        L71:
            I40 r6 = p000.I40.RETRYABLE
            return r6
        L74:
            r6 = move-exception
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12410oS0.m32994b(oS0, byte[], AF):java.lang.Enum");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x007b, code lost:
    
        if (r8.m3735a(r9, r4, r0) != r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m32995c(p000.C12410oS0 r7, java.util.List r8, p000.InterfaceC8489yF r9) {
        /*
            r7.getClass()
            boolean r0 = r9 instanceof p000.C12737qS0
            if (r0 == 0) goto L16
            r0 = r9
            qS0 r0 = (p000.C12737qS0) r0
            int r1 = r0.f55530k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f55530k = r1
            goto L1b
        L16:
            qS0 r0 = new qS0
            r0.<init>(r7, r9)
        L1b:
            java.lang.Object r9 = r0.f55528i
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f55530k
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            p000.AbstractC13426uh0.m34954S(r9)
            goto L7e
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            Ng1 r7 = r0.f55527h
            java.util.List r8 = r0.f55526g
            java.util.List r8 = (java.util.List) r8
            oS0 r2 = r0.f55525f
            p000.AbstractC13426uh0.m34954S(r9)
            goto L5c
        L41:
            p000.AbstractC13426uh0.m34954S(r9)
            Ng1 r9 = p000.C9369Ng1.f10378a
            r0.f55525f = r7
            r2 = r8
            java.util.List r2 = (java.util.List) r2
            r0.f55526g = r2
            r0.f55527h = r9
            r0.f55530k = r4
            java.lang.Object r2 = r7.m32996d(r0)
            if (r2 != r1) goto L58
            goto L7d
        L58:
            r6 = r2
            r2 = r7
            r7 = r9
            r9 = r6
        L5c:
            java.util.Map r9 = (java.util.Map) r9
            r7.getClass()
            byte[] r7 = p000.C9369Ng1.m5021a(r9, r8)
            J40 r8 = r2.f54005f
            QA r9 = r2.f54010k
            rS0 r4 = new rS0
            r5 = 0
            r4.<init>(r2, r7, r5)
            r0.f55525f = r5
            r0.f55526g = r5
            r0.f55527h = r5
            r0.f55530k = r3
            java.lang.Object r7 = r8.m3735a(r9, r4, r0)
            if (r7 != r1) goto L7e
        L7d:
            return r1
        L7e:
            Ti2 r7 = p000.Ti2.f14964a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12410oS0.m32995c(oS0, java.util.List, yF):java.lang.Object");
    }

    @Override // p000.InterfaceC11322hn0
    /* renamed from: a */
    public final Object mo30126a(C11430iS0 c11430iS0, InterfaceC8489yF interfaceC8489yF) {
        LinkedHashMap m29441n0 = AbstractC10949fW0.m29441n0(this.f54003d.m8963a(), c11430iS0.f47117c);
        EnumC11756kS0 enumC11756kS0 = c11430iS0.f47115a;
        String str = c11430iS0.f47116b;
        Long l = c11430iS0.f47119e;
        Object m2283b = this.f54011l.m2283b(new D00(enumC11756kS0, str, m29441n0, l != null ? l.longValue() : System.currentTimeMillis() * C1848C.MICROS_PER_SECOND, c11430iS0.f47118d), (AbstractC0017AF) interfaceC8489yF);
        return m2283b == EnumC1281TG.f14601a ? m2283b : Ti2.f14964a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0059 A[Catch: all -> 0x0075, TRY_LEAVE, TryCatch #0 {all -> 0x0075, blocks: (B:26:0x0055, B:28:0x0059), top: B:25:0x0055 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v9, types: [kotlinx.coroutines.sync.Mutex] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m32996d(p000.AbstractC0017AF r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof p000.C13063sS0
            if (r0 == 0) goto L13
            r0 = r7
            sS0 r0 = (p000.C13063sS0) r0
            int r1 = r0.f57000j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f57000j = r1
            goto L18
        L13:
            sS0 r0 = new sS0
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f56998h
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f57000j
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L42
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            kotlinx.coroutines.sync.Mutex r1 = r0.f56997g
            oS0 r0 = r0.f56996f
            p000.AbstractC13426uh0.m34954S(r7)     // Catch: java.lang.Throwable -> L2f
            goto L6b
        L2f:
            r7 = move-exception
            goto L7f
        L31:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L39:
            kotlinx.coroutines.sync.Mutex r2 = r0.f56997g
            oS0 r4 = r0.f56996f
            p000.AbstractC13426uh0.m34954S(r7)
            r7 = r2
            goto L55
        L42:
            p000.AbstractC13426uh0.m34954S(r7)
            r0.f56996f = r6
            j41 r7 = r6.f54008i
            r0.f56997g = r7
            r0.f57000j = r4
            java.lang.Object r2 = r7.m31419e(r0)
            if (r2 != r1) goto L54
            goto L67
        L54:
            r4 = r6
        L55:
            java.util.Map r2 = r4.f54009j     // Catch: java.lang.Throwable -> L75
            if (r2 != 0) goto L79
            bS0 r2 = r4.f54002c     // Catch: java.lang.Throwable -> L75
            r0.f56996f = r4     // Catch: java.lang.Throwable -> L75
            r0.f56997g = r7     // Catch: java.lang.Throwable -> L75
            r0.f57000j = r3     // Catch: java.lang.Throwable -> L75
            java.lang.Object r0 = r2.m10658a(r0)     // Catch: java.lang.Throwable -> L75
            if (r0 != r1) goto L68
        L67:
            return r1
        L68:
            r1 = r7
            r7 = r0
            r0 = r4
        L6b:
            r2 = r7
            java.util.Map r2 = (java.util.Map) r2     // Catch: java.lang.Throwable -> L2f
            r0.f54009j = r2     // Catch: java.lang.Throwable -> L2f
            r2 = r7
            java.util.Map r2 = (java.util.Map) r2     // Catch: java.lang.Throwable -> L2f
            r7 = r1
            goto L79
        L75:
            r0 = move-exception
            r1 = r7
            r7 = r0
            goto L7f
        L79:
            j41 r7 = (p000.C11537j41) r7
            r7.m31421g(r5)
            return r2
        L7f:
            j41 r1 = (p000.C11537j41) r1
            r1.m31421g(r5)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12410oS0.m32996d(AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m32997e(byte[] r7, p000.AbstractC0017AF r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof p000.C13226tS0
            if (r0 == 0) goto L13
            r0 = r8
            tS0 r0 = (p000.C13226tS0) r0
            int r1 = r0.f57704h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f57704h = r1
            goto L18
        L13:
            tS0 r0 = new tS0
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f57702f
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f57704h
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p000.AbstractC13426uh0.m34954S(r8)
            goto L63
        L27:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L2f:
            p000.AbstractC13426uh0.m34954S(r8)
            dS0 r8 = new dS0
            v42 r2 = r6.f54006g
            java.lang.Object r2 = r2.getValue()
            java.lang.String r2 = (java.lang.String) r2
            v42 r4 = r6.f54007h
            java.lang.Object r4 = r4.getValue()
            java.util.Map r4 = (java.util.Map) r4
            java.lang.String r5 = "application/x-protobuf"
            r8.<init>(r2, r4, r5, r7)
            r0.f57704h = r3
            gn0 r7 = r6.f54001b
            Ye1 r7 = (p000.C9959Ye1) r7
            r7.getClass()
            AP r2 = p000.AbstractC0624JU.f7176a
            IO r2 = p000.ExecutorC0554IO.f6345b
            Ze1 r3 = new Ze1
            r4 = 0
            r3.<init>(r8, r7, r4)
            java.lang.Object r8 = p000.AbstractC13263th0.m34711c0(r2, r3, r0)
            if (r8 != r1) goto L63
            return r1
        L63:
            eS0 r8 = (p000.C10778eS0) r8
            boolean r7 = r8.f44096a
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12410oS0.m32997e(byte[], AF):java.lang.Object");
    }

    /* renamed from: f */
    public final void m32998f() {
        this.f54010k.m32623T(Ti2.f14964a);
        try {
            AbstractC13263th0.m34699T(C12505p00.f54523a, new C13552vS0(this, null));
        } catch (Exception unused) {
        }
        AbstractC1676ZI.m8932k(this.f54004e, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C12410oS0(InterfaceC11974ln0 interfaceC11974ln0, InterfaceC11159gn0 interfaceC11159gn0, C10288bS0 c10288bS0, ZR0 zr0, InterfaceC1218SG interfaceC1218SG, J40 j40, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC11974ln0, interfaceC11159gn0, c10288bS0, zr0, (i & 16) != 0 ? AbstractC1676ZI.m8923b(AbstractC13032sC2.m34158L(AbstractC1609YI.m8520b(), AbstractC0624JU.f7176a)) : interfaceC1218SG, (i & 32) != 0 ? new J40(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0) : j40);
    }
}
