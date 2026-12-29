package com.adapty.p007ui.internal.utils;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.provider.Settings;
import android.util.TypedValue;
import com.adapty.internal.utils.InternalAdaptyApi;
import com.adapty.internal.utils.LibraryGroupInternalsKt;
import com.adapty.models.AdaptyEligibility;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.models.AdaptyProductDiscountPhase;
import com.adapty.models.AdaptyProductSubscriptionDetails;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.C2206R;
import com.adapty.p007ui.internal.script.StateHandler;
import com.adapty.utils.AdaptyLogLevel;
import com.google.android.gms.ads.RequestConfiguration;
import com.ironsource.mediationsdk.C5142d;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import p000.AbstractC10369bv2;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC8207tz;
import p000.C11411iI1;
import p000.C11574jI1;
import p000.C12505p00;
import p000.C6548fC;
import p000.InterfaceC0481HG;
import p000.InterfaceC13254te0;
import p000.InterfaceC1537XB;
import p000.InterfaceC8489yF;
import p000.QI1;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0015\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0010*\u00020\u0000H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0013*\u00020\u0000H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a'\u0010\u0019\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a@\u0010#\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\"\"\n\b\u0000\u0010\u0016\u0018\u0001*\u00020\u001e*\u0012\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001e0\u001fj\u0002` 2\u0006\u0010!\u001a\u00020\fH\u0087\b¢\u0006\u0004\b#\u0010$\u001a5\u0010#\u001a\u0004\u0018\u00010\u001e*\u0012\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001e0\u001fj\u0002` 2\u0006\u0010!\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u0005H\u0001¢\u0006\u0004\b#\u0010&\u001a7\u0010*\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010'*\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00028\u00000\u001f2\u0006\u0010(\u001a\u00020\f2\u0006\u0010)\u001a\u00020\u0005H\u0000¢\u0006\u0004\b*\u0010+\u001a/\u0010-\u001a\u0004\u0018\u00010\u001e*\u0012\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001e0\u001fj\u0002` 2\b\u0010,\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b-\u0010.\u001a9\u00105\u001a\u00020\u001b*\u00020/2\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020\f2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0017H\u0000¢\u0006\u0004\b5\u00106\u001a/\u00107\u001a\u00020\u001b*\u00020/2\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020\fH\u0080@ø\u0001\u0001¢\u0006\u0004\b7\u00108\u001a#\u0010;\u001a\u00020\u001b*\u00020/2\u0006\u00109\u001a\u0002002\u0006\u0010:\u001a\u000200H\u0000¢\u0006\u0004\b;\u0010<\u001a%\u0010@\u001a\u00020\u001b2\u0006\u0010>\u001a\u00020=2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\f0\u0017H\u0007¢\u0006\u0004\b@\u0010A\"\u001c\u0010C\u001a\n \u0002*\u0004\u0018\u00010B0B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010D\u0082\u0002\u000b\n\u0005\b\u009920\u0001\n\u0002\b\u0019¨\u0006E"}, m32050d2 = {"Landroid/content/Context;", "Ljava/util/Locale;", "kotlin.jvm.PlatformType", "getCurrentLocale", "(Landroid/content/Context;)Ljava/util/Locale;", "", "areAnimationsDisabled", "(Landroid/content/Context;)Z", "Lcom/adapty/models/AdaptyPaywallProduct;", "Lcom/adapty/models/AdaptyProductDiscountPhase;", "firstDiscountOfferOrNull", "(Lcom/adapty/models/AdaptyPaywallProduct;)Lcom/adapty/models/AdaptyProductDiscountPhase;", "", "groupId", "getProductGroupKey", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/app/Activity;", "getActivityOrNull", "(Landroid/content/Context;)Landroid/app/Activity;", "", "getProgressCustomColorOrNull", "(Landroid/content/Context;)Ljava/lang/Integer;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/Function0;", "body", "withAdaptyUIActivated", "(Lte0;)Ljava/lang/Object;", "LTi2;", "ensureAdaptyUIInitialized", "()V", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "", "Lcom/adapty/ui/internal/mapping/element/Assets;", "assetId", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;", "getAsset", "(Ljava/util/Map;Ljava/lang/String;LXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;", "isCustom", "(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "V", "key", "isRtl", "getRtlAware", "(Ljava/util/Map;Ljava/lang/String;Z)Ljava/lang/Object;", "asset", "resolveFallbackChain", "(Ljava/util/Map;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "Lcom/adapty/ui/internal/script/StateHandler;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;", "viewConfiguration", "sdkEnvJson", "sdkProductsJson", "callback", "initializeFlowStateAsync", "(Lcom/adapty/ui/internal/script/StateHandler;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/lang/String;Ljava/lang/String;Lte0;)V", "initializeFlowState", "(Lcom/adapty/ui/internal/script/StateHandler;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/lang/String;Ljava/lang/String;LyF;)Ljava/lang/Object;", "previous", C5142d.f36182D, "adoptFlowStateForConfigChange", "(Lcom/adapty/ui/internal/script/StateHandler;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;)V", "Lcom/adapty/utils/AdaptyLogLevel;", "messageLogLevel", "msg", CreativeInfo.f40177f, "(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V", "Ljava/util/concurrent/ExecutorService;", "logExecutor", "Ljava/util/concurrent/ExecutorService;", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class UtilsKt {
    private static final ExecutorService logExecutor = Executors.newSingleThreadExecutor();

    public static final void adoptFlowStateForConfigChange(StateHandler stateHandler, AdaptyUI.FlowConfiguration flowConfiguration, AdaptyUI.FlowConfiguration flowConfiguration2) {
        AbstractC10379bz0.m10865q(stateHandler, "<this>");
        AbstractC10379bz0.m10865q(flowConfiguration, "previous");
        AbstractC10379bz0.m10865q(flowConfiguration2, C5142d.f36182D);
        log(AdaptyLogLevel.VERBOSE, UtilsKt$adoptFlowStateForConfigChange$1.INSTANCE);
        flowConfiguration2.getRuntimeState().adoptFrom(flowConfiguration.getRuntimeState());
        if (stateHandler.getStateOwner() == flowConfiguration) {
            stateHandler.setStateOwner(flowConfiguration2);
        }
    }

    public static final boolean areAnimationsDisabled(Context context) {
        Object m34972o;
        AbstractC10379bz0.m10865q(context, "<this>");
        try {
            m34972o = Boolean.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Object obj = Boolean.FALSE;
        if (m34972o instanceof C11411iI1) {
            m34972o = obj;
        }
        return ((Boolean) m34972o).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ensureAdaptyUIInitialized() {
        AdaptyUI adaptyUI = AdaptyUI.INSTANCE;
    }

    public static final AdaptyProductDiscountPhase firstDiscountOfferOrNull(AdaptyPaywallProduct adaptyPaywallProduct) {
        AdaptyProductDiscountPhase adaptyProductDiscountPhase;
        AbstractC10379bz0.m10865q(adaptyPaywallProduct, "<this>");
        AdaptyProductSubscriptionDetails subscriptionDetails = adaptyPaywallProduct.getSubscriptionDetails();
        if (subscriptionDetails == null || (adaptyProductDiscountPhase = (AdaptyProductDiscountPhase) AbstractC8207tz.m34796R0(subscriptionDetails.getIntroductoryOfferPhases())) == null || subscriptionDetails.getIntroductoryOfferEligibility() != AdaptyEligibility.ELIGIBLE) {
            return null;
        }
        return adaptyProductDiscountPhase;
    }

    public static final Activity getActivityOrNull(Context context) {
        AbstractC10379bz0.m10865q(context, "<this>");
        Context context2 = context;
        while (context2 instanceof ContextWrapper) {
            if (context2 instanceof Activity) {
                return (Activity) context2;
            }
            context2 = ((ContextWrapper) context2).getBaseContext();
            AbstractC10379bz0.m10864p(context2, "context.baseContext");
        }
        log(AdaptyLogLevel.ERROR, new UtilsKt$getActivityOrNull$1(context));
        return null;
    }

    @InternalAdaptyApi
    public static final <T extends AdaptyUI.FlowConfiguration.Asset> AdaptyUI.FlowConfiguration.Asset.Composite<T> getAsset(Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map, String str, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(map, "<this>");
        AbstractC10379bz0.m10865q(str, "assetId");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(-1200797525);
        int i2 = (i & 112) | 392;
        if (getAsset(map, str, true, c6548fC, i2) != null) {
            AbstractC10379bz0.m10849c0();
            throw null;
        }
        if (getAsset(map, str, false, c6548fC, i2) == null) {
            c6548fC.m29367p(false);
            return null;
        }
        AbstractC10379bz0.m10849c0();
        throw null;
    }

    public static final Locale getCurrentLocale(Context context) {
        AbstractC10379bz0.m10865q(context, "<this>");
        Locale locale = context.getResources().getConfiguration().getLocales().get(0);
        if (locale != null) {
            return locale;
        }
        Locale locale2 = Locale.getDefault();
        log(AdaptyLogLevel.WARN, UtilsKt$getCurrentLocale$1$1.INSTANCE);
        return locale2;
    }

    public static final String getProductGroupKey(String str) {
        AbstractC10379bz0.m10865q(str, "groupId");
        return "group_".concat(str);
    }

    public static final Integer getProgressCustomColorOrNull(Context context) {
        Object m34972o;
        AbstractC10379bz0.m10865q(context, "<this>");
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(C2206R.attr.adapty_progressIndicatorColor, typedValue, true)) {
            return null;
        }
        int i = typedValue.type;
        if (28 <= i && i < 32) {
            return Integer.valueOf(typedValue.data);
        }
        if (i != 1) {
            return null;
        }
        try {
            m34972o = Integer.valueOf(context.getColor(typedValue.resourceId));
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        return (Integer) (m34972o instanceof C11411iI1 ? null : m34972o);
    }

    public static final <V> V getRtlAware(Map<String, ? extends V> map, String str, boolean z) {
        AbstractC10379bz0.m10865q(map, "<this>");
        AbstractC10379bz0.m10865q(str, "key");
        V v = z ? map.get(str.concat(ConstsKt.RTL_VARIANT_SUFFIX)) : null;
        return v == null ? map.get(str) : v;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x01e1, code lost:
    
        if (r13.applyStateSnapshot(r11, r0) == r1) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x01bf, code lost:
    
        if (r2.sendSDKEvent("{\"name\":\"productsLoaded\"}", r0) == r1) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x01a1, code lost:
    
        if (r2.loadScript(r14, r0) == r1) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0188, code lost:
    
        if (r2.setActionsSuppressed(true, r0) == r1) goto L72;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object initializeFlowState(com.adapty.p007ui.internal.script.StateHandler r10, com.adapty.ui.AdaptyUI.FlowConfiguration r11, java.lang.String r12, java.lang.String r13, p000.InterfaceC8489yF r14) {
        /*
            Method dump skipped, instructions count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.utils.UtilsKt.initializeFlowState(com.adapty.ui.internal.script.StateHandler, com.adapty.ui.AdaptyUI$FlowConfiguration, java.lang.String, java.lang.String, yF):java.lang.Object");
    }

    public static final void initializeFlowStateAsync(StateHandler stateHandler, AdaptyUI.FlowConfiguration flowConfiguration, String str, String str2, final InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(stateHandler, "<this>");
        AbstractC10379bz0.m10865q(flowConfiguration, "viewConfiguration");
        AbstractC10379bz0.m10865q(str, "sdkEnvJson");
        AbstractC10379bz0.m10865q(str2, "sdkProductsJson");
        AbstractC10379bz0.m10865q(interfaceC13254te0, "callback");
        UtilsKt$initializeFlowStateAsync$1 utilsKt$initializeFlowStateAsync$1 = new UtilsKt$initializeFlowStateAsync$1(stateHandler, flowConfiguration, str, str2, null);
        final C12505p00 c12505p00 = C12505p00.f54523a;
        AbstractC10369bv2.m10803y(utilsKt$initializeFlowStateAsync$1.create(new InterfaceC8489yF() { // from class: com.adapty.ui.internal.utils.UtilsKt$initializeFlowStateAsync$$inlined$Continuation$1
            @Override // p000.InterfaceC8489yF
            /* renamed from: getContext, reason: from getter */
            public InterfaceC0481HG get$context() {
                return InterfaceC0481HG.this;
            }

            @Override // p000.InterfaceC8489yF
            public void resumeWith(Object result) {
                interfaceC13254te0.invoke();
            }
        })).resumeWith(Ti2.f14964a);
    }

    @InternalAdaptyApi
    public static final void log(AdaptyLogLevel adaptyLogLevel, InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(adaptyLogLevel, "messageLogLevel");
        AbstractC10379bz0.m10865q(interfaceC13254te0, "msg");
        logExecutor.execute(new QI1(25, adaptyLogLevel, interfaceC13254te0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void log$lambda$12(AdaptyLogLevel adaptyLogLevel, InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(adaptyLogLevel, "$messageLogLevel");
        AbstractC10379bz0.m10865q(interfaceC13254te0, "$msg");
        LibraryGroupInternalsKt.log(adaptyLogLevel, interfaceC13254te0);
    }

    private static final AdaptyUI.FlowConfiguration.Asset resolveFallbackChain(Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map, AdaptyUI.FlowConfiguration.Asset asset) {
        if (!(asset instanceof AdaptyUI.FlowConfiguration.Asset.Unknown)) {
            return asset;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (asset instanceof AdaptyUI.FlowConfiguration.Asset.Unknown) {
            String fallbackAssetId = ((AdaptyUI.FlowConfiguration.Asset.Unknown) asset).getFallbackAssetId();
            if (fallbackAssetId == null || !linkedHashSet.add(fallbackAssetId)) {
                return null;
            }
            asset = map.get(fallbackAssetId);
        }
        return asset;
    }

    public static final <T> T withAdaptyUIActivated(InterfaceC13254te0 interfaceC13254te0) {
        T t;
        AbstractC10379bz0.m10865q(interfaceC13254te0, "body");
        try {
            t = (T) interfaceC13254te0.invoke();
        } catch (Throwable th) {
            t = (T) AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(t);
        if (m31478a == null) {
            return t;
        }
        if (!(m31478a instanceof NullPointerException)) {
            throw m31478a;
        }
        log(AdaptyLogLevel.WARN, UtilsKt$withAdaptyUIActivated$2$1.INSTANCE);
        ensureAdaptyUIInitialized();
        return (T) interfaceC13254te0.invoke();
    }

    public static final AdaptyUI.FlowConfiguration.Asset getAsset(Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map, String str, boolean z, InterfaceC1537XB interfaceC1537XB, int i) {
        AdaptyUI.FlowConfiguration.Asset asset;
        AbstractC10379bz0.m10865q(map, "<this>");
        AbstractC10379bz0.m10865q(str, "assetId");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(-713695162);
        c6548fC.m29338Z(340796902);
        if (!z) {
            if (!AbstractC10379bz0.m10829L(c6548fC)) {
                asset = map.get(str);
            } else {
                AdaptyUI.FlowConfiguration.Asset asset2 = map.get(str.concat(ConstsKt.DARK_THEME_ASSET_SUFFIX));
                asset = asset2 == null ? map.get(str) : asset2;
            }
            AdaptyUI.FlowConfiguration.Asset resolveFallbackChain = resolveFallbackChain(map, asset);
            c6548fC.m29367p(false);
            c6548fC.m29367p(false);
            return resolveFallbackChain;
        }
        c6548fC.m29367p(false);
        AdaptyUI.FlowConfiguration.Asset asset3 = getAsset(map, str.concat(ConstsKt.CUSTOM_ASSET_SUFFIX), false, c6548fC, 392);
        c6548fC.m29367p(false);
        return asset3;
    }
}
