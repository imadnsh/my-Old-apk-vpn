package com.adapty.p007ui.internal.store;

import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C13157t00;

@Metadata(m32049d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\u0003R2\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R.\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00180\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\f\u001a\u0004\b\u001a\u0010\u000e\"\u0004\b\u001b\u0010\u0010R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u00118F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0015¨\u0006\u001e"}, m32050d2 = {"Lcom/adapty/ui/internal/store/FlowRuntimeState;", "", "<init>", "()V", C5266r2.f37146d, "LTi2;", "adoptFrom", "(Lcom/adapty/ui/internal/store/FlowRuntimeState;)V", "clear", "", "", "jsSnapshot", "Ljava/util/Map;", "getJsSnapshot", "()Ljava/util/Map;", "setJsSnapshot", "(Ljava/util/Map;)V", "Lcom/adapty/ui/internal/store/NavigationState;", "navigation", "Lcom/adapty/ui/internal/store/NavigationState;", "getNavigation", "()Lcom/adapty/ui/internal/store/NavigationState;", "setNavigation", "(Lcom/adapty/ui/internal/store/NavigationState;)V", "Lcom/adapty/ui/internal/store/TimerSetCommand;", "timerCommands", "getTimerCommands", "setTimerCommands", "getRestorableNavigation", "restorableNavigation", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class FlowRuntimeState {
    private volatile Map<String, ? extends Object> jsSnapshot;
    private volatile NavigationState navigation;
    private volatile Map<String, TimerSetCommand> timerCommands = C13157t00.f57499a;

    public final void adoptFrom(FlowRuntimeState other) {
        AbstractC10379bz0.m10865q(other, C5266r2.f37146d);
        this.jsSnapshot = other.jsSnapshot;
        this.navigation = other.navigation;
        this.timerCommands = other.timerCommands;
    }

    public final void clear() {
        this.jsSnapshot = null;
        this.navigation = null;
        this.timerCommands = C13157t00.f57499a;
    }

    public final Map<String, Object> getJsSnapshot() {
        return this.jsSnapshot;
    }

    public final NavigationState getNavigation() {
        return this.navigation;
    }

    public final NavigationState getRestorableNavigation() {
        NavigationState navigationState = this.navigation;
        if (navigationState == null || navigationState.getEntries().isEmpty()) {
            return null;
        }
        return navigationState;
    }

    public final Map<String, TimerSetCommand> getTimerCommands() {
        return this.timerCommands;
    }

    public final void setJsSnapshot(Map<String, ? extends Object> map) {
        this.jsSnapshot = map;
    }

    public final void setNavigation(NavigationState navigationState) {
        this.navigation = navigationState;
    }

    public final void setTimerCommands(Map<String, TimerSetCommand> map) {
        AbstractC10379bz0.m10865q(map, "<set-?>");
        this.timerCommands = map;
    }
}
