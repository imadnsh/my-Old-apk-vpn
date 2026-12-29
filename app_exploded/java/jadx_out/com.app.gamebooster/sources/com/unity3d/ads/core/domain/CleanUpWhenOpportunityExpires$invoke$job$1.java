package com.unity3d.ads.core.domain;

import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.AdObjectState;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.AbstractC1676ZI;
import p000.C11037g02;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires$invoke$job$1", m28806f = "CleanUpWhenOpportunityExpires.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE, 42, Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class CleanUpWhenOpportunityExpires$invoke$job$1 extends P32 implements Function2 {
    final /* synthetic */ AdObject $adObject;
    int label;

    @InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires$invoke$job$1$1", m28806f = "CleanUpWhenOpportunityExpires.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.AD_BACKGROUND_BEFORE_IMPRESSION_VALUE}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
    /* renamed from: com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires$invoke$job$1$1 */
    public static final class C57741 extends P32 implements Function2 {
        final /* synthetic */ AdObject $adObject;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C57741(AdObject adObject, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.$adObject = adObject;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            return new C57741(this.$adObject, interfaceC8489yF);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
            return ((C57741) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            int i = this.label;
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                ((C11037g02) this.$adObject.getState()).m29681j(AdObjectState.EXPIRED);
                AdPlayer adPlayer = this.$adObject.getAdPlayer();
                if (adPlayer == null) {
                    AbstractC1676ZI.m8932k(this.$adObject.getAdScope(), null);
                } else if (AbstractC1676ZI.m8906F(adPlayer.getScope())) {
                    this.label = 1;
                    if (adPlayer.destroy(this) == enumC1281TG) {
                        return enumC1281TG;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
            return Ti2.f14964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CleanUpWhenOpportunityExpires$invoke$job$1(AdObject adObject, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$adObject = adObject;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new CleanUpWhenOpportunityExpires$invoke$job$1(this.$adObject, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((CleanUpWhenOpportunityExpires$invoke$job$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0066, code lost:
    
        if (r9 != r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004e, code lost:
    
        if (r9 == r0) goto L30;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r8.label
            Ti2 r2 = p000.Ti2.f14964a
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L26
            if (r1 == r6) goto L22
            if (r1 == r5) goto L1e
            if (r1 != r4) goto L16
            p000.AbstractC13426uh0.m34954S(r9)
            return r2
        L16:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1e:
            p000.AbstractC13426uh0.m34954S(r9)
            goto L69
        L22:
            p000.AbstractC13426uh0.m34954S(r9)
            goto L51
        L26:
            p000.AbstractC13426uh0.m34954S(r9)
            com.unity3d.ads.core.data.model.AdObject r9 = r8.$adObject
            W31 r9 = r9.getTtl()
            g02 r9 = (p000.C11037g02) r9
            java.lang.Object r9 = r9.getValue()
            ZX r9 = (p000.C1691ZX) r9
            if (r9 == 0) goto L3c
            long r6 = r9.f19394a
            goto L55
        L3c:
            com.unity3d.ads.core.data.model.AdObject r9 = r8.$adObject
            W31 r9 = r9.getTtl()
            O90 r1 = new O90
            r7 = 3
            r1.<init>(r9, r7)
            r8.label = r6
            java.lang.Object r9 = p000.C90.m1051C(r1, r8)
            if (r9 != r0) goto L51
            goto L8f
        L51:
            ZX r9 = (p000.C1691ZX) r9
            long r6 = r9.f19394a
        L55:
            com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires$invoke$job$1$completed$1 r9 = new com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires$invoke$job$1$completed$1
            com.unity3d.ads.core.data.model.AdObject r1 = r8.$adObject
            r9.<init>(r1, r3)
            r8.label = r5
            long r5 = p000.FB1.m2137I0(r6)
            java.lang.Object r9 = p000.C90.m1100m0(r5, r9, r8)
            if (r9 != r0) goto L69
            goto L8f
        L69:
            com.unity3d.ads.core.data.model.AdObjectState r9 = (com.unity3d.ads.core.data.model.AdObjectState) r9
            if (r9 == 0) goto L6e
            goto L90
        L6e:
            com.unity3d.ads.core.data.model.AdObject r9 = r8.$adObject
            W31 r9 = r9.getState()
            g02 r9 = (p000.C11037g02) r9
            java.lang.Object r9 = r9.getValue()
            com.unity3d.ads.core.data.model.AdObjectState r1 = com.unity3d.ads.core.data.model.AdObjectState.LOADED
            if (r9 != r1) goto L90
            r91 r9 = p000.C12859r91.f55981a
            com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires$invoke$job$1$1 r1 = new com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires$invoke$job$1$1
            com.unity3d.ads.core.data.model.AdObject r5 = r8.$adObject
            r1.<init>(r5, r3)
            r8.label = r4
            java.lang.Object r9 = p000.AbstractC13263th0.m34711c0(r9, r1, r8)
            if (r9 != r0) goto L90
        L8f:
            return r0
        L90:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires$invoke$job$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
