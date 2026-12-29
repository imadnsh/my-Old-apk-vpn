package com.adapty.p007ui.internal.p008ui;

import com.adapty.p007ui.AdaptyUI;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\u001f"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/VisibleNavigator;", "", "navId", "", "config", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;", "entry", "Lcom/adapty/ui/internal/ui/NavigationEntry;", "isClosing", "", "closingKey", "(Ljava/lang/String;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;Lcom/adapty/ui/internal/ui/NavigationEntry;ZLjava/lang/String;)V", "getClosingKey", "()Ljava/lang/String;", "getConfig", "()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;", "getEntry", "()Lcom/adapty/ui/internal/ui/NavigationEntry;", "()Z", "getNavId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", C5266r2.f37146d, "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* data */ class VisibleNavigator {
    private final String closingKey;
    private final AdaptyUI.FlowConfiguration.NavigatorConfig config;
    private final NavigationEntry entry;
    private final boolean isClosing;
    private final String navId;

    public VisibleNavigator(String str, AdaptyUI.FlowConfiguration.NavigatorConfig navigatorConfig, NavigationEntry navigationEntry, boolean z, String str2) {
        AbstractC10379bz0.m10865q(str, "navId");
        AbstractC10379bz0.m10865q(navigatorConfig, "config");
        AbstractC10379bz0.m10865q(navigationEntry, "entry");
        this.navId = str;
        this.config = navigatorConfig;
        this.entry = navigationEntry;
        this.isClosing = z;
        this.closingKey = str2;
    }

    public static /* synthetic */ VisibleNavigator copy$default(VisibleNavigator visibleNavigator, String str, AdaptyUI.FlowConfiguration.NavigatorConfig navigatorConfig, NavigationEntry navigationEntry, boolean z, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = visibleNavigator.navId;
        }
        if ((i & 2) != 0) {
            navigatorConfig = visibleNavigator.config;
        }
        if ((i & 4) != 0) {
            navigationEntry = visibleNavigator.entry;
        }
        if ((i & 8) != 0) {
            z = visibleNavigator.isClosing;
        }
        if ((i & 16) != 0) {
            str2 = visibleNavigator.closingKey;
        }
        String str3 = str2;
        NavigationEntry navigationEntry2 = navigationEntry;
        return visibleNavigator.copy(str, navigatorConfig, navigationEntry2, z, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getNavId() {
        return this.navId;
    }

    /* renamed from: component2, reason: from getter */
    public final AdaptyUI.FlowConfiguration.NavigatorConfig getConfig() {
        return this.config;
    }

    /* renamed from: component3, reason: from getter */
    public final NavigationEntry getEntry() {
        return this.entry;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIsClosing() {
        return this.isClosing;
    }

    /* renamed from: component5, reason: from getter */
    public final String getClosingKey() {
        return this.closingKey;
    }

    public final VisibleNavigator copy(String navId, AdaptyUI.FlowConfiguration.NavigatorConfig config, NavigationEntry entry, boolean isClosing, String closingKey) {
        AbstractC10379bz0.m10865q(navId, "navId");
        AbstractC10379bz0.m10865q(config, "config");
        AbstractC10379bz0.m10865q(entry, "entry");
        return new VisibleNavigator(navId, config, entry, isClosing, closingKey);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VisibleNavigator)) {
            return false;
        }
        VisibleNavigator visibleNavigator = (VisibleNavigator) other;
        return AbstractC10379bz0.m10859k(this.navId, visibleNavigator.navId) && AbstractC10379bz0.m10859k(this.config, visibleNavigator.config) && AbstractC10379bz0.m10859k(this.entry, visibleNavigator.entry) && this.isClosing == visibleNavigator.isClosing && AbstractC10379bz0.m10859k(this.closingKey, visibleNavigator.closingKey);
    }

    public final String getClosingKey() {
        return this.closingKey;
    }

    public final AdaptyUI.FlowConfiguration.NavigatorConfig getConfig() {
        return this.config;
    }

    public final NavigationEntry getEntry() {
        return this.entry;
    }

    public final String getNavId() {
        return this.navId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = (this.entry.hashCode() + ((this.config.hashCode() + (this.navId.hashCode() * 31)) * 31)) * 31;
        boolean z = this.isClosing;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (hashCode + i) * 31;
        String str = this.closingKey;
        return i2 + (str == null ? 0 : str.hashCode());
    }

    public final boolean isClosing() {
        return this.isClosing;
    }

    public String toString() {
        String str = this.navId;
        AdaptyUI.FlowConfiguration.NavigatorConfig navigatorConfig = this.config;
        NavigationEntry navigationEntry = this.entry;
        boolean z = this.isClosing;
        String str2 = this.closingKey;
        StringBuilder sb = new StringBuilder("VisibleNavigator(navId=");
        sb.append(str);
        sb.append(", config=");
        sb.append(navigatorConfig);
        sb.append(", entry=");
        sb.append(navigationEntry);
        sb.append(", isClosing=");
        sb.append(z);
        sb.append(", closingKey=");
        return AbstractC0804Lz.m4595l(str2, ")", sb);
    }
}
