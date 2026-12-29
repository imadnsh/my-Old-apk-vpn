package com.adapty.internal;

import com.adapty.errors.AdaptyError;
import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.data.cloud.AnalyticsTracker;
import com.adapty.internal.data.models.AnalyticsEvent;
import com.adapty.internal.domain.ProfileInteractor;
import com.adapty.internal.domain.PurchasesInteractor;
import com.adapty.internal.utils.UtilsKt;
import com.adapty.models.AdaptyProfile;
import com.adapty.utils.AdaptyResult;
import com.adapty.utils.ResultCallback;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.apache.commons.net.telnet.TelnetCommand;
import p000.A90;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C90;
import p000.EI0;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9040He0;
import p000.J90;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.AdaptyInternal$restorePurchases$1", m28806f = "AdaptyInternal.kt", m28807l = {259}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyInternal$restorePurchases$1 extends P32 implements Function2 {
    final /* synthetic */ ResultCallback<AdaptyProfile> $callback;
    final /* synthetic */ AnalyticsEvent.SDKMethodRequestData.Basic $requestEvent;
    int label;
    final /* synthetic */ AdaptyInternal this$0;

    @InterfaceC6427dM(m28805c = "com.adapty.internal.AdaptyInternal$restorePurchases$1$1", m28806f = "AdaptyInternal.kt", m28807l = {TelnetCommand.f54356EL}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m32050d2 = {"LA90;", "Lcom/adapty/models/AdaptyProfile;", "", "error", "LTi2;", "<anonymous>", "(LA90;Ljava/lang/Throwable;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.AdaptyInternal$restorePurchases$1$1 */
    public static final class C20651 extends P32 implements InterfaceC9040He0 {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;
        final /* synthetic */ AdaptyInternal this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20651(AdaptyInternal adaptyInternal, InterfaceC8489yF interfaceC8489yF) {
            super(3, interfaceC8489yF);
            this.this$0 = adaptyInternal;
        }

        @Override // p000.InterfaceC9040He0
        public final Object invoke(A90 a90, Throwable th, InterfaceC8489yF interfaceC8489yF) {
            C20651 c20651 = new C20651(this.this$0, interfaceC8489yF);
            c20651.L$0 = a90;
            c20651.L$1 = th;
            return c20651.invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            ProfileInteractor profileInteractor;
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            int i = this.label;
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                A90 a90 = (A90) this.L$0;
                Throwable th = (Throwable) this.L$1;
                AdaptyError adaptyError = th instanceof AdaptyError ? (AdaptyError) th : null;
                if ((adaptyError != null ? adaptyError.getAdaptyErrorCode() : null) != AdaptyErrorCode.NO_PURCHASES_TO_RESTORE) {
                    throw th;
                }
                profileInteractor = this.this$0.profileInteractor;
                InterfaceC13999y90 profile$default = ProfileInteractor.getProfile$default(profileInteractor, 0L, 1, null);
                this.L$0 = null;
                this.label = 1;
                if (C90.m1110w(this, profile$default, a90) == enumC1281TG) {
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

    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"Lcom/adapty/utils/AdaptyResult;", "Lcom/adapty/models/AdaptyProfile;", "result", "LTi2;", "invoke", "(Lcom/adapty/utils/AdaptyResult;)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.AdaptyInternal$restorePurchases$1$2 */
    public static final class C20662 extends EI0 implements Function1 {
        final /* synthetic */ ResultCallback<AdaptyProfile> $callback;
        final /* synthetic */ AnalyticsEvent.SDKMethodRequestData.Basic $requestEvent;
        final /* synthetic */ AdaptyInternal this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20662(AdaptyInternal adaptyInternal, AnalyticsEvent.SDKMethodRequestData.Basic basic, ResultCallback<AdaptyProfile> resultCallback) {
            super(1);
            this.this$0 = adaptyInternal;
            this.$requestEvent = basic;
            this.$callback = resultCallback;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((AdaptyResult<AdaptyProfile>) obj);
            return Ti2.f14964a;
        }

        public final void invoke(AdaptyResult<AdaptyProfile> adaptyResult) {
            AnalyticsTracker analyticsTracker;
            AbstractC10379bz0.m10865q(adaptyResult, "result");
            analyticsTracker = this.this$0.analyticsTracker;
            AnalyticsTracker.DefaultImpls.trackSystemEvent$default(analyticsTracker, AnalyticsEvent.SDKMethodResponseData.INSTANCE.create(this.$requestEvent, UtilsKt.errorOrNull(adaptyResult)), null, 2, null);
            this.$callback.onResult(adaptyResult);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyInternal$restorePurchases$1(AdaptyInternal adaptyInternal, AnalyticsEvent.SDKMethodRequestData.Basic basic, ResultCallback<AdaptyProfile> resultCallback, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = adaptyInternal;
        this.$requestEvent = basic;
        this.$callback = resultCallback;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new AdaptyInternal$restorePurchases$1(this.this$0, this.$requestEvent, this.$callback, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((AdaptyInternal$restorePurchases$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        PurchasesInteractor purchasesInteractor;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            purchasesInteractor = this.this$0.purchasesInteractor;
            InterfaceC13999y90 onSingleResult = UtilsKt.onSingleResult(new J90(purchasesInteractor.restorePurchases(), new C20651(this.this$0, null)), new C20662(this.this$0, this.$requestEvent, this.$callback));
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
