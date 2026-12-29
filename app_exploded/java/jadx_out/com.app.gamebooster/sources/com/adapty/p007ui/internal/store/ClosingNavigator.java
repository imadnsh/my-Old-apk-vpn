package com.adapty.p007ui.internal.store;

import com.adapty.p007ui.internal.p008ui.NavigationEntry;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, m32050d2 = {"Lcom/adapty/ui/internal/store/ClosingNavigator;", "", "entry", "Lcom/adapty/ui/internal/ui/NavigationEntry;", "appearanceKey", "", "(Lcom/adapty/ui/internal/ui/NavigationEntry;Ljava/lang/String;)V", "getAppearanceKey", "()Ljava/lang/String;", "getEntry", "()Lcom/adapty/ui/internal/ui/NavigationEntry;", "component1", "component2", "copy", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* data */ class ClosingNavigator {
    private final String appearanceKey;
    private final NavigationEntry entry;

    public ClosingNavigator(NavigationEntry navigationEntry, String str) {
        AbstractC10379bz0.m10865q(navigationEntry, "entry");
        AbstractC10379bz0.m10865q(str, "appearanceKey");
        this.entry = navigationEntry;
        this.appearanceKey = str;
    }

    public static /* synthetic */ ClosingNavigator copy$default(ClosingNavigator closingNavigator, NavigationEntry navigationEntry, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            navigationEntry = closingNavigator.entry;
        }
        if ((i & 2) != 0) {
            str = closingNavigator.appearanceKey;
        }
        return closingNavigator.copy(navigationEntry, str);
    }

    /* renamed from: component1, reason: from getter */
    public final NavigationEntry getEntry() {
        return this.entry;
    }

    /* renamed from: component2, reason: from getter */
    public final String getAppearanceKey() {
        return this.appearanceKey;
    }

    public final ClosingNavigator copy(NavigationEntry entry, String appearanceKey) {
        AbstractC10379bz0.m10865q(entry, "entry");
        AbstractC10379bz0.m10865q(appearanceKey, "appearanceKey");
        return new ClosingNavigator(entry, appearanceKey);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClosingNavigator)) {
            return false;
        }
        ClosingNavigator closingNavigator = (ClosingNavigator) other;
        return AbstractC10379bz0.m10859k(this.entry, closingNavigator.entry) && AbstractC10379bz0.m10859k(this.appearanceKey, closingNavigator.appearanceKey);
    }

    public final String getAppearanceKey() {
        return this.appearanceKey;
    }

    public final NavigationEntry getEntry() {
        return this.entry;
    }

    public int hashCode() {
        return this.appearanceKey.hashCode() + (this.entry.hashCode() * 31);
    }

    public String toString() {
        return "ClosingNavigator(entry=" + this.entry + ", appearanceKey=" + this.appearanceKey + ")";
    }
}
