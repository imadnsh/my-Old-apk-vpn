package com.unity3d.ads.core.data.datasource;

import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC0685KG;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;
import p000.AbstractC13426uh0;
import p000.AbstractC1676ZI;
import p000.C0756LG;
import p000.C7507k0;
import p000.C8224uF;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\nR\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m32050d2 = {"Lcom/unity3d/ads/core/data/datasource/CachedFIdDataSource;", "Lcom/unity3d/ads/core/data/datasource/FIdDataSource;", "LKG;", "dispatcher", "dataSource", "<init>", "(LKG;Lcom/unity3d/ads/core/data/datasource/FIdDataSource;)V", "", "invoke", "()Ljava/lang/String;", "Lcom/unity3d/ads/core/data/datasource/FIdDataSource;", "Ljava/util/concurrent/atomic/AtomicBoolean;", C5126m4.i.f35993u, "Ljava/util/concurrent/atomic/AtomicBoolean;", "value", "Ljava/lang/String;", "LSG;", "scope", "LSG;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class CachedFIdDataSource implements FIdDataSource {
    private final FIdDataSource dataSource;
    private AtomicBoolean loaded;
    private InterfaceC1218SG scope;
    private volatile String value;

    @InterfaceC6427dM(m28805c = "com.unity3d.ads.core.data.datasource.CachedFIdDataSource$1", m28806f = "CachedFIdDataSource.kt", m28807l = {}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
    /* renamed from: com.unity3d.ads.core.data.datasource.CachedFIdDataSource$1 */
    public static final class C57431 extends P32 implements Function2 {
        int label;

        public C57431(InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            return CachedFIdDataSource.this.new C57431(interfaceC8489yF);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
            return ((C57431) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            CachedFIdDataSource cachedFIdDataSource = CachedFIdDataSource.this;
            cachedFIdDataSource.value = cachedFIdDataSource.dataSource.invoke();
            return Ti2.f14964a;
        }
    }

    public CachedFIdDataSource(AbstractC0685KG abstractC0685KG, FIdDataSource fIdDataSource) {
        AbstractC10379bz0.m10865q(abstractC0685KG, "dispatcher");
        AbstractC10379bz0.m10865q(fIdDataSource, "dataSource");
        this.dataSource = fIdDataSource;
        this.loaded = new AtomicBoolean(false);
        C8224uF m8913M = AbstractC1676ZI.m8913M(AbstractC1676ZI.m8923b(abstractC0685KG), new CachedFIdDataSource$special$$inlined$CoroutineExceptionHandler$1(C0756LG.f8560a));
        this.scope = m8913M;
        AbstractC13263th0.m34687G(m8913M, null, null, new C57431(null), 3).mo8849A(new C7507k0(this, 12));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 _init_$lambda$1(CachedFIdDataSource cachedFIdDataSource, Throwable th) {
        AbstractC1676ZI.m8932k(cachedFIdDataSource.scope, null);
        cachedFIdDataSource.loaded.set(true);
        return Ti2.f14964a;
    }

    @Override // com.unity3d.ads.core.data.datasource.FIdDataSource
    public String invoke() {
        if (this.loaded.get()) {
            return this.value;
        }
        return null;
    }
}
