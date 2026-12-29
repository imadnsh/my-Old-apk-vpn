package com.unity3d.ads.core.data.datasource;

import android.os.Bundle;
import com.unity3d.ads.core.data.model.AdRevenueData;
import com.unity3d.ads.core.data.model.AdRevenueOrigin;
import com.unity3d.ads.core.domain.events.HandleAdRevenueEvent;
import com.unity3d.ads.core.log.Logger;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.EnumC1388Ux;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.data.datasource.MaxAdRevenueListener$onMessageReceived$2", m28806f = "MaxAdRevenueListener.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.SDK_INIT_API_VALUE}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class MaxAdRevenueListener$onMessageReceived$2 extends P32 implements Function2 {
    final /* synthetic */ Bundle $messageData;
    Object L$0;
    int label;
    final /* synthetic */ MaxAdRevenueListener this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaxAdRevenueListener$onMessageReceived$2(MaxAdRevenueListener maxAdRevenueListener, Bundle bundle, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = maxAdRevenueListener;
        this.$messageData = bundle;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new MaxAdRevenueListener$onMessageReceived$2(this.this$0, this.$messageData, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((MaxAdRevenueListener$onMessageReceived$2) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Logger logger;
        AdRevenueData parseRevenueBundle;
        Logger logger2;
        HandleAdRevenueEvent handleAdRevenueEvent;
        AdRevenueData adRevenueData;
        Logger logger3;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        try {
        } catch (Exception e) {
            logger = this.this$0.logger;
            logger.trace("Failed to process ad revenue event", e);
        }
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            parseRevenueBundle = this.this$0.parseRevenueBundle(this.$messageData);
            if (parseRevenueBundle == null) {
                logger2 = this.this$0.logger;
                Logger.DefaultImpls.trace$default(logger2, "Failed to parse revenue event", null, 2, null);
                return Ti2.f14964a;
            }
            handleAdRevenueEvent = this.this$0.handleAdRevenueEvent;
            EnumC1388Ux enumC1388Ux = EnumC1388Ux.MEDIATION_PROVIDER_MAX;
            AdRevenueOrigin adRevenueOrigin = AdRevenueOrigin.AUTOMATIC_COLLECTION;
            this.L$0 = parseRevenueBundle;
            this.label = 1;
            if (handleAdRevenueEvent.invoke(parseRevenueBundle, enumC1388Ux, adRevenueOrigin, this) == enumC1281TG) {
                return enumC1281TG;
            }
            adRevenueData = parseRevenueBundle;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            adRevenueData = (AdRevenueData) this.L$0;
            AbstractC13426uh0.m34954S(obj);
        }
        logger3 = this.this$0.logger;
        Logger.DefaultImpls.trace$default(logger3, "Ad revenue event sent: revenue=" + adRevenueData.getRevenue() + ", network=" + adRevenueData.getNetworkName(), null, 2, null);
        return Ti2.f14964a;
    }
}
