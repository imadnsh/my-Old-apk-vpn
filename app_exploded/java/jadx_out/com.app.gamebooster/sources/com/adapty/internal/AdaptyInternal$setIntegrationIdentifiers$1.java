package com.adapty.internal;

import com.adapty.internal.data.cloud.AnalyticsTracker;
import com.adapty.internal.data.models.AnalyticsEvent;
import com.adapty.internal.domain.ProfileInteractor;
import com.adapty.internal.utils.UtilsKt;
import com.adapty.models.AdaptyIntegrationIdentifier;
import com.adapty.utils.AdaptyResult;
import com.adapty.utils.ErrorCallback;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C90;
import p000.EI0;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.AdaptyInternal$setIntegrationIdentifiers$1", m28806f = "AdaptyInternal.kt", m28807l = {577}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyInternal$setIntegrationIdentifiers$1 extends P32 implements Function2 {
    final /* synthetic */ ErrorCallback $callback;
    final /* synthetic */ List<AdaptyIntegrationIdentifier> $identifiers;
    final /* synthetic */ AnalyticsEvent.SDKMethodRequestData.SetIntegrationId $requestEvent;
    int label;
    final /* synthetic */ AdaptyInternal this$0;

    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0005\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"Lcom/adapty/utils/AdaptyResult;", "LTi2;", "result", "invoke", "(Lcom/adapty/utils/AdaptyResult;)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.AdaptyInternal$setIntegrationIdentifiers$1$1 */
    public static final class C20681 extends EI0 implements Function1 {
        final /* synthetic */ ErrorCallback $callback;
        final /* synthetic */ AnalyticsEvent.SDKMethodRequestData.SetIntegrationId $requestEvent;
        final /* synthetic */ AdaptyInternal this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20681(AdaptyInternal adaptyInternal, AnalyticsEvent.SDKMethodRequestData.SetIntegrationId setIntegrationId, ErrorCallback errorCallback) {
            super(1);
            this.this$0 = adaptyInternal;
            this.$requestEvent = setIntegrationId;
            this.$callback = errorCallback;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((AdaptyResult<Ti2>) obj);
            return Ti2.f14964a;
        }

        public final void invoke(AdaptyResult<Ti2> adaptyResult) {
            AnalyticsTracker analyticsTracker;
            AbstractC10379bz0.m10865q(adaptyResult, "result");
            analyticsTracker = this.this$0.analyticsTracker;
            AnalyticsTracker.DefaultImpls.trackSystemEvent$default(analyticsTracker, AnalyticsEvent.SDKMethodResponseData.INSTANCE.create(this.$requestEvent, UtilsKt.errorOrNull(adaptyResult)), null, 2, null);
            this.$callback.onResult(UtilsKt.errorOrNull(adaptyResult));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyInternal$setIntegrationIdentifiers$1(AdaptyInternal adaptyInternal, List<AdaptyIntegrationIdentifier> list, AnalyticsEvent.SDKMethodRequestData.SetIntegrationId setIntegrationId, ErrorCallback errorCallback, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = adaptyInternal;
        this.$identifiers = list;
        this.$requestEvent = setIntegrationId;
        this.$callback = errorCallback;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new AdaptyInternal$setIntegrationIdentifiers$1(this.this$0, this.$identifiers, this.$requestEvent, this.$callback, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((AdaptyInternal$setIntegrationIdentifiers$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        ProfileInteractor profileInteractor;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            profileInteractor = this.this$0.profileInteractor;
            InterfaceC13999y90 onSingleResult = UtilsKt.onSingleResult(profileInteractor.setIntegrationIdentifiers(this.$identifiers), new C20681(this.this$0, this.$requestEvent, this.$callback));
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
