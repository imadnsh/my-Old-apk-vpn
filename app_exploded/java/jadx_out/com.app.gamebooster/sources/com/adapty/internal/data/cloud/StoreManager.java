package com.adapty.internal.data.cloud;

import android.app.Activity;
import android.content.Context;
import com.adapty.errors.AdaptyError;
import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.cloud.AnalyticsTracker;
import com.adapty.internal.data.models.AnalyticsEvent;
import com.adapty.internal.data.models.PurchaseResult;
import com.adapty.internal.domain.models.ProductType;
import com.adapty.internal.domain.models.PurchaseableProduct;
import com.adapty.internal.utils.Logger;
import com.adapty.internal.utils.ReplacementModeMapper;
import com.adapty.internal.utils.UtilsKt;
import com.adapty.models.AdaptyPurchaseParameters;
import com.adapty.models.AdaptySubscriptionUpdateParameters;
import com.adapty.utils.AdaptyLogLevel;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingFlowParams;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.PendingPurchasesParams;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.ironsource.C5126m4;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.A90;
import p000.AbstractC0017AF;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC10794ea0;
import p000.AbstractC10938fQ1;
import p000.AbstractC7626li;
import p000.AbstractC8207tz;
import p000.C0587Iv;
import p000.C10775eQ1;
import p000.C12505p00;
import p000.C6556fK;
import p000.C90;
import p000.EnumC1281TG;
import p000.EnumC6392cr;
import p000.InterfaceC10122aQ1;
import p000.InterfaceC13254te0;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.J90;
import p000.O90;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00110\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0014J%\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00102\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u00102\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u001eJA\u0010\"\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u00110 0\u00102\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00170\u00112\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\"\u0010#J'\u0010)\u001a\u00020(2\u0006\u0010%\u001a\u00020$2\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010&H\u0016¢\u0006\u0004\b)\u0010*J#\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00102\u0006\u0010+\u001a\u00020\u00172\u0006\u0010,\u001a\u00020\u0017¢\u0006\u0004\b-\u0010.J=\u00109\u001a\u00020(2\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u0002032\u0016\u00108\u001a\u0012\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020(05j\u0002`7¢\u0006\u0004\b9\u0010:J#\u0010<\u001a\b\u0012\u0004\u0012\u00020(0\u00102\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010;\u001a\u000201¢\u0006\u0004\b<\u0010=J\u0015\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0010¢\u0006\u0004\b>\u0010?J%\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00102\u0006\u0010+\u001a\u00020\u00172\u0006\u0010,\u001a\u00020\u0017¢\u0006\u0004\b@\u0010.J+\u0010A\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u00102\u0006\u0010,\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\bA\u0010\u001aJ3\u0010D\u001a\b\u0012\u0004\u0012\u00020C0\u00102\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00170\u00112\u0006\u0010B\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\bD\u0010EJ7\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010F2\f\u0010G\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\f\u0010H\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0002¢\u0006\u0004\bI\u0010JJ3\u0010K\u001a\u00020(2\u0006\u0010%\u001a\u00020$2\u001a\u00108\u001a\u0016\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020(\u0018\u000105j\u0004\u0018\u0001`7H\u0002¢\u0006\u0004\bK\u0010LJ3\u0010K\u001a\u00020(2\u0006\u0010N\u001a\u00020M2\u001a\u00108\u001a\u0016\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020(\u0018\u000105j\u0004\u0018\u0001`7H\u0002¢\u0006\u0004\bK\u0010OJ'\u0010T\u001a\u00020S2\u000e\u0010P\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00112\u0006\u0010R\u001a\u00020QH\u0002¢\u0006\u0004\bT\u0010UJ+\u0010V\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00110\u00102\u0006\u0010,\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\bV\u0010\u001aJ\u0017\u0010W\u001a\u00020\u00172\u0006\u0010,\u001a\u00020\u0017H\u0002¢\u0006\u0004\bW\u0010XJ/\u0010[\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010F2\u0012\u0010Z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00100YH\u0002¢\u0006\u0004\b[\u0010\\J\u0015\u0010]\u001a\b\u0012\u0004\u0012\u00020(0\u0010H\u0002¢\u0006\u0004\b]\u0010?J\u0017\u0010_\u001a\u00020(*\u00020^H\u0082@ø\u0001\u0000¢\u0006\u0004\b_\u0010`J-\u0010a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010F*\b\u0012\u0004\u0012\u00028\u00000\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\ba\u0010bJ'\u0010d\u001a\u00020\n2\u0006\u0010N\u001a\u00020M2\u0006\u0010c\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\bd\u0010eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010gR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010hR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010iR\u0014\u0010j\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u0014\u0010m\u001a\u00020l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR*\u0010o\u001a\u0016\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020(\u0018\u000105j\u0004\u0018\u0001`78\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0014\u0010r\u001a\u00020q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010s\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006t"}, m32050d2 = {"Lcom/adapty/internal/data/cloud/StoreManager;", "Lcom/android/billingclient/api/PurchasesUpdatedListener;", "Landroid/content/Context;", "context", "Lcom/adapty/internal/data/cache/CacheRepository;", "cacheRepository", "Lcom/adapty/internal/utils/ReplacementModeMapper;", "replacementModeMapper", "Lcom/adapty/internal/data/cloud/AnalyticsTracker;", "analyticsTracker", "", "enablePendingPrepaidPlans", "<init>", "(Landroid/content/Context;Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/utils/ReplacementModeMapper;Lcom/adapty/internal/data/cloud/AnalyticsTracker;Z)V", "", "maxAttemptCount", "Ly90;", "", "Lcom/adapty/internal/data/models/PurchaseRecordModel;", "getPurchaseHistoryDataToRestore", "(J)Ly90;", "Lcom/android/billingclient/api/Purchase;", "queryActivePurchases", "", "transactionId", "findPurchaseForTransactionId", "(Ljava/lang/String;J)Ly90;", FirebaseAnalytics.Event.PURCHASE, "Lcom/android/billingclient/api/ProductDetails;", "findProductDetailsForPurchase", "(Lcom/android/billingclient/api/Purchase;J)Ly90;", "productList", "Lkotlin/Pair;", "Lcom/android/billingclient/api/UnfetchedProduct;", "queryProductDetails", "(Ljava/util/List;J)Ly90;", "Lcom/android/billingclient/api/BillingResult;", "billingResult", "", "purchases", "LTi2;", "onPurchasesUpdated", "(Lcom/android/billingclient/api/BillingResult;Ljava/util/List;)V", InAppPurchaseMetaData.KEY_PRODUCT_ID, "type", "queryInfoForProduct", "(Ljava/lang/String;Ljava/lang/String;)Ly90;", "Landroid/app/Activity;", "activity", "Lcom/adapty/internal/domain/models/PurchaseableProduct;", "purchaseableProduct", "Lcom/adapty/models/AdaptyPurchaseParameters;", "purchaseParams", "Lkotlin/Function1;", "Lcom/adapty/internal/data/models/PurchaseResult;", "Lcom/adapty/internal/data/cloud/MakePurchaseCallback;", "callback", "makePurchase", "(Landroid/app/Activity;Lcom/adapty/internal/domain/models/PurchaseableProduct;Lcom/adapty/models/AdaptyPurchaseParameters;Lkotlin/jvm/functions/Function1;)V", "product", "acknowledgeOrConsume", "(Lcom/android/billingclient/api/Purchase;Lcom/adapty/internal/domain/models/PurchaseableProduct;)Ly90;", "getStoreCountry", "()Ly90;", "findActivePurchaseForProduct", "getPurchaseHistoryDataToRestoreForType", C5126m4.i.f35977m, "Lcom/adapty/internal/data/cloud/ProductDetailsResult;", "queryProductDetailsForType", "(Ljava/util/List;Ljava/lang/String;J)Ly90;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "list1", "list2", "concatResults", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "onError", "(Lcom/android/billingclient/api/BillingResult;Lkotlin/jvm/functions/Function1;)V", "", "error", "(Ljava/lang/Throwable;Lkotlin/jvm/functions/Function1;)V", "purchasesList", "Lcom/adapty/models/AdaptySubscriptionUpdateParameters;", "subscriptionUpdateParams", "Lcom/android/billingclient/api/BillingFlowParams$SubscriptionUpdateParams;", "buildSubscriptionUpdateParams", "(Ljava/util/List;Lcom/adapty/models/AdaptySubscriptionUpdateParameters;)Lcom/android/billingclient/api/BillingFlowParams$SubscriptionUpdateParams;", "queryActivePurchasesForType", "extractGoogleType", "(Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/Function0;", "call", "onConnected", "(Lte0;)Ly90;", "restoreConnection", "Lcom/android/billingclient/api/BillingClient;", "startConnectionSync", "(Lcom/android/billingclient/api/BillingClient;LyF;)Ljava/lang/Object;", "retryOnConnectionError", "(Ly90;J)Ly90;", "attempt", "canRetry", "(Ljava/lang/Throwable;JJ)Z", "Lcom/adapty/internal/data/cache/CacheRepository;", "Lcom/adapty/internal/utils/ReplacementModeMapper;", "Lcom/adapty/internal/data/cloud/AnalyticsTracker;", "Z", "billingClient", "Lcom/android/billingclient/api/BillingClient;", "Lcom/adapty/internal/data/cloud/StoreHelper;", "storeHelper", "Lcom/adapty/internal/data/cloud/StoreHelper;", "makePurchaseCallback", "Lkotlin/jvm/functions/Function1;", "LaQ1;", "startConnectionSemaphore", "LaQ1;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class StoreManager implements PurchasesUpdatedListener {
    private final AnalyticsTracker analyticsTracker;
    private final BillingClient billingClient;
    private final CacheRepository cacheRepository;
    private final boolean enablePendingPrepaidPlans;
    private Function1 makePurchaseCallback;
    private final ReplacementModeMapper replacementModeMapper;
    private final InterfaceC10122aQ1 startConnectionSemaphore;
    private final StoreHelper storeHelper;

    public StoreManager(Context context, CacheRepository cacheRepository, ReplacementModeMapper replacementModeMapper, AnalyticsTracker analyticsTracker, boolean z) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(cacheRepository, "cacheRepository");
        AbstractC10379bz0.m10865q(replacementModeMapper, "replacementModeMapper");
        AbstractC10379bz0.m10865q(analyticsTracker, "analyticsTracker");
        this.cacheRepository = cacheRepository;
        this.replacementModeMapper = replacementModeMapper;
        this.analyticsTracker = analyticsTracker;
        this.enablePendingPrepaidPlans = z;
        BillingClient.Builder newBuilder = BillingClient.newBuilder(context);
        PendingPurchasesParams.Builder enableOneTimeProducts = PendingPurchasesParams.newBuilder().enableOneTimeProducts();
        if (z) {
            enableOneTimeProducts.enablePrepaidPlans();
        }
        BillingClient build = newBuilder.enablePendingPurchases(enableOneTimeProducts.build()).setListener(this).build();
        AbstractC10379bz0.m10864p(build, "newBuilder(context)\n    …er(this)\n        .build()");
        this.billingClient = build;
        this.storeHelper = new StoreHelper(build, analyticsTracker);
        int i = AbstractC10938fQ1.f44965a;
        this.startConnectionSemaphore = new C10775eQ1(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BillingFlowParams.SubscriptionUpdateParams buildSubscriptionUpdateParams(List<? extends Purchase> purchasesList, AdaptySubscriptionUpdateParameters subscriptionUpdateParams) {
        Object obj;
        BillingFlowParams.SubscriptionUpdateParams subscriptionUpdateParams2 = null;
        if (purchasesList != null) {
            Iterator<T> it = purchasesList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                List<String> products = ((Purchase) obj).getProducts();
                AbstractC10379bz0.m10864p(products, "it.products");
                if (AbstractC10379bz0.m10859k(AbstractC8207tz.m34797S0(products), subscriptionUpdateParams.getOldSubVendorProductId())) {
                    break;
                }
            }
            Purchase purchase = (Purchase) obj;
            if (purchase != null) {
                subscriptionUpdateParams2 = BillingFlowParams.SubscriptionUpdateParams.newBuilder().setOldPurchaseToken(purchase.getPurchaseToken()).setSubscriptionReplacementMode(this.replacementModeMapper.map(subscriptionUpdateParams.getReplacementMode())).build();
            }
        }
        if (subscriptionUpdateParams2 != null) {
            return subscriptionUpdateParams2;
        }
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.ERROR;
        if (logger.canLog(adaptyLogLevel.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel, "Can't launch flow to change subscription. Either subscription to change is inactive, or it was purchased from different Google account or from iOS", logger.getLogExecutor());
        }
        throw new AdaptyError(null, "Can't launch flow to change subscription. Either subscription to change is inactive, or it was purchased from different Google account or from iOS", AdaptyErrorCode.CURRENT_SUBSCRIPTION_TO_UPDATE_NOT_FOUND_IN_HISTORY, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean canRetry(Throwable error, long attempt, long maxAttemptCount) {
        if (0 <= maxAttemptCount && maxAttemptCount <= attempt) {
            return false;
        }
        if (error instanceof AdaptyError) {
            AdaptyError adaptyError = (AdaptyError) error;
            if (!(adaptyError.getOriginalError() instanceof IOException) && !AbstractC7626li.m32285d0(new AdaptyErrorCode[]{AdaptyErrorCode.BILLING_SERVICE_DISCONNECTED, AdaptyErrorCode.BILLING_SERVICE_UNAVAILABLE, AdaptyErrorCode.BILLING_NETWORK_ERROR}, adaptyError.getAdaptyErrorCode())) {
                if (adaptyError.getAdaptyErrorCode() == AdaptyErrorCode.BILLING_ERROR) {
                    Long valueOf = Long.valueOf(maxAttemptCount);
                    long longValue = valueOf.longValue();
                    if (0 > longValue || longValue >= 4) {
                        valueOf = null;
                    }
                    if ((valueOf != null ? valueOf.longValue() : 3L) > attempt) {
                        return true;
                    }
                }
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> List<T> concatResults(List<? extends T> list1, List<? extends T> list2) {
        ArrayList arrayList = new ArrayList(list1);
        arrayList.addAll(list2);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String extractGoogleType(String type) {
        return AbstractC10379bz0.m10859k(type, ProductType.Subscription.INSTANCE.getNAME$adapty_release()) ? "subs" : "inapp";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC13999y90 getPurchaseHistoryDataToRestoreForType(String type, long maxAttemptCount) {
        return retryOnConnectionError(onConnected(new StoreManager$getPurchaseHistoryDataToRestoreForType$1(this, type)), maxAttemptCount);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> InterfaceC13999y90 onConnected(InterfaceC13254te0 call) {
        InterfaceC13999y90 restoreConnection = restoreConnection();
        StoreManager$onConnected$$inlined$flatMapLatest$1 storeManager$onConnected$$inlined$flatMapLatest$1 = new StoreManager$onConnected$$inlined$flatMapLatest$1(null, call);
        int i = AbstractC10794ea0.f44237a;
        return new C0587Iv(storeManager$onConnected$$inlined$flatMapLatest$1, restoreConnection, C12505p00.f54523a, -2, EnumC6392cr.f42842a);
    }

    private final void onError(BillingResult billingResult, Function1 callback) {
        String errorMessageFromBillingResult = this.storeHelper.errorMessageFromBillingResult(billingResult, "on purchases updated");
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.ERROR;
        if (logger.canLog(adaptyLogLevel.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel, errorMessageFromBillingResult, logger.getLogExecutor());
        }
        if (callback != null) {
            callback.invoke(new PurchaseResult.Error(new AdaptyError(null, errorMessageFromBillingResult, AdaptyErrorCode.INSTANCE.fromBilling$adapty_release(billingResult.getResponseCode()), 1, null)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC13999y90 queryActivePurchasesForType(String type, long maxAttemptCount) {
        return retryOnConnectionError(onConnected(new StoreManager$queryActivePurchasesForType$1(this, type)), maxAttemptCount);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC13999y90 queryProductDetailsForType(List<String> productList, String productType, long maxAttemptCount) {
        return retryOnConnectionError(onConnected(new StoreManager$queryProductDetailsForType$1(this, productList, productType)), maxAttemptCount);
    }

    private final InterfaceC13999y90 restoreConnection() {
        return new O90(new C6556fK(new StoreManager$restoreConnection$1(this, null)), 1);
    }

    private final <T> InterfaceC13999y90 retryOnConnectionError(InterfaceC13999y90 interfaceC13999y90, long j) {
        return new J90(interfaceC13999y90, new StoreManager$retryOnConnectionError$1(this, j, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0079, code lost:
    
        if (r7.m32862s() != r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object startConnectionSync(com.android.billingclient.api.BillingClient r6, p000.InterfaceC8489yF r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.adapty.internal.data.cloud.StoreManager$startConnectionSync$1
            if (r0 == 0) goto L13
            r0 = r7
            com.adapty.internal.data.cloud.StoreManager$startConnectionSync$1 r0 = (com.adapty.internal.data.cloud.StoreManager$startConnectionSync$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.internal.data.cloud.StoreManager$startConnectionSync$1 r0 = new com.adapty.internal.data.cloud.StoreManager$startConnectionSync$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L46
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r6 = r0.L$1
            com.android.billingclient.api.BillingClient r6 = (com.android.billingclient.api.BillingClient) r6
            java.lang.Object r6 = r0.L$0
            com.adapty.internal.data.cloud.StoreManager r6 = (com.adapty.internal.data.cloud.StoreManager) r6
            p000.AbstractC13426uh0.m34954S(r7)
            goto L7c
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3a:
            java.lang.Object r6 = r0.L$1
            com.android.billingclient.api.BillingClient r6 = (com.android.billingclient.api.BillingClient) r6
            java.lang.Object r2 = r0.L$0
            com.adapty.internal.data.cloud.StoreManager r2 = (com.adapty.internal.data.cloud.StoreManager) r2
            p000.AbstractC13426uh0.m34954S(r7)
            goto L5b
        L46:
            p000.AbstractC13426uh0.m34954S(r7)
            aQ1 r7 = r5.startConnectionSemaphore
            r0.L$0 = r5
            r0.L$1 = r6
            r0.label = r4
            dQ1 r7 = (p000.C10612dQ1) r7
            java.lang.Object r7 = r7.m28819a(r0)
            if (r7 != r1) goto L5a
            goto L7b
        L5a:
            r2 = r5
        L5b:
            r0.L$0 = r2
            r0.L$1 = r6
            r0.label = r3
            nu r7 = new nu
            yF r0 = p000.AbstractC10369bv2.m10803y(r0)
            r7.<init>(r4, r0)
            r7.m32863t()
            com.adapty.internal.data.cloud.StoreManager$startConnectionSync$2$1 r0 = new com.adapty.internal.data.cloud.StoreManager$startConnectionSync$2$1
            r0.<init>()
            r6.startConnection(r0)
            java.lang.Object r6 = r7.m32862s()
            if (r6 != r1) goto L7c
        L7b:
            return r1
        L7c:
            Ti2 r6 = p000.Ti2.f14964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.data.cloud.StoreManager.startConnectionSync(com.android.billingclient.api.BillingClient, yF):java.lang.Object");
    }

    public final InterfaceC13999y90 acknowledgeOrConsume(Purchase purchase, PurchaseableProduct product) {
        AbstractC10379bz0.m10865q(purchase, FirebaseAnalytics.Event.PURCHASE);
        AbstractC10379bz0.m10865q(product, "product");
        return retryOnConnectionError(onConnected(new StoreManager$acknowledgeOrConsume$1(product, this, purchase)), 3L);
    }

    public final InterfaceC13999y90 findActivePurchaseForProduct(final String productId, String type) {
        AbstractC10379bz0.m10865q(productId, InAppPurchaseMetaData.KEY_PRODUCT_ID);
        AbstractC10379bz0.m10865q(type, "type");
        final InterfaceC13999y90 queryActivePurchasesForType = queryActivePurchasesForType(extractGoogleType(type), 3L);
        return new InterfaceC13999y90() { // from class: com.adapty.internal.data.cloud.StoreManager$findActivePurchaseForProduct$$inlined$map$1

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.internal.data.cloud.StoreManager$findActivePurchaseForProduct$$inlined$map$1$2 */
            public static final class C21012<T> implements A90 {
                final /* synthetic */ String $productId$inlined;
                final /* synthetic */ A90 $this_unsafeFlow;

                @InterfaceC6427dM(m28805c = "com.adapty.internal.data.cloud.StoreManager$findActivePurchaseForProduct$$inlined$map$1$2", m28806f = "StoreManager.kt", m28807l = {223}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.internal.data.cloud.StoreManager$findActivePurchaseForProduct$$inlined$map$1$2$1, reason: invalid class name */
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
                        return C21012.this.emit(null, this);
                    }
                }

                public C21012(A90 a90, String str) {
                    this.$this_unsafeFlow = a90;
                    this.$productId$inlined = str;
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
                        boolean r0 = r8 instanceof com.adapty.internal.data.cloud.StoreManager$findActivePurchaseForProduct$$inlined$map$1.C21012.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r8
                        com.adapty.internal.data.cloud.StoreManager$findActivePurchaseForProduct$$inlined$map$1$2$1 r0 = (com.adapty.internal.data.cloud.StoreManager$findActivePurchaseForProduct$$inlined$map$1.C21012.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.internal.data.cloud.StoreManager$findActivePurchaseForProduct$$inlined$map$1$2$1 r0 = new com.adapty.internal.data.cloud.StoreManager$findActivePurchaseForProduct$$inlined$map$1$2$1
                        r0.<init>(r8)
                    L18:
                        java.lang.Object r8 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r8)
                        goto L6f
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
                        java.util.Iterator r7 = r7.iterator()
                    L3c:
                        boolean r2 = r7.hasNext()
                        if (r2 == 0) goto L65
                        java.lang.Object r2 = r7.next()
                        r4 = r2
                        com.android.billingclient.api.Purchase r4 = (com.android.billingclient.api.Purchase) r4
                        int r5 = r4.getPurchaseState()
                        if (r5 != r3) goto L3c
                        java.util.List r4 = r4.getProducts()
                        java.lang.String r5 = "it.products"
                        p000.AbstractC10379bz0.m10864p(r4, r5)
                        java.lang.Object r4 = p000.AbstractC8207tz.m34797S0(r4)
                        java.lang.String r5 = r6.$productId$inlined
                        boolean r4 = p000.AbstractC10379bz0.m10859k(r4, r5)
                        if (r4 == 0) goto L3c
                        goto L66
                    L65:
                        r2 = 0
                    L66:
                        r0.label = r3
                        java.lang.Object r7 = r8.emit(r2, r0)
                        if (r7 != r1) goto L6f
                        return r1
                    L6f:
                        Ti2 r7 = p000.Ti2.f14964a
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.data.cloud.StoreManager$findActivePurchaseForProduct$$inlined$map$1.C21012.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new C21012(a90, productId), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
    }

    public final InterfaceC13999y90 findProductDetailsForPurchase(Purchase purchase, long maxAttemptCount) {
        AbstractC10379bz0.m10865q(purchase, FirebaseAnalytics.Event.PURCHASE);
        List<String> products = purchase.getProducts();
        AbstractC10379bz0.m10864p(products, "purchase.products");
        String str = (String) AbstractC8207tz.m34797S0(products);
        return str == null ? new C6556fK(null, 1) : C90.m1054F(queryProductDetailsForType(products, "subs", maxAttemptCount), new StoreManager$findProductDetailsForPurchase$1(this, products, maxAttemptCount, str, null));
    }

    public final InterfaceC13999y90 findPurchaseForTransactionId(String transactionId, long maxAttemptCount) {
        AbstractC10379bz0.m10865q(transactionId, "transactionId");
        return C90.m1054F(queryActivePurchasesForType("subs", maxAttemptCount), new StoreManager$findPurchaseForTransactionId$1(this, maxAttemptCount, transactionId, null));
    }

    public final InterfaceC13999y90 getPurchaseHistoryDataToRestore(long maxAttemptCount) {
        return C90.m1054F(getPurchaseHistoryDataToRestoreForType("subs", maxAttemptCount), new StoreManager$getPurchaseHistoryDataToRestore$1(this, maxAttemptCount, null));
    }

    public final InterfaceC13999y90 getStoreCountry() {
        final J90 j90 = new J90(onConnected(new StoreManager$getStoreCountry$1(this)), new StoreManager$getStoreCountry$2(null));
        return new InterfaceC13999y90() { // from class: com.adapty.internal.data.cloud.StoreManager$getStoreCountry$$inlined$map$1

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.internal.data.cloud.StoreManager$getStoreCountry$$inlined$map$1$2 */
            public static final class C21062<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;

                @InterfaceC6427dM(m28805c = "com.adapty.internal.data.cloud.StoreManager$getStoreCountry$$inlined$map$1$2", m28806f = "StoreManager.kt", m28807l = {223}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.internal.data.cloud.StoreManager$getStoreCountry$$inlined$map$1$2$1, reason: invalid class name */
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
                        return C21062.this.emit(null, this);
                    }
                }

                public C21062(A90 a90) {
                    this.$this_unsafeFlow = a90;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                @Override // p000.A90
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, p000.InterfaceC8489yF r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.adapty.internal.data.cloud.StoreManager$getStoreCountry$$inlined$map$1.C21062.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.adapty.internal.data.cloud.StoreManager$getStoreCountry$$inlined$map$1$2$1 r0 = (com.adapty.internal.data.cloud.StoreManager$getStoreCountry$$inlined$map$1.C21062.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.internal.data.cloud.StoreManager$getStoreCountry$$inlined$map$1$2$1 r0 = new com.adapty.internal.data.cloud.StoreManager$getStoreCountry$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r6)
                        goto L47
                    L27:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r6)
                        A90 r6 = r4.$this_unsafeFlow
                        com.android.billingclient.api.BillingConfig r5 = (com.android.billingclient.api.BillingConfig) r5
                        if (r5 == 0) goto L3d
                        java.lang.String r5 = r5.getCountryCode()
                        goto L3e
                    L3d:
                        r5 = 0
                    L3e:
                        r0.label = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L47
                        return r1
                    L47:
                        Ti2 r5 = p000.Ti2.f14964a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.data.cloud.StoreManager$getStoreCountry$$inlined$map$1.C21062.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new C21062(a90), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
    }

    public final void makePurchase(Activity activity, PurchaseableProduct purchaseableProduct, AdaptyPurchaseParameters purchaseParams, Function1 callback) {
        AbstractC10379bz0.m10865q(activity, "activity");
        AbstractC10379bz0.m10865q(purchaseableProduct, "purchaseableProduct");
        AbstractC10379bz0.m10865q(purchaseParams, "purchaseParams");
        AbstractC10379bz0.m10865q(callback, "callback");
        AdaptySubscriptionUpdateParameters subscriptionUpdateParams = purchaseParams.getSubscriptionUpdateParams();
        AnalyticsEvent.GoogleAPIRequestData.MakePurchase create = AnalyticsEvent.GoogleAPIRequestData.MakePurchase.INSTANCE.create(purchaseableProduct, subscriptionUpdateParams);
        AnalyticsTracker.DefaultImpls.trackSystemEvent$default(this.analyticsTracker, create, null, 2, null);
        UtilsKt.execute(new StoreManager$makePurchase$1(this, subscriptionUpdateParams, purchaseableProduct, create, callback, activity, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.billingclient.api.PurchasesUpdatedListener
    public void onPurchasesUpdated(BillingResult billingResult, List<Purchase> purchases) {
        AbstractC10379bz0.m10865q(billingResult, "billingResult");
        int responseCode = billingResult.getResponseCode();
        if (responseCode != 0) {
            if (responseCode != 1) {
                onError(billingResult, this.makePurchaseCallback);
                return;
            }
            Function1 function1 = this.makePurchaseCallback;
            if (function1 != null) {
                function1.invoke(PurchaseResult.Canceled.INSTANCE);
                return;
            }
            return;
        }
        Purchase purchase = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        if (purchases == null) {
            Function1 function12 = this.makePurchaseCallback;
            if (function12 != null) {
                function12.invoke(new PurchaseResult.Success(purchase, objArr4 == true ? 1 : 0, 3, objArr3 == true ? 1 : 0));
                return;
            }
            return;
        }
        for (Purchase purchase2 : purchases) {
            if (purchase2.getPurchaseState() == 1) {
                Function1 function13 = this.makePurchaseCallback;
                if (function13 != null) {
                    function13.invoke(new PurchaseResult.Success(purchase2, objArr2 == true ? 1 : 0, 2, objArr == true ? 1 : 0));
                }
            } else {
                Function1 function14 = this.makePurchaseCallback;
                if (function14 != null) {
                    function14.invoke(new PurchaseResult.Success(purchase2, PurchaseResult.Success.State.PENDING));
                }
            }
        }
    }

    public final InterfaceC13999y90 queryActivePurchases(long maxAttemptCount) {
        return C90.m1054F(queryActivePurchasesForType("subs", maxAttemptCount), new StoreManager$queryActivePurchases$1(this, maxAttemptCount, null));
    }

    public final InterfaceC13999y90 queryInfoForProduct(final String productId, String type) {
        AbstractC10379bz0.m10865q(productId, InAppPurchaseMetaData.KEY_PRODUCT_ID);
        AbstractC10379bz0.m10865q(type, "type");
        final InterfaceC13999y90 onConnected = onConnected(new StoreManager$queryInfoForProduct$1(this, productId, type));
        return new InterfaceC13999y90() { // from class: com.adapty.internal.data.cloud.StoreManager$queryInfoForProduct$$inlined$map$1

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.internal.data.cloud.StoreManager$queryInfoForProduct$$inlined$map$1$2 */
            public static final class C21092<T> implements A90 {
                final /* synthetic */ String $productId$inlined;
                final /* synthetic */ A90 $this_unsafeFlow;

                @InterfaceC6427dM(m28805c = "com.adapty.internal.data.cloud.StoreManager$queryInfoForProduct$$inlined$map$1$2", m28806f = "StoreManager.kt", m28807l = {223}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.internal.data.cloud.StoreManager$queryInfoForProduct$$inlined$map$1$2$1, reason: invalid class name */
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
                        return C21092.this.emit(null, this);
                    }
                }

                public C21092(A90 a90, String str) {
                    this.$this_unsafeFlow = a90;
                    this.$productId$inlined = str;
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
                        boolean r0 = r8 instanceof com.adapty.internal.data.cloud.StoreManager$queryInfoForProduct$$inlined$map$1.C21092.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r8
                        com.adapty.internal.data.cloud.StoreManager$queryInfoForProduct$$inlined$map$1$2$1 r0 = (com.adapty.internal.data.cloud.StoreManager$queryInfoForProduct$$inlined$map$1.C21092.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.internal.data.cloud.StoreManager$queryInfoForProduct$$inlined$map$1$2$1 r0 = new com.adapty.internal.data.cloud.StoreManager$queryInfoForProduct$$inlined$map$1$2$1
                        r0.<init>(r8)
                    L18:
                        java.lang.Object r8 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r8)
                        goto L68
                    L27:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r8)
                        A90 r8 = r6.$this_unsafeFlow
                        com.adapty.internal.data.cloud.ProductDetailsResult r7 = (com.adapty.internal.data.cloud.ProductDetailsResult) r7
                        java.util.List r7 = r7.getProductDetailsList()
                        java.lang.Iterable r7 = (java.lang.Iterable) r7
                        java.util.Iterator r7 = r7.iterator()
                    L40:
                        boolean r2 = r7.hasNext()
                        if (r2 == 0) goto L5a
                        java.lang.Object r2 = r7.next()
                        r4 = r2
                        com.android.billingclient.api.ProductDetails r4 = (com.android.billingclient.api.ProductDetails) r4
                        java.lang.String r4 = r4.getProductId()
                        java.lang.String r5 = r6.$productId$inlined
                        boolean r4 = p000.AbstractC10379bz0.m10859k(r4, r5)
                        if (r4 == 0) goto L40
                        goto L5b
                    L5a:
                        r2 = 0
                    L5b:
                        com.android.billingclient.api.ProductDetails r2 = (com.android.billingclient.api.ProductDetails) r2
                        if (r2 == 0) goto L6b
                        r0.label = r3
                        java.lang.Object r7 = r8.emit(r2, r0)
                        if (r7 != r1) goto L68
                        return r1
                    L68:
                        Ti2 r7 = p000.Ti2.f14964a
                        return r7
                    L6b:
                        com.adapty.errors.AdaptyError r0 = new com.adapty.errors.AdaptyError
                        com.adapty.errors.AdaptyErrorCode r3 = com.adapty.errors.AdaptyErrorCode.PRODUCT_NOT_FOUND
                        r4 = 1
                        r5 = 0
                        r1 = 0
                        java.lang.String r2 = "This product_id was not found with this purchase type"
                        r0.<init>(r1, r2, r3, r4, r5)
                        throw r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.data.cloud.StoreManager$queryInfoForProduct$$inlined$map$1.C21092.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new C21092(a90, productId), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
    }

    public final InterfaceC13999y90 queryProductDetails(List<String> productList, long maxAttemptCount) {
        AbstractC10379bz0.m10865q(productList, "productList");
        return C90.m1054F(queryProductDetailsForType(productList, "subs", maxAttemptCount), new StoreManager$queryProductDetails$1(this, productList, maxAttemptCount, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onError(Throwable error, Function1 callback) {
        String message = error.getMessage();
        if (message == null) {
            message = error.getLocalizedMessage();
        }
        if (message == null) {
            message = "Unknown billing error occured";
        }
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.ERROR;
        if (logger.canLog(adaptyLogLevel.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel, message, logger.getLogExecutor());
        }
        if (callback != null) {
            AdaptyError adaptyError = error instanceof AdaptyError ? (AdaptyError) error : null;
            if (adaptyError == null) {
                adaptyError = new AdaptyError(error, message, AdaptyErrorCode.UNKNOWN);
            }
            callback.invoke(new PurchaseResult.Error(adaptyError));
        }
    }
}
