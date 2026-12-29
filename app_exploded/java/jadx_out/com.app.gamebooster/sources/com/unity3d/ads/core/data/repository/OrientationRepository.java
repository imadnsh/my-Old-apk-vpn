package com.unity3d.ads.core.data.repository;

import com.unity3d.ads.core.domain.AndroidGetLifecycleFlow;
import com.unity3d.ads.core.domain.LifecycleEvent;
import com.unity3d.ads.core.log.Logger;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.A90;
import p000.AbstractC0017AF;
import p000.AbstractC0685KG;
import p000.AbstractC10379bz0;
import p000.AbstractC13032sC2;
import p000.AbstractC1609YI;
import p000.AbstractC1676ZI;
import p000.AbstractC8978Ga2;
import p000.C0756LG;
import p000.C11037g02;
import p000.C8963Ft1;
import p000.C90;
import p000.EnumC1281TG;
import p000.InterfaceC0823MG;
import p000.InterfaceC10711e02;
import p000.InterfaceC11241hF0;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.Ti2;
import p000.W31;
import p000.W90;

@Metadata(m32049d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0086\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0013R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m32050d2 = {"Lcom/unity3d/ads/core/data/repository/OrientationRepository;", "", "Lcom/unity3d/ads/core/domain/AndroidGetLifecycleFlow;", "getLifecycleFlow", "LKG;", "defaultDispatcher", "Lcom/unity3d/ads/core/log/Logger;", "logger", "<init>", "(Lcom/unity3d/ads/core/domain/AndroidGetLifecycleFlow;LKG;Lcom/unity3d/ads/core/log/Logger;)V", "LTi2;", "invoke", "()V", "Lcom/unity3d/ads/core/domain/AndroidGetLifecycleFlow;", "LKG;", "Lcom/unity3d/ads/core/log/Logger;", "LW31;", "", "isRunning", "LW31;", "LMG;", "coroutineExceptionHandler", "LMG;", "", "_resumedActivityOrientation", "Le02;", "resumedActivityOrientation", "Le02;", "getResumedActivityOrientation", "()Le02;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class OrientationRepository {
    private final W31 _resumedActivityOrientation;
    private final InterfaceC0823MG coroutineExceptionHandler;
    private final AbstractC0685KG defaultDispatcher;
    private final AndroidGetLifecycleFlow getLifecycleFlow;
    private final W31 isRunning;
    private final Logger logger;
    private final InterfaceC10711e02 resumedActivityOrientation;

    public OrientationRepository(AndroidGetLifecycleFlow androidGetLifecycleFlow, AbstractC0685KG abstractC0685KG, Logger logger) {
        AbstractC10379bz0.m10865q(androidGetLifecycleFlow, "getLifecycleFlow");
        AbstractC10379bz0.m10865q(abstractC0685KG, "defaultDispatcher");
        AbstractC10379bz0.m10865q(logger, "logger");
        this.getLifecycleFlow = androidGetLifecycleFlow;
        this.defaultDispatcher = abstractC0685KG;
        this.logger = logger;
        this.isRunning = AbstractC8978Ga2.m2690d(Boolean.FALSE);
        this.coroutineExceptionHandler = new C5759x40abc418(C0756LG.f8560a, this);
        C11037g02 m2690d = AbstractC8978Ga2.m2690d(-1);
        this._resumedActivityOrientation = m2690d;
        this.resumedActivityOrientation = m2690d;
    }

    public final InterfaceC10711e02 getResumedActivityOrientation() {
        return this.resumedActivityOrientation;
    }

    public final void invoke() {
        C11037g02 c11037g02;
        Object value;
        Boolean bool;
        W31 w31 = this.isRunning;
        do {
            c11037g02 = (C11037g02) w31;
            value = c11037g02.getValue();
            bool = (Boolean) value;
            bool.getClass();
        } while (!c11037g02.m29680i(value, Boolean.TRUE));
        if (bool.booleanValue()) {
            return;
        }
        final InterfaceC13999y90 invoke = this.getLifecycleFlow.invoke();
        if (invoke != null) {
            final InterfaceC13999y90 interfaceC13999y90 = new InterfaceC13999y90() { // from class: com.unity3d.ads.core.data.repository.OrientationRepository$invoke$$inlined$filterIsInstance$1

                @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.unity3d.ads.core.data.repository.OrientationRepository$invoke$$inlined$filterIsInstance$1$2 */
                public static final class C57572<T> implements A90 {
                    final /* synthetic */ A90 $this_unsafeFlow;

                    @InterfaceC6427dM(m28805c = "com.unity3d.ads.core.data.repository.OrientationRepository$invoke$$inlined$filterIsInstance$1$2", m28806f = "OrientationRepository.kt", m28807l = {50}, m28808m = "emit")
                    @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                    /* renamed from: com.unity3d.ads.core.data.repository.OrientationRepository$invoke$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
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
                            return C57572.this.emit(null, this);
                        }
                    }

                    public C57572(A90 a90) {
                        this.$this_unsafeFlow = a90;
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
                            boolean r0 = r6 instanceof com.unity3d.ads.core.data.repository.OrientationRepository$invoke$$inlined$filterIsInstance$1.C57572.AnonymousClass1
                            if (r0 == 0) goto L13
                            r0 = r6
                            com.unity3d.ads.core.data.repository.OrientationRepository$invoke$$inlined$filterIsInstance$1$2$1 r0 = (com.unity3d.ads.core.data.repository.OrientationRepository$invoke$$inlined$filterIsInstance$1.C57572.AnonymousClass1) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.label = r1
                            goto L18
                        L13:
                            com.unity3d.ads.core.data.repository.OrientationRepository$invoke$$inlined$filterIsInstance$1$2$1 r0 = new com.unity3d.ads.core.data.repository.OrientationRepository$invoke$$inlined$filterIsInstance$1$2$1
                            r0.<init>(r6)
                        L18:
                            java.lang.Object r6 = r0.result
                            TG r1 = p000.EnumC1281TG.f14601a
                            int r2 = r0.label
                            r3 = 1
                            if (r2 == 0) goto L2f
                            if (r2 != r3) goto L27
                            p000.AbstractC13426uh0.m34954S(r6)
                            goto L41
                        L27:
                            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                            r5.<init>(r6)
                            throw r5
                        L2f:
                            p000.AbstractC13426uh0.m34954S(r6)
                            A90 r6 = r4.$this_unsafeFlow
                            boolean r2 = r5 instanceof com.unity3d.ads.core.domain.LifecycleEvent.Resumed
                            if (r2 == 0) goto L41
                            r0.label = r3
                            java.lang.Object r5 = r6.emit(r5, r0)
                            if (r5 != r1) goto L41
                            return r1
                        L41:
                            Ti2 r5 = p000.Ti2.f14964a
                            return r5
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.data.repository.OrientationRepository$invoke$$inlined$filterIsInstance$1.C57572.emit(java.lang.Object, yF):java.lang.Object");
                    }
                }

                @Override // p000.InterfaceC13999y90
                public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                    Object collect = InterfaceC13999y90.this.collect(new C57572(a90), interfaceC8489yF);
                    return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
                }
            };
            final OrientationRepository$invoke$3 orientationRepository$invoke$3 = new C8963Ft1() { // from class: com.unity3d.ads.core.data.repository.OrientationRepository$invoke$3
                @Override // p000.C8963Ft1, p000.InterfaceC11241hF0
                public Object get(Object obj) {
                    return ((LifecycleEvent) obj).getActivity();
                }
            };
            C90.m1066R(new W90(new InterfaceC13999y90() { // from class: com.unity3d.ads.core.data.repository.OrientationRepository$invoke$$inlined$map$1

                @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.unity3d.ads.core.data.repository.OrientationRepository$invoke$$inlined$map$1$2 */
                public static final class C57582<T> implements A90 {
                    final /* synthetic */ A90 $this_unsafeFlow;
                    final /* synthetic */ InterfaceC11241hF0 receiver$inlined;

                    @InterfaceC6427dM(m28805c = "com.unity3d.ads.core.data.repository.OrientationRepository$invoke$$inlined$map$1$2", m28806f = "OrientationRepository.kt", m28807l = {50}, m28808m = "emit")
                    @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                    /* renamed from: com.unity3d.ads.core.data.repository.OrientationRepository$invoke$$inlined$map$1$2$1, reason: invalid class name */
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
                            return C57582.this.emit(null, this);
                        }
                    }

                    public C57582(A90 a90, InterfaceC11241hF0 interfaceC11241hF0) {
                        this.$this_unsafeFlow = a90;
                        this.receiver$inlined = interfaceC11241hF0;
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
                            boolean r0 = r6 instanceof com.unity3d.ads.core.data.repository.OrientationRepository$invoke$$inlined$map$1.C57582.AnonymousClass1
                            if (r0 == 0) goto L13
                            r0 = r6
                            com.unity3d.ads.core.data.repository.OrientationRepository$invoke$$inlined$map$1$2$1 r0 = (com.unity3d.ads.core.data.repository.OrientationRepository$invoke$$inlined$map$1.C57582.AnonymousClass1) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.label = r1
                            goto L18
                        L13:
                            com.unity3d.ads.core.data.repository.OrientationRepository$invoke$$inlined$map$1$2$1 r0 = new com.unity3d.ads.core.data.repository.OrientationRepository$invoke$$inlined$map$1$2$1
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
                            com.unity3d.ads.core.domain.LifecycleEvent r5 = (com.unity3d.ads.core.domain.LifecycleEvent) r5
                            hF0 r2 = r4.receiver$inlined
                            java.lang.Object r5 = r2.get(r5)
                            r0.label = r3
                            java.lang.Object r5 = r6.emit(r5, r0)
                            if (r5 != r1) goto L45
                            return r1
                        L45:
                            Ti2 r5 = p000.Ti2.f14964a
                            return r5
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.data.repository.OrientationRepository$invoke$$inlined$map$1.C57582.emit(java.lang.Object, yF):java.lang.Object");
                    }
                }

                @Override // p000.InterfaceC13999y90
                public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                    Object collect = InterfaceC13999y90.this.collect(new C57582(a90, orientationRepository$invoke$3), interfaceC8489yF);
                    return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
                }
            }, new OrientationRepository$invoke$4(this, null), 2), AbstractC1676ZI.m8923b(AbstractC13032sC2.m34158L(AbstractC1609YI.m8520b(), this.defaultDispatcher).plus(this.coroutineExceptionHandler)));
        } else {
            Logger.DefaultImpls.error$default(this.logger, "Unity Ads could not observe the activity lifecycle: no Application", null, 2, null);
            W31 w312 = this.isRunning;
            Boolean bool2 = Boolean.FALSE;
            C11037g02 c11037g022 = (C11037g02) w312;
            c11037g022.getClass();
            c11037g022.m29682k(null, bool2);
        }
    }
}
