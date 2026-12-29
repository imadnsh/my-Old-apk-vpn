package p000;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: vv1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13632vv1 implements InterfaceC8898Eo0, InterfaceC8952Fo0 {

    /* renamed from: c */
    public static final /* synthetic */ int f59407c = 0;

    /* renamed from: a */
    public final InterfaceC9864Wl0 f59408a;

    /* renamed from: b */
    public Uq2 f59409b;

    /* renamed from: vv1$a */
    public static final class C8335a {
        public /* synthetic */ C8335a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C8335a() {
        }
    }

    static {
        new C8335a(null);
    }

    public C13632vv1(InterfaceC12297nm0 interfaceC12297nm0, InterfaceC9864Wl0 interfaceC9864Wl0) {
        AbstractC10379bz0.m10865q(interfaceC12297nm0, "_deviceService");
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "_applicationService");
        this.f59408a = interfaceC9864Wl0;
    }

    @Override // p000.InterfaceC8952Fo0
    /* renamed from: a */
    public final Object mo2387a(String str) {
        Uq2 uq2 = this.f59409b;
        if (uq2 != null) {
            uq2.m7429a(str);
        }
        return Ti2.f14964a;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(1:21))|11|12|13))|28|6|7|(0)(0)|11|12|13) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0027, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0049, code lost:
    
        p000.PS0.m5635b("HMS ApiException getting Huawei push token!", r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0058, code lost:
    
        if (r5.getStatusCode() == 907135000) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
    
        r5 = p000.K22.HMS_ARGUMENTS_INVALID;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005f, code lost:
    
        r5 = new p000.C8844Do0(null, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005d, code lost:
    
        r5 = p000.K22.HMS_API_EXCEPTION_OTHER;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    @Override // p000.InterfaceC8898Eo0
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo2006b(p000.InterfaceC8489yF r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof p000.C14120yv1
            if (r0 == 0) goto L13
            r0 = r5
            yv1 r0 = (p000.C14120yv1) r0
            int r1 = r0.f61505h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f61505h = r1
            goto L18
        L13:
            yv1 r0 = new yv1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f61503f
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f61505h
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            p000.AbstractC13426uh0.m34954S(r5)     // Catch: com.huawei.hms.common.ApiException -> L27
            goto L46
        L27:
            r5 = move-exception
            goto L49
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            p000.AbstractC13426uh0.m34954S(r5)
            Wl0 r5 = r4.f59408a     // Catch: com.huawei.hms.common.ApiException -> L27
            com.onesignal.core.internal.application.impl.a r5 = (com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a) r5     // Catch: com.huawei.hms.common.ApiException -> L27
            android.content.Context r5 = r5.f38468e     // Catch: com.huawei.hms.common.ApiException -> L27
            p000.AbstractC10379bz0.m10862n(r5)     // Catch: com.huawei.hms.common.ApiException -> L27
            r0.f61505h = r3     // Catch: com.huawei.hms.common.ApiException -> L27
            java.lang.Object r5 = r4.m35243c(r5, r0)     // Catch: com.huawei.hms.common.ApiException -> L27
            if (r5 != r1) goto L46
            return r1
        L46:
            Do0 r5 = (p000.C8844Do0) r5     // Catch: com.huawei.hms.common.ApiException -> L27
            goto L66
        L49:
            java.lang.String r0 = "HMS ApiException getting Huawei push token!"
            r1 = r5
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            p000.PS0.m5635b(r0, r1)
            int r5 = r5.getStatusCode()
            r0 = 907135000(0x3611c818, float:2.1723154E-6)
            if (r5 != r0) goto L5d
            K22 r5 = p000.K22.HMS_ARGUMENTS_INVALID
            goto L5f
        L5d:
            K22 r5 = p000.K22.HMS_API_EXCEPTION_OTHER
        L5f:
            Do0 r0 = new Do0
            r1 = 0
            r0.<init>(r1, r5)
            r5 = r0
        L66:
            p000.AbstractC10379bz0.m10862n(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13632vv1.mo2006b(yF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m35243c(android.content.Context r8, p000.AbstractC0017AF r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof p000.C13795wv1
            if (r0 == 0) goto L13
            r0 = r9
            wv1 r0 = (p000.C13795wv1) r0
            int r1 = r0.f60021i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f60021i = r1
            goto L18
        L13:
            wv1 r0 = new wv1
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f60019g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f60021i
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            YE1 r8 = r0.f60018f
            p000.AbstractC13426uh0.m34954S(r9)
            goto L9b
        L2a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L32:
            p000.AbstractC13426uh0.m34954S(r9)
            java.lang.String r9 = "com.huawei.agconnect.config.AGConnectServicesConfig"
            java.lang.Class.forName(r9)     // Catch: java.lang.ClassNotFoundException -> Lcd
            java.lang.String r9 = "com.huawei.hms.aaid.HmsInstanceId"
            java.lang.Class.forName(r9)     // Catch: java.lang.ClassNotFoundException -> Lcd
            Uq2 r9 = new Uq2
            r9.<init>()
            r7.f59409b = r9
            com.huawei.agconnect.config.AGConnectServicesConfig r9 = com.huawei.agconnect.config.AGConnectServicesConfig.fromContext(r8)
            java.lang.String r2 = "client/app_id"
            java.lang.String r9 = r9.getString(r2)
            com.huawei.hms.aaid.HmsInstanceId r8 = com.huawei.hms.aaid.HmsInstanceId.getInstance(r8)
            YE1 r2 = new YE1
            r2.<init>()
            java.lang.String r5 = "HCM"
            java.lang.String r8 = r8.getToken(r9, r5)
            r2.f18428a = r8
            boolean r8 = android.text.TextUtils.isEmpty(r8)
            if (r8 != 0) goto L88
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Device registered for HMS, push token = "
            r8.<init>(r9)
            java.lang.Object r9 = r2.f18428a
            java.lang.String r9 = (java.lang.String) r9
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            p000.PS0.m5636c(r8, r4)
            Do0 r8 = new Do0
            java.lang.Object r9 = r2.f18428a
            java.lang.String r9 = (java.lang.String) r9
            K22 r0 = p000.K22.SUBSCRIBED
            r8.<init>(r9, r0)
            return r8
        L88:
            xv1 r8 = new xv1
            r8.<init>(r2, r7, r4)
            r0.f60018f = r2
            r0.f60021i = r3
            r5 = 30000(0x7530, double:1.4822E-319)
            java.lang.Object r8 = p000.C90.m1098l0(r5, r8, r0)
            if (r8 != r1) goto L9a
            return r1
        L9a:
            r8 = r2
        L9b:
            java.lang.Object r9 = r8.f18428a
            if (r9 == 0) goto Lc0
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "HMS registered with ID:"
            r9.<init>(r0)
            java.lang.Object r0 = r8.f18428a
            java.lang.String r0 = (java.lang.String) r0
            r9.append(r0)
            java.lang.String r9 = r9.toString()
            p000.PS0.m5634a(r9, r4)
            Do0 r9 = new Do0
            java.lang.Object r8 = r8.f18428a
            java.lang.String r8 = (java.lang.String) r8
            K22 r0 = p000.K22.SUBSCRIBED
            r9.<init>(r8, r0)
            return r9
        Lc0:
            java.lang.String r8 = "HmsMessageServiceOneSignal.onNewToken timed out."
            p000.PS0.m5640g(r8, r4)
            Do0 r8 = new Do0
            K22 r9 = p000.K22.HMS_TOKEN_TIMEOUT
            r8.<init>(r4, r9)
            return r8
        Lcd:
            Do0 r8 = new Do0
            K22 r9 = p000.K22.MISSING_HMS_PUSHKIT_LIBRARY
            r8.<init>(r4, r9)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13632vv1.m35243c(android.content.Context, AF):java.lang.Object");
    }
}
