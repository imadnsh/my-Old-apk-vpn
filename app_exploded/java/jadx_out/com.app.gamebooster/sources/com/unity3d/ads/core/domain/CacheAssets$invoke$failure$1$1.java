package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.model.AdObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13263th0;
import p000.AbstractC13426uh0;
import p000.AbstractC8272uz;
import p000.C12994s00;
import p000.C1517Wt;
import p000.C7758nl;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8235uQ;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.CacheAssets$invoke$failure$1$1", m28806f = "CacheAssets.kt", m28807l = {31}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"LSG;", "", "Lcom/unity3d/ads/core/data/model/CacheResult;", "<anonymous>", "(LSG;)Ljava/util/List;"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class CacheAssets$invoke$failure$1$1 extends P32 implements Function2 {
    final /* synthetic */ AdObject $adObject;
    final /* synthetic */ List<C1517Wt> $required;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CacheAssets this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CacheAssets$invoke$failure$1$1(List<C1517Wt> list, CacheAssets cacheAssets, AdObject adObject, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$required = list;
        this.this$0 = cacheAssets;
        this.$adObject = adObject;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        CacheAssets$invoke$failure$1$1 cacheAssets$invoke$failure$1$1 = new CacheAssets$invoke$failure$1$1(this.$required, this.this$0, this.$adObject, interfaceC8489yF);
        cacheAssets$invoke$failure$1$1.L$0 = obj;
        return cacheAssets$invoke$failure$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((CacheAssets$invoke$failure$1$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return obj;
        }
        AbstractC13426uh0.m34954S(obj);
        InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) this.L$0;
        List<C1517Wt> list = this.$required;
        CacheAssets cacheAssets = this.this$0;
        AdObject adObject = this.$adObject;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC13263th0.m34710c(interfaceC1218SG, new CacheAssets$invoke$failure$1$1$1$1(cacheAssets, (C1517Wt) it.next(), adObject, null)));
        }
        this.label = 1;
        Object m32808a = arrayList.isEmpty() ? C12994s00.f56619a : new C7758nl((InterfaceC8235uQ[]) arrayList.toArray(new InterfaceC8235uQ[0])).m32808a(this);
        return m32808a == enumC1281TG ? enumC1281TG : m32808a;
    }
}
