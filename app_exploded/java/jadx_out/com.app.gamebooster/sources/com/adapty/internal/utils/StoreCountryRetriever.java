package com.adapty.internal.utils;

import com.adapty.internal.data.cloud.StoreManager;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.AbstractC10938fQ1;
import p000.AbstractC13426uh0;
import p000.C10775eQ1;
import p000.C6556fK;
import p000.C90;
import p000.EnumC1281TG;
import p000.InterfaceC10122aQ1;
import p000.InterfaceC1218SG;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m32050d2 = {"Lcom/adapty/internal/utils/StoreCountryRetriever;", "", "Lcom/adapty/internal/data/cloud/StoreManager;", "storeManager", "<init>", "(Lcom/adapty/internal/data/cloud/StoreManager;)V", "", "forceUpdate", "Ly90;", "", "getStoreCountryIfAvailable", "(Z)Ly90;", "Lcom/adapty/internal/data/cloud/StoreManager;", "LaQ1;", "semaphore", "LaQ1;", "cachedStoreCountry", "Ljava/lang/String;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class StoreCountryRetriever {
    private volatile String cachedStoreCountry;
    private final InterfaceC10122aQ1 semaphore;
    private final StoreManager storeManager;

    @InterfaceC6427dM(m28805c = "com.adapty.internal.utils.StoreCountryRetriever$1", m28806f = "StoreCountryRetriever.kt", m28807l = {25}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.utils.StoreCountryRetriever$1 */
    public static final class C21921 extends P32 implements Function2 {
        int label;

        public C21921(InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            return StoreCountryRetriever.this.new C21921(interfaceC8489yF);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
            return ((C21921) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            int i = this.label;
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                InterfaceC13999y90 storeCountryIfAvailable = StoreCountryRetriever.this.getStoreCountryIfAvailable(true);
                this.label = 1;
                if (C90.m1105r(storeCountryIfAvailable, this) == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
            return Ti2.f14964a;
        }
    }

    public StoreCountryRetriever(StoreManager storeManager) {
        AbstractC10379bz0.m10865q(storeManager, "storeManager");
        this.storeManager = storeManager;
        int i = AbstractC10938fQ1.f44965a;
        this.semaphore = new C10775eQ1(1);
        UtilsKt.execute(new C21921(null));
    }

    public final InterfaceC13999y90 getStoreCountryIfAvailable(boolean forceUpdate) {
        return new C6556fK(new StoreCountryRetriever$getStoreCountryIfAvailable$1(forceUpdate, this, null));
    }
}
