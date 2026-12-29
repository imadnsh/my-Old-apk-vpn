package com.adapty.internal.domain;

import com.adapty.internal.domain.PlacementSource;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.A90;
import p000.AbstractC0017AF;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.domain.BasePlacementFetcher$getPaywallFromCloud$baseFlow$2", m28806f = "BasePlacementFetcher.kt", m28807l = {141}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"Ly90;", "Lkotlin/Pair;", "Lcom/adapty/internal/data/models/Variation;", "Lcom/adapty/internal/domain/PlacementSource;", "<anonymous>", "()Ly90;"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class BasePlacementFetcher$getPaywallFromCloud$baseFlow$2 extends P32 implements Function1 {
    final /* synthetic */ String $locale;
    final /* synthetic */ String $placementId;
    final /* synthetic */ PlacementSource.Regular $placementSource;
    final /* synthetic */ VariationType $variationType;
    int label;
    final /* synthetic */ BasePlacementFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePlacementFetcher$getPaywallFromCloud$baseFlow$2(BasePlacementFetcher basePlacementFetcher, String str, String str2, PlacementSource.Regular regular, VariationType variationType, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.this$0 = basePlacementFetcher;
        this.$placementId = str;
        this.$locale = str2;
        this.$placementSource = regular;
        this.$variationType = variationType;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new BasePlacementFetcher$getPaywallFromCloud$baseFlow$2(this.this$0, this.$placementId, this.$locale, this.$placementSource, this.$variationType, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(InterfaceC8489yF interfaceC8489yF) {
        return ((BasePlacementFetcher$getPaywallFromCloud$baseFlow$2) create(interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            BasePlacementFetcher basePlacementFetcher = this.this$0;
            this.label = 1;
            obj = basePlacementFetcher.syncPurchasesIfNeeded(this);
            if (obj == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        final InterfaceC13999y90 interfaceC13999y90 = (InterfaceC13999y90) obj;
        final BasePlacementFetcher basePlacementFetcher2 = this.this$0;
        final String str = this.$placementId;
        final String str2 = this.$locale;
        final PlacementSource.Regular regular = this.$placementSource;
        final VariationType variationType = this.$variationType;
        return new InterfaceC13999y90() { // from class: com.adapty.internal.domain.BasePlacementFetcher$getPaywallFromCloud$baseFlow$2$invokeSuspend$$inlined$map$1

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.internal.domain.BasePlacementFetcher$getPaywallFromCloud$baseFlow$2$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements A90 {
                final /* synthetic */ String $locale$inlined;
                final /* synthetic */ String $placementId$inlined;
                final /* synthetic */ PlacementSource.Regular $placementSource$inlined;
                final /* synthetic */ A90 $this_unsafeFlow;
                final /* synthetic */ VariationType $variationType$inlined;
                final /* synthetic */ BasePlacementFetcher this$0;

                @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.BasePlacementFetcher$getPaywallFromCloud$baseFlow$2$invokeSuspend$$inlined$map$1$2", m28806f = "BasePlacementFetcher.kt", m28807l = {223}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.internal.domain.BasePlacementFetcher$getPaywallFromCloud$baseFlow$2$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends AbstractC0017AF {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(InterfaceC8489yF interfaceC8489yF) {
                        super(interfaceC8489yF);
                    }

                    @Override // p000.AbstractC7556km
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(A90 a90, BasePlacementFetcher basePlacementFetcher, String str, String str2, PlacementSource.Regular regular, VariationType variationType) {
                    this.$this_unsafeFlow = a90;
                    this.this$0 = basePlacementFetcher;
                    this.$placementId$inlined = str;
                    this.$locale$inlined = str2;
                    this.$placementSource$inlined = regular;
                    this.$variationType$inlined = variationType;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                @Override // p000.A90
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r8, p000.InterfaceC8489yF r9) {
                    /*
                        r7 = this;
                        boolean r0 = r9 instanceof com.adapty.internal.domain.C2136x18bb757d.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r9
                        com.adapty.internal.domain.BasePlacementFetcher$getPaywallFromCloud$baseFlow$2$invokeSuspend$$inlined$map$1$2$1 r0 = (com.adapty.internal.domain.C2136x18bb757d.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.internal.domain.BasePlacementFetcher$getPaywallFromCloud$baseFlow$2$invokeSuspend$$inlined$map$1$2$1 r0 = new com.adapty.internal.domain.BasePlacementFetcher$getPaywallFromCloud$baseFlow$2$invokeSuspend$$inlined$map$1$2$1
                        r0.<init>(r9)
                    L18:
                        java.lang.Object r9 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r9)
                        goto L57
                    L27:
                        java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                        java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                        r8.<init>(r9)
                        throw r8
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r9)
                        A90 r9 = r7.$this_unsafeFlow
                        java.lang.Boolean r8 = (java.lang.Boolean) r8
                        r8.getClass()
                        com.adapty.internal.domain.BasePlacementFetcher r8 = r7.this$0
                        java.lang.String r2 = r7.$placementId$inlined
                        java.lang.String r4 = r7.$locale$inlined
                        com.adapty.internal.domain.PlacementSource$Regular r5 = r7.$placementSource$inlined
                        com.adapty.internal.domain.VariationType r6 = r7.$variationType$inlined
                        com.adapty.internal.data.models.Variation r8 = com.adapty.internal.domain.BasePlacementFetcher.access$getPaywallOrVariationsFromCloud(r8, r2, r4, r5, r6)
                        com.adapty.internal.domain.PlacementSource$Regular r2 = r7.$placementSource$inlined
                        kotlin.Pair r4 = new kotlin.Pair
                        r4.<init>(r8, r2)
                        r0.label = r3
                        java.lang.Object r8 = r9.emit(r4, r0)
                        if (r8 != r1) goto L57
                        return r1
                    L57:
                        Ti2 r8 = p000.Ti2.f14964a
                        return r8
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.C2136x18bb757d.AnonymousClass2.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new AnonymousClass2(a90, basePlacementFetcher2, str, str2, regular, variationType), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
    }
}
