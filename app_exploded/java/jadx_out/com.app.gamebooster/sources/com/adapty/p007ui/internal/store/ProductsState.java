package com.adapty.p007ui.internal.store;

import com.adapty.models.AdaptyPaywallProduct;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.C13972y00;

@Metadata(m32049d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B1\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\t¢\u0006\u0002\u0010\nJ\u0015\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\tHÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\tHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, m32050d2 = {"Lcom/adapty/ui/internal/store/ProductsState;", "", "items", "", "", "Lcom/adapty/models/AdaptyPaywallProduct;", "loadingStatus", "Lcom/adapty/ui/internal/store/LoadingStatus;", "pendingSelectedProductIds", "", "(Ljava/util/Map;Lcom/adapty/ui/internal/store/LoadingStatus;Ljava/util/Set;)V", "getItems", "()Ljava/util/Map;", "getLoadingStatus", "()Lcom/adapty/ui/internal/store/LoadingStatus;", "getPendingSelectedProductIds", "()Ljava/util/Set;", "component1", "component2", "component3", "copy", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* data */ class ProductsState {
    private final Map<String, AdaptyPaywallProduct> items;
    private final LoadingStatus loadingStatus;
    private final Set<String> pendingSelectedProductIds;

    public ProductsState(Map<String, AdaptyPaywallProduct> map, LoadingStatus loadingStatus, Set<String> set) {
        AbstractC10379bz0.m10865q(map, "items");
        AbstractC10379bz0.m10865q(loadingStatus, "loadingStatus");
        AbstractC10379bz0.m10865q(set, "pendingSelectedProductIds");
        this.items = map;
        this.loadingStatus = loadingStatus;
        this.pendingSelectedProductIds = set;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductsState copy$default(ProductsState productsState, Map map, LoadingStatus loadingStatus, Set set, int i, Object obj) {
        if ((i & 1) != 0) {
            map = productsState.items;
        }
        if ((i & 2) != 0) {
            loadingStatus = productsState.loadingStatus;
        }
        if ((i & 4) != 0) {
            set = productsState.pendingSelectedProductIds;
        }
        return productsState.copy(map, loadingStatus, set);
    }

    public final Map<String, AdaptyPaywallProduct> component1() {
        return this.items;
    }

    /* renamed from: component2, reason: from getter */
    public final LoadingStatus getLoadingStatus() {
        return this.loadingStatus;
    }

    public final Set<String> component3() {
        return this.pendingSelectedProductIds;
    }

    public final ProductsState copy(Map<String, AdaptyPaywallProduct> items, LoadingStatus loadingStatus, Set<String> pendingSelectedProductIds) {
        AbstractC10379bz0.m10865q(items, "items");
        AbstractC10379bz0.m10865q(loadingStatus, "loadingStatus");
        AbstractC10379bz0.m10865q(pendingSelectedProductIds, "pendingSelectedProductIds");
        return new ProductsState(items, loadingStatus, pendingSelectedProductIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductsState)) {
            return false;
        }
        ProductsState productsState = (ProductsState) other;
        return AbstractC10379bz0.m10859k(this.items, productsState.items) && AbstractC10379bz0.m10859k(this.loadingStatus, productsState.loadingStatus) && AbstractC10379bz0.m10859k(this.pendingSelectedProductIds, productsState.pendingSelectedProductIds);
    }

    public final Map<String, AdaptyPaywallProduct> getItems() {
        return this.items;
    }

    public final LoadingStatus getLoadingStatus() {
        return this.loadingStatus;
    }

    public final Set<String> getPendingSelectedProductIds() {
        return this.pendingSelectedProductIds;
    }

    public int hashCode() {
        return this.pendingSelectedProductIds.hashCode() + ((this.loadingStatus.hashCode() + (this.items.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "ProductsState(items=" + this.items + ", loadingStatus=" + this.loadingStatus + ", pendingSelectedProductIds=" + this.pendingSelectedProductIds + ")";
    }

    public /* synthetic */ ProductsState(Map map, LoadingStatus loadingStatus, Set set, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(map, loadingStatus, (i & 4) != 0 ? C13972y00.f60869a : set);
    }
}
