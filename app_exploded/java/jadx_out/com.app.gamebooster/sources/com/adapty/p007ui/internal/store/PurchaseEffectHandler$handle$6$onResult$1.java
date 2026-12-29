package com.adapty.p007ui.internal.store;

import com.adapty.models.AdaptyProfile;
import com.adapty.p007ui.internal.store.Message;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.utils.AdaptyLogLevel;
import com.adapty.utils.AdaptyResult;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.AbstractC8323vk;
import p000.AbstractC9327Mm1;
import p000.EI0;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC13254te0;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.ui.internal.store.PurchaseEffectHandler$handle$6$onResult$1", m28806f = "PurchaseEffectHandler.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class PurchaseEffectHandler$handle$6$onResult$1 extends P32 implements Function2 {
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ AdaptyResult<AdaptyProfile> $result;
    int label;
    final /* synthetic */ PurchaseEffectHandler this$0;

    @Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.store.PurchaseEffectHandler$handle$6$onResult$1$1 */
    public static final class C22311 extends EI0 implements InterfaceC13254te0 {
        final /* synthetic */ PurchaseEffectHandler this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22311(PurchaseEffectHandler purchaseEffectHandler) {
            super(0);
            this.this$0 = purchaseEffectHandler;
        }

        @Override // p000.InterfaceC13254te0
        public final String invoke() {
            String str;
            str = this.this$0.flowKey;
            return AbstractC8323vk.m35203n("UI v4.0.2: ", str, " restorePurchases success");
        }
    }

    @Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.store.PurchaseEffectHandler$handle$6$onResult$1$2 */
    public static final class C22322 extends EI0 implements InterfaceC13254te0 {
        final /* synthetic */ AdaptyResult<AdaptyProfile> $result;
        final /* synthetic */ PurchaseEffectHandler this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22322(PurchaseEffectHandler purchaseEffectHandler, AdaptyResult<AdaptyProfile> adaptyResult) {
            super(0);
            this.this$0 = purchaseEffectHandler;
            this.$result = adaptyResult;
        }

        @Override // p000.InterfaceC13254te0
        public final String invoke() {
            String str;
            str = this.this$0.flowKey;
            return AbstractC9327Mm1.m4812s("UI v4.0.2 error: ", str, " restorePurchases error: ", ((AdaptyResult.Error) this.$result).getError().getMessage());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PurchaseEffectHandler$handle$6$onResult$1(Function1 function1, AdaptyResult<AdaptyProfile> adaptyResult, PurchaseEffectHandler purchaseEffectHandler, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$dispatch = function1;
        this.$result = adaptyResult;
        this.this$0 = purchaseEffectHandler;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new PurchaseEffectHandler$handle$6$onResult$1(this.$dispatch, this.$result, this.this$0, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((PurchaseEffectHandler$handle$6$onResult$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object restoreFailed;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        Function1 function1 = this.$dispatch;
        AdaptyResult<AdaptyProfile> adaptyResult = this.$result;
        if (adaptyResult instanceof AdaptyResult.Success) {
            UtilsKt.log(AdaptyLogLevel.VERBOSE, new C22311(this.this$0));
            restoreFailed = new Message.RestoreSucceeded((AdaptyProfile) ((AdaptyResult.Success) this.$result).getValue());
        } else {
            if (!(adaptyResult instanceof AdaptyResult.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            UtilsKt.log(AdaptyLogLevel.ERROR, new C22322(this.this$0, adaptyResult));
            restoreFailed = new Message.RestoreFailed(((AdaptyResult.Error) this.$result).getError());
        }
        function1.invoke(restoreFailed);
        return Ti2.f14964a;
    }
}
