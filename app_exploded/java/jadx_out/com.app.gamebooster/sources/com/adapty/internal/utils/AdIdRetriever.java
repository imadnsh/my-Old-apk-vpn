package com.adapty.internal.utils;

import android.content.Context;
import com.adapty.internal.data.cache.CacheRepository;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.A90;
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
import p000.InterfaceC9040He0;
import p000.J90;
import p000.P32;
import p000.Ti2;

@Metadata(m32049d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m32050d2 = {"Lcom/adapty/internal/utils/AdIdRetriever;", "", "", C5266r2.f37147e, "Landroid/content/Context;", "appContext", "Lcom/adapty/internal/data/cache/CacheRepository;", "cacheRepository", "<init>", "(ZLandroid/content/Context;Lcom/adapty/internal/data/cache/CacheRepository;)V", "Ly90;", "", "getAdIdIfAvailable", "()Ly90;", "Z", "Landroid/content/Context;", "Lcom/adapty/internal/data/cache/CacheRepository;", "LaQ1;", "adIdSemaphore", "LaQ1;", "cachedAdvertisingId", "Ljava/lang/String;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AdIdRetriever {
    private final InterfaceC10122aQ1 adIdSemaphore;
    private final Context appContext;
    private final CacheRepository cacheRepository;
    private volatile String cachedAdvertisingId;
    private final boolean disabled;

    @InterfaceC6427dM(m28805c = "com.adapty.internal.utils.AdIdRetriever$1", m28806f = "AdIdRetriever.kt", m28807l = {26}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.utils.AdIdRetriever$1 */
    public static final class C21771 extends P32 implements Function2 {
        int label;

        @InterfaceC6427dM(m28805c = "com.adapty.internal.utils.AdIdRetriever$1$1", m28806f = "AdIdRetriever.kt", m28807l = {26}, m28808m = "invokeSuspend")
        @Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m32050d2 = {"LA90;", "", "", "it", "LTi2;", "<anonymous>", "(LA90;Ljava/lang/Throwable;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
        /* renamed from: com.adapty.internal.utils.AdIdRetriever$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends P32 implements InterfaceC9040He0 {
            private /* synthetic */ Object L$0;
            int label;

            public AnonymousClass1(InterfaceC8489yF interfaceC8489yF) {
                super(3, interfaceC8489yF);
            }

            @Override // p000.InterfaceC9040He0
            public final Object invoke(A90 a90, Throwable th, InterfaceC8489yF interfaceC8489yF) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(interfaceC8489yF);
                anonymousClass1.L$0 = a90;
                return anonymousClass1.invokeSuspend(Ti2.f14964a);
            }

            @Override // p000.AbstractC7556km
            public final Object invokeSuspend(Object obj) {
                EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
                int i = this.label;
                if (i == 0) {
                    AbstractC13426uh0.m34954S(obj);
                    A90 a90 = (A90) this.L$0;
                    this.label = 1;
                    if (a90.emit("", this) == enumC1281TG) {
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

        public C21771(InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            return AdIdRetriever.this.new C21771(interfaceC8489yF);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
            return ((C21771) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            int i = this.label;
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                J90 j90 = new J90(AdIdRetriever.this.getAdIdIfAvailable(), new AnonymousClass1(null));
                this.label = 1;
                if (C90.m1105r(j90, this) == enumC1281TG) {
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

    public AdIdRetriever(boolean z, Context context, CacheRepository cacheRepository) {
        AbstractC10379bz0.m10865q(context, "appContext");
        AbstractC10379bz0.m10865q(cacheRepository, "cacheRepository");
        this.disabled = z;
        this.appContext = context;
        this.cacheRepository = cacheRepository;
        int i = AbstractC10938fQ1.f44965a;
        this.adIdSemaphore = new C10775eQ1(1);
        UtilsKt.execute(new C21771(null));
    }

    public final InterfaceC13999y90 getAdIdIfAvailable() {
        return new C6556fK(new AdIdRetriever$getAdIdIfAvailable$1(this, null));
    }
}
