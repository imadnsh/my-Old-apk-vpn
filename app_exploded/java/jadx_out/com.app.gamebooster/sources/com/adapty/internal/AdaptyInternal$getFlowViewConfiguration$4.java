package com.adapty.internal;

import com.adapty.internal.data.cloud.AnalyticsTracker;
import com.adapty.internal.data.models.AnalyticsEvent;
import com.adapty.internal.domain.FlowInteractor;
import com.adapty.internal.utils.UtilsKt;
import com.adapty.models.AdaptyFlow;
import com.adapty.utils.AdaptyResult;
import com.adapty.utils.ResultCallback;
import com.adapty.utils.TimeInterval;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.AbstractC0017AF;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C10987fk0;
import p000.C90;
import p000.EI0;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.AdaptyInternal$getFlowViewConfiguration$4", m28806f = "AdaptyInternal.kt", m28807l = {376}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyInternal$getFlowViewConfiguration$4 extends P32 implements Function2 {
    final /* synthetic */ ResultCallback<T> $callback;
    final /* synthetic */ AdaptyFlow $flow;
    final /* synthetic */ TimeInterval $loadTimeout;
    final /* synthetic */ String $locale;
    final /* synthetic */ AnalyticsEvent.SDKMethodRequestData.Basic $requestEvent;
    final /* synthetic */ Function1 $transform;
    int label;
    final /* synthetic */ AdaptyInternal this$0;

    @Metadata(m32049d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/adapty/utils/AdaptyResult;", "result", "LTi2;", "invoke", "(Lcom/adapty/utils/AdaptyResult;)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.AdaptyInternal$getFlowViewConfiguration$4$2 */
    public static final class C20512 extends EI0 implements Function1 {
        final /* synthetic */ ResultCallback<T> $callback;
        final /* synthetic */ AnalyticsEvent.SDKMethodRequestData.Basic $requestEvent;
        final /* synthetic */ AdaptyInternal this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20512(AdaptyInternal adaptyInternal, AnalyticsEvent.SDKMethodRequestData.Basic basic, ResultCallback<T> resultCallback) {
            super(1);
            this.this$0 = adaptyInternal;
            this.$requestEvent = basic;
            this.$callback = resultCallback;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((AdaptyResult) obj);
            return Ti2.f14964a;
        }

        public final void invoke(AdaptyResult<? extends T> adaptyResult) {
            AnalyticsTracker analyticsTracker;
            AbstractC10379bz0.m10865q(adaptyResult, "result");
            analyticsTracker = this.this$0.analyticsTracker;
            AnalyticsTracker.DefaultImpls.trackSystemEvent$default(analyticsTracker, AnalyticsEvent.SDKMethodResponseData.INSTANCE.create(this.$requestEvent, UtilsKt.errorOrNull(adaptyResult)), null, 2, null);
            this.$callback.onResult(adaptyResult);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyInternal$getFlowViewConfiguration$4(AdaptyInternal adaptyInternal, AdaptyFlow adaptyFlow, String str, TimeInterval timeInterval, Function1 function1, AnalyticsEvent.SDKMethodRequestData.Basic basic, ResultCallback<T> resultCallback, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = adaptyInternal;
        this.$flow = adaptyFlow;
        this.$locale = str;
        this.$loadTimeout = timeInterval;
        this.$transform = function1;
        this.$requestEvent = basic;
        this.$callback = resultCallback;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new AdaptyInternal$getFlowViewConfiguration$4(this.this$0, this.$flow, this.$locale, this.$loadTimeout, this.$transform, this.$requestEvent, this.$callback, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((AdaptyInternal$getFlowViewConfiguration$4) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        FlowInteractor flowInteractor;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            flowInteractor = this.this$0.flowInteractor;
            final InterfaceC13999y90 viewConfiguration = flowInteractor.getViewConfiguration(this.$flow, this.$locale, UtilsKt.toMillis((TimeInterval) C10987fk0.m29579n(this.$loadTimeout, UtilsKt.getMIN_PLACEMENT_TIMEOUT())));
            final AdaptyInternal adaptyInternal = this.this$0;
            final Function1 function1 = this.$transform;
            InterfaceC13999y90 onSingleResult = UtilsKt.onSingleResult(new InterfaceC13999y90() { // from class: com.adapty.internal.AdaptyInternal$getFlowViewConfiguration$4$invokeSuspend$$inlined$map$1

                @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
                /* renamed from: com.adapty.internal.AdaptyInternal$getFlowViewConfiguration$4$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                public static final class AnonymousClass2<T> implements A90 {
                    final /* synthetic */ A90 $this_unsafeFlow;
                    final /* synthetic */ Function1 $transform$inlined$1;
                    final /* synthetic */ AdaptyInternal this$0;

                    @InterfaceC6427dM(m28805c = "com.adapty.internal.AdaptyInternal$getFlowViewConfiguration$4$invokeSuspend$$inlined$map$1$2", m28806f = "AdaptyInternal.kt", m28807l = {223}, m28808m = "emit")
                    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                    /* renamed from: com.adapty.internal.AdaptyInternal$getFlowViewConfiguration$4$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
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

                    public AnonymousClass2(A90 a90, AdaptyInternal adaptyInternal, Function1 function1) {
                        this.$this_unsafeFlow = a90;
                        this.this$0 = adaptyInternal;
                        this.$transform$inlined$1 = function1;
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
                            boolean r0 = r6 instanceof com.adapty.internal.C2044x1580ee23.AnonymousClass2.AnonymousClass1
                            if (r0 == 0) goto L13
                            r0 = r6
                            com.adapty.internal.AdaptyInternal$getFlowViewConfiguration$4$invokeSuspend$$inlined$map$1$2$1 r0 = (com.adapty.internal.C2044x1580ee23.AnonymousClass2.AnonymousClass1) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.label = r1
                            goto L18
                        L13:
                            com.adapty.internal.AdaptyInternal$getFlowViewConfiguration$4$invokeSuspend$$inlined$map$1$2$1 r0 = new com.adapty.internal.AdaptyInternal$getFlowViewConfiguration$4$invokeSuspend$$inlined$map$1$2$1
                            r0.<init>(r6)
                        L18:
                            java.lang.Object r6 = r0.result
                            TG r1 = p000.EnumC1281TG.f14601a
                            int r2 = r0.label
                            r3 = 1
                            if (r2 == 0) goto L2f
                            if (r2 != r3) goto L27
                            p000.AbstractC13426uh0.m34954S(r6)
                            goto L4e
                        L27:
                            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                            r5.<init>(r6)
                            throw r5
                        L2f:
                            p000.AbstractC13426uh0.m34954S(r6)
                            A90 r6 = r4.$this_unsafeFlow
                            java.util.Map r5 = (java.util.Map) r5
                            com.adapty.internal.AdaptyInternal r2 = r4.this$0
                            com.adapty.internal.utils.AdaptyUiAccessor r2 = com.adapty.internal.AdaptyInternal.access$getAdaptyUiAccessor$p(r2)
                            r2.preloadMedia(r5)
                            kotlin.jvm.functions.Function1 r2 = r4.$transform$inlined$1
                            java.lang.Object r5 = r2.invoke(r5)
                            r0.label = r3
                            java.lang.Object r5 = r6.emit(r5, r0)
                            if (r5 != r1) goto L4e
                            return r1
                        L4e:
                            Ti2 r5 = p000.Ti2.f14964a
                            return r5
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.C2044x1580ee23.AnonymousClass2.emit(java.lang.Object, yF):java.lang.Object");
                    }
                }

                @Override // p000.InterfaceC13999y90
                public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                    Object collect = InterfaceC13999y90.this.collect(new AnonymousClass2(a90, adaptyInternal, function1), interfaceC8489yF);
                    return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
                }
            }, new C20512(this.this$0, this.$requestEvent, this.$callback));
            this.label = 1;
            if (C90.m1105r(onSingleResult, this) == enumC1281TG) {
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
