package com.adapty.internal.utils;

import com.ironsource.C5216o9;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.AbstractC13426uh0;
import p000.C10612dQ1;
import p000.EnumC1281TG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9040He0;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.utils.StoreCountryRetriever$getStoreCountryIfAvailable$1", m28806f = "StoreCountryRetriever.kt", m28807l = {31, 32, Sdk.SDKMetric.SDKMetricType.BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS_VALUE, Sdk.SDKMetric.SDKMetricType.AD_LOAD_TO_CALLBACK_ADO_DURATION_MS_VALUE, Sdk.SDKMetric.SDKMetricType.AD_CLICK_EVENT_VALUE, Sdk.SDKMetric.SDKMetricType.AD_REWARD_USER_VALUE}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"LA90;", "", "LTi2;", "<anonymous>", "(LA90;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class StoreCountryRetriever$getStoreCountryIfAvailable$1 extends P32 implements Function2 {
    final /* synthetic */ boolean $forceUpdate;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ StoreCountryRetriever this$0;

    @InterfaceC6427dM(m28805c = "com.adapty.internal.utils.StoreCountryRetriever$getStoreCountryIfAvailable$1$2", m28806f = "StoreCountryRetriever.kt", m28807l = {35}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m32050d2 = {"LA90;", "", "", "it", "LTi2;", "<anonymous>", "(LA90;Ljava/lang/Throwable;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.utils.StoreCountryRetriever$getStoreCountryIfAvailable$1$2 */
    public static final class C21932 extends P32 implements InterfaceC9040He0 {
        private /* synthetic */ Object L$0;
        int label;

        public C21932(InterfaceC8489yF interfaceC8489yF) {
            super(3, interfaceC8489yF);
        }

        @Override // p000.InterfaceC9040He0
        public final Object invoke(A90 a90, Throwable th, InterfaceC8489yF interfaceC8489yF) {
            C21932 c21932 = new C21932(interfaceC8489yF);
            c21932.L$0 = a90;
            return c21932.invokeSuspend(Ti2.f14964a);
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

    @InterfaceC6427dM(m28805c = "com.adapty.internal.utils.StoreCountryRetriever$getStoreCountryIfAvailable$1$3", m28806f = "StoreCountryRetriever.kt", m28807l = {}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"", C5216o9.f36910i, "LTi2;", "<anonymous>", "(Ljava/lang/String;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.utils.StoreCountryRetriever$getStoreCountryIfAvailable$1$3 */
    public static final class C21943 extends P32 implements Function2 {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ StoreCountryRetriever this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21943(StoreCountryRetriever storeCountryRetriever, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.this$0 = storeCountryRetriever;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            C21943 c21943 = new C21943(this.this$0, interfaceC8489yF);
            c21943.L$0 = obj;
            return c21943;
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            this.this$0.cachedStoreCountry = (String) this.L$0;
            obj2 = this.this$0.semaphore;
            ((C10612dQ1) obj2).m28821c();
            return Ti2.f14964a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(String str, InterfaceC8489yF interfaceC8489yF) {
            return ((C21943) create(str, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }
    }

    @InterfaceC6427dM(m28805c = "com.adapty.internal.utils.StoreCountryRetriever$getStoreCountryIfAvailable$1$7", m28806f = "StoreCountryRetriever.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.AD_BACKGROUND_BEFORE_IMPRESSION_VALUE}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m32050d2 = {"LA90;", "", "", "it", "LTi2;", "<anonymous>", "(LA90;Ljava/lang/Throwable;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.utils.StoreCountryRetriever$getStoreCountryIfAvailable$1$7 */
    public static final class C21957 extends P32 implements InterfaceC9040He0 {
        private /* synthetic */ Object L$0;
        int label;

        public C21957(InterfaceC8489yF interfaceC8489yF) {
            super(3, interfaceC8489yF);
        }

        @Override // p000.InterfaceC9040He0
        public final Object invoke(A90 a90, Throwable th, InterfaceC8489yF interfaceC8489yF) {
            C21957 c21957 = new C21957(interfaceC8489yF);
            c21957.L$0 = a90;
            return c21957.invokeSuspend(Ti2.f14964a);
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

    @InterfaceC6427dM(m28805c = "com.adapty.internal.utils.StoreCountryRetriever$getStoreCountryIfAvailable$1$8", m28806f = "StoreCountryRetriever.kt", m28807l = {}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"", C5216o9.f36910i, "LTi2;", "<anonymous>", "(Ljava/lang/String;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.utils.StoreCountryRetriever$getStoreCountryIfAvailable$1$8 */
    public static final class C21968 extends P32 implements Function2 {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ StoreCountryRetriever this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21968(StoreCountryRetriever storeCountryRetriever, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.this$0 = storeCountryRetriever;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            C21968 c21968 = new C21968(this.this$0, interfaceC8489yF);
            c21968.L$0 = obj;
            return c21968;
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            this.this$0.cachedStoreCountry = (String) this.L$0;
            obj2 = this.this$0.semaphore;
            ((C10612dQ1) obj2).m28821c();
            return Ti2.f14964a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(String str, InterfaceC8489yF interfaceC8489yF) {
            return ((C21968) create(str, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreCountryRetriever$getStoreCountryIfAvailable$1(boolean z, StoreCountryRetriever storeCountryRetriever, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$forceUpdate = z;
        this.this$0 = storeCountryRetriever;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        StoreCountryRetriever$getStoreCountryIfAvailable$1 storeCountryRetriever$getStoreCountryIfAvailable$1 = new StoreCountryRetriever$getStoreCountryIfAvailable$1(this.$forceUpdate, this.this$0, interfaceC8489yF);
        storeCountryRetriever$getStoreCountryIfAvailable$1.L$0 = obj;
        return storeCountryRetriever$getStoreCountryIfAvailable$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(A90 a90, InterfaceC8489yF interfaceC8489yF) {
        return ((StoreCountryRetriever$getStoreCountryIfAvailable$1) create(a90, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0050, code lost:
    
        if (((p000.C10612dQ1) r7).m28819a(r6) == r0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00bc, code lost:
    
        if (((p000.C10612dQ1) r7).m28819a(r6) == r0) goto L57;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x011c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x011b A[RETURN] */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.utils.StoreCountryRetriever$getStoreCountryIfAvailable$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
