package com.adapty.models;

import com.adapty.internal.crossplatform.AdaptyFlowPaywallTypeAdapterFactory;
import com.adapty.internal.domain.models.BackendProduct;
import com.adapty.internal.utils.UtilsKt;
import com.adapty.utils.ImmutableList;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.AbstractC8272uz;

@Metadata(m32049d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B?\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\fJ\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000e¨\u0006 "}, m32050d2 = {"Lcom/adapty/models/AdaptyFlowPaywall;", "", "id", "", "variationId", "name", "placement", "Lcom/adapty/models/AdaptyPlacement;", AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS, "", "Lcom/adapty/internal/domain/models/BackendProduct;", "webPurchaseUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/models/AdaptyPlacement;Ljava/util/List;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getPlacement", "()Lcom/adapty/models/AdaptyPlacement;", "getProducts$adapty_release", "()Ljava/util/List;", "getVariationId", "vendorProductIds", "Lcom/adapty/utils/ImmutableList;", "getVendorProductIds", "()Lcom/adapty/utils/ImmutableList;", "getWebPurchaseUrl$adapty_release", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class AdaptyFlowPaywall {
    private final String id;
    private final String name;
    private final AdaptyPlacement placement;
    private final List<BackendProduct> products;
    private final String variationId;
    private final String webPurchaseUrl;

    public AdaptyFlowPaywall(String str, String str2, String str3, AdaptyPlacement adaptyPlacement, List<BackendProduct> list, String str4) {
        AbstractC10379bz0.m10865q(str, "id");
        AbstractC10379bz0.m10865q(str2, "variationId");
        AbstractC10379bz0.m10865q(str3, "name");
        AbstractC10379bz0.m10865q(adaptyPlacement, "placement");
        AbstractC10379bz0.m10865q(list, AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS);
        this.id = str;
        this.variationId = str2;
        this.name = str3;
        this.placement = adaptyPlacement;
        this.products = list;
        this.webPurchaseUrl = str4;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!AdaptyFlowPaywall.class.equals(other != null ? other.getClass() : null)) {
            return false;
        }
        AbstractC10379bz0.m10863o(other, "null cannot be cast to non-null type com.adapty.models.AdaptyFlowPaywall");
        AdaptyFlowPaywall adaptyFlowPaywall = (AdaptyFlowPaywall) other;
        return AbstractC10379bz0.m10859k(this.id, adaptyFlowPaywall.id) && AbstractC10379bz0.m10859k(this.variationId, adaptyFlowPaywall.variationId) && AbstractC10379bz0.m10859k(this.name, adaptyFlowPaywall.name) && AbstractC10379bz0.m10859k(getVendorProductIds(), adaptyFlowPaywall.getVendorProductIds()) && AbstractC10379bz0.m10859k(this.placement, adaptyFlowPaywall.placement);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final AdaptyPlacement getPlacement() {
        return this.placement;
    }

    /* renamed from: getProducts$adapty_release, reason: from getter */
    public final /* synthetic */ List getProducts() {
        return this.products;
    }

    public final String getVariationId() {
        return this.variationId;
    }

    public final ImmutableList<String> getVendorProductIds() {
        List<BackendProduct> list = this.products;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((BackendProduct) it.next()).getVendorProductId());
        }
        return UtilsKt.immutableWithInterop(arrayList);
    }

    /* renamed from: getWebPurchaseUrl$adapty_release, reason: from getter */
    public final /* synthetic */ String getWebPurchaseUrl() {
        return this.webPurchaseUrl;
    }

    public int hashCode() {
        return this.placement.hashCode() + ((getVendorProductIds().hashCode() + AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(this.id.hashCode() * 31, 31, this.variationId), 31, this.name)) * 31);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.variationId;
        String str3 = this.name;
        ImmutableList<String> vendorProductIds = getVendorProductIds();
        AdaptyPlacement adaptyPlacement = this.placement;
        StringBuilder m34593k = AbstractC13186t92.m34593k("AdaptyFlowPaywall(id=", str, ", variationId=", str2, ", name=");
        m34593k.append(str3);
        m34593k.append(", vendorProductIds=");
        m34593k.append(vendorProductIds);
        m34593k.append(", placement=");
        m34593k.append(adaptyPlacement);
        m34593k.append(")");
        return m34593k.toString();
    }
}
