package com.adapty.p007ui.internal.store;

import com.adapty.p007ui.AdaptyUI;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\u0010\u0006J\u0015\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\n\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/ui/internal/store/AssetsState;", "", "items", "", "", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "(Ljava/util/Map;)V", "getItems", "()Ljava/util/Map;", "component1", "copy", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* data */ class AssetsState {
    private final Map<String, AdaptyUI.FlowConfiguration.Asset> items;

    /* JADX WARN: Multi-variable type inference failed */
    public AssetsState(Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map) {
        AbstractC10379bz0.m10865q(map, "items");
        this.items = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AssetsState copy$default(AssetsState assetsState, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            map = assetsState.items;
        }
        return assetsState.copy(map);
    }

    public final Map<String, AdaptyUI.FlowConfiguration.Asset> component1() {
        return this.items;
    }

    public final AssetsState copy(Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> items) {
        AbstractC10379bz0.m10865q(items, "items");
        return new AssetsState(items);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AssetsState) && AbstractC10379bz0.m10859k(this.items, ((AssetsState) other).items);
    }

    public final Map<String, AdaptyUI.FlowConfiguration.Asset> getItems() {
        return this.items;
    }

    public int hashCode() {
        return this.items.hashCode();
    }

    public String toString() {
        return "AssetsState(items=" + this.items + ")";
    }
}
