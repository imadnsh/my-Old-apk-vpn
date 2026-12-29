package com.adapty.internal.data.cloud;

import com.ironsource.mediationsdk.logger.IronSourceError;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0017AF;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;

@InterfaceC6427dM(m28805c = "com.adapty.internal.data.cloud.StoreManager", m28806f = "StoreManager.kt", m28807l = {390, IronSourceError.ERROR_BN_INSTANCE_INIT_EXCEPTION}, m28808m = "startConnectionSync")
@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class StoreManager$startConnectionSync$1 extends AbstractC0017AF {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StoreManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreManager$startConnectionSync$1(StoreManager storeManager, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.this$0 = storeManager;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object startConnectionSync;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        startConnectionSync = this.this$0.startConnectionSync(null, this);
        return startConnectionSync;
    }
}
