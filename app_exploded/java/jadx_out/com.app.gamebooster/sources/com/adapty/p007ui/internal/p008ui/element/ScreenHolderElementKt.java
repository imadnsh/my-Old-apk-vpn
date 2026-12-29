package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.p008ui.NavigationEntry;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\"\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002¨\u0006\u0007"}, m32050d2 = {"shouldPlayTransition", "", "previousEntry", "Lcom/adapty/ui/internal/ui/NavigationEntry;", "newEntry", "navigatorConfig", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ScreenHolderElementKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean shouldPlayTransition(NavigationEntry navigationEntry, NavigationEntry navigationEntry2, AdaptyUI.FlowConfiguration.NavigatorConfig navigatorConfig) {
        if (navigatorConfig == null || navigatorConfig.getTransitions().isEmpty() || navigationEntry2.getTransitionId() == null) {
            return false;
        }
        return (AbstractC10379bz0.m10859k(navigationEntry.getScreenInstanceId(), navigationEntry2.getScreenInstanceId()) && AbstractC10379bz0.m10859k(navigationEntry.getScreenType(), navigationEntry2.getScreenType()) && AbstractC10379bz0.m10859k(navigationEntry.getContextPath(), navigationEntry2.getContextPath())) ? false : true;
    }
}
