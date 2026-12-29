package com.adapty.internal.domain;

import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.A90;
import p000.AbstractC0017AF;
import p000.AbstractC10379bz0;
import p000.InterfaceC13254te0;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;

@Metadata(m32049d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m32050d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Ly90;", "LA90;", "collector", "LTi2;", "collect", "(LA90;LyF;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class BasePlacementFetcher$filterVariationByTypeOrError$$inlined$map$1 implements InterfaceC13999y90 {
    final /* synthetic */ InterfaceC13254te0 $errorMessage$inlined;
    final /* synthetic */ InterfaceC13999y90 $this_unsafeTransform$inlined;

    @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.domain.BasePlacementFetcher$filterVariationByTypeOrError$$inlined$map$1$2 */
    public static final class C21352<T> implements A90 {
        final /* synthetic */ InterfaceC13254te0 $errorMessage$inlined;
        final /* synthetic */ A90 $this_unsafeFlow;

        @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.BasePlacementFetcher$filterVariationByTypeOrError$$inlined$map$1$2", m28806f = "BasePlacementFetcher.kt", m28807l = {223}, m28808m = "emit")
        @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        /* renamed from: com.adapty.internal.domain.BasePlacementFetcher$filterVariationByTypeOrError$$inlined$map$1$2$1, reason: invalid class name */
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
                return C21352.this.emit(null, this);
            }
        }

        public C21352(A90 a90, InterfaceC13254te0 interfaceC13254te0) {
            this.$this_unsafeFlow = a90;
            this.$errorMessage$inlined = interfaceC13254te0;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
        @Override // p000.A90
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r5, p000.InterfaceC8489yF r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof com.adapty.internal.domain.BasePlacementFetcher$filterVariationByTypeOrError$$inlined$map$1.C21352.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r6
                com.adapty.internal.domain.BasePlacementFetcher$filterVariationByTypeOrError$$inlined$map$1$2$1 r0 = (com.adapty.internal.domain.BasePlacementFetcher$filterVariationByTypeOrError$$inlined$map$1.C21352.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.adapty.internal.domain.BasePlacementFetcher$filterVariationByTypeOrError$$inlined$map$1$2$1 r0 = new com.adapty.internal.domain.BasePlacementFetcher$filterVariationByTypeOrError$$inlined$map$1$2$1
                r0.<init>(r6)
            L18:
                java.lang.Object r6 = r0.result
                TG r1 = p000.EnumC1281TG.f14601a
                int r0 = r0.label
                if (r0 == 0) goto L31
                r5 = 1
                if (r0 != r5) goto L29
                p000.AbstractC13426uh0.m34954S(r6)
                Ti2 r5 = p000.Ti2.f14964a
                return r5
            L29:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L31:
                p000.AbstractC13426uh0.m34954S(r6)
                com.adapty.internal.data.models.Variation r5 = (com.adapty.internal.data.models.Variation) r5
                p000.AbstractC10379bz0.m10849c0()
                r5 = 0
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.BasePlacementFetcher$filterVariationByTypeOrError$$inlined$map$1.C21352.emit(java.lang.Object, yF):java.lang.Object");
        }

        public final Object emit$$forInline(Object obj, InterfaceC8489yF interfaceC8489yF) {
            new AnonymousClass1(interfaceC8489yF);
            AbstractC10379bz0.m10849c0();
            throw null;
        }
    }

    public BasePlacementFetcher$filterVariationByTypeOrError$$inlined$map$1(InterfaceC13999y90 interfaceC13999y90, InterfaceC13254te0 interfaceC13254te0) {
        this.$this_unsafeTransform$inlined = interfaceC13999y90;
        this.$errorMessage$inlined = interfaceC13254te0;
    }

    @Override // p000.InterfaceC13999y90
    public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
        AbstractC10379bz0.m10849c0();
        throw null;
    }

    public Object collect$$forInline(A90 a90, InterfaceC8489yF interfaceC8489yF) {
        new AbstractC0017AF(interfaceC8489yF) { // from class: com.adapty.internal.domain.BasePlacementFetcher$filterVariationByTypeOrError$$inlined$map$1.1
            int label;
            /* synthetic */ Object result;

            @Override // p000.AbstractC7556km
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return BasePlacementFetcher$filterVariationByTypeOrError$$inlined$map$1.this.collect(null, this);
            }
        };
        AbstractC10379bz0.m10849c0();
        throw null;
    }
}
