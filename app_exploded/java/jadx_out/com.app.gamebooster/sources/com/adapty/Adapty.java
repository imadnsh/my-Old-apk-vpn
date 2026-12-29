package com.adapty;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import com.adapty.errors.AdaptyError;
import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.AdaptyInternal;
import com.adapty.internal.crossplatform.AdaptyCallHandler;
import com.adapty.internal.crossplatform.WebPurchaseArgsTypeAdapterFactory;
import com.adapty.internal.p006di.Dependencies;
import com.adapty.internal.utils.InternalAdaptyApi;
import com.adapty.internal.utils.Logger;
import com.adapty.internal.utils.UtilsKt;
import com.adapty.listeners.OnInstallationDetailsListener;
import com.adapty.listeners.OnProfileUpdatedListener;
import com.adapty.models.AdaptyAttributionSource;
import com.adapty.models.AdaptyConfig;
import com.adapty.models.AdaptyFlow;
import com.adapty.models.AdaptyFlowPaywall;
import com.adapty.models.AdaptyInstallationStatus;
import com.adapty.models.AdaptyIntegrationIdentifier;
import com.adapty.models.AdaptyOnboarding;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.models.AdaptyPlacementFetchPolicy;
import com.adapty.models.AdaptyProductSubscriptionDetails;
import com.adapty.models.AdaptyProfile;
import com.adapty.models.AdaptyProfileParameters;
import com.adapty.models.AdaptyPurchaseParameters;
import com.adapty.models.AdaptyPurchaseResult;
import com.adapty.models.AdaptySubscriptionUpdateParameters;
import com.adapty.models.AdaptyWebPresentation;
import com.adapty.utils.AdaptyLogHandler;
import com.adapty.utils.AdaptyLogLevel;
import com.adapty.utils.AdaptyResult;
import com.adapty.utils.ErrorCallback;
import com.adapty.utils.FileLocation;
import com.adapty.utils.ResultCallback;
import com.adapty.utils.TimeInterval;
import com.adapty.utils.TransactionInfo;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.ironsource.C3415H2;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.AbstractC13186t92;
import p000.AbstractC13814x12;
import p000.AbstractC8272uz;
import p000.AbstractC8323vk;
import p000.E12;
import p000.OM0;
import p000.Uv2;

@Metadata(m32049d1 = {"\u0000\u0090\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J]\u0010\u0013\u001a\u00020\u0010\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u001e\u0010\r\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\f\u0012\u0004\u0012\u00028\u00000\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\"\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b\"\u0010#J+\u0010'\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u00072\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020&H\u0007¢\u0006\u0004\b'\u0010(J\u001f\u0010+\u001a\u00020\u00102\u0006\u0010*\u001a\u00020)2\u0006\u0010\u000f\u001a\u00020&H\u0007¢\u0006\u0004\b+\u0010,J\u001d\u0010.\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020-0\u000eH\u0007¢\u0006\u0004\b.\u0010/J9\u00103\u001a\u00020\u00102\u0006\u00100\u001a\u00020\u00072\b\b\u0002\u00102\u001a\u0002012\b\b\u0002\u0010\n\u001a\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000eH\u0007¢\u0006\u0004\b3\u00104J/\u00105\u001a\u00020\u00102\u0006\u00100\u001a\u00020\u00072\b\b\u0002\u00102\u001a\u0002012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000eH\u0007¢\u0006\u0004\b5\u00106J#\u00107\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010&H\u0007¢\u0006\u0004\b7\u00108J?\u0010;\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u00109\u001a\u00020\u00072\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010&H\u0007¢\u0006\u0004\b;\u0010<J+\u0010?\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020>0=0\u000eH\u0007¢\u0006\u0004\b?\u0010@J+\u0010?\u001a\u00020\u00102\u0006\u0010B\u001a\u00020A2\u0012\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020>0=0\u000eH\u0007¢\u0006\u0004\b?\u0010CJE\u0010D\u001a\u00020\u00102\u0006\u00100\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u00102\u001a\u0002012\b\b\u0002\u0010\n\u001a\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00140\u000eH\u0007¢\u0006\u0004\bD\u0010EJ7\u0010K\u001a\u00020\u00102\u0006\u0010G\u001a\u00020F2\u0006\u0010H\u001a\u00020>2\b\b\u0002\u0010*\u001a\u00020I2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020J0\u000eH\u0007¢\u0006\u0004\bK\u0010LJ\u001d\u0010M\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020-0\u000eH\u0007¢\u0006\u0004\bM\u0010/J3\u0010Q\u001a\u00020\u00102\u0012\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010P\u001a\u00020O2\u0006\u0010\u000f\u001a\u00020&H\u0007¢\u0006\u0004\bQ\u0010RJ'\u0010Q\u001a\u00020\u00102\u0006\u0010S\u001a\u00020\u00072\u0006\u0010P\u001a\u00020O2\u0006\u0010\u000f\u001a\u00020&H\u0007¢\u0006\u0004\bQ\u0010TJ%\u0010W\u001a\u00020\u00102\f\u0010V\u001a\b\u0012\u0004\u0012\u00020U0=2\u0006\u0010\u000f\u001a\u00020&H\u0007¢\u0006\u0004\bW\u0010XJ\u001f\u0010W\u001a\u00020\u00102\u0006\u0010Y\u001a\u00020U2\u0006\u0010\u000f\u001a\u00020&H\u0007¢\u0006\u0004\bW\u0010ZJ\u001d\u0010\\\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020[0\u000eH\u0007¢\u0006\u0004\b\\\u0010/J1\u0010`\u001a\u00020\u00102\u0006\u0010^\u001a\u00020]2\n\b\u0002\u0010_\u001a\u0004\u0018\u00010\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020-0\u000eH\u0007¢\u0006\u0004\b`\u0010aJ\u0017\u0010b\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020&H\u0007¢\u0006\u0004\bb\u0010cJ%\u0010e\u001a\u00020\u00102\u0006\u0010H\u001a\u00020>2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020d0\u000eH\u0007¢\u0006\u0004\be\u0010fJ1\u0010i\u001a\u00020\u00102\u0006\u0010G\u001a\u00020F2\u0006\u0010H\u001a\u00020>2\b\b\u0002\u0010h\u001a\u00020g2\u0006\u0010\u000f\u001a\u00020&H\u0007¢\u0006\u0004\bi\u0010jJ%\u0010e\u001a\u00020\u00102\u0006\u0010B\u001a\u00020A2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020d0\u000eH\u0007¢\u0006\u0004\be\u0010CJ1\u0010i\u001a\u00020\u00102\u0006\u0010G\u001a\u00020F2\u0006\u0010B\u001a\u00020A2\b\b\u0002\u0010h\u001a\u00020g2\u0006\u0010\u000f\u001a\u00020&H\u0007¢\u0006\u0004\bi\u0010kJ\u0019\u0010n\u001a\u00020\u00102\b\u0010m\u001a\u0004\u0018\u00010lH\u0007¢\u0006\u0004\bn\u0010oJ\u0019\u0010r\u001a\u00020\u00102\b\u0010q\u001a\u0004\u0018\u00010pH\u0007¢\u0006\u0004\br\u0010sJ\u0017\u0010v\u001a\u00020\u00102\u0006\u0010u\u001a\u00020tH\u0007¢\u0006\u0004\bv\u0010wJ#\u0010z\u001a\u00020\u00102\u0006\u0010y\u001a\u00020x2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010&H\u0007¢\u0006\u0004\bz\u0010{J;\u0010|\u001a\u00020\u00102\u0006\u00100\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u00102\u001a\u0002012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00140\u000eH\u0007¢\u0006\u0004\b|\u0010}J\u001f\u0010~\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b~\u0010#J\u001c\u0010\u007f\u001a\u00020\u00192\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0011\u0010\u0081\u0001\u001a\u00020\u0010H\u0002¢\u0006\u0005\b\u0081\u0001\u0010\u0003J\"\u0010\u0082\u0001\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001R!\u0010\u0089\u0001\u001a\u00030\u0084\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0018\u0010\u008b\u0001\u001a\u00030\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R1\u0010\u008e\u0001\u001a\u00020\u00192\u0007\u0010\u008d\u0001\u001a\u00020\u00198F@BX\u0087\u000e¢\u0006\u0017\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u0012\u0005\b\u0091\u0001\u0010\u0003\u001a\u0006\b\u008e\u0001\u0010\u0090\u0001R\u0018\u0010\u0093\u0001\u001a\u00030\u0092\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R3\u0010\u009c\u0001\u001a\u00030\u0095\u00012\b\u0010\u0096\u0001\u001a\u00030\u0095\u00018F@FX\u0087\u000e¢\u0006\u0017\u0012\u0005\b\u009b\u0001\u0010\u0003\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001¨\u0006\u009d\u0001"}, m32050d2 = {"Lcom/adapty/Adapty;", "", "<init>", "()V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/adapty/models/AdaptyFlow;", "flow", "", "locale", "Lcom/adapty/utils/TimeInterval;", C3415H2.f28559t, "Lkotlin/Function1;", "", "transform", "Lcom/adapty/utils/ResultCallback;", "callback", "LTi2;", "getFlowViewConfiguration$adapty_release", "(Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;Lcom/adapty/utils/TimeInterval;Lkotlin/jvm/functions/Function1;Lcom/adapty/utils/ResultCallback;)V", "getFlowViewConfiguration", "Lcom/adapty/models/AdaptyOnboarding;", "onboarding", "screenName", "", "screenOrder", "", "isLastScreen", "logShowOnboardingInternal$adapty_release", "(Lcom/adapty/models/AdaptyOnboarding;Ljava/lang/String;IZ)V", "logShowOnboardingInternal", "Landroid/content/Context;", "context", "Lcom/adapty/models/AdaptyConfig;", "config", "activate", "(Landroid/content/Context;Lcom/adapty/models/AdaptyConfig;)V", "customerUserId", "gpObfuscatedAccountId", "Lcom/adapty/utils/ErrorCallback;", AdaptyCallHandler.IDENTIFY, "(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/utils/ErrorCallback;)V", "Lcom/adapty/models/AdaptyProfileParameters;", "params", "updateProfile", "(Lcom/adapty/models/AdaptyProfileParameters;Lcom/adapty/utils/ErrorCallback;)V", "Lcom/adapty/models/AdaptyProfile;", "getProfile", "(Lcom/adapty/utils/ResultCallback;)V", "placementId", "Lcom/adapty/models/AdaptyPlacementFetchPolicy;", "fetchPolicy", "getFlow", "(Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;Lcom/adapty/utils/TimeInterval;Lcom/adapty/utils/ResultCallback;)V", "getFlowForDefaultAudience", "(Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;Lcom/adapty/utils/ResultCallback;)V", "logShowFlow", "(Lcom/adapty/models/AdaptyFlow;Lcom/adapty/utils/ErrorCallback;)V", "viewConfigurationId", "eventProperties", "logFlowEvent", "(Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;Ljava/util/Map;Lcom/adapty/utils/ErrorCallback;)V", "", "Lcom/adapty/models/AdaptyPaywallProduct;", "getPaywallProducts", "(Lcom/adapty/models/AdaptyFlow;Lcom/adapty/utils/ResultCallback;)V", "Lcom/adapty/models/AdaptyFlowPaywall;", WebPurchaseArgsTypeAdapterFactory.PAYWALL, "(Lcom/adapty/models/AdaptyFlowPaywall;Lcom/adapty/utils/ResultCallback;)V", "getOnboarding", "(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;Lcom/adapty/utils/TimeInterval;Lcom/adapty/utils/ResultCallback;)V", "Landroid/app/Activity;", "activity", "product", "Lcom/adapty/models/AdaptyPurchaseParameters;", "Lcom/adapty/models/AdaptyPurchaseResult;", "makePurchase", "(Landroid/app/Activity;Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/models/AdaptyPurchaseParameters;Lcom/adapty/utils/ResultCallback;)V", "restorePurchases", "attribution", "Lcom/adapty/models/AdaptyAttributionSource;", "source", "updateAttribution", "(Ljava/util/Map;Lcom/adapty/models/AdaptyAttributionSource;Lcom/adapty/utils/ErrorCallback;)V", "attributionJson", "(Ljava/lang/String;Lcom/adapty/models/AdaptyAttributionSource;Lcom/adapty/utils/ErrorCallback;)V", "Lcom/adapty/models/AdaptyIntegrationIdentifier;", "identifiers", "setIntegrationIdentifier", "(Ljava/util/List;Lcom/adapty/utils/ErrorCallback;)V", "identifier", "(Lcom/adapty/models/AdaptyIntegrationIdentifier;Lcom/adapty/utils/ErrorCallback;)V", "Lcom/adapty/models/AdaptyInstallationStatus;", "getCurrentInstallationStatus", "Lcom/adapty/utils/TransactionInfo;", "transactionInfo", "variationId", "reportTransaction", "(Lcom/adapty/utils/TransactionInfo;Ljava/lang/String;Lcom/adapty/utils/ResultCallback;)V", AdaptyCallHandler.LOGOUT, "(Lcom/adapty/utils/ErrorCallback;)V", "Landroid/net/Uri;", "createWebPaywallUrl", "(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/utils/ResultCallback;)V", "Lcom/adapty/models/AdaptyWebPresentation;", "presentation", "openWebPaywall", "(Landroid/app/Activity;Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/models/AdaptyWebPresentation;Lcom/adapty/utils/ErrorCallback;)V", "(Landroid/app/Activity;Lcom/adapty/models/AdaptyFlowPaywall;Lcom/adapty/models/AdaptyWebPresentation;Lcom/adapty/utils/ErrorCallback;)V", "Lcom/adapty/listeners/OnProfileUpdatedListener;", "onProfileUpdatedListener", "setOnProfileUpdatedListener", "(Lcom/adapty/listeners/OnProfileUpdatedListener;)V", "Lcom/adapty/listeners/OnInstallationDetailsListener;", "onInstallationDetailsListener", "setOnInstallationDetailsListener", "(Lcom/adapty/listeners/OnInstallationDetailsListener;)V", "Lcom/adapty/utils/AdaptyLogHandler;", "logHandler", "setLogHandler", "(Lcom/adapty/utils/AdaptyLogHandler;)V", "Lcom/adapty/utils/FileLocation;", FirebaseAnalytics.Param.LOCATION, "setFallback", "(Lcom/adapty/utils/FileLocation;Lcom/adapty/utils/ErrorCallback;)V", "getOnboardingForDefaultAudience", "(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;Lcom/adapty/utils/ResultCallback;)V", "init", "checkActivated", "(Lcom/adapty/utils/ErrorCallback;)Z", "logNotInitializedError", "canBeActivatedInCurrentProcess", "(Landroid/content/Context;Lcom/adapty/models/AdaptyConfig;)Z", "Lcom/adapty/internal/AdaptyInternal;", "adaptyInternal$delegate", "Lkotlin/Lazy;", "getAdaptyInternal", "()Lcom/adapty/internal/AdaptyInternal;", "adaptyInternal", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "lock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "<set-?>", "isActivated", "Z", "()Z", "isActivated$annotations", "Lcom/adapty/errors/AdaptyError;", "notInitializedError", "Lcom/adapty/errors/AdaptyError;", "Lcom/adapty/utils/AdaptyLogLevel;", "value", "getLogLevel", "()Lcom/adapty/utils/AdaptyLogLevel;", "setLogLevel", "(Lcom/adapty/utils/AdaptyLogLevel;)V", "getLogLevel$annotations", "logLevel", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Adapty {
    public static final Adapty INSTANCE = new Adapty();

    /* renamed from: adaptyInternal$delegate, reason: from kotlin metadata */
    private static final Lazy adaptyInternal;
    private static boolean isActivated;
    private static final ReentrantReadWriteLock lock;
    private static final AdaptyError notInitializedError;

    static {
        Dependencies dependencies = Dependencies.INSTANCE;
        adaptyInternal = AbstractC13019s81.m34079V(OM0.f10863c, new Adapty$special$$inlined$inject$default$1(null, null));
        lock = new ReentrantReadWriteLock();
        notInitializedError = new AdaptyError(null, "Adapty was not initialized", AdaptyErrorCode.ADAPTY_NOT_INITIALIZED, 1, null);
    }

    private Adapty() {
    }

    public static final void activate(Context context, AdaptyConfig config) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(config, "config");
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.VERBOSE;
        if (logger.canLog(adaptyLogLevel.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel, AbstractC0804Lz.m4594k("activate(customerUserId = ", config.getCustomerUserId(), ", gpObfuscatedAccountId = ", config.getGpObfuscatedAccountId(), ")"), logger.getLogExecutor());
        }
        if (AbstractC13814x12.m35599K0(config.getApiKey())) {
            throw new IllegalArgumentException("Public SDK key must not be empty.");
        }
        if (!(context.getApplicationContext() instanceof Application)) {
            throw new IllegalArgumentException("Application context must be provided.");
        }
        if (context.checkCallingOrSelfPermission("android.permission.INTERNET") != 0) {
            throw new IllegalArgumentException("INTERNET permission must be granted.");
        }
        if (isActivated()) {
            AdaptyLogLevel adaptyLogLevel2 = AdaptyLogLevel.ERROR;
            if (logger.canLog(adaptyLogLevel2.value)) {
                AbstractC0804Lz.m4603t(adaptyLogLevel2, "Adapty was already activated. If you want to provide new customerUserId, please call 'identify' function instead.", logger.getLogExecutor());
                return;
            }
            return;
        }
        Adapty adapty = INSTANCE;
        if (adapty.canBeActivatedInCurrentProcess(context, config)) {
            adapty.init(context, config);
            AdaptyInternal.activate$default(adapty.getAdaptyInternal(), config.getCustomerUserId(), config.getGpObfuscatedAccountId(), null, false, 12, null);
        }
    }

    private final boolean canBeActivatedInCurrentProcess(Context context, AdaptyConfig config) {
        String currentProcessName = UtilsKt.getCurrentProcessName();
        if (currentProcessName == null) {
            return true;
        }
        String customProcessName = config.getCustomProcessName();
        if (customProcessName == null) {
            customProcessName = null;
        } else if (E12.m1735v0(customProcessName, ":", false)) {
            customProcessName = AbstractC0804Lz.m4593j(context.getPackageName(), customProcessName);
        }
        if (customProcessName == null && (customProcessName = UtilsKt.getMainProcessName(context)) == null) {
            return true;
        }
        boolean equals = currentProcessName.equals(customProcessName);
        if (!equals) {
            Logger logger = Logger.INSTANCE;
            AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.WARN;
            if (logger.canLog(adaptyLogLevel.value)) {
                AbstractC0804Lz.m4603t(adaptyLogLevel, AbstractC8323vk.m35203n("Adapty can only run in a single process (the main process by default). To use a different process, set it in `AdaptyConfig` via `.withProcess(", currentProcessName, ")`."), logger.getLogExecutor());
            }
        }
        return equals;
    }

    private final boolean checkActivated(ErrorCallback callback) {
        if (isActivated()) {
            return true;
        }
        logNotInitializedError();
        if (callback == null) {
            return false;
        }
        callback.onResult(notInitializedError);
        return false;
    }

    public static /* synthetic */ boolean checkActivated$default(Adapty adapty, ErrorCallback errorCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            errorCallback = null;
        }
        return adapty.checkActivated(errorCallback);
    }

    public static final void createWebPaywallUrl(AdaptyPaywallProduct product, ResultCallback<Uri> callback) {
        AbstractC10379bz0.m10865q(product, "product");
        AbstractC10379bz0.m10865q(callback, "callback");
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.VERBOSE;
        if (logger.canLog(adaptyLogLevel.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel, AbstractC8323vk.m35203n("createWebPaywallUrl(variationId = ", product.getVariationId(), ")"), logger.getLogExecutor());
        }
        if (isActivated()) {
            INSTANCE.getAdaptyInternal().createWebPaywallUrl(product, callback);
        } else {
            INSTANCE.logNotInitializedError();
            callback.onResult(new AdaptyResult.Error(notInitializedError));
        }
    }

    private final AdaptyInternal getAdaptyInternal() {
        return (AdaptyInternal) adaptyInternal.getValue();
    }

    public static final void getCurrentInstallationStatus(ResultCallback<AdaptyInstallationStatus> callback) {
        AbstractC10379bz0.m10865q(callback, "callback");
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.VERBOSE;
        if (logger.canLog(adaptyLogLevel.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel, "getCurrentInstallationStatus()", logger.getLogExecutor());
        }
        if (isActivated()) {
            INSTANCE.getAdaptyInternal().getCurrentInstallationStatus(callback);
        } else {
            INSTANCE.logNotInitializedError();
            callback.onResult(new AdaptyResult.Error(notInitializedError));
        }
    }

    public static final void getFlow(String str, AdaptyPlacementFetchPolicy adaptyPlacementFetchPolicy, ResultCallback<AdaptyFlow> resultCallback) {
        AbstractC10379bz0.m10865q(str, "placementId");
        AbstractC10379bz0.m10865q(adaptyPlacementFetchPolicy, "fetchPolicy");
        AbstractC10379bz0.m10865q(resultCallback, "callback");
        getFlow$default(str, adaptyPlacementFetchPolicy, null, resultCallback, 4, null);
    }

    public static /* synthetic */ void getFlow$default(String str, AdaptyPlacementFetchPolicy adaptyPlacementFetchPolicy, TimeInterval timeInterval, ResultCallback resultCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            adaptyPlacementFetchPolicy = AdaptyPlacementFetchPolicy.Default;
        }
        if ((i & 4) != 0) {
            timeInterval = UtilsKt.getDEFAULT_PLACEMENT_TIMEOUT();
        }
        getFlow(str, adaptyPlacementFetchPolicy, timeInterval, resultCallback);
    }

    public static final void getFlowForDefaultAudience(String str, ResultCallback<AdaptyFlow> resultCallback) {
        AbstractC10379bz0.m10865q(str, "placementId");
        AbstractC10379bz0.m10865q(resultCallback, "callback");
        getFlowForDefaultAudience$default(str, null, resultCallback, 2, null);
    }

    public static /* synthetic */ void getFlowForDefaultAudience$default(String str, AdaptyPlacementFetchPolicy adaptyPlacementFetchPolicy, ResultCallback resultCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            adaptyPlacementFetchPolicy = AdaptyPlacementFetchPolicy.Default;
        }
        getFlowForDefaultAudience(str, adaptyPlacementFetchPolicy, resultCallback);
    }

    public static final AdaptyLogLevel getLogLevel() {
        return Logger.logLevel;
    }

    public static /* synthetic */ void getLogLevel$annotations() {
    }

    public static final void getOnboarding(String str, ResultCallback<AdaptyOnboarding> resultCallback) {
        AbstractC10379bz0.m10865q(str, "placementId");
        AbstractC10379bz0.m10865q(resultCallback, "callback");
        getOnboarding$default(str, null, null, null, resultCallback, 14, null);
    }

    public static /* synthetic */ void getOnboarding$default(String str, String str2, AdaptyPlacementFetchPolicy adaptyPlacementFetchPolicy, TimeInterval timeInterval, ResultCallback resultCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            adaptyPlacementFetchPolicy = AdaptyPlacementFetchPolicy.Default;
        }
        if ((i & 8) != 0) {
            timeInterval = UtilsKt.getDEFAULT_PLACEMENT_TIMEOUT();
        }
        getOnboarding(str, str2, adaptyPlacementFetchPolicy, timeInterval, resultCallback);
    }

    public static final void getOnboardingForDefaultAudience(String str, ResultCallback<AdaptyOnboarding> resultCallback) {
        AbstractC10379bz0.m10865q(str, "placementId");
        AbstractC10379bz0.m10865q(resultCallback, "callback");
        getOnboardingForDefaultAudience$default(str, null, null, resultCallback, 6, null);
    }

    public static /* synthetic */ void getOnboardingForDefaultAudience$default(String str, String str2, AdaptyPlacementFetchPolicy adaptyPlacementFetchPolicy, ResultCallback resultCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            adaptyPlacementFetchPolicy = AdaptyPlacementFetchPolicy.Default;
        }
        getOnboardingForDefaultAudience(str, str2, adaptyPlacementFetchPolicy, resultCallback);
    }

    public static final void getPaywallProducts(AdaptyFlow flow, ResultCallback<List<AdaptyPaywallProduct>> callback) {
        AbstractC10379bz0.m10865q(flow, "flow");
        AbstractC10379bz0.m10865q(callback, "callback");
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.VERBOSE;
        if (logger.canLog(adaptyLogLevel.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel, AbstractC8323vk.m35203n("getPaywallProducts(placementId = ", flow.getPlacement().getId(), ")"), logger.getLogExecutor());
        }
        if (isActivated()) {
            INSTANCE.getAdaptyInternal().getPaywallProducts(flow, callback);
        } else {
            INSTANCE.logNotInitializedError();
            callback.onResult(new AdaptyResult.Error(notInitializedError));
        }
    }

    public static final void getProfile(ResultCallback<AdaptyProfile> callback) {
        AbstractC10379bz0.m10865q(callback, "callback");
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.VERBOSE;
        if (logger.canLog(adaptyLogLevel.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel, "getProfile()", logger.getLogExecutor());
        }
        if (isActivated()) {
            INSTANCE.getAdaptyInternal().getProfile(callback);
        } else {
            INSTANCE.logNotInitializedError();
            callback.onResult(new AdaptyResult.Error(notInitializedError));
        }
    }

    public static final void identify(String str, ErrorCallback errorCallback) {
        AbstractC10379bz0.m10865q(str, "customerUserId");
        AbstractC10379bz0.m10865q(errorCallback, "callback");
        identify$default(str, null, errorCallback, 2, null);
    }

    public static /* synthetic */ void identify$default(String str, String str2, ErrorCallback errorCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        identify(str, str2, errorCallback);
    }

    private final void init(Context context, AdaptyConfig config) {
        try {
            ReentrantReadWriteLock reentrantReadWriteLock = lock;
            reentrantReadWriteLock.writeLock().lock();
            Dependencies dependencies = Dependencies.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            AbstractC10379bz0.m10864p(applicationContext, "context.applicationContext");
            dependencies.init$adapty_release(applicationContext, config);
            getAdaptyInternal().init(config.getApiKey());
            isActivated = true;
            reentrantReadWriteLock.writeLock().unlock();
        } catch (Throwable th) {
            lock.writeLock().unlock();
            throw th;
        }
    }

    public static final boolean isActivated() {
        try {
            ReentrantReadWriteLock reentrantReadWriteLock = lock;
            reentrantReadWriteLock.readLock().lock();
            boolean z = isActivated;
            reentrantReadWriteLock.readLock().unlock();
            return z;
        } catch (Throwable th) {
            lock.readLock().unlock();
            throw th;
        }
    }

    public static /* synthetic */ void isActivated$annotations() {
    }

    @InternalAdaptyApi
    public static final void logFlowEvent(AdaptyFlow adaptyFlow, String str, Map<String, ? extends Object> map) {
        AbstractC10379bz0.m10865q(adaptyFlow, "flow");
        AbstractC10379bz0.m10865q(str, "viewConfigurationId");
        AbstractC10379bz0.m10865q(map, "eventProperties");
        logFlowEvent$default(adaptyFlow, str, map, null, 8, null);
    }

    public static /* synthetic */ void logFlowEvent$default(AdaptyFlow adaptyFlow, String str, Map map, ErrorCallback errorCallback, int i, Object obj) {
        if ((i & 8) != 0) {
            errorCallback = null;
        }
        logFlowEvent(adaptyFlow, str, map, errorCallback);
    }

    private final void logNotInitializedError() {
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.ERROR;
        if (logger.canLog(adaptyLogLevel.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel, String.valueOf(notInitializedError.getMessage()), logger.getLogExecutor());
        }
    }

    public static final void logShowFlow(AdaptyFlow adaptyFlow) {
        AbstractC10379bz0.m10865q(adaptyFlow, "flow");
        logShowFlow$default(adaptyFlow, null, 2, null);
    }

    public static /* synthetic */ void logShowFlow$default(AdaptyFlow adaptyFlow, ErrorCallback errorCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            errorCallback = null;
        }
        logShowFlow(adaptyFlow, errorCallback);
    }

    public static final void logout(ErrorCallback callback) {
        AbstractC10379bz0.m10865q(callback, "callback");
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.VERBOSE;
        if (logger.canLog(adaptyLogLevel.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel, "logout()", logger.getLogExecutor());
        }
        Adapty adapty = INSTANCE;
        if (adapty.checkActivated(callback)) {
            adapty.getAdaptyInternal().logout(callback);
        }
    }

    public static final void makePurchase(Activity activity, AdaptyPaywallProduct adaptyPaywallProduct, ResultCallback<AdaptyPurchaseResult> resultCallback) {
        AbstractC10379bz0.m10865q(activity, "activity");
        AbstractC10379bz0.m10865q(adaptyPaywallProduct, "product");
        AbstractC10379bz0.m10865q(resultCallback, "callback");
        makePurchase$default(activity, adaptyPaywallProduct, null, resultCallback, 4, null);
    }

    public static /* synthetic */ void makePurchase$default(Activity activity, AdaptyPaywallProduct adaptyPaywallProduct, AdaptyPurchaseParameters adaptyPurchaseParameters, ResultCallback resultCallback, int i, Object obj) {
        if ((i & 4) != 0) {
            adaptyPurchaseParameters = AdaptyPurchaseParameters.Empty;
        }
        makePurchase(activity, adaptyPaywallProduct, adaptyPurchaseParameters, resultCallback);
    }

    public static final void openWebPaywall(Activity activity, AdaptyFlowPaywall adaptyFlowPaywall, ErrorCallback errorCallback) {
        AbstractC10379bz0.m10865q(activity, "activity");
        AbstractC10379bz0.m10865q(adaptyFlowPaywall, WebPurchaseArgsTypeAdapterFactory.PAYWALL);
        AbstractC10379bz0.m10865q(errorCallback, "callback");
        openWebPaywall$default(activity, adaptyFlowPaywall, (AdaptyWebPresentation) null, errorCallback, 4, (Object) null);
    }

    public static /* synthetic */ void openWebPaywall$default(Activity activity, AdaptyPaywallProduct adaptyPaywallProduct, AdaptyWebPresentation adaptyWebPresentation, ErrorCallback errorCallback, int i, Object obj) {
        if ((i & 4) != 0) {
            adaptyWebPresentation = AdaptyWebPresentation.ExternalBrowser;
        }
        openWebPaywall(activity, adaptyPaywallProduct, adaptyWebPresentation, errorCallback);
    }

    public static final void reportTransaction(TransactionInfo transactionInfo, ResultCallback<AdaptyProfile> resultCallback) {
        AbstractC10379bz0.m10865q(transactionInfo, "transactionInfo");
        AbstractC10379bz0.m10865q(resultCallback, "callback");
        reportTransaction$default(transactionInfo, null, resultCallback, 2, null);
    }

    public static /* synthetic */ void reportTransaction$default(TransactionInfo transactionInfo, String str, ResultCallback resultCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        reportTransaction(transactionInfo, str, resultCallback);
    }

    public static final void restorePurchases(ResultCallback<AdaptyProfile> callback) {
        AbstractC10379bz0.m10865q(callback, "callback");
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.VERBOSE;
        if (logger.canLog(adaptyLogLevel.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel, "restorePurchases()", logger.getLogExecutor());
        }
        if (isActivated()) {
            INSTANCE.getAdaptyInternal().restorePurchases(callback);
        } else {
            INSTANCE.logNotInitializedError();
            callback.onResult(new AdaptyResult.Error(notInitializedError));
        }
    }

    public static final void setFallback(FileLocation fileLocation) {
        AbstractC10379bz0.m10865q(fileLocation, FirebaseAnalytics.Param.LOCATION);
        setFallback$default(fileLocation, null, 2, null);
    }

    public static /* synthetic */ void setFallback$default(FileLocation fileLocation, ErrorCallback errorCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            errorCallback = null;
        }
        setFallback(fileLocation, errorCallback);
    }

    public static final void setIntegrationIdentifier(List<AdaptyIntegrationIdentifier> identifiers, ErrorCallback callback) {
        AbstractC10379bz0.m10865q(identifiers, "identifiers");
        AbstractC10379bz0.m10865q(callback, "callback");
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.VERBOSE;
        if (logger.canLog(adaptyLogLevel.value)) {
            List<AdaptyIntegrationIdentifier> list = identifiers;
            ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((AdaptyIntegrationIdentifier) it.next()).getKey());
            }
            AbstractC0804Lz.m4603t(adaptyLogLevel, "setIntegrationIdentifier(keys = " + arrayList + ")", logger.getLogExecutor());
        }
        Adapty adapty = INSTANCE;
        if (adapty.checkActivated(callback)) {
            adapty.getAdaptyInternal().setIntegrationIdentifiers(identifiers, callback);
        }
    }

    public static final void setLogHandler(AdaptyLogHandler logHandler) {
        AbstractC10379bz0.m10865q(logHandler, "logHandler");
        Logger.logHandler = logHandler;
    }

    public static final void setLogLevel(AdaptyLogLevel adaptyLogLevel) {
        AbstractC10379bz0.m10865q(adaptyLogLevel, "value");
        Logger.logLevel = adaptyLogLevel;
    }

    public static final void setOnInstallationDetailsListener(OnInstallationDetailsListener onInstallationDetailsListener) {
        Adapty adapty = INSTANCE;
        if (checkActivated$default(adapty, null, 1, null)) {
            adapty.getAdaptyInternal().setOnInstallationDetailsListener(onInstallationDetailsListener);
        }
    }

    public static final void setOnProfileUpdatedListener(OnProfileUpdatedListener onProfileUpdatedListener) {
        Adapty adapty = INSTANCE;
        if (checkActivated$default(adapty, null, 1, null)) {
            adapty.getAdaptyInternal().setOnProfileUpdatedListener(onProfileUpdatedListener);
        }
    }

    public static final void updateAttribution(Map<String, ? extends Object> attribution, AdaptyAttributionSource source, ErrorCallback callback) {
        AbstractC10379bz0.m10865q(attribution, "attribution");
        AbstractC10379bz0.m10865q(source, "source");
        AbstractC10379bz0.m10865q(callback, "callback");
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.VERBOSE;
        if (logger.canLog(adaptyLogLevel.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel, "updateAttribution(source = " + source + ")", logger.getLogExecutor());
        }
        Adapty adapty = INSTANCE;
        if (adapty.checkActivated(callback)) {
            adapty.getAdaptyInternal().updateAttribution(attribution, source.getValue(), callback);
        }
    }

    public static final void updateProfile(AdaptyProfileParameters params, ErrorCallback callback) {
        AbstractC10379bz0.m10865q(params, "params");
        AbstractC10379bz0.m10865q(callback, "callback");
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.VERBOSE;
        if (logger.canLog(adaptyLogLevel.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel, "updateProfile()", logger.getLogExecutor());
        }
        Adapty adapty = INSTANCE;
        if (adapty.checkActivated(callback)) {
            adapty.getAdaptyInternal().updateProfile(params, callback);
        }
    }

    public final /* synthetic */ void getFlowViewConfiguration$adapty_release(AdaptyFlow flow, String locale, TimeInterval loadTimeout, Function1 transform, ResultCallback callback) {
        AbstractC10379bz0.m10865q(flow, "flow");
        AbstractC10379bz0.m10865q(loadTimeout, C3415H2.f28559t);
        AbstractC10379bz0.m10865q(transform, "transform");
        AbstractC10379bz0.m10865q(callback, "callback");
        if (isActivated()) {
            getAdaptyInternal().getFlowViewConfiguration(flow, locale, loadTimeout, transform, callback);
        } else {
            logNotInitializedError();
            callback.onResult(new AdaptyResult.Error(notInitializedError));
        }
    }

    public final void logShowOnboardingInternal$adapty_release(AdaptyOnboarding onboarding, String screenName, int screenOrder, boolean isLastScreen) {
        AbstractC10379bz0.m10865q(onboarding, "onboarding");
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.VERBOSE;
        if (logger.canLog(adaptyLogLevel.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel, "logShowOnboardingInternal()", logger.getLogExecutor());
        }
        if (isActivated()) {
            getAdaptyInternal().logShowOnboardingInternal(onboarding, screenName, screenOrder, isLastScreen);
        } else {
            logNotInitializedError();
        }
    }

    public static final void getFlow(String str, ResultCallback<AdaptyFlow> resultCallback) {
        AbstractC10379bz0.m10865q(str, "placementId");
        AbstractC10379bz0.m10865q(resultCallback, "callback");
        getFlow$default(str, null, null, resultCallback, 6, null);
    }

    public static final void getFlowForDefaultAudience(String placementId, AdaptyPlacementFetchPolicy fetchPolicy, ResultCallback<AdaptyFlow> callback) {
        AbstractC10379bz0.m10865q(placementId, "placementId");
        AbstractC10379bz0.m10865q(fetchPolicy, "fetchPolicy");
        AbstractC10379bz0.m10865q(callback, "callback");
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.VERBOSE;
        if (logger.canLog(adaptyLogLevel.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel, "getFlowForDefaultAudience(placementId = " + placementId + ", fetchPolicy = " + fetchPolicy + ")", logger.getLogExecutor());
        }
        if (isActivated()) {
            INSTANCE.getAdaptyInternal().getFlowForDefaultAudience(placementId, fetchPolicy, callback);
        } else {
            INSTANCE.logNotInitializedError();
            callback.onResult(new AdaptyResult.Error(notInitializedError));
        }
    }

    public static final void getOnboarding(String str, String str2, AdaptyPlacementFetchPolicy adaptyPlacementFetchPolicy, ResultCallback<AdaptyOnboarding> resultCallback) {
        AbstractC10379bz0.m10865q(str, "placementId");
        AbstractC10379bz0.m10865q(adaptyPlacementFetchPolicy, "fetchPolicy");
        AbstractC10379bz0.m10865q(resultCallback, "callback");
        getOnboarding$default(str, str2, adaptyPlacementFetchPolicy, null, resultCallback, 8, null);
    }

    public static final void getOnboardingForDefaultAudience(String str, String str2, ResultCallback<AdaptyOnboarding> resultCallback) {
        AbstractC10379bz0.m10865q(str, "placementId");
        AbstractC10379bz0.m10865q(resultCallback, "callback");
        getOnboardingForDefaultAudience$default(str, str2, null, resultCallback, 4, null);
    }

    public static final void identify(String customerUserId, String gpObfuscatedAccountId, ErrorCallback callback) {
        AbstractC10379bz0.m10865q(customerUserId, "customerUserId");
        AbstractC10379bz0.m10865q(callback, "callback");
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.VERBOSE;
        if (logger.canLog(adaptyLogLevel.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel, AbstractC0804Lz.m4594k("identify(", customerUserId, ", ", gpObfuscatedAccountId, ")"), logger.getLogExecutor());
        }
        Adapty adapty = INSTANCE;
        if (adapty.checkActivated(callback)) {
            adapty.getAdaptyInternal().identify(customerUserId, gpObfuscatedAccountId, callback);
        }
    }

    @InternalAdaptyApi
    public static final void logFlowEvent(AdaptyFlow flow, String viewConfigurationId, Map<String, ? extends Object> eventProperties, ErrorCallback callback) {
        AbstractC10379bz0.m10865q(flow, "flow");
        AbstractC10379bz0.m10865q(viewConfigurationId, "viewConfigurationId");
        AbstractC10379bz0.m10865q(eventProperties, "eventProperties");
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.VERBOSE;
        if (logger.canLog(adaptyLogLevel.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel, "logFlowEvent()", logger.getLogExecutor());
        }
        Adapty adapty = INSTANCE;
        if (adapty.checkActivated(callback)) {
            adapty.getAdaptyInternal().logFlowEvent(flow, viewConfigurationId, eventProperties, callback);
        }
    }

    public static final void logShowFlow(AdaptyFlow flow, ErrorCallback callback) {
        AbstractC10379bz0.m10865q(flow, "flow");
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.VERBOSE;
        if (logger.canLog(adaptyLogLevel.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel, "logShowFlow()", logger.getLogExecutor());
        }
        Adapty adapty = INSTANCE;
        if (adapty.checkActivated(callback)) {
            adapty.getAdaptyInternal().logShowFlow(flow, callback);
        }
    }

    public static final void makePurchase(Activity activity, AdaptyPaywallProduct product, AdaptyPurchaseParameters params, ResultCallback<AdaptyPurchaseResult> callback) {
        String str;
        String str2;
        AbstractC10379bz0.m10865q(activity, "activity");
        AbstractC10379bz0.m10865q(product, "product");
        AbstractC10379bz0.m10865q(params, "params");
        AbstractC10379bz0.m10865q(callback, "callback");
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.VERBOSE;
        if (logger.canLog(adaptyLogLevel.value)) {
            String vendorProductId = product.getVendorProductId();
            AdaptyProductSubscriptionDetails subscriptionDetails = product.getSubscriptionDetails();
            String str3 = null;
            if (subscriptionDetails != null) {
                String basePlanId = subscriptionDetails.getBasePlanId();
                String offerId = subscriptionDetails.getOfferId();
                String concat = offerId != null ? "; offerId = ".concat(offerId) : null;
                if (concat == null) {
                    concat = "";
                }
                str = AbstractC8323vk.m35203n("; basePlanId = ", basePlanId, concat);
            } else {
                str = null;
            }
            if (str == null) {
                str = "";
            }
            AdaptySubscriptionUpdateParameters subscriptionUpdateParams = params.getSubscriptionUpdateParams();
            if (subscriptionUpdateParams != null) {
                str2 = "; oldVendorProductId = " + subscriptionUpdateParams.getOldSubVendorProductId() + "; replacementMode = " + subscriptionUpdateParams.getReplacementMode();
            } else {
                str2 = null;
            }
            if (str2 == null) {
                str2 = "";
            }
            boolean isOfferPersonalized = params.getIsOfferPersonalized();
            Boolean valueOf = Boolean.valueOf(isOfferPersonalized);
            if (!isOfferPersonalized) {
                valueOf = null;
            }
            if (valueOf != null) {
                str3 = "; isOfferPersonalized = " + valueOf.booleanValue();
            }
            StringBuilder m34593k = AbstractC13186t92.m34593k("makePurchase(vendorProductId = ", vendorProductId, str, str2, str3 != null ? str3 : "");
            m34593k.append(")");
            AbstractC0804Lz.m4603t(adaptyLogLevel, m34593k.toString(), logger.getLogExecutor());
        }
        if (isActivated()) {
            INSTANCE.getAdaptyInternal().makePurchase(activity, product, params, callback);
        } else {
            INSTANCE.logNotInitializedError();
            callback.onResult(new AdaptyResult.Error(notInitializedError));
        }
    }

    public static final void openWebPaywall(Activity activity, AdaptyPaywallProduct adaptyPaywallProduct, ErrorCallback errorCallback) {
        AbstractC10379bz0.m10865q(activity, "activity");
        AbstractC10379bz0.m10865q(adaptyPaywallProduct, "product");
        AbstractC10379bz0.m10865q(errorCallback, "callback");
        openWebPaywall$default(activity, adaptyPaywallProduct, (AdaptyWebPresentation) null, errorCallback, 4, (Object) null);
    }

    public static final void reportTransaction(TransactionInfo transactionInfo, String variationId, ResultCallback<AdaptyProfile> callback) {
        AbstractC10379bz0.m10865q(transactionInfo, "transactionInfo");
        AbstractC10379bz0.m10865q(callback, "callback");
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.VERBOSE;
        if (logger.canLog(adaptyLogLevel.value)) {
            String concat = variationId != null ? ", variationId = ".concat(variationId) : null;
            if (concat == null) {
                concat = "";
            }
            AbstractC0804Lz.m4603t(adaptyLogLevel, "reportTransaction(transactionInfo = " + transactionInfo + concat + ")", logger.getLogExecutor());
        }
        if (isActivated()) {
            INSTANCE.getAdaptyInternal().reportTransaction(transactionInfo, variationId, callback);
        } else {
            INSTANCE.logNotInitializedError();
            callback.onResult(new AdaptyResult.Error(notInitializedError));
        }
    }

    public static final void setFallback(FileLocation location, ErrorCallback callback) {
        AbstractC10379bz0.m10865q(location, FirebaseAnalytics.Param.LOCATION);
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.VERBOSE;
        if (logger.canLog(adaptyLogLevel.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel, "setFallback()", logger.getLogExecutor());
        }
        Adapty adapty = INSTANCE;
        if (adapty.checkActivated(callback)) {
            adapty.getAdaptyInternal().setFallback(location, callback);
        }
    }

    public static final void getFlow(String placementId, AdaptyPlacementFetchPolicy fetchPolicy, TimeInterval loadTimeout, ResultCallback<AdaptyFlow> callback) {
        AbstractC10379bz0.m10865q(placementId, "placementId");
        AbstractC10379bz0.m10865q(fetchPolicy, "fetchPolicy");
        AbstractC10379bz0.m10865q(loadTimeout, C3415H2.f28559t);
        AbstractC10379bz0.m10865q(callback, "callback");
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.VERBOSE;
        if (logger.canLog(adaptyLogLevel.value)) {
            String str = null;
            TimeInterval timeInterval = !loadTimeout.equals(TimeInterval.INFINITE) ? loadTimeout : null;
            if (timeInterval != null) {
                str = ", timeout = " + timeInterval;
            }
            if (str == null) {
                str = "";
            }
            AbstractC0804Lz.m4603t(adaptyLogLevel, "getFlow(placementId = " + placementId + ", fetchPolicy = " + fetchPolicy + str + ")", logger.getLogExecutor());
        }
        if (!isActivated()) {
            INSTANCE.logNotInitializedError();
            callback.onResult(new AdaptyResult.Error(notInitializedError));
        } else {
            INSTANCE.getAdaptyInternal().getFlow(placementId, fetchPolicy, loadTimeout, callback);
        }
    }

    public static final void getOnboarding(String str, String str2, ResultCallback<AdaptyOnboarding> resultCallback) {
        AbstractC10379bz0.m10865q(str, "placementId");
        AbstractC10379bz0.m10865q(resultCallback, "callback");
        getOnboarding$default(str, str2, null, null, resultCallback, 12, null);
    }

    public static final void getOnboardingForDefaultAudience(String placementId, String locale, AdaptyPlacementFetchPolicy fetchPolicy, ResultCallback<AdaptyOnboarding> callback) {
        AbstractC10379bz0.m10865q(placementId, "placementId");
        AbstractC10379bz0.m10865q(fetchPolicy, "fetchPolicy");
        AbstractC10379bz0.m10865q(callback, "callback");
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.VERBOSE;
        if (logger.canLog(adaptyLogLevel.value)) {
            String concat = locale != null ? ", locale = ".concat(locale) : null;
            if (concat == null) {
                concat = "";
            }
            AbstractC0804Lz.m4603t(adaptyLogLevel, "getOnboardingForDefaultAudience(placementId = " + placementId + concat + ", fetchPolicy = " + fetchPolicy + ")", logger.getLogExecutor());
        }
        if (!isActivated()) {
            INSTANCE.logNotInitializedError();
            callback.onResult(new AdaptyResult.Error(notInitializedError));
        } else {
            AdaptyInternal adaptyInternal2 = INSTANCE.getAdaptyInternal();
            if (locale == null) {
                locale = UtilsKt.DEFAULT_PLACEMENT_LOCALE;
            }
            adaptyInternal2.getOnboardingForDefaultAudience(placementId, locale, fetchPolicy, callback);
        }
    }

    public static final void openWebPaywall(Activity activity, AdaptyPaywallProduct product, AdaptyWebPresentation presentation, ErrorCallback callback) {
        AbstractC10379bz0.m10865q(activity, "activity");
        AbstractC10379bz0.m10865q(product, "product");
        AbstractC10379bz0.m10865q(presentation, "presentation");
        AbstractC10379bz0.m10865q(callback, "callback");
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.VERBOSE;
        if (logger.canLog(adaptyLogLevel.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel, "openWebPaywall(variationId = " + product.getVariationId() + ", presentation = " + presentation + ")", logger.getLogExecutor());
        }
        Adapty adapty = INSTANCE;
        if (adapty.checkActivated(callback)) {
            adapty.getAdaptyInternal().openWebPaywall(activity, product, presentation, callback);
        }
    }

    public static /* synthetic */ void openWebPaywall$default(Activity activity, AdaptyFlowPaywall adaptyFlowPaywall, AdaptyWebPresentation adaptyWebPresentation, ErrorCallback errorCallback, int i, Object obj) {
        if ((i & 4) != 0) {
            adaptyWebPresentation = AdaptyWebPresentation.ExternalBrowser;
        }
        openWebPaywall(activity, adaptyFlowPaywall, adaptyWebPresentation, errorCallback);
    }

    public static final void getOnboarding(String placementId, String locale, AdaptyPlacementFetchPolicy fetchPolicy, TimeInterval loadTimeout, ResultCallback<AdaptyOnboarding> callback) {
        AbstractC10379bz0.m10865q(placementId, "placementId");
        AbstractC10379bz0.m10865q(fetchPolicy, "fetchPolicy");
        AbstractC10379bz0.m10865q(loadTimeout, C3415H2.f28559t);
        AbstractC10379bz0.m10865q(callback, "callback");
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.VERBOSE;
        if (logger.canLog(adaptyLogLevel.value)) {
            String str = null;
            String concat = locale != null ? ", locale = ".concat(locale) : null;
            if (concat == null) {
                concat = "";
            }
            TimeInterval timeInterval = !loadTimeout.equals(TimeInterval.INFINITE) ? loadTimeout : null;
            if (timeInterval != null) {
                str = ", timeout = " + timeInterval;
            }
            String str2 = str != null ? str : "";
            StringBuilder sb = new StringBuilder("getOnboarding(placementId = ");
            sb.append(placementId);
            sb.append(concat);
            sb.append(", fetchPolicy = ");
            sb.append(fetchPolicy);
            AbstractC0804Lz.m4603t(adaptyLogLevel, AbstractC0804Lz.m4595l(str2, ")", sb), logger.getLogExecutor());
        }
        if (!isActivated()) {
            INSTANCE.logNotInitializedError();
            callback.onResult(new AdaptyResult.Error(notInitializedError));
        } else {
            AdaptyInternal adaptyInternal2 = INSTANCE.getAdaptyInternal();
            if (locale == null) {
                locale = UtilsKt.DEFAULT_PLACEMENT_LOCALE;
            }
            adaptyInternal2.getOnboarding(placementId, locale, fetchPolicy, loadTimeout, callback);
        }
    }

    public static final void updateAttribution(String attributionJson, AdaptyAttributionSource source, ErrorCallback callback) {
        AbstractC10379bz0.m10865q(attributionJson, "attributionJson");
        AbstractC10379bz0.m10865q(source, "source");
        AbstractC10379bz0.m10865q(callback, "callback");
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.VERBOSE;
        if (logger.canLog(adaptyLogLevel.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel, "updateAttribution(source = " + source + ")", logger.getLogExecutor());
        }
        Adapty adapty = INSTANCE;
        if (adapty.checkActivated(callback)) {
            adapty.getAdaptyInternal().updateAttribution(attributionJson, source.getValue(), callback);
        }
    }

    public static final void openWebPaywall(Activity activity, AdaptyFlowPaywall paywall, AdaptyWebPresentation presentation, ErrorCallback callback) {
        AbstractC10379bz0.m10865q(activity, "activity");
        AbstractC10379bz0.m10865q(paywall, WebPurchaseArgsTypeAdapterFactory.PAYWALL);
        AbstractC10379bz0.m10865q(presentation, "presentation");
        AbstractC10379bz0.m10865q(callback, "callback");
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.VERBOSE;
        if (logger.canLog(adaptyLogLevel.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel, "openWebPaywall(variationId = " + paywall.getVariationId() + ", presentation = " + presentation + ")", logger.getLogExecutor());
        }
        Adapty adapty = INSTANCE;
        if (adapty.checkActivated(callback)) {
            adapty.getAdaptyInternal().openWebPaywall(activity, paywall, presentation, callback);
        }
    }

    public static final void setIntegrationIdentifier(AdaptyIntegrationIdentifier identifier, ErrorCallback callback) {
        AbstractC10379bz0.m10865q(identifier, "identifier");
        AbstractC10379bz0.m10865q(callback, "callback");
        setIntegrationIdentifier((List<AdaptyIntegrationIdentifier>) Uv2.m7483R(identifier), callback);
    }

    public static final void createWebPaywallUrl(AdaptyFlowPaywall paywall, ResultCallback<Uri> callback) {
        AbstractC10379bz0.m10865q(paywall, WebPurchaseArgsTypeAdapterFactory.PAYWALL);
        AbstractC10379bz0.m10865q(callback, "callback");
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.VERBOSE;
        if (logger.canLog(adaptyLogLevel.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel, AbstractC8323vk.m35203n("createWebPaywallUrl(variationId = ", paywall.getVariationId(), ")"), logger.getLogExecutor());
        }
        if (!isActivated()) {
            INSTANCE.logNotInitializedError();
            callback.onResult(new AdaptyResult.Error(notInitializedError));
        } else {
            INSTANCE.getAdaptyInternal().createWebPaywallUrl(paywall, callback);
        }
    }

    public static final void getPaywallProducts(AdaptyFlowPaywall paywall, ResultCallback<List<AdaptyPaywallProduct>> callback) {
        AbstractC10379bz0.m10865q(paywall, WebPurchaseArgsTypeAdapterFactory.PAYWALL);
        AbstractC10379bz0.m10865q(callback, "callback");
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.VERBOSE;
        if (logger.canLog(adaptyLogLevel.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel, AbstractC8323vk.m35203n("getPaywallProducts(placementId = ", paywall.getPlacement().getId(), ")"), logger.getLogExecutor());
        }
        if (!isActivated()) {
            INSTANCE.logNotInitializedError();
            callback.onResult(new AdaptyResult.Error(notInitializedError));
        } else {
            INSTANCE.getAdaptyInternal().getPaywallProducts(paywall, callback);
        }
    }
}
