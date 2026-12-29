package com.adapty.internal.data.cloud;

import kotlin.Metadata;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.InterfaceC13999y90;

@Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"Ly90;", "", "Lcom/android/billingclient/api/Purchase;", "invoke", "()Ly90;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class StoreManager$queryActivePurchasesForType$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ String $type;
    final /* synthetic */ StoreManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreManager$queryActivePurchasesForType$1(StoreManager storeManager, String str) {
        super(0);
        this.this$0 = storeManager;
        this.$type = str;
    }

    @Override // p000.InterfaceC13254te0
    public final InterfaceC13999y90 invoke() {
        StoreHelper storeHelper;
        storeHelper = this.this$0.storeHelper;
        return storeHelper.queryActivePurchasesForType(this.$type);
    }
}
