package com.adapty.internal;

import com.adapty.internal.domain.UserAcquisitionInteractor;
import com.adapty.internal.utils.UtilsKt;
import com.adapty.listeners.OnInstallationDetailsListener;
import com.adapty.models.AdaptyInstallationDetails;
import com.adapty.utils.AdaptyResult;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.AbstractC13426uh0;
import p000.C13511v91;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9040He0;
import p000.J90;
import p000.P32;
import p000.Q90;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.AdaptyInternal$onInstallationDetailsListener$1", m28806f = "AdaptyInternal.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.EMBEDDED_BROWSER_STORE_PRESENTED_VALUE}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyInternal$onInstallationDetailsListener$1 extends P32 implements Function2 {
    final /* synthetic */ OnInstallationDetailsListener $value;
    int label;
    final /* synthetic */ AdaptyInternal this$0;

    @InterfaceC6427dM(m28805c = "com.adapty.internal.AdaptyInternal$onInstallationDetailsListener$1$1", m28806f = "AdaptyInternal.kt", m28807l = {}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m32050d2 = {"LA90;", "Lcom/adapty/utils/AdaptyResult;", "Lcom/adapty/models/AdaptyInstallationDetails;", "", "it", "LTi2;", "<anonymous>", "(LA90;Ljava/lang/Throwable;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.AdaptyInternal$onInstallationDetailsListener$1$1 */
    public static final class C20601 extends P32 implements InterfaceC9040He0 {
        int label;

        public C20601(InterfaceC8489yF interfaceC8489yF) {
            super(3, interfaceC8489yF);
        }

        @Override // p000.InterfaceC9040He0
        public final Object invoke(A90 a90, Throwable th, InterfaceC8489yF interfaceC8489yF) {
            return new C20601(interfaceC8489yF).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return Ti2.f14964a;
        }
    }

    @InterfaceC6427dM(m28805c = "com.adapty.internal.AdaptyInternal$onInstallationDetailsListener$1$2", m28806f = "AdaptyInternal.kt", m28807l = {}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"Lcom/adapty/utils/AdaptyResult;", "Lcom/adapty/models/AdaptyInstallationDetails;", "result", "LTi2;", "<anonymous>", "(Lcom/adapty/utils/AdaptyResult;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.AdaptyInternal$onInstallationDetailsListener$1$2 */
    public static final class C20612 extends P32 implements Function2 {
        final /* synthetic */ OnInstallationDetailsListener $value;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20612(OnInstallationDetailsListener onInstallationDetailsListener, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.$value = onInstallationDetailsListener;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(OnInstallationDetailsListener onInstallationDetailsListener, AdaptyResult adaptyResult) {
            if (onInstallationDetailsListener != null) {
                if (adaptyResult instanceof AdaptyResult.Success) {
                    onInstallationDetailsListener.onInstallationDetailsSuccess((AdaptyInstallationDetails) ((AdaptyResult.Success) adaptyResult).getValue());
                } else if (adaptyResult instanceof AdaptyResult.Error) {
                    onInstallationDetailsListener.onInstallationDetailsFailure(((AdaptyResult.Error) adaptyResult).getError());
                }
            }
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            C20612 c20612 = new C20612(this.$value, interfaceC8489yF);
            c20612.L$0 = obj;
            return c20612;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(AdaptyResult<AdaptyInstallationDetails> adaptyResult, InterfaceC8489yF interfaceC8489yF) {
            return ((C20612) create(adaptyResult, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            int i = 0;
            UtilsKt.runOnMain(new RunnableC2075a(i, this.$value, (AdaptyResult) this.L$0));
            return Ti2.f14964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyInternal$onInstallationDetailsListener$1(AdaptyInternal adaptyInternal, OnInstallationDetailsListener onInstallationDetailsListener, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = adaptyInternal;
        this.$value = onInstallationDetailsListener;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new AdaptyInternal$onInstallationDetailsListener$1(this.this$0, this.$value, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((AdaptyInternal$onInstallationDetailsListener$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        UserAcquisitionInteractor userAcquisitionInteractor;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        Ti2 ti2 = Ti2.f14964a;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            userAcquisitionInteractor = this.this$0.userAcquisitionInteractor;
            J90 j90 = new J90(userAcquisitionInteractor.subscribeOnInstallRegistration(), new C20601(null));
            C20612 c20612 = new C20612(this.$value, null);
            this.label = 1;
            Object collect = j90.collect(new Q90(C13511v91.f58874a, c20612, 5), this);
            if (collect != EnumC1281TG.f14601a) {
                collect = ti2;
            }
            if (collect != EnumC1281TG.f14601a) {
                collect = ti2;
            }
            if (collect == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        return ti2;
    }
}
