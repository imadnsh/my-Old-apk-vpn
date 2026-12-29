package com.unity3d.ads;

import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.AdObjectState;
import com.unity3d.ads.core.domain.SafeCallbackInvoke;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.AbstractC0017AF;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.O90;
import p000.P32;
import p000.Ti2;
import p000.W31;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.RewardedOffersAd$1$1", m28806f = "RewardedOffersAd.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.VM_TEMPLATE_CACHE_HIT_VALUE}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class RewardedOffersAd$1$1 extends P32 implements Function2 {
    int label;
    final /* synthetic */ RewardedOffersAd this$0;

    @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.unity3d.ads.RewardedOffersAd$1$1$2 */
    public static final class C56972<T> implements A90 {
        final /* synthetic */ RewardedOffersAd this$0;

        public C56972(RewardedOffersAd rewardedOffersAd) {
            this.this$0 = rewardedOffersAd;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Ti2 emit$lambda$0(RewardedOffersAd rewardedOffersAd) {
            AdExpiredListener<RewardedOffersAd> onAdExpired = rewardedOffersAd.getOnAdExpired();
            if (onAdExpired != null) {
                onAdExpired.onAdExpired(rewardedOffersAd);
            }
            return Ti2.f14964a;
        }

        @Override // p000.A90
        public final Object emit(AdObjectState adObjectState, InterfaceC8489yF interfaceC8489yF) {
            SafeCallbackInvoke safeCallbackInvoke;
            safeCallbackInvoke = this.this$0.safeCallbackInvoke;
            safeCallbackInvoke.invoke(new C5699a(this.this$0, 3));
            return Ti2.f14964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardedOffersAd$1$1(RewardedOffersAd rewardedOffersAd, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = rewardedOffersAd;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new RewardedOffersAd$1$1(this.this$0, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((RewardedOffersAd$1$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        AdObject adObject;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            adObject = this.this$0.adObject;
            final W31 state = adObject.getState();
            final AdObjectState adObjectState = AdObjectState.EXPIRED;
            O90 o90 = new O90(new InterfaceC13999y90() { // from class: com.unity3d.ads.RewardedOffersAd$1$1$invokeSuspend$$inlined$filter$1

                @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.unity3d.ads.RewardedOffersAd$1$1$invokeSuspend$$inlined$filter$1$2 */
                public static final class C56962<T> implements A90 {
                    final /* synthetic */ A90 $this_unsafeFlow;
                    final /* synthetic */ AdObjectState receiver$inlined;

                    @InterfaceC6427dM(m28805c = "com.unity3d.ads.RewardedOffersAd$1$1$invokeSuspend$$inlined$filter$1$2", m28806f = "RewardedOffersAd.kt", m28807l = {50}, m28808m = "emit")
                    @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                    /* renamed from: com.unity3d.ads.RewardedOffersAd$1$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends AbstractC0017AF {
                        Object L$0;
                        Object L$1;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(InterfaceC8489yF interfaceC8489yF) {
                            super(interfaceC8489yF);
                        }

                        @Override // p000.AbstractC7556km
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return C56962.this.emit(null, this);
                        }
                    }

                    public C56962(A90 a90, AdObjectState adObjectState) {
                        this.$this_unsafeFlow = a90;
                        this.receiver$inlined = adObjectState;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
                    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                    @Override // p000.A90
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(java.lang.Object r5, p000.InterfaceC8489yF r6) {
                        /*
                            r4 = this;
                            boolean r0 = r6 instanceof com.unity3d.ads.RewardedOffersAd$1$1$invokeSuspend$$inlined$filter$1.C56962.AnonymousClass1
                            if (r0 == 0) goto L13
                            r0 = r6
                            com.unity3d.ads.RewardedOffersAd$1$1$invokeSuspend$$inlined$filter$1$2$1 r0 = (com.unity3d.ads.RewardedOffersAd$1$1$invokeSuspend$$inlined$filter$1.C56962.AnonymousClass1) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.label = r1
                            goto L18
                        L13:
                            com.unity3d.ads.RewardedOffersAd$1$1$invokeSuspend$$inlined$filter$1$2$1 r0 = new com.unity3d.ads.RewardedOffersAd$1$1$invokeSuspend$$inlined$filter$1$2$1
                            r0.<init>(r6)
                        L18:
                            java.lang.Object r6 = r0.result
                            TG r1 = p000.EnumC1281TG.f14601a
                            int r2 = r0.label
                            r3 = 1
                            if (r2 == 0) goto L2f
                            if (r2 != r3) goto L27
                            p000.AbstractC13426uh0.m34954S(r6)
                            goto L45
                        L27:
                            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                            r5.<init>(r6)
                            throw r5
                        L2f:
                            p000.AbstractC13426uh0.m34954S(r6)
                            A90 r6 = r4.$this_unsafeFlow
                            com.unity3d.ads.core.data.model.AdObjectState r2 = r4.receiver$inlined
                            boolean r2 = r2.equals(r5)
                            if (r2 == 0) goto L45
                            r0.label = r3
                            java.lang.Object r5 = r6.emit(r5, r0)
                            if (r5 != r1) goto L45
                            return r1
                        L45:
                            Ti2 r5 = p000.Ti2.f14964a
                            return r5
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.RewardedOffersAd$1$1$invokeSuspend$$inlined$filter$1.C56962.emit(java.lang.Object, yF):java.lang.Object");
                    }
                }

                @Override // p000.InterfaceC13999y90
                public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                    Object collect = InterfaceC13999y90.this.collect(new C56962(a90, adObjectState), interfaceC8489yF);
                    return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
                }
            }, 1);
            C56972 c56972 = new C56972(this.this$0);
            this.label = 1;
            if (o90.collect(c56972, this) == enumC1281TG) {
                return enumC1281TG;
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
