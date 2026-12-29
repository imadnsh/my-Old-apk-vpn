package com.adapty.p007ui.internal.store;

import com.adapty.Adapty;
import com.adapty.models.AdaptyFlow;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.p007ui.internal.store.Effect;
import com.adapty.p007ui.internal.store.Message;
import com.adapty.p007ui.internal.utils.ProductLoadingFailureCallback;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.utils.AdaptyLogLevel;
import com.adapty.utils.AdaptyResult;
import com.adapty.utils.ResultCallback;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10369bv2;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC8323vk;
import p000.C7770nu;
import p000.EI0;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC13254te0;
import p000.InterfaceC6427dM;
import p000.InterfaceC7640lu;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.store.DataLoadingEffectHandler$handle$1", m28806f = "DataLoadingEffectHandler.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.NATIVE_VIDEO_PREPARE_DURATION_MS_VALUE}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DataLoadingEffectHandler$handle$1 extends P32 implements Function2 {
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ Effect $effect;
    Object L$0;
    int label;
    final /* synthetic */ DataLoadingEffectHandler this$0;

    @Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.store.DataLoadingEffectHandler$handle$1$1 */
    public static final class C22281 extends EI0 implements InterfaceC13254te0 {
        final /* synthetic */ DataLoadingEffectHandler this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22281(DataLoadingEffectHandler dataLoadingEffectHandler) {
            super(0);
            this.this$0 = dataLoadingEffectHandler;
        }

        @Override // p000.InterfaceC13254te0
        public final String invoke() {
            String str;
            str = this.this$0.flowKey;
            return AbstractC8323vk.m35203n("UI v4.0.2: ", str, " loadProducts begin");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataLoadingEffectHandler$handle$1(Effect effect, Function1 function1, DataLoadingEffectHandler dataLoadingEffectHandler, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$effect = effect;
        this.$dispatch = function1;
        this.this$0 = dataLoadingEffectHandler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object invokeSuspend$load(AdaptyFlow adaptyFlow, final DataLoadingEffectHandler dataLoadingEffectHandler, InterfaceC8489yF interfaceC8489yF) {
        final C7770nu c7770nu = new C7770nu(1, AbstractC10369bv2.m10803y(interfaceC8489yF));
        c7770nu.m32863t();
        Adapty.getPaywallProducts(adaptyFlow, (ResultCallback<List<AdaptyPaywallProduct>>) new ResultCallback<List<? extends AdaptyPaywallProduct>>() { // from class: com.adapty.ui.internal.store.DataLoadingEffectHandler$handle$1$load$2$1
            @Override // com.adapty.utils.Callback
            public final void onResult(AdaptyResult<List<AdaptyPaywallProduct>> adaptyResult) {
                AbstractC10379bz0.m10865q(adaptyResult, "result");
                if (adaptyResult instanceof AdaptyResult.Success) {
                    InterfaceC7640lu.this.resumeWith(adaptyResult);
                    UtilsKt.log(AdaptyLogLevel.VERBOSE, new DataLoadingEffectHandler$handle$1$load$2$1$onResult$1(dataLoadingEffectHandler));
                } else if (adaptyResult instanceof AdaptyResult.Error) {
                    InterfaceC7640lu.this.resumeWith(adaptyResult);
                    UtilsKt.log(AdaptyLogLevel.ERROR, new DataLoadingEffectHandler$handle$1$load$2$1$onResult$2(dataLoadingEffectHandler, adaptyResult));
                }
            }
        });
        Object m32862s = c7770nu.m32862s();
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        return m32862s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0066, code lost:
    
        if (r10 == r1) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invokeSuspend$loadWithRetry(com.adapty.p007ui.internal.utils.ProductLoadingFailureCallback r7, com.adapty.models.AdaptyFlow r8, com.adapty.p007ui.internal.store.DataLoadingEffectHandler r9, p000.InterfaceC8489yF r10) {
        /*
            boolean r0 = r10 instanceof com.adapty.p007ui.internal.store.DataLoadingEffectHandler$handle$1$loadWithRetry$1
            if (r0 == 0) goto L13
            r0 = r10
            com.adapty.ui.internal.store.DataLoadingEffectHandler$handle$1$loadWithRetry$1 r0 = (com.adapty.p007ui.internal.store.DataLoadingEffectHandler$handle$1$loadWithRetry$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.ui.internal.store.DataLoadingEffectHandler$handle$1$loadWithRetry$1 r0 = new com.adapty.ui.internal.store.DataLoadingEffectHandler$handle$1$loadWithRetry$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L57
            if (r2 == r5) goto L45
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            p000.AbstractC13426uh0.m34954S(r10)
            return r10
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            java.lang.Object r7 = r0.L$2
            com.adapty.ui.internal.store.DataLoadingEffectHandler r7 = (com.adapty.p007ui.internal.store.DataLoadingEffectHandler) r7
            java.lang.Object r8 = r0.L$1
            com.adapty.models.AdaptyFlow r8 = (com.adapty.models.AdaptyFlow) r8
            java.lang.Object r9 = r0.L$0
            com.adapty.ui.internal.utils.ProductLoadingFailureCallback r9 = (com.adapty.p007ui.internal.utils.ProductLoadingFailureCallback) r9
            p000.AbstractC13426uh0.m34954S(r10)
            goto L95
        L45:
            java.lang.Object r7 = r0.L$2
            r9 = r7
            com.adapty.ui.internal.store.DataLoadingEffectHandler r9 = (com.adapty.p007ui.internal.store.DataLoadingEffectHandler) r9
            java.lang.Object r7 = r0.L$1
            r8 = r7
            com.adapty.models.AdaptyFlow r8 = (com.adapty.models.AdaptyFlow) r8
            java.lang.Object r7 = r0.L$0
            com.adapty.ui.internal.utils.ProductLoadingFailureCallback r7 = (com.adapty.p007ui.internal.utils.ProductLoadingFailureCallback) r7
            p000.AbstractC13426uh0.m34954S(r10)
            goto L69
        L57:
            p000.AbstractC13426uh0.m34954S(r10)
            r0.L$0 = r7
            r0.L$1 = r8
            r0.L$2 = r9
            r0.label = r5
            java.lang.Object r10 = invokeSuspend$load(r8, r9, r0)
            if (r10 != r1) goto L69
            goto La4
        L69:
            com.adapty.utils.AdaptyResult r10 = (com.adapty.utils.AdaptyResult) r10
            boolean r2 = r10 instanceof com.adapty.utils.AdaptyResult.Success
            if (r2 == 0) goto L70
            goto La6
        L70:
            boolean r2 = r10 instanceof com.adapty.utils.AdaptyResult.Error
            if (r2 == 0) goto La7
            r2 = r10
            com.adapty.utils.AdaptyResult$Error r2 = (com.adapty.utils.AdaptyResult.Error) r2
            com.adapty.errors.AdaptyError r2 = r2.getError()
            boolean r2 = r7.onLoadingProductsFailure(r2)
            if (r2 == 0) goto La6
            r0.L$0 = r7
            r0.L$1 = r8
            r0.L$2 = r9
            r0.label = r4
            r4 = 2000(0x7d0, double:9.88E-321)
            java.lang.Object r10 = p000.FB1.m2152Y(r4, r0)
            if (r10 != r1) goto L92
            goto La4
        L92:
            r6 = r9
            r9 = r7
            r7 = r6
        L95:
            r10 = 0
            r0.L$0 = r10
            r0.L$1 = r10
            r0.L$2 = r10
            r0.label = r3
            java.lang.Object r7 = invokeSuspend$loadWithRetry(r9, r8, r7, r0)
            if (r7 != r1) goto La5
        La4:
            return r1
        La5:
            return r7
        La6:
            return r10
        La7:
            kotlin.NoWhenBranchMatchedException r7 = new kotlin.NoWhenBranchMatchedException
            r7.<init>()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.store.DataLoadingEffectHandler$handle$1.invokeSuspend$loadWithRetry(com.adapty.ui.internal.utils.ProductLoadingFailureCallback, com.adapty.models.AdaptyFlow, com.adapty.ui.internal.store.DataLoadingEffectHandler, yF):java.lang.Object");
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new DataLoadingEffectHandler$handle$1(this.$effect, this.$dispatch, this.this$0, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((DataLoadingEffectHandler$handle$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        AdaptyFlow adaptyFlow;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            UtilsKt.log(AdaptyLogLevel.VERBOSE, new C22281(this.this$0));
            AdaptyFlow flow = ((Effect.LoadProducts) this.$effect).getFlow();
            ProductLoadingFailureCallback failureCallback = ((Effect.LoadProducts) this.$effect).getFailureCallback();
            DataLoadingEffectHandler dataLoadingEffectHandler = this.this$0;
            this.L$0 = flow;
            this.label = 1;
            Object invokeSuspend$loadWithRetry = invokeSuspend$loadWithRetry(failureCallback, flow, dataLoadingEffectHandler, this);
            if (invokeSuspend$loadWithRetry == enumC1281TG) {
                return enumC1281TG;
            }
            adaptyFlow = flow;
            obj = invokeSuspend$loadWithRetry;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            adaptyFlow = (AdaptyFlow) this.L$0;
            AbstractC13426uh0.m34954S(obj);
        }
        AdaptyResult adaptyResult = (AdaptyResult) obj;
        if (adaptyResult instanceof AdaptyResult.Success) {
            this.$dispatch.invoke(new Message.ProductsLoaded(FlowStateFactoryKt.associateProductsToIds((List) ((AdaptyResult.Success) adaptyResult).getValue(), adaptyFlow)));
        } else if (adaptyResult instanceof AdaptyResult.Error) {
            this.$dispatch.invoke(new Message.ProductsLoadFailed(((AdaptyResult.Error) adaptyResult).getError()));
        }
        return Ti2.f14964a;
    }
}
