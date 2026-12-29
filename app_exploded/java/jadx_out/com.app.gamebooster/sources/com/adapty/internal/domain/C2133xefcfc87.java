package com.adapty.internal.domain;

import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.A90;
import p000.AbstractC0017AF;
import p000.AbstractC10379bz0;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;

@Metadata(m32049d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, m32050d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Ly90;", "LA90;", "collector", "LTi2;", "collect", "(LA90;LyF;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: com.adapty.internal.domain.BasePlacementFetcher$filterVariationByTypeOrError$$inlined$filterIsInstance$1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C2133xefcfc87 implements InterfaceC13999y90 {
    final /* synthetic */ InterfaceC13999y90 $this_unsafeTransform$inlined;

    @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.domain.BasePlacementFetcher$filterVariationByTypeOrError$$inlined$filterIsInstance$1$2, reason: invalid class name */
    public static final class AnonymousClass2<T> implements A90 {
        final /* synthetic */ A90 $this_unsafeFlow;

        @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.BasePlacementFetcher$filterVariationByTypeOrError$$inlined$filterIsInstance$1$2", m28806f = "BasePlacementFetcher.kt", m28807l = {Sdk.SDKError.Reason.AD_LOAD_FAIL_EMPTY_BID_PAYLOAD_VALUE}, m28808m = "emit")
        @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        /* renamed from: com.adapty.internal.domain.BasePlacementFetcher$filterVariationByTypeOrError$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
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
                return AnonymousClass2.this.emit(null, this);
            }
        }

        public AnonymousClass2(A90 a90) {
            this.$this_unsafeFlow = a90;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
        @Override // p000.A90
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r4, p000.InterfaceC8489yF r5) {
            /*
                r3 = this;
                boolean r4 = r5 instanceof com.adapty.internal.domain.C2133xefcfc87.AnonymousClass2.AnonymousClass1
                if (r4 == 0) goto L13
                r4 = r5
                com.adapty.internal.domain.BasePlacementFetcher$filterVariationByTypeOrError$$inlined$filterIsInstance$1$2$1 r4 = (com.adapty.internal.domain.C2133xefcfc87.AnonymousClass2.AnonymousClass1) r4
                int r0 = r4.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r0 & r1
                if (r2 == 0) goto L13
                int r0 = r0 - r1
                r4.label = r0
                goto L18
            L13:
                com.adapty.internal.domain.BasePlacementFetcher$filterVariationByTypeOrError$$inlined$filterIsInstance$1$2$1 r4 = new com.adapty.internal.domain.BasePlacementFetcher$filterVariationByTypeOrError$$inlined$filterIsInstance$1$2$1
                r4.<init>(r5)
            L18:
                java.lang.Object r5 = r4.result
                TG r0 = p000.EnumC1281TG.f14601a
                int r4 = r4.label
                if (r4 == 0) goto L31
                r0 = 1
                if (r4 != r0) goto L29
                p000.AbstractC13426uh0.m34954S(r5)
                Ti2 r4 = p000.Ti2.f14964a
                return r4
            L29:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L31:
                p000.AbstractC13426uh0.m34954S(r5)
                p000.AbstractC10379bz0.m10849c0()
                r4 = 0
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.C2133xefcfc87.AnonymousClass2.emit(java.lang.Object, yF):java.lang.Object");
        }

        public final Object emit$$forInline(Object obj, InterfaceC8489yF interfaceC8489yF) {
            new AnonymousClass1(interfaceC8489yF);
            AbstractC10379bz0.m10849c0();
            throw null;
        }
    }

    public C2133xefcfc87(InterfaceC13999y90 interfaceC13999y90) {
        this.$this_unsafeTransform$inlined = interfaceC13999y90;
    }

    @Override // p000.InterfaceC13999y90
    public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
        AbstractC10379bz0.m10849c0();
        throw null;
    }

    public Object collect$$forInline(A90 a90, InterfaceC8489yF interfaceC8489yF) {
        new AbstractC0017AF(interfaceC8489yF) { // from class: com.adapty.internal.domain.BasePlacementFetcher$filterVariationByTypeOrError$$inlined$filterIsInstance$1.1
            int label;
            /* synthetic */ Object result;

            @Override // p000.AbstractC7556km
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return C2133xefcfc87.this.collect(null, this);
            }
        };
        AbstractC10379bz0.m10849c0();
        throw null;
    }
}
