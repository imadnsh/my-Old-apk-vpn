package com.adapty.internal;

import android.app.Activity;
import android.net.Uri;
import com.adapty.errors.AdaptyError;
import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.crossplatform.AdaptyCallHandler;
import com.adapty.internal.crossplatform.WebPurchaseArgsTypeAdapterFactory;
import com.adapty.internal.data.cloud.AnalyticsTracker;
import com.adapty.internal.data.models.AnalyticsEvent;
import com.adapty.internal.domain.AuthInteractor;
import com.adapty.internal.domain.FlowInteractor;
import com.adapty.internal.domain.OnboardingInteractor;
import com.adapty.internal.domain.PaywallInteractor;
import com.adapty.internal.domain.ProfileInteractor;
import com.adapty.internal.domain.PurchasesInteractor;
import com.adapty.internal.domain.UserAcquisitionInteractor;
import com.adapty.internal.utils.AdaptyUiAccessor;
import com.adapty.internal.utils.LifecycleAwareRequestRunner;
import com.adapty.internal.utils.LifecycleManager;
import com.adapty.internal.utils.Logger;
import com.adapty.internal.utils.UtilsKt;
import com.adapty.listeners.OnInstallationDetailsListener;
import com.adapty.listeners.OnProfileUpdatedListener;
import com.adapty.models.AdaptyFlow;
import com.adapty.models.AdaptyFlowPaywall;
import com.adapty.models.AdaptyInstallationStatus;
import com.adapty.models.AdaptyIntegrationIdentifier;
import com.adapty.models.AdaptyOnboarding;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.models.AdaptyPlacementFetchPolicy;
import com.adapty.models.AdaptyProfile;
import com.adapty.models.AdaptyProfileParameters;
import com.adapty.models.AdaptyPurchaseParameters;
import com.adapty.models.AdaptyPurchaseResult;
import com.adapty.models.AdaptyWebPresentation;
import com.adapty.utils.AdaptyLogLevel;
import com.adapty.utils.AdaptyResult;
import com.adapty.utils.ErrorCallback;
import com.adapty.utils.FileLocation;
import com.adapty.utils.ResultCallback;
import com.adapty.utils.TimeInterval;
import com.adapty.utils.TransactionInfo;
import com.google.android.gms.ads.RequestConfiguration;
import com.ironsource.C3415H2;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC13426uh0;
import p000.AbstractC13814x12;
import p000.AbstractC7626li;
import p000.AbstractC8323vk;
import p000.AbstractC8432xM;
import p000.C11574jI1;
import p000.InterfaceC13254te0;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000 \u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001a\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b \u0010!J\u001b\u0010%\u001a\u00020\u001f2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"¢\u0006\u0004\b%\u0010&J\u001d\u0010*\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020'2\u0006\u0010$\u001a\u00020)¢\u0006\u0004\b*\u0010+J7\u0010/\u001a\u00020\u001f2\b\u0010,\u001a\u0004\u0018\u00010\u001d2\b\u0010-\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010)2\b\b\u0002\u0010.\u001a\u00020\u0018¢\u0006\u0004\b/\u00100J'\u00101\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020\u001d2\b\u0010-\u001a\u0004\u0018\u00010\u001d2\u0006\u0010$\u001a\u00020)¢\u0006\u0004\b1\u00102J\u0015\u00103\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020)¢\u0006\u0004\b3\u00104J3\u0010;\u001a\u00020\u001f2\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u0002072\u0006\u0010(\u001a\u0002092\f\u0010$\u001a\b\u0012\u0004\u0012\u00020:0\"¢\u0006\u0004\b;\u0010<J\u001b\u0010=\u001a\u00020\u001f2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"¢\u0006\u0004\b=\u0010&J3\u0010D\u001a\u00020\u001f2\u0006\u0010>\u001a\u00020\u001d2\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020A2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020C0\"¢\u0006\u0004\bD\u0010EJ+\u0010F\u001a\u00020\u001f2\u0006\u0010>\u001a\u00020\u001d2\u0006\u0010@\u001a\u00020?2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020C0\"¢\u0006\u0004\bF\u0010GJA\u0010K\u001a\u00020\u001f2\u0006\u0010H\u001a\u00020C2\b\u0010I\u001a\u0004\u0018\u00010\u001d2\u0006\u0010B\u001a\u00020A2\u0018\u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00010J0\"¢\u0006\u0004\bK\u0010LJ[\u0010K\u001a\u00020\u001f\"\u0004\b\u0000\u0010M2\u0006\u0010H\u001a\u00020C2\b\u0010I\u001a\u0004\u0018\u00010\u001d2\u0006\u0010B\u001a\u00020A2\u001e\u0010O\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00010J\u0012\u0004\u0012\u00028\u00000N2\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000\"¢\u0006\u0004\bK\u0010PJ\u001f\u0010Q\u001a\u00020\u001f2\u0006\u0010H\u001a\u00020C2\b\u0010$\u001a\u0004\u0018\u00010)¢\u0006\u0004\bQ\u0010RJ;\u0010U\u001a\u00020\u001f2\u0006\u0010H\u001a\u00020C2\u0006\u0010S\u001a\u00020\u001d2\u0012\u0010T\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00010J2\b\u0010$\u001a\u0004\u0018\u00010)¢\u0006\u0004\bU\u0010VJ)\u0010X\u001a\u00020\u001f2\u0006\u0010H\u001a\u00020C2\u0012\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002070W0\"¢\u0006\u0004\bX\u0010YJ)\u0010X\u001a\u00020\u001f2\u0006\u0010[\u001a\u00020Z2\u0012\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002070W0\"¢\u0006\u0004\bX\u0010\\J;\u0010^\u001a\u00020\u001f2\u0006\u0010>\u001a\u00020\u001d2\u0006\u0010I\u001a\u00020\u001d2\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020A2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020]0\"¢\u0006\u0004\b^\u0010_J3\u0010`\u001a\u00020\u001f2\u0006\u0010>\u001a\u00020\u001d2\u0006\u0010I\u001a\u00020\u001d2\u0006\u0010@\u001a\u00020?2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020]0\"¢\u0006\u0004\b`\u0010aJ\u001f\u0010d\u001a\u00020\u001f2\u0006\u0010c\u001a\u00020b2\b\u0010$\u001a\u0004\u0018\u00010)¢\u0006\u0004\bd\u0010eJ/\u0010k\u001a\u00020\u001f2\u0006\u0010f\u001a\u00020]2\b\u0010g\u001a\u0004\u0018\u00010\u001d2\u0006\u0010i\u001a\u00020h2\u0006\u0010j\u001a\u00020\u0018¢\u0006\u0004\bk\u0010lJ1\u0010n\u001a\u00020\u001f2\u0012\u0010m\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00010J2\u0006\u0010c\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020)¢\u0006\u0004\bn\u0010oJ%\u0010n\u001a\u00020\u001f2\u0006\u0010p\u001a\u00020\u001d2\u0006\u0010c\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020)¢\u0006\u0004\bn\u00102J#\u0010s\u001a\u00020\u001f2\f\u0010r\u001a\b\u0012\u0004\u0012\u00020q0W2\u0006\u0010$\u001a\u00020)¢\u0006\u0004\bs\u0010tJ\u001b\u0010v\u001a\u00020\u001f2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020u0\"¢\u0006\u0004\bv\u0010&J-\u0010z\u001a\u00020\u001f2\u0006\u0010x\u001a\u00020w2\b\u0010y\u001a\u0004\u0018\u00010\u001d2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"¢\u0006\u0004\bz\u0010{J#\u0010}\u001a\u00020\u001f2\u0006\u00108\u001a\u0002072\f\u0010$\u001a\b\u0012\u0004\u0012\u00020|0\"¢\u0006\u0004\b}\u0010~J1\u0010\u0081\u0001\u001a\u00020\u001f2\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u0002072\u0007\u0010\u0080\u0001\u001a\u00020\u007f2\u0006\u0010$\u001a\u00020)¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J#\u0010}\u001a\u00020\u001f2\u0006\u0010[\u001a\u00020Z2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020|0\"¢\u0006\u0004\b}\u0010\\J1\u0010\u0081\u0001\u001a\u00020\u001f2\u0006\u00106\u001a\u0002052\u0006\u0010[\u001a\u00020Z2\u0007\u0010\u0080\u0001\u001a\u00020\u007f2\u0006\u0010$\u001a\u00020)¢\u0006\u0006\b\u0081\u0001\u0010\u0083\u0001J7\u0010n\u001a\u00020\u001f2\u0006\u0010c\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020)2\u0015\u0010\u0086\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u001f0\u0085\u00010\u0084\u0001H\u0002¢\u0006\u0005\bn\u0010\u0087\u0001J\u0012\u0010\u0088\u0001\u001a\u00020\u001fH\u0002¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u0012\u0010\u008a\u0001\u001a\u00020\u001fH\u0002¢\u0006\u0006\b\u008a\u0001\u0010\u0089\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010\u008b\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010\u008c\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u008d\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010\u008e\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010\u008f\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010\u0090\u0001R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010\u0091\u0001R\u0015\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010\u0092\u0001R\u0015\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010\u0093\u0001R\u0015\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0015\u0010\u0094\u0001R\u0015\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0017\u0010\u0095\u0001R\u0015\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0019\u0010\u0096\u0001R\u0015\u0010\u001a\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001a\u0010\u0096\u0001R8\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0097\u00012\n\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0097\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001\"\u0006\b\u009d\u0001\u0010\u009e\u0001R8\u0010 \u0001\u001a\u0005\u0018\u00010\u009f\u00012\n\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u009f\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b \u0001\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001\"\u0006\b¤\u0001\u0010¥\u0001¨\u0006¦\u0001"}, m32050d2 = {"Lcom/adapty/internal/AdaptyInternal;", "", "Lcom/adapty/internal/domain/AuthInteractor;", "authInteractor", "Lcom/adapty/internal/domain/ProfileInteractor;", "profileInteractor", "Lcom/adapty/internal/domain/PurchasesInteractor;", "purchasesInteractor", "Lcom/adapty/internal/domain/PaywallInteractor;", "paywallInteractor", "Lcom/adapty/internal/domain/OnboardingInteractor;", "onboardingInteractor", "Lcom/adapty/internal/domain/UserAcquisitionInteractor;", "userAcquisitionInteractor", "Lcom/adapty/internal/data/cloud/AnalyticsTracker;", "analyticsTracker", "Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;", "lifecycleAwareRequestRunner", "Lcom/adapty/internal/utils/LifecycleManager;", "lifecycleManager", "Lcom/adapty/internal/utils/AdaptyUiAccessor;", "adaptyUiAccessor", "Lcom/adapty/internal/domain/FlowInteractor;", "flowInteractor", "", "isObserverMode", "ipAddressCollectionDisabled", "<init>", "(Lcom/adapty/internal/domain/AuthInteractor;Lcom/adapty/internal/domain/ProfileInteractor;Lcom/adapty/internal/domain/PurchasesInteractor;Lcom/adapty/internal/domain/PaywallInteractor;Lcom/adapty/internal/domain/OnboardingInteractor;Lcom/adapty/internal/domain/UserAcquisitionInteractor;Lcom/adapty/internal/data/cloud/AnalyticsTracker;Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;Lcom/adapty/internal/utils/LifecycleManager;Lcom/adapty/internal/utils/AdaptyUiAccessor;Lcom/adapty/internal/domain/FlowInteractor;ZZ)V", "", "appKey", "LTi2;", "init", "(Ljava/lang/String;)V", "Lcom/adapty/utils/ResultCallback;", "Lcom/adapty/models/AdaptyProfile;", "callback", "getProfile", "(Lcom/adapty/utils/ResultCallback;)V", "Lcom/adapty/models/AdaptyProfileParameters;", "params", "Lcom/adapty/utils/ErrorCallback;", "updateProfile", "(Lcom/adapty/models/AdaptyProfileParameters;Lcom/adapty/utils/ErrorCallback;)V", "customerUserId", "obfuscatedAccountId", "isInitialActivation", "activate", "(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/utils/ErrorCallback;Z)V", AdaptyCallHandler.IDENTIFY, "(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/utils/ErrorCallback;)V", AdaptyCallHandler.LOGOUT, "(Lcom/adapty/utils/ErrorCallback;)V", "Landroid/app/Activity;", "activity", "Lcom/adapty/models/AdaptyPaywallProduct;", "product", "Lcom/adapty/models/AdaptyPurchaseParameters;", "Lcom/adapty/models/AdaptyPurchaseResult;", "makePurchase", "(Landroid/app/Activity;Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/models/AdaptyPurchaseParameters;Lcom/adapty/utils/ResultCallback;)V", "restorePurchases", "id", "Lcom/adapty/models/AdaptyPlacementFetchPolicy;", "fetchPolicy", "Lcom/adapty/utils/TimeInterval;", C3415H2.f28559t, "Lcom/adapty/models/AdaptyFlow;", "getFlow", "(Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;Lcom/adapty/utils/TimeInterval;Lcom/adapty/utils/ResultCallback;)V", "getFlowForDefaultAudience", "(Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;Lcom/adapty/utils/ResultCallback;)V", "flow", "locale", "", "getFlowViewConfiguration", "(Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;Lcom/adapty/utils/TimeInterval;Lcom/adapty/utils/ResultCallback;)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/Function1;", "transform", "(Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;Lcom/adapty/utils/TimeInterval;Lkotlin/jvm/functions/Function1;Lcom/adapty/utils/ResultCallback;)V", "logShowFlow", "(Lcom/adapty/models/AdaptyFlow;Lcom/adapty/utils/ErrorCallback;)V", "viewConfigurationId", "eventProperties", "logFlowEvent", "(Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;Ljava/util/Map;Lcom/adapty/utils/ErrorCallback;)V", "", "getPaywallProducts", "(Lcom/adapty/models/AdaptyFlow;Lcom/adapty/utils/ResultCallback;)V", "Lcom/adapty/models/AdaptyFlowPaywall;", WebPurchaseArgsTypeAdapterFactory.PAYWALL, "(Lcom/adapty/models/AdaptyFlowPaywall;Lcom/adapty/utils/ResultCallback;)V", "Lcom/adapty/models/AdaptyOnboarding;", "getOnboarding", "(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;Lcom/adapty/utils/TimeInterval;Lcom/adapty/utils/ResultCallback;)V", "getOnboardingForDefaultAudience", "(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;Lcom/adapty/utils/ResultCallback;)V", "Lcom/adapty/utils/FileLocation;", "source", "setFallback", "(Lcom/adapty/utils/FileLocation;Lcom/adapty/utils/ErrorCallback;)V", "onboarding", "screenName", "", "screenOrder", "isLastScreen", "logShowOnboardingInternal", "(Lcom/adapty/models/AdaptyOnboarding;Ljava/lang/String;IZ)V", "attribution", "updateAttribution", "(Ljava/util/Map;Ljava/lang/String;Lcom/adapty/utils/ErrorCallback;)V", "attributionJson", "Lcom/adapty/models/AdaptyIntegrationIdentifier;", "identifiers", "setIntegrationIdentifiers", "(Ljava/util/List;Lcom/adapty/utils/ErrorCallback;)V", "Lcom/adapty/models/AdaptyInstallationStatus;", "getCurrentInstallationStatus", "Lcom/adapty/utils/TransactionInfo;", "transactionInfo", "variationId", "reportTransaction", "(Lcom/adapty/utils/TransactionInfo;Ljava/lang/String;Lcom/adapty/utils/ResultCallback;)V", "Landroid/net/Uri;", "createWebPaywallUrl", "(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/utils/ResultCallback;)V", "Lcom/adapty/models/AdaptyWebPresentation;", "presentation", "openWebPaywall", "(Landroid/app/Activity;Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/models/AdaptyWebPresentation;Lcom/adapty/utils/ErrorCallback;)V", "(Landroid/app/Activity;Lcom/adapty/models/AdaptyFlowPaywall;Lcom/adapty/models/AdaptyWebPresentation;Lcom/adapty/utils/ErrorCallback;)V", "Lkotlin/Function0;", "Ly90;", "updateFlow", "(Ljava/lang/String;Lcom/adapty/utils/ErrorCallback;Lte0;)V", "setupStartRequests", "()V", "handleNewSession", "Lcom/adapty/internal/domain/AuthInteractor;", "Lcom/adapty/internal/domain/ProfileInteractor;", "Lcom/adapty/internal/domain/PurchasesInteractor;", "Lcom/adapty/internal/domain/PaywallInteractor;", "Lcom/adapty/internal/domain/OnboardingInteractor;", "Lcom/adapty/internal/domain/UserAcquisitionInteractor;", "Lcom/adapty/internal/data/cloud/AnalyticsTracker;", "Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;", "Lcom/adapty/internal/utils/LifecycleManager;", "Lcom/adapty/internal/utils/AdaptyUiAccessor;", "Lcom/adapty/internal/domain/FlowInteractor;", "Z", "Lcom/adapty/listeners/OnProfileUpdatedListener;", "value", "onProfileUpdatedListener", "Lcom/adapty/listeners/OnProfileUpdatedListener;", "getOnProfileUpdatedListener", "()Lcom/adapty/listeners/OnProfileUpdatedListener;", "setOnProfileUpdatedListener", "(Lcom/adapty/listeners/OnProfileUpdatedListener;)V", "Lcom/adapty/listeners/OnInstallationDetailsListener;", "onInstallationDetailsListener", "Lcom/adapty/listeners/OnInstallationDetailsListener;", "getOnInstallationDetailsListener", "()Lcom/adapty/listeners/OnInstallationDetailsListener;", "setOnInstallationDetailsListener", "(Lcom/adapty/listeners/OnInstallationDetailsListener;)V", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyInternal {
    private final AdaptyUiAccessor adaptyUiAccessor;
    private final AnalyticsTracker analyticsTracker;
    private final AuthInteractor authInteractor;
    private final FlowInteractor flowInteractor;
    private final boolean ipAddressCollectionDisabled;
    private final boolean isObserverMode;
    private final LifecycleAwareRequestRunner lifecycleAwareRequestRunner;
    private final LifecycleManager lifecycleManager;
    private OnInstallationDetailsListener onInstallationDetailsListener;
    private OnProfileUpdatedListener onProfileUpdatedListener;
    private final OnboardingInteractor onboardingInteractor;
    private final PaywallInteractor paywallInteractor;
    private final ProfileInteractor profileInteractor;
    private final PurchasesInteractor purchasesInteractor;
    private final UserAcquisitionInteractor userAcquisitionInteractor;

    public AdaptyInternal(AuthInteractor authInteractor, ProfileInteractor profileInteractor, PurchasesInteractor purchasesInteractor, PaywallInteractor paywallInteractor, OnboardingInteractor onboardingInteractor, UserAcquisitionInteractor userAcquisitionInteractor, AnalyticsTracker analyticsTracker, LifecycleAwareRequestRunner lifecycleAwareRequestRunner, LifecycleManager lifecycleManager, AdaptyUiAccessor adaptyUiAccessor, FlowInteractor flowInteractor, boolean z, boolean z2) {
        AbstractC10379bz0.m10865q(authInteractor, "authInteractor");
        AbstractC10379bz0.m10865q(profileInteractor, "profileInteractor");
        AbstractC10379bz0.m10865q(purchasesInteractor, "purchasesInteractor");
        AbstractC10379bz0.m10865q(paywallInteractor, "paywallInteractor");
        AbstractC10379bz0.m10865q(onboardingInteractor, "onboardingInteractor");
        AbstractC10379bz0.m10865q(userAcquisitionInteractor, "userAcquisitionInteractor");
        AbstractC10379bz0.m10865q(analyticsTracker, "analyticsTracker");
        AbstractC10379bz0.m10865q(lifecycleAwareRequestRunner, "lifecycleAwareRequestRunner");
        AbstractC10379bz0.m10865q(lifecycleManager, "lifecycleManager");
        AbstractC10379bz0.m10865q(adaptyUiAccessor, "adaptyUiAccessor");
        AbstractC10379bz0.m10865q(flowInteractor, "flowInteractor");
        this.authInteractor = authInteractor;
        this.profileInteractor = profileInteractor;
        this.purchasesInteractor = purchasesInteractor;
        this.paywallInteractor = paywallInteractor;
        this.onboardingInteractor = onboardingInteractor;
        this.userAcquisitionInteractor = userAcquisitionInteractor;
        this.analyticsTracker = analyticsTracker;
        this.lifecycleAwareRequestRunner = lifecycleAwareRequestRunner;
        this.lifecycleManager = lifecycleManager;
        this.adaptyUiAccessor = adaptyUiAccessor;
        this.flowInteractor = flowInteractor;
        this.isObserverMode = z;
        this.ipAddressCollectionDisabled = z2;
    }

    public static /* synthetic */ void activate$default(AdaptyInternal adaptyInternal, String str, String str2, ErrorCallback errorCallback, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            errorCallback = null;
        }
        if ((i & 8) != 0) {
            z = true;
        }
        adaptyInternal.activate(str, str2, errorCallback, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleNewSession() {
        UtilsKt.execute(new AdaptyInternal$handleNewSession$1(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupStartRequests() {
        UtilsKt.execute(new AdaptyInternal$setupStartRequests$1(this, null));
    }

    public final void activate(String customerUserId, String obfuscatedAccountId, ErrorCallback callback, boolean isInitialActivation) {
        AnalyticsEvent.SDKMethodRequestData create;
        if (isInitialActivation) {
            create = AnalyticsEvent.SDKMethodRequestData.Activate.INSTANCE.create(this.isObserverMode, this.ipAddressCollectionDisabled, customerUserId != null);
        } else {
            create = AnalyticsEvent.SDKMethodRequestData.INSTANCE.create(AdaptyCallHandler.LOGOUT);
        }
        AnalyticsEvent.SDKMethodRequestData sDKMethodRequestData = create;
        AnalyticsTracker.DefaultImpls.trackSystemEvent$default(this.analyticsTracker, sDKMethodRequestData, null, 2, null);
        UtilsKt.execute(new AdaptyInternal$activate$1(this, customerUserId, obfuscatedAccountId, sDKMethodRequestData, callback, isInitialActivation, null));
        UtilsKt.execute(new AdaptyInternal$activate$2(this, null));
    }

    public final void createWebPaywallUrl(AdaptyPaywallProduct product, ResultCallback<Uri> callback) {
        Object m34972o;
        AbstractC10379bz0.m10865q(product, "product");
        AbstractC10379bz0.m10865q(callback, "callback");
        try {
            callback.onResult(new AdaptyResult.Success(this.paywallInteractor.createWebPaywallUrl(product)));
            m34972o = Ti2.f14964a;
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a == null) {
            return;
        }
        callback.onResult(new AdaptyResult.Error(UtilsKt.asAdaptyError(m31478a)));
    }

    public final void getCurrentInstallationStatus(ResultCallback<AdaptyInstallationStatus> callback) {
        AbstractC10379bz0.m10865q(callback, "callback");
        AnalyticsEvent.SDKMethodRequestData.Basic create = AnalyticsEvent.SDKMethodRequestData.INSTANCE.create(AdaptyCallHandler.GET_CURRENT_INSTALLATION_STATUS);
        AnalyticsTracker.DefaultImpls.trackSystemEvent$default(this.analyticsTracker, create, null, 2, null);
        UtilsKt.execute(new AdaptyInternal$getCurrentInstallationStatus$1(this, create, callback, null));
    }

    public final void getFlow(String id, AdaptyPlacementFetchPolicy fetchPolicy, TimeInterval loadTimeout, ResultCallback<AdaptyFlow> callback) {
        AbstractC10379bz0.m10865q(id, "id");
        AbstractC10379bz0.m10865q(fetchPolicy, "fetchPolicy");
        AbstractC10379bz0.m10865q(loadTimeout, C3415H2.f28559t);
        AbstractC10379bz0.m10865q(callback, "callback");
        AnalyticsEvent.SDKMethodRequestData.GetFlow create = AnalyticsEvent.SDKMethodRequestData.GetFlow.INSTANCE.create(id, fetchPolicy, UtilsKt.toMillis(loadTimeout));
        AnalyticsTracker.DefaultImpls.trackSystemEvent$default(this.analyticsTracker, create, null, 2, null);
        UtilsKt.execute(new AdaptyInternal$getFlow$1(this, id, fetchPolicy, loadTimeout, create, callback, null));
    }

    public final void getFlowForDefaultAudience(String id, AdaptyPlacementFetchPolicy fetchPolicy, ResultCallback<AdaptyFlow> callback) {
        AbstractC10379bz0.m10865q(id, "id");
        AbstractC10379bz0.m10865q(fetchPolicy, "fetchPolicy");
        AbstractC10379bz0.m10865q(callback, "callback");
        AnalyticsEvent.SDKMethodRequestData.Basic create = AnalyticsEvent.SDKMethodRequestData.INSTANCE.create(AdaptyCallHandler.GET_FLOW_FOR_DEFAULT_AUDIENCE);
        AnalyticsTracker.DefaultImpls.trackSystemEvent$default(this.analyticsTracker, create, null, 2, null);
        UtilsKt.execute(new AdaptyInternal$getFlowForDefaultAudience$1(this, id, fetchPolicy, create, callback, null));
    }

    public final void getFlowViewConfiguration(AdaptyFlow flow, String locale, TimeInterval loadTimeout, ResultCallback<Map<String, Object>> callback) {
        AbstractC10379bz0.m10865q(flow, "flow");
        AbstractC10379bz0.m10865q(loadTimeout, C3415H2.f28559t);
        AbstractC10379bz0.m10865q(callback, "callback");
        AnalyticsEvent.SDKMethodRequestData.Basic create = AnalyticsEvent.SDKMethodRequestData.INSTANCE.create("get_flow_builder");
        AnalyticsTracker.DefaultImpls.trackSystemEvent$default(this.analyticsTracker, create, null, 2, null);
        if (flow.hasViewConfiguration()) {
            UtilsKt.execute(new AdaptyInternal$getFlowViewConfiguration$2(this, flow, locale, loadTimeout, create, callback, null));
            return;
        }
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.ERROR;
        if (logger.canLog(adaptyLogLevel.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel, "View configuration has not been found for the requested flow", logger.getLogExecutor());
        }
        AdaptyError adaptyError = new AdaptyError(null, "View configuration has not been found for the requested flow", AdaptyErrorCode.WRONG_PARAMETER, 1, null);
        AnalyticsTracker.DefaultImpls.trackSystemEvent$default(this.analyticsTracker, AnalyticsEvent.SDKMethodResponseData.INSTANCE.create(create, adaptyError), null, 2, null);
        callback.onResult(new AdaptyResult.Error(adaptyError));
    }

    public final OnInstallationDetailsListener getOnInstallationDetailsListener() {
        return this.onInstallationDetailsListener;
    }

    public final OnProfileUpdatedListener getOnProfileUpdatedListener() {
        return this.onProfileUpdatedListener;
    }

    public final void getOnboarding(String id, String locale, AdaptyPlacementFetchPolicy fetchPolicy, TimeInterval loadTimeout, ResultCallback<AdaptyOnboarding> callback) {
        AbstractC10379bz0.m10865q(id, "id");
        AbstractC10379bz0.m10865q(locale, "locale");
        AbstractC10379bz0.m10865q(fetchPolicy, "fetchPolicy");
        AbstractC10379bz0.m10865q(loadTimeout, C3415H2.f28559t);
        AbstractC10379bz0.m10865q(callback, "callback");
        AnalyticsEvent.SDKMethodRequestData.GetOnboarding create = AnalyticsEvent.SDKMethodRequestData.GetOnboarding.INSTANCE.create(id, locale, fetchPolicy, UtilsKt.toMillis(loadTimeout));
        AnalyticsTracker.DefaultImpls.trackSystemEvent$default(this.analyticsTracker, create, null, 2, null);
        UtilsKt.execute(new AdaptyInternal$getOnboarding$1(this, id, locale, fetchPolicy, loadTimeout, create, callback, null));
    }

    public final void getOnboardingForDefaultAudience(String id, String locale, AdaptyPlacementFetchPolicy fetchPolicy, ResultCallback<AdaptyOnboarding> callback) {
        AbstractC10379bz0.m10865q(id, "id");
        AbstractC10379bz0.m10865q(locale, "locale");
        AbstractC10379bz0.m10865q(fetchPolicy, "fetchPolicy");
        AbstractC10379bz0.m10865q(callback, "callback");
        AnalyticsEvent.SDKMethodRequestData.GetUntargetedOnboarding create = AnalyticsEvent.SDKMethodRequestData.GetUntargetedOnboarding.INSTANCE.create(id, locale, fetchPolicy);
        AnalyticsTracker.DefaultImpls.trackSystemEvent$default(this.analyticsTracker, create, null, 2, null);
        UtilsKt.execute(new AdaptyInternal$getOnboardingForDefaultAudience$1(this, id, locale, fetchPolicy, create, callback, null));
    }

    public final void getPaywallProducts(AdaptyFlow flow, ResultCallback<List<AdaptyPaywallProduct>> callback) {
        AbstractC10379bz0.m10865q(flow, "flow");
        AbstractC10379bz0.m10865q(callback, "callback");
        AnalyticsEvent.SDKMethodRequestData.GetPaywallProducts create = AnalyticsEvent.SDKMethodRequestData.GetPaywallProducts.INSTANCE.create(flow.getPlacement().getId());
        AnalyticsTracker.DefaultImpls.trackSystemEvent$default(this.analyticsTracker, create, null, 2, null);
        UtilsKt.execute(new AdaptyInternal$getPaywallProducts$1(this, flow, create, callback, null));
    }

    public final void getProfile(ResultCallback<AdaptyProfile> callback) {
        AbstractC10379bz0.m10865q(callback, "callback");
        AnalyticsEvent.SDKMethodRequestData.Basic create = AnalyticsEvent.SDKMethodRequestData.INSTANCE.create(AdaptyCallHandler.GET_PROFILE);
        AnalyticsTracker.DefaultImpls.trackSystemEvent$default(this.analyticsTracker, create, null, 2, null);
        UtilsKt.execute(new AdaptyInternal$getProfile$1(this, create, callback, null));
    }

    public final void identify(String customerUserId, String obfuscatedAccountId, ErrorCallback callback) {
        AbstractC10379bz0.m10865q(customerUserId, "customerUserId");
        AbstractC10379bz0.m10865q(callback, "callback");
        AnalyticsEvent.SDKMethodRequestData.Basic create = AnalyticsEvent.SDKMethodRequestData.INSTANCE.create(AdaptyCallHandler.IDENTIFY);
        AnalyticsTracker.DefaultImpls.trackSystemEvent$default(this.analyticsTracker, create, null, 2, null);
        if (!AbstractC13814x12.m35599K0(customerUserId)) {
            if (customerUserId.equals(this.authInteractor.getCustomerUserId())) {
                AnalyticsTracker.DefaultImpls.trackSystemEvent$default(this.analyticsTracker, AnalyticsEvent.SDKMethodResponseData.INSTANCE.create(create, null), null, 2, null);
                callback.onResult((AdaptyError) null);
                return;
            } else {
                this.authInteractor.prepareAuthDataToSync(customerUserId, obfuscatedAccountId);
                UtilsKt.execute(new AdaptyInternal$identify$2(this, create, callback, null));
                return;
            }
        }
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.ERROR;
        if (logger.canLog(adaptyLogLevel.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel, "customerUserId should not be empty", logger.getLogExecutor());
        }
        AdaptyError adaptyError = new AdaptyError(null, "customerUserId should not be empty", AdaptyErrorCode.WRONG_PARAMETER, 1, null);
        AnalyticsTracker.DefaultImpls.trackSystemEvent$default(this.analyticsTracker, AnalyticsEvent.SDKMethodResponseData.INSTANCE.create(create, adaptyError), null, 2, null);
        callback.onResult(adaptyError);
    }

    public final void init(String appKey) {
        AbstractC10379bz0.m10865q(appKey, "appKey");
        this.userAcquisitionInteractor.handleFirstLaunch();
        this.authInteractor.handleAppKey(appKey);
        this.lifecycleManager.init();
    }

    public final void logFlowEvent(AdaptyFlow flow, String viewConfigurationId, Map<String, ? extends Object> eventProperties, ErrorCallback callback) {
        AbstractC10379bz0.m10865q(flow, "flow");
        AbstractC10379bz0.m10865q(viewConfigurationId, "viewConfigurationId");
        AbstractC10379bz0.m10865q(eventProperties, "eventProperties");
        AnalyticsTracker.DefaultImpls.trackEvent$default(this.analyticsTracker, "flow_event", AbstractC10949fW0.m29439l0(new Pair("variation_id", flow.getVariationId()), new Pair("flow_version_id", viewConfigurationId), new Pair("event_properties", eventProperties)), null, callback, 4, null);
    }

    public final void logShowFlow(AdaptyFlow flow, ErrorCallback callback) {
        AbstractC10379bz0.m10865q(flow, "flow");
        AnalyticsTracker.DefaultImpls.trackEvent$default(this.analyticsTracker, "flow_showed", AbstractC10949fW0.m29439l0(new Pair("variation_id", flow.getVariationId())), null, callback, 4, null);
    }

    public final void logShowOnboardingInternal(AdaptyOnboarding onboarding, String screenName, int screenOrder, boolean isLastScreen) {
        AbstractC10379bz0.m10865q(onboarding, "onboarding");
        this.onboardingInteractor.logShowOnboardingInternal(onboarding, screenName, screenOrder, isLastScreen);
    }

    public final void logout(ErrorCallback callback) {
        AbstractC10379bz0.m10865q(callback, "callback");
        if (this.authInteractor.getCustomerUserId() != null) {
            this.authInteractor.clearDataOnLogout();
            activate(null, null, callback, false);
            return;
        }
        AnalyticsEvent.SDKMethodRequestData.Basic create = AnalyticsEvent.SDKMethodRequestData.INSTANCE.create(AdaptyCallHandler.LOGOUT);
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.ERROR;
        if (logger.canLog(adaptyLogLevel.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel, "Logout cannot be called for an unidentified user", logger.getLogExecutor());
        }
        AdaptyError adaptyError = new AdaptyError(null, "Logout cannot be called for an unidentified user", AdaptyErrorCode.LOGGING_OUT_UNIDENTIFIED_USER, 1, null);
        AnalyticsTracker.DefaultImpls.trackSystemEvent$default(this.analyticsTracker, AnalyticsEvent.SDKMethodResponseData.INSTANCE.create(create, adaptyError), null, 2, null);
        callback.onResult(adaptyError);
    }

    public final void makePurchase(Activity activity, AdaptyPaywallProduct product, AdaptyPurchaseParameters params, ResultCallback<AdaptyPurchaseResult> callback) {
        AbstractC10379bz0.m10865q(activity, "activity");
        AbstractC10379bz0.m10865q(product, "product");
        AbstractC10379bz0.m10865q(params, "params");
        AbstractC10379bz0.m10865q(callback, "callback");
        AnalyticsEvent.SDKMethodRequestData.MakePurchase create = AnalyticsEvent.SDKMethodRequestData.MakePurchase.INSTANCE.create(product);
        AnalyticsTracker.DefaultImpls.trackSystemEvent$default(this.analyticsTracker, create, null, 2, null);
        UtilsKt.execute(new AdaptyInternal$makePurchase$1(this, activity, product, params, create, callback, null));
    }

    public final void openWebPaywall(Activity activity, AdaptyPaywallProduct product, AdaptyWebPresentation presentation, ErrorCallback callback) {
        Object m34972o;
        AbstractC10379bz0.m10865q(activity, "activity");
        AbstractC10379bz0.m10865q(product, "product");
        AbstractC10379bz0.m10865q(presentation, "presentation");
        AbstractC10379bz0.m10865q(callback, "callback");
        try {
            this.paywallInteractor.openWebPaywall(activity, product, presentation);
            m34972o = Ti2.f14964a;
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        callback.onResult(m31478a != null ? UtilsKt.asAdaptyError(m31478a) : null);
    }

    public final void reportTransaction(TransactionInfo transactionInfo, String variationId, ResultCallback<AdaptyProfile> callback) {
        AbstractC10379bz0.m10865q(transactionInfo, "transactionInfo");
        AbstractC10379bz0.m10865q(callback, "callback");
        AnalyticsEvent.SDKMethodRequestData.ReportTransaction create = AnalyticsEvent.SDKMethodRequestData.ReportTransaction.INSTANCE.create(transactionInfo, variationId);
        AnalyticsTracker.DefaultImpls.trackSystemEvent$default(this.analyticsTracker, create, null, 2, null);
        if (!(transactionInfo instanceof TransactionInfo.Purchase) || ((TransactionInfo.Purchase) transactionInfo).getPurchase().getOrderId() != null) {
            UtilsKt.execute(new AdaptyInternal$reportTransaction$2(this, transactionInfo, variationId, create, callback, null));
            return;
        }
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.ERROR;
        if (logger.canLog(adaptyLogLevel.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel, "orderId in Purchase should not be null", logger.getLogExecutor());
        }
        AdaptyError adaptyError = new AdaptyError(null, "orderId in Purchase should not be null", AdaptyErrorCode.WRONG_PARAMETER, 1, null);
        AnalyticsTracker.DefaultImpls.trackSystemEvent$default(this.analyticsTracker, AnalyticsEvent.SDKMethodResponseData.INSTANCE.create(create, adaptyError), null, 2, null);
        callback.onResult(new AdaptyResult.Error(adaptyError));
    }

    public final void restorePurchases(ResultCallback<AdaptyProfile> callback) {
        AbstractC10379bz0.m10865q(callback, "callback");
        AnalyticsEvent.SDKMethodRequestData.Basic create = AnalyticsEvent.SDKMethodRequestData.INSTANCE.create(AdaptyCallHandler.RESTORE_PURCHASES);
        AnalyticsTracker.DefaultImpls.trackSystemEvent$default(this.analyticsTracker, create, null, 2, null);
        UtilsKt.execute(new AdaptyInternal$restorePurchases$1(this, create, callback, null));
    }

    public final void setFallback(FileLocation source, ErrorCallback callback) {
        String str;
        AbstractC10379bz0.m10865q(source, "source");
        AnalyticsEvent.SDKMethodRequestData.Basic create = AnalyticsEvent.SDKMethodRequestData.INSTANCE.create(AdaptyCallHandler.SET_FALLBACK);
        AnalyticsTracker.DefaultImpls.trackSystemEvent$default(this.analyticsTracker, create, null, 2, null);
        if (source instanceof FileLocation.Uri) {
            String scheme = ((FileLocation.Uri) source).getUri().getScheme();
            if (scheme != null) {
                Locale locale = Locale.ENGLISH;
                str = AbstractC8432xM.m35723i(locale, "ENGLISH", scheme, locale, "this as java.lang.String).toLowerCase(locale)");
            } else {
                str = null;
            }
            if (!AbstractC7626li.m32280R0(new String[]{"android.resource", "content", "file"}).contains(str == null ? "" : str)) {
                String m35202m = AbstractC8323vk.m35202m("The fallback file URI has an unsupported scheme: ", str);
                Logger logger = Logger.INSTANCE;
                AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.ERROR;
                if (logger.canLog(adaptyLogLevel.value)) {
                    AbstractC0804Lz.m4603t(adaptyLogLevel, m35202m, logger.getLogExecutor());
                }
                AdaptyError adaptyError = new AdaptyError(null, m35202m, AdaptyErrorCode.WRONG_PARAMETER, 1, null);
                AnalyticsTracker.DefaultImpls.trackSystemEvent$default(this.analyticsTracker, AnalyticsEvent.SDKMethodResponseData.INSTANCE.create(create, adaptyError), null, 2, null);
                if (callback != null) {
                    callback.onResult(adaptyError);
                    return;
                }
                return;
            }
        }
        UtilsKt.execute(new AdaptyInternal$setFallback$2(this, source, create, callback, null));
    }

    public final void setIntegrationIdentifiers(List<AdaptyIntegrationIdentifier> identifiers, ErrorCallback callback) {
        AbstractC10379bz0.m10865q(identifiers, "identifiers");
        AbstractC10379bz0.m10865q(callback, "callback");
        AnalyticsEvent.SDKMethodRequestData.SetIntegrationId create = AnalyticsEvent.SDKMethodRequestData.SetIntegrationId.INSTANCE.create(UtilsKt.toKeyValueMap(identifiers));
        AnalyticsTracker.DefaultImpls.trackSystemEvent$default(this.analyticsTracker, create, null, 2, null);
        UtilsKt.execute(new AdaptyInternal$setIntegrationIdentifiers$1(this, identifiers, create, callback, null));
    }

    public final void setOnInstallationDetailsListener(OnInstallationDetailsListener onInstallationDetailsListener) {
        UtilsKt.execute(new AdaptyInternal$onInstallationDetailsListener$1(this, onInstallationDetailsListener, null));
        this.onInstallationDetailsListener = onInstallationDetailsListener;
    }

    public final void setOnProfileUpdatedListener(OnProfileUpdatedListener onProfileUpdatedListener) {
        UtilsKt.execute(new AdaptyInternal$onProfileUpdatedListener$1(this, onProfileUpdatedListener, null));
        this.onProfileUpdatedListener = onProfileUpdatedListener;
    }

    public final void updateAttribution(Map<String, ? extends Object> attribution, String source, ErrorCallback callback) {
        AbstractC10379bz0.m10865q(attribution, "attribution");
        AbstractC10379bz0.m10865q(source, "source");
        AbstractC10379bz0.m10865q(callback, "callback");
        updateAttribution(source, callback, new AdaptyInternal$updateAttribution$1(this, attribution, source));
    }

    public final void updateProfile(AdaptyProfileParameters params, ErrorCallback callback) {
        AbstractC10379bz0.m10865q(params, "params");
        AbstractC10379bz0.m10865q(callback, "callback");
        AnalyticsEvent.SDKMethodRequestData.Basic create = AnalyticsEvent.SDKMethodRequestData.INSTANCE.create(AdaptyCallHandler.UPDATE_PROFILE);
        AnalyticsTracker.DefaultImpls.trackSystemEvent$default(this.analyticsTracker, create, null, 2, null);
        UtilsKt.execute(new AdaptyInternal$updateProfile$1(this, params, create, callback, null));
    }

    public final void updateAttribution(String attributionJson, String source, ErrorCallback callback) {
        AbstractC10379bz0.m10865q(attributionJson, "attributionJson");
        AbstractC10379bz0.m10865q(source, "source");
        AbstractC10379bz0.m10865q(callback, "callback");
        updateAttribution(source, callback, new AdaptyInternal$updateAttribution$2(this, attributionJson, source));
    }

    private final void updateAttribution(String source, ErrorCallback callback, InterfaceC13254te0 updateFlow) {
        AnalyticsEvent.SDKMethodRequestData.UpdateAttribution create = AnalyticsEvent.SDKMethodRequestData.UpdateAttribution.INSTANCE.create(source);
        AnalyticsTracker.DefaultImpls.trackSystemEvent$default(this.analyticsTracker, create, null, 2, null);
        UtilsKt.execute(new AdaptyInternal$updateAttribution$3(updateFlow, this, create, callback, null));
    }

    public final void getPaywallProducts(AdaptyFlowPaywall paywall, ResultCallback<List<AdaptyPaywallProduct>> callback) {
        AbstractC10379bz0.m10865q(paywall, WebPurchaseArgsTypeAdapterFactory.PAYWALL);
        AbstractC10379bz0.m10865q(callback, "callback");
        AnalyticsEvent.SDKMethodRequestData.GetPaywallProducts create = AnalyticsEvent.SDKMethodRequestData.GetPaywallProducts.INSTANCE.create(paywall.getPlacement().getId());
        AnalyticsTracker.DefaultImpls.trackSystemEvent$default(this.analyticsTracker, create, null, 2, null);
        UtilsKt.execute(new AdaptyInternal$getPaywallProducts$2(this, paywall, create, callback, null));
    }

    public final void openWebPaywall(Activity activity, AdaptyFlowPaywall paywall, AdaptyWebPresentation presentation, ErrorCallback callback) {
        Object m34972o;
        AbstractC10379bz0.m10865q(activity, "activity");
        AbstractC10379bz0.m10865q(paywall, WebPurchaseArgsTypeAdapterFactory.PAYWALL);
        AbstractC10379bz0.m10865q(presentation, "presentation");
        AbstractC10379bz0.m10865q(callback, "callback");
        try {
            this.paywallInteractor.openWebPaywall(activity, paywall, presentation);
            m34972o = Ti2.f14964a;
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        callback.onResult(m31478a != null ? UtilsKt.asAdaptyError(m31478a) : null);
    }

    public final void createWebPaywallUrl(AdaptyFlowPaywall paywall, ResultCallback<Uri> callback) {
        Object m34972o;
        AbstractC10379bz0.m10865q(paywall, WebPurchaseArgsTypeAdapterFactory.PAYWALL);
        AbstractC10379bz0.m10865q(callback, "callback");
        try {
            callback.onResult(new AdaptyResult.Success(this.paywallInteractor.createWebPaywallUrl(paywall)));
            m34972o = Ti2.f14964a;
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a == null) {
            return;
        }
        callback.onResult(new AdaptyResult.Error(UtilsKt.asAdaptyError(m31478a)));
    }

    public final <T> void getFlowViewConfiguration(AdaptyFlow flow, String locale, TimeInterval loadTimeout, Function1 transform, ResultCallback<T> callback) {
        AbstractC10379bz0.m10865q(flow, "flow");
        AbstractC10379bz0.m10865q(loadTimeout, C3415H2.f28559t);
        AbstractC10379bz0.m10865q(transform, "transform");
        AbstractC10379bz0.m10865q(callback, "callback");
        AnalyticsEvent.SDKMethodRequestData.Basic create = AnalyticsEvent.SDKMethodRequestData.INSTANCE.create("get_flow_builder");
        AnalyticsTracker.DefaultImpls.trackSystemEvent$default(this.analyticsTracker, create, null, 2, null);
        if (!flow.hasViewConfiguration()) {
            Logger logger = Logger.INSTANCE;
            AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.ERROR;
            if (logger.canLog(adaptyLogLevel.value)) {
                AbstractC0804Lz.m4603t(adaptyLogLevel, "View configuration has not been found for the requested flow", logger.getLogExecutor());
            }
            AdaptyError adaptyError = new AdaptyError(null, "View configuration has not been found for the requested flow", AdaptyErrorCode.WRONG_PARAMETER, 1, null);
            AnalyticsTracker.DefaultImpls.trackSystemEvent$default(this.analyticsTracker, AnalyticsEvent.SDKMethodResponseData.INSTANCE.create(create, adaptyError), null, 2, null);
            callback.onResult(new AdaptyResult.Error(adaptyError));
            return;
        }
        UtilsKt.execute(new AdaptyInternal$getFlowViewConfiguration$4(this, flow, locale, loadTimeout, transform, create, callback, null));
    }
}
