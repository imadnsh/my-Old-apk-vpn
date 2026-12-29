package com.unity3d.ads.core.data.datasource;

import com.google.protobuf.AbstractC3086e;
import com.unity3d.ads.datastore.UniversalRequestStoreOuterClass;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC8264us;
import p000.EnumC1281TG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.data.datasource.UniversalRequestDataSource$set$2", m28806f = "UniversalRequestDataSource.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m32050d2 = {"<anonymous>", "Lcom/unity3d/ads/datastore/UniversalRequestStoreOuterClass$UniversalRequestStore;", "currentData"}, m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class UniversalRequestDataSource$set$2 extends P32 implements Function2 {
    final /* synthetic */ AbstractC8264us $data;
    final /* synthetic */ String $key;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UniversalRequestDataSource$set$2(String str, AbstractC8264us abstractC8264us, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$key = str;
        this.$data = abstractC8264us;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        UniversalRequestDataSource$set$2 universalRequestDataSource$set$2 = new UniversalRequestDataSource$set$2(this.$key, this.$data, interfaceC8489yF);
        universalRequestDataSource$set$2.L$0 = obj;
        return universalRequestDataSource$set$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(UniversalRequestStoreOuterClass.UniversalRequestStore universalRequestStore, InterfaceC8489yF interfaceC8489yF) {
        return ((UniversalRequestDataSource$set$2) create(universalRequestStore, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        UniversalRequestStoreOuterClass.UniversalRequestStore.Builder builder = (UniversalRequestStoreOuterClass.UniversalRequestStore.Builder) ((UniversalRequestStoreOuterClass.UniversalRequestStore) this.L$0).m36801toBuilder();
        builder.putUniversalRequestMap(this.$key, this.$data);
        AbstractC3086e build = builder.build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        return build;
    }
}
