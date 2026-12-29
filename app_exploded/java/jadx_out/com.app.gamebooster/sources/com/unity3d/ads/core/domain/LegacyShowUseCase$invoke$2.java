package com.unity3d.ads.core.domain;

import com.adapty.internal.crossplatform.AdaptyUIActionTypeAdapterFactory;
import com.unity3d.ads.core.data.model.AdObject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import org.apache.commons.net.telnet.TelnetCommand;
import p000.EnumC11377i51;
import p000.InterfaceC13254te0;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9202Ke0;
import p000.P32;
import p000.Ti2;
import p000.W31;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.LegacyShowUseCase$invoke$2", m28806f = "LegacyShowUseCase.kt", m28807l = {TelnetCommand.f54355EC, TelnetCommand.DONT, 255}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"Lkotlin/Function0;", "LTi2;", AdaptyUIActionTypeAdapterFactory.TYPE_CLOSE, "<anonymous>", "(Lte0;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class LegacyShowUseCase$invoke$2 extends P32 implements Function2 {
    final /* synthetic */ AdObject $adObject;
    final /* synthetic */ EnumC11377i51 $nativeStartMode;
    final /* synthetic */ String $placement;
    final /* synthetic */ InterfaceC9202Ke0 $reportShowError;
    final /* synthetic */ W31 $timedOut;
    final /* synthetic */ boolean $useTimeout;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ LegacyShowUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegacyShowUseCase$invoke$2(EnumC11377i51 enumC11377i51, LegacyShowUseCase legacyShowUseCase, AdObject adObject, boolean z, W31 w31, InterfaceC9202Ke0 interfaceC9202Ke0, String str, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$nativeStartMode = enumC11377i51;
        this.this$0 = legacyShowUseCase;
        this.$adObject = adObject;
        this.$useTimeout = z;
        this.$timedOut = w31;
        this.$reportShowError = interfaceC9202Ke0;
        this.$placement = str;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        LegacyShowUseCase$invoke$2 legacyShowUseCase$invoke$2 = new LegacyShowUseCase$invoke$2(this.$nativeStartMode, this.this$0, this.$adObject, this.$useTimeout, this.$timedOut, this.$reportShowError, this.$placement, interfaceC8489yF);
        legacyShowUseCase$invoke$2.L$0 = obj;
        return legacyShowUseCase$invoke$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC13254te0 interfaceC13254te0, InterfaceC8489yF interfaceC8489yF) {
        return ((LegacyShowUseCase$invoke$2) create(interfaceC13254te0, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00a6, code lost:
    
        if (r12.terminate(r5, r11) == r0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0082, code lost:
    
        if (r12 == r0) goto L34;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r11.label
            Ti2 r2 = p000.Ti2.f14964a
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L33
            if (r1 == r5) goto L2b
            if (r1 == r4) goto L22
            if (r1 != r3) goto L1a
            java.lang.Object r0 = r11.L$0
            te0 r0 = (p000.InterfaceC13254te0) r0
            p000.AbstractC13426uh0.m34954S(r12)
            goto Lce
        L1a:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L22:
            java.lang.Object r1 = r11.L$0
            te0 r1 = (p000.InterfaceC13254te0) r1
            p000.AbstractC13426uh0.m34954S(r12)
            goto La9
        L2b:
            java.lang.Object r1 = r11.L$0
            te0 r1 = (p000.InterfaceC13254te0) r1
            p000.AbstractC13426uh0.m34954S(r12)
            goto L85
        L33:
            p000.AbstractC13426uh0.m34954S(r12)
            java.lang.Object r12 = r11.L$0
            r1 = r12
            te0 r1 = (p000.InterfaceC13254te0) r1
            i51 r12 = r11.$nativeStartMode
            i51 r6 = p000.EnumC11377i51.NATIVE_START_MODE_ON_SHOW
            if (r12 == r6) goto L48
            i51 r6 = p000.EnumC11377i51.NATIVE_START_MODE_ON_DISPLAY
            if (r12 != r6) goto L46
            goto L48
        L46:
            r12 = r5
            goto L49
        L48:
            r12 = r4
        L49:
            com.unity3d.ads.core.domain.LegacyShowUseCase r6 = r11.this$0
            W31 r6 = com.unity3d.ads.core.domain.LegacyShowUseCase.access$getStartedCount$p(r6)
            g02 r6 = (p000.C11037g02) r6
            java.lang.Object r6 = r6.getValue()
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            if (r6 >= r12) goto Ld1
            com.unity3d.ads.core.domain.LegacyShowUseCase r12 = r11.this$0
            W31 r12 = com.unity3d.ads.core.domain.LegacyShowUseCase.access$getTimeoutCancellationRequested$p(r12)
            g02 r12 = (p000.C11037g02) r12
            java.lang.Object r12 = r12.getValue()
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto L72
            goto Ld1
        L72:
            com.unity3d.ads.core.domain.LegacyShowUseCase r12 = r11.this$0
            com.unity3d.ads.core.data.model.AdObject r6 = r11.$adObject
            r11.L$0 = r1
            r11.label = r5
            og1 r5 = p000.EnumC12445og1.OPERATIVE_EVENT_ERROR_TYPE_TIMEOUT
            java.lang.String r7 = "timeout"
            java.lang.Object r12 = com.unity3d.ads.core.domain.LegacyShowUseCase.access$sendOperativeError(r12, r5, r7, r6, r11)
            if (r12 != r0) goto L85
            goto Lcc
        L85:
            boolean r12 = r11.$useTimeout
            if (r12 == 0) goto Ld1
            W31 r12 = r11.$timedOut
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            g02 r12 = (p000.C11037g02) r12
            r12.getClass()
            r6 = 0
            r12.m29682k(r6, r5)
            com.unity3d.ads.core.domain.LegacyShowUseCase r12 = r11.this$0
            com.unity3d.ads.core.domain.Show r12 = com.unity3d.ads.core.domain.LegacyShowUseCase.access$getShow$p(r12)
            com.unity3d.ads.core.data.model.AdObject r5 = r11.$adObject
            r11.L$0 = r1
            r11.label = r4
            java.lang.Object r12 = r12.terminate(r5, r11)
            if (r12 != r0) goto La9
            goto Lcc
        La9:
            Ke0 r4 = r11.$reportShowError
            com.unity3d.ads.UnityAds$UnityAdsShowError r6 = com.unity3d.ads.UnityAds.UnityAdsShowError.TIMEOUT
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r5 = "[UnityAds] Timeout while trying to show "
            r12.<init>(r5)
            java.lang.String r5 = r11.$placement
            r12.append(r5)
            java.lang.String r7 = r12.toString()
            r11.L$0 = r1
            r11.label = r3
            java.lang.String r5 = "timeout"
            r8 = 0
            r9 = 0
            r10 = r11
            java.lang.Object r12 = r4.invoke(r5, r6, r7, r8, r9, r10)
            if (r12 != r0) goto Lcd
        Lcc:
            return r0
        Lcd:
            r0 = r1
        Lce:
            r0.invoke()
        Ld1:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.LegacyShowUseCase$invoke$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
