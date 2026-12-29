package com.unity3d.ads.core.domain;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.AndroidWarmNonInitSignals$invoke$1", m28806f = "AndroidWarmNonInitSignals.kt", m28807l = {36}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AndroidWarmNonInitSignals$invoke$1 extends P32 implements Function2 {
    long J$0;
    int label;
    final /* synthetic */ AndroidWarmNonInitSignals this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidWarmNonInitSignals$invoke$1(AndroidWarmNonInitSignals androidWarmNonInitSignals, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = androidWarmNonInitSignals;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new AndroidWarmNonInitSignals$invoke$1(this.this$0, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((AndroidWarmNonInitSignals$invoke$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0076  */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            r17 = this;
            r1 = r17
            TG r0 = p000.EnumC1281TG.f14601a
            int r2 = r1.label
            Ti2 r3 = p000.Ti2.f14964a
            r4 = 1
            if (r2 == 0) goto L20
            if (r2 != r4) goto L18
            long r4 = r1.J$0
            p000.AbstractC13426uh0.m34954S(r18)     // Catch: java.lang.Throwable -> L13 java.util.concurrent.CancellationException -> L15
            goto L3f
        L13:
            r0 = move-exception
            goto L43
        L15:
            r0 = move-exception
            goto L90
        L18:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L20:
            p000.AbstractC13426uh0.m34954S(r18)
            long r5 = p000.P11.m5486a()
            com.unity3d.ads.core.domain.AndroidWarmNonInitSignals r2 = r1.this$0
            KG r7 = com.unity3d.ads.core.domain.AndroidWarmNonInitSignals.access$getIoDispatcher$p(r2)     // Catch: java.util.concurrent.CancellationException -> L15 java.lang.Throwable -> L41
            com.unity3d.ads.core.domain.AndroidWarmNonInitSignals$invoke$1$result$1$1 r8 = new com.unity3d.ads.core.domain.AndroidWarmNonInitSignals$invoke$1$result$1$1     // Catch: java.util.concurrent.CancellationException -> L15 java.lang.Throwable -> L41
            r9 = 0
            r8.<init>(r2, r9)     // Catch: java.util.concurrent.CancellationException -> L15 java.lang.Throwable -> L41
            r1.J$0 = r5     // Catch: java.util.concurrent.CancellationException -> L15 java.lang.Throwable -> L41
            r1.label = r4     // Catch: java.util.concurrent.CancellationException -> L15 java.lang.Throwable -> L41
            java.lang.Object r2 = p000.AbstractC13263th0.m34711c0(r7, r8, r1)     // Catch: java.util.concurrent.CancellationException -> L15 java.lang.Throwable -> L41
            if (r2 != r0) goto L3e
            return r0
        L3e:
            r4 = r5
        L3f:
            r0 = r3
            goto L47
        L41:
            r0 = move-exception
            r4 = r5
        L43:
            iI1 r0 = p000.AbstractC13426uh0.m34972o(r0)
        L47:
            java.lang.Throwable r2 = p000.C11574jI1.m31478a(r0)
            if (r2 == 0) goto L68
            com.unity3d.ads.core.domain.AndroidWarmNonInitSignals r6 = r1.this$0
            com.unity3d.ads.core.log.Logger r6 = com.unity3d.ads.core.domain.AndroidWarmNonInitSignals.access$getLogger$p(r6)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Failed to warm non-init signals: "
            r7.<init>(r8)
            java.lang.String r8 = r2.getMessage()
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            r6.error(r7, r2)
        L68:
            com.unity3d.ads.core.domain.AndroidWarmNonInitSignals r2 = r1.this$0
            com.unity3d.ads.core.domain.SendDiagnosticEvent r6 = com.unity3d.ads.core.domain.AndroidWarmNonInitSignals.access$getSendDiagnosticEvent$p(r2)
            boolean r0 = r0 instanceof p000.C11411iI1
            if (r0 != 0) goto L76
            java.lang.String r0 = "native_warm_non_init_signals_success_time"
        L74:
            r7 = r0
            goto L79
        L76:
            java.lang.String r0 = "native_warm_non_init_signals_failure_time"
            goto L74
        L79:
            double r4 = p000.AbstractC0804Lz.m4585b(r4)
            java.lang.Double r8 = new java.lang.Double
            r8.<init>(r4)
            r15 = 252(0xfc, float:3.53E-43)
            r16 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            com.unity3d.ads.core.domain.SendDiagnosticEvent.DefaultImpls.invoke$default(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return r3
        L90:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.AndroidWarmNonInitSignals$invoke$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
