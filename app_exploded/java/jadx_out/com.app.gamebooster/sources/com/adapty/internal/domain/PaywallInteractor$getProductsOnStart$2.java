package com.adapty.internal.domain;

import com.adapty.internal.crossplatform.AdaptyFlowPaywallTypeAdapterFactory;
import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.cloud.StoreManager;
import com.adapty.internal.data.models.ProductPALMappings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.AbstractC13814x12;
import p000.AbstractC8207tz;
import p000.EnumC1281TG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.domain.PaywallInteractor$getProductsOnStart$2", m28806f = "PaywallInteractor.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00040\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0007\u0010\b"}, m32050d2 = {"Lcom/adapty/internal/data/models/ProductPALMappings;", AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS, "Ly90;", "Lkotlin/Pair;", "", "Lcom/android/billingclient/api/ProductDetails;", "Lcom/android/billingclient/api/UnfetchedProduct;", "<anonymous>", "(Lcom/adapty/internal/data/models/ProductPALMappings;)Ly90;"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class PaywallInteractor$getProductsOnStart$2 extends P32 implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PaywallInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaywallInteractor$getProductsOnStart$2(PaywallInteractor paywallInteractor, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = paywallInteractor;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        PaywallInteractor$getProductsOnStart$2 paywallInteractor$getProductsOnStart$2 = new PaywallInteractor$getProductsOnStart$2(this.this$0, interfaceC8489yF);
        paywallInteractor$getProductsOnStart$2.L$0 = obj;
        return paywallInteractor$getProductsOnStart$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProductPALMappings productPALMappings, InterfaceC8489yF interfaceC8489yF) {
        return ((PaywallInteractor$getProductsOnStart$2) create(productPALMappings, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        boolean z;
        StoreManager storeManager;
        CacheRepository cacheRepository;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        ProductPALMappings productPALMappings = (ProductPALMappings) this.L$0;
        z = this.this$0.allowLocalPAL;
        if (z) {
            cacheRepository = this.this$0.cacheRepository;
            cacheRepository.saveProductPALMappings(productPALMappings);
        }
        Set<String> keySet = productPALMappings.getItems().keySet();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = keySet.iterator();
        while (it.hasNext()) {
            Object obj2 = AbstractC13814x12.m35612X0((String) it.next(), new String[]{":"}, 6).get(0);
            if (((String) obj2).length() <= 0) {
                obj2 = null;
            }
            String str = (String) obj2;
            if (str != null) {
                arrayList.add(str);
            }
        }
        List<String> m34825u1 = AbstractC8207tz.m34825u1(arrayList);
        storeManager = this.this$0.storeManager;
        return storeManager.queryProductDetails(m34825u1, -1L);
    }
}
