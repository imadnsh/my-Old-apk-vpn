package com.adapty.internal.data.cloud;

import com.adapty.internal.domain.models.ProductType;
import com.adapty.internal.domain.models.PurchaseableProduct;
import com.android.billingclient.api.Purchase;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.InterfaceC13999y90;

@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"Ly90;", "LTi2;", "invoke", "()Ly90;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class StoreManager$acknowledgeOrConsume$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ PurchaseableProduct $product;
    final /* synthetic */ Purchase $purchase;
    final /* synthetic */ StoreManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreManager$acknowledgeOrConsume$1(PurchaseableProduct purchaseableProduct, StoreManager storeManager, Purchase purchase) {
        super(0);
        this.$product = purchaseableProduct;
        this.this$0 = storeManager;
        this.$purchase = purchase;
    }

    @Override // p000.InterfaceC13254te0
    public final InterfaceC13999y90 invoke() {
        StoreHelper storeHelper;
        StoreHelper storeHelper2;
        if (AbstractC10379bz0.m10859k(this.$product.getType(), ProductType.Consumable.INSTANCE.getNAME$adapty_release())) {
            storeHelper2 = this.this$0.storeHelper;
            return storeHelper2.consumePurchase(this.$purchase);
        }
        storeHelper = this.this$0.storeHelper;
        return storeHelper.acknowledgePurchase(this.$purchase);
    }
}
