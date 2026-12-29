package com.adapty.internal.data.cloud;

import com.adapty.errors.AdaptyError;
import com.adapty.errors.AdaptyErrorCode;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingConfig;
import com.android.billingclient.api.BillingConfigResponseListener;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.GetBillingConfigParams;
import com.android.billingclient.api.Purchase;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import p000.A90;
import p000.AbstractC0017AF;
import p000.AbstractC10369bv2;
import p000.AbstractC10379bz0;
import p000.C6556fK;
import p000.C7770nu;
import p000.EI0;
import p000.EnumC1281TG;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC7640lu;
import p000.InterfaceC8489yF;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n2\u0006\u0010\t\u001a\u00020\bH\u0082@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u00152\u0006\u0010\u0017\u001a\u00020\u0010¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u00150\u00182\u0006\u0010\u001c\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u00150\u00182\u0006\u0010\u001c\u001a\u00020\u0010¢\u0006\u0004\b \u0010\u001fJ\u001b\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00182\u0006\u0010!\u001a\u00020\u001d¢\u0006\u0004\b#\u0010$J\u001b\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0\u00182\u0006\u0010!\u001a\u00020\u001d¢\u0006\u0004\b%\u0010$J\u001d\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00182\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b&\u0010'J\u001d\u0010(\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010+\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006,"}, m32050d2 = {"Lcom/adapty/internal/data/cloud/StoreHelper;", "", "Lcom/android/billingclient/api/BillingClient;", "billingClient", "Lcom/adapty/internal/data/cloud/AnalyticsTracker;", "analyticsTracker", "<init>", "(Lcom/android/billingclient/api/BillingClient;Lcom/adapty/internal/data/cloud/AnalyticsTracker;)V", "Lcom/android/billingclient/api/GetBillingConfigParams;", "params", "Lkotlin/Pair;", "Lcom/android/billingclient/api/BillingResult;", "Lcom/android/billingclient/api/BillingConfig;", "getBillingConfigSync", "(Lcom/android/billingclient/api/GetBillingConfigParams;LyF;)Ljava/lang/Object;", "billingResult", "", "where", "Lcom/adapty/errors/AdaptyError;", "createException", "(Lcom/android/billingclient/api/BillingResult;Ljava/lang/String;)Lcom/adapty/errors/AdaptyError;", "", "productList", C5126m4.i.f35977m, "Ly90;", "Lcom/adapty/internal/data/cloud/ProductDetailsResult;", "queryProductDetailsForType", "(Ljava/util/List;Ljava/lang/String;)Ly90;", "type", "Lcom/android/billingclient/api/Purchase;", "queryActivePurchasesForType", "(Ljava/lang/String;)Ly90;", "queryActivePurchasesForTypeWithSync", FirebaseAnalytics.Event.PURCHASE, "LTi2;", "acknowledgePurchase", "(Lcom/android/billingclient/api/Purchase;)Ly90;", "consumePurchase", "getBillingConfig", "(Lcom/android/billingclient/api/GetBillingConfigParams;)Ly90;", "errorMessageFromBillingResult", "(Lcom/android/billingclient/api/BillingResult;Ljava/lang/String;)Ljava/lang/String;", "Lcom/android/billingclient/api/BillingClient;", "Lcom/adapty/internal/data/cloud/AnalyticsTracker;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class StoreHelper {
    private final AnalyticsTracker analyticsTracker;
    private final BillingClient billingClient;

    public StoreHelper(BillingClient billingClient, AnalyticsTracker analyticsTracker) {
        AbstractC10379bz0.m10865q(billingClient, "billingClient");
        AbstractC10379bz0.m10865q(analyticsTracker, "analyticsTracker");
        this.billingClient = billingClient;
        this.analyticsTracker = analyticsTracker;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AdaptyError createException(BillingResult billingResult, String where) {
        return new AdaptyError(null, errorMessageFromBillingResult(billingResult, where), AdaptyErrorCode.INSTANCE.fromBilling$adapty_release(billingResult.getResponseCode()), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getBillingConfigSync(GetBillingConfigParams getBillingConfigParams, InterfaceC8489yF interfaceC8489yF) {
        final C7770nu c7770nu = new C7770nu(1, AbstractC10369bv2.m10803y(interfaceC8489yF));
        c7770nu.m32863t();
        this.billingClient.getBillingConfigAsync(getBillingConfigParams, new BillingConfigResponseListener() { // from class: com.adapty.internal.data.cloud.StoreHelper$getBillingConfigSync$2$1

            @Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"", "it", "LTi2;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.internal.data.cloud.StoreHelper$getBillingConfigSync$2$1$1 */
            public static final class C21001 extends EI0 implements Function1 {
                public static final C21001 INSTANCE = new C21001();

                public C21001() {
                    super(1);
                }

                public final void invoke(Throwable th) {
                    AbstractC10379bz0.m10865q(th, "it");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return Ti2.f14964a;
                }
            }

            @Override // com.android.billingclient.api.BillingConfigResponseListener
            public final void onBillingConfigResponse(BillingResult billingResult, BillingConfig billingConfig) {
                AbstractC10379bz0.m10865q(billingResult, "billingResult");
                if (InterfaceC7640lu.this.isActive()) {
                    InterfaceC7640lu.this.mo30168f(new Pair(billingResult, billingConfig), C21001.INSTANCE);
                }
            }
        });
        Object m32862s = c7770nu.m32862s();
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        return m32862s;
    }

    public final InterfaceC13999y90 acknowledgePurchase(Purchase purchase) {
        AbstractC10379bz0.m10865q(purchase, FirebaseAnalytics.Event.PURCHASE);
        return new C6556fK(new StoreHelper$acknowledgePurchase$1(purchase, this, null));
    }

    public final InterfaceC13999y90 consumePurchase(Purchase purchase) {
        AbstractC10379bz0.m10865q(purchase, FirebaseAnalytics.Event.PURCHASE);
        return new C6556fK(new StoreHelper$consumePurchase$1(purchase, this, null));
    }

    public final String errorMessageFromBillingResult(BillingResult billingResult, String where) {
        AbstractC10379bz0.m10865q(billingResult, "billingResult");
        AbstractC10379bz0.m10865q(where, "where");
        int responseCode = billingResult.getResponseCode();
        String debugMessage = billingResult.getDebugMessage();
        AbstractC10379bz0.m10864p(debugMessage, "billingResult.debugMessage");
        if (debugMessage.length() <= 0) {
            debugMessage = null;
        }
        String concat = debugMessage != null ? ", debugMessage=".concat(debugMessage) : null;
        if (concat == null) {
            concat = "";
        }
        return "Play Market request failed " + where + ": responseCode=" + responseCode + concat;
    }

    public final InterfaceC13999y90 getBillingConfig(GetBillingConfigParams params) {
        AbstractC10379bz0.m10865q(params, "params");
        return new C6556fK(new StoreHelper$getBillingConfig$1(this, params, null));
    }

    public final InterfaceC13999y90 queryActivePurchasesForType(String type) {
        AbstractC10379bz0.m10865q(type, "type");
        return new C6556fK(new StoreHelper$queryActivePurchasesForType$1(type, this, null));
    }

    public final InterfaceC13999y90 queryActivePurchasesForTypeWithSync(String type) {
        AbstractC10379bz0.m10865q(type, "type");
        final InterfaceC13999y90 queryActivePurchasesForType = queryActivePurchasesForType(type);
        return new InterfaceC13999y90() { // from class: com.adapty.internal.data.cloud.StoreHelper$queryActivePurchasesForTypeWithSync$$inlined$map$1

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.internal.data.cloud.StoreHelper$queryActivePurchasesForTypeWithSync$$inlined$map$1$2 */
            public static final class C20992<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;

                @InterfaceC6427dM(m28805c = "com.adapty.internal.data.cloud.StoreHelper$queryActivePurchasesForTypeWithSync$$inlined$map$1$2", m28806f = "StoreManager.kt", m28807l = {223}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.internal.data.cloud.StoreHelper$queryActivePurchasesForTypeWithSync$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends AbstractC0017AF {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(InterfaceC8489yF interfaceC8489yF) {
                        super(interfaceC8489yF);
                    }

                    @Override // p000.AbstractC7556km
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C20992.this.emit(null, this);
                    }
                }

                public C20992(A90 a90) {
                    this.$this_unsafeFlow = a90;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                @Override // p000.A90
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r7, p000.InterfaceC8489yF r8) {
                    /*
                        r6 = this;
                        boolean r0 = r8 instanceof com.adapty.internal.data.cloud.StoreHelper$queryActivePurchasesForTypeWithSync$$inlined$map$1.C20992.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r8
                        com.adapty.internal.data.cloud.StoreHelper$queryActivePurchasesForTypeWithSync$$inlined$map$1$2$1 r0 = (com.adapty.internal.data.cloud.StoreHelper$queryActivePurchasesForTypeWithSync$$inlined$map$1.C20992.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.internal.data.cloud.StoreHelper$queryActivePurchasesForTypeWithSync$$inlined$map$1$2$1 r0 = new com.adapty.internal.data.cloud.StoreHelper$queryActivePurchasesForTypeWithSync$$inlined$map$1$2$1
                        r0.<init>(r8)
                    L18:
                        java.lang.Object r8 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r8)
                        goto L61
                    L27:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r8)
                        A90 r8 = r6.$this_unsafeFlow
                        java.util.List r7 = (java.util.List) r7
                        java.lang.Iterable r7 = (java.lang.Iterable) r7
                        java.util.ArrayList r2 = new java.util.ArrayList
                        r2.<init>()
                        java.util.Iterator r7 = r7.iterator()
                    L41:
                        boolean r4 = r7.hasNext()
                        if (r4 == 0) goto L58
                        java.lang.Object r4 = r7.next()
                        r5 = r4
                        com.android.billingclient.api.Purchase r5 = (com.android.billingclient.api.Purchase) r5
                        int r5 = r5.getPurchaseState()
                        if (r5 != r3) goto L41
                        r2.add(r4)
                        goto L41
                    L58:
                        r0.label = r3
                        java.lang.Object r7 = r8.emit(r2, r0)
                        if (r7 != r1) goto L61
                        return r1
                    L61:
                        Ti2 r7 = p000.Ti2.f14964a
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.data.cloud.StoreHelper$queryActivePurchasesForTypeWithSync$$inlined$map$1.C20992.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new C20992(a90), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
    }

    public final InterfaceC13999y90 queryProductDetailsForType(List<String> productList, String productType) {
        AbstractC10379bz0.m10865q(productList, "productList");
        AbstractC10379bz0.m10865q(productType, C5126m4.i.f35977m);
        return new C6556fK(new StoreHelper$queryProductDetailsForType$1(productList, productType, this, null));
    }
}
