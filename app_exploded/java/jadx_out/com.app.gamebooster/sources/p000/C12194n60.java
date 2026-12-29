package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: n60, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12194n60 extends P32 implements Function1 {

    /* renamed from: f */
    public int f52943f;

    /* renamed from: g */
    public final /* synthetic */ C11542j60 f52944g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12194n60(C11542j60 c11542j60, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f52944g = c11542j60;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C12194n60(this.f52944g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C12194n60) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0065, code lost:
    
        if (p000.FB1.m2152Y(480000, r7) != r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004f, code lost:
    
        if (p000.C11542j60.m31443a(r4, r8, r7) == r0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0067, code lost:
    
        return r0;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0065 -> B:12:0x0022). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r7.f52943f
            r2 = 2
            r3 = 1
            j60 r4 = r7.f52944g
            if (r1 == 0) goto L1f
            if (r1 == r3) goto L17
            if (r1 != r2) goto Lf
            goto L1f
        Lf:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L17:
            p000.AbstractC13426uh0.m34954S(r8)     // Catch: java.lang.Exception -> L1b java.util.concurrent.CancellationException -> L1d
            goto L59
        L1b:
            r8 = move-exception
            goto L52
        L1d:
            r8 = move-exception
            goto L58
        L1f:
            p000.AbstractC13426uh0.m34954S(r8)
        L22:
            HG r8 = r7.get$context()
            boolean r8 = p000.AbstractC13426uh0.m34939C(r8)
            if (r8 == 0) goto L68
            Wl0 r8 = r4.f49795a
            com.onesignal.core.internal.application.impl.a r8 = (com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a) r8
            boolean r8 = r8.m24995e()
            if (r8 != 0) goto L37
            goto L68
        L37:
            pD r8 = r4.f49796b
            Q01 r8 = r8.m32482a()
            oD r8 = (p000.C7791oD) r8
            java.lang.String r8 = r8.getAppId()
            int r1 = r8.length()
            if (r1 <= 0) goto L59
            r7.f52943f = r3     // Catch: java.lang.Exception -> L1b java.util.concurrent.CancellationException -> L1d
            java.lang.Object r8 = p000.C11542j60.m31443a(r4, r8, r7)     // Catch: java.lang.Exception -> L1b java.util.concurrent.CancellationException -> L1d
            if (r8 != r0) goto L59
            goto L67
        L52:
            java.lang.String r1 = "FeatureFlagsRefreshService: fetch failed"
            p000.PS0.m5640g(r1, r8)
            goto L59
        L58:
            throw r8
        L59:
            r4.getClass()
            r7.f52943f = r2
            r5 = 480000(0x75300, double:2.371515E-318)
            java.lang.Object r8 = p000.FB1.m2152Y(r5, r7)
            if (r8 != r0) goto L22
        L67:
            return r0
        L68:
            Ti2 r8 = p000.Ti2.f14964a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12194n60.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
