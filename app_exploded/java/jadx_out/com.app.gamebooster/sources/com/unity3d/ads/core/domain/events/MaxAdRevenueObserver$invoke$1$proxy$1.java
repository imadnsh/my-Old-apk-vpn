package com.unity3d.ads.core.domain.events;

import android.os.Bundle;
import com.unity3d.ads.core.data.datasource.MaxAdRevenueListener;
import com.unity3d.services.core.reflection.CommunicatorSubscriberProxy;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C10319bf0;
import p000.InterfaceC8986Ge0;
import p000.InterfaceC9472Pe0;

@Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public /* synthetic */ class MaxAdRevenueObserver$invoke$1$proxy$1 implements CommunicatorSubscriberProxy.CommunicatorMessageListener, InterfaceC9472Pe0 {
    final /* synthetic */ MaxAdRevenueListener $tmp0;

    public MaxAdRevenueObserver$invoke$1$proxy$1(MaxAdRevenueListener maxAdRevenueListener) {
        this.$tmp0 = maxAdRevenueListener;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof CommunicatorSubscriberProxy.CommunicatorMessageListener) && (obj instanceof InterfaceC9472Pe0)) {
            return AbstractC10379bz0.m10859k(getFunctionDelegate(), ((InterfaceC9472Pe0) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // p000.InterfaceC9472Pe0
    public final InterfaceC8986Ge0 getFunctionDelegate() {
        return new C10319bf0(1, 0, MaxAdRevenueListener.class, this.$tmp0, "onMessageReceived", "onMessageReceived(Landroid/os/Bundle;)V");
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // com.unity3d.services.core.reflection.CommunicatorSubscriberProxy.CommunicatorMessageListener
    public final void onMessageReceived(Bundle bundle) {
        AbstractC10379bz0.m10865q(bundle, "p0");
        this.$tmp0.onMessageReceived(bundle);
    }
}
