package com.adapty.p007ui.internal.p008ui;

import android.app.Activity;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "Landroid/app/Activity;", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class FlowViewModelKt$buildEffectHandlers$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ FlowViewModel $vm;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowViewModelKt$buildEffectHandlers$1(FlowViewModel flowViewModel) {
        super(0);
        this.$vm = flowViewModel;
    }

    @Override // p000.InterfaceC13254te0
    public final Activity invoke() {
        InterfaceC13254te0 activityProvider = this.$vm.getActivityProvider();
        if (activityProvider != null) {
            return (Activity) activityProvider.invoke();
        }
        return null;
    }
}
