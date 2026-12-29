package com.adapty.internal.p006di;

import android.content.Context;
import com.adapty.internal.AdaptyInternal;
import com.adapty.internal.crossplatform.AdaptyImmutableMapTypeAdapterFactory;
import com.adapty.internal.data.cache.CacheKeysKt;
import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.cache.PreferenceManager;
import com.adapty.internal.data.cache.ResponseCacheKeyProvider;
import com.adapty.internal.data.cloud.AnalyticsEventQueueDispatcher;
import com.adapty.internal.data.cloud.AnalyticsTracker;
import com.adapty.internal.data.cloud.AuxRequestFactory;
import com.adapty.internal.data.cloud.BrowserLauncher;
import com.adapty.internal.data.cloud.CloudRepository;
import com.adapty.internal.data.cloud.HttpClient;
import com.adapty.internal.data.cloud.HttpResponseManager;
import com.adapty.internal.data.cloud.MainRequestFactory;
import com.adapty.internal.data.cloud.NetConfigManager;
import com.adapty.internal.data.cloud.NetworkConnectionCreator;
import com.adapty.internal.data.cloud.ReferrerManager;
import com.adapty.internal.data.cloud.RequestBlockingManager;
import com.adapty.internal.data.cloud.ResponseBodyConverter;
import com.adapty.internal.data.cloud.StoreManager;
import com.adapty.internal.domain.AuthInteractor;
import com.adapty.internal.domain.BasePlacementFetcher;
import com.adapty.internal.domain.FlowInteractor;
import com.adapty.internal.domain.OnboardingInteractor;
import com.adapty.internal.domain.PaywallInteractor;
import com.adapty.internal.domain.ProfileInteractor;
import com.adapty.internal.domain.PurchasesInteractor;
import com.adapty.internal.domain.UserAcquisitionInteractor;
import com.adapty.internal.p006di.DIObject;
import com.adapty.internal.utils.AdIdRetriever;
import com.adapty.internal.utils.AdaptyUiAccessor;
import com.adapty.internal.utils.AppSetIdRetriever;
import com.adapty.internal.utils.AttributionHelper;
import com.adapty.internal.utils.ConnectivityHelper;
import com.adapty.internal.utils.CrossplatformMetaRetriever;
import com.adapty.internal.utils.CustomAttributeValidator;
import com.adapty.internal.utils.FallbackPaywallRetriever;
import com.adapty.internal.utils.FlowMapper;
import com.adapty.internal.utils.HashingHelper;
import com.adapty.internal.utils.IPv4Retriever;
import com.adapty.internal.utils.InstallRegistrationResponseDataMapper;
import com.adapty.internal.utils.InstallationMetaCreator;
import com.adapty.internal.utils.InstallationPayloadMapper;
import com.adapty.internal.utils.InternalAdaptyApi;
import com.adapty.internal.utils.LifecycleAwareRequestRunner;
import com.adapty.internal.utils.LifecycleManager;
import com.adapty.internal.utils.MetaInfoRetriever;
import com.adapty.internal.utils.OfflineProfileManager;
import com.adapty.internal.utils.OnboardingMapper;
import com.adapty.internal.utils.PayloadProvider;
import com.adapty.internal.utils.PlacementMapper;
import com.adapty.internal.utils.PriceFormatter;
import com.adapty.internal.utils.ProductMapper;
import com.adapty.internal.utils.ProfileMapper;
import com.adapty.internal.utils.ProfileStateChangeChecker;
import com.adapty.internal.utils.RemoteConfigMapper;
import com.adapty.internal.utils.ReplacementModeMapper;
import com.adapty.internal.utils.StoreCountryRetriever;
import com.adapty.internal.utils.UserAgentRetriever;
import com.adapty.internal.utils.VariationPicker;
import com.adapty.internal.utils.WebPaywallUrlCreator;
import com.adapty.models.AdaptyConfig;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC11112gW0;
import p000.C9696Ti0;
import p000.IF1;
import p000.InterfaceC10122aQ1;
import p000.InterfaceC13254te0;
import p000.JF1;
import p000.OM0;
import p000.Uv2;
import p000.XD0;

@Metadata(m32049d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JI\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\n\b\u0000\u0010\u0004\u0018\u0001*\u00020\u00012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0016\b\n\u0010\t\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0018\u00010\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJC\u0010\r\u001a\u00028\u0000\"\n\b\u0000\u0010\u0004\u0018\u0001*\u00020\u00012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0016\b\n\u0010\t\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0018\u00010\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJG\u0010\u0011\u001a\u00028\u0000\"\b\b\u0000\u0010\u0004*\u00020\u00012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2\u0014\u0010\t\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0018\u00010\u0007¢\u0006\u0004\b\u0011\u0010\u0012J?\u0010\u0017\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b0\u0016\"\u0004\b\u0000\u0010\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J=\u0010\u001d\u001a\u00020\u001c2.\u0010\u001b\u001a*\u0012&\u0012$\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u00160\u001a0\u0019¢\u0006\u0004\b\u001d\u0010\u001eJ7\u0010\u001d\u001a\u00020\u001c2(\u0010\u001f\u001a$\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u00160\u001a¢\u0006\u0004\b\u001d\u0010 J\u001f\u0010'\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0000¢\u0006\u0004\b%\u0010&Rb\u0010*\u001aJ\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u00160(j$\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0016`)8@X\u0080\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0014\u0010.\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00100\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b0\u0010/R\u0014\u00101\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b1\u0010/R\u0014\u00102\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b2\u0010/R\u0014\u00103\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b3\u0010/R\u0014\u00104\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b4\u0010/R\u0014\u00105\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b5\u0010/R\u0014\u00106\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b6\u0010/R\u0014\u00107\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b7\u0010/R\u0014\u00108\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b8\u0010/R*\u00109\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006?"}, m32050d2 = {"Lcom/adapty/internal/di/Dependencies;", "", "<init>", "()V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "named", "Lkotlin/Function0;", "Lcom/adapty/internal/di/DIObject;", "putIfAbsent", "Lkotlin/Lazy;", "inject", "(Ljava/lang/String;Lte0;)Lkotlin/Lazy;", "injectInternal", "(Ljava/lang/String;Lte0;)Ljava/lang/Object;", "LXD0;", "classOfT", "resolve", "(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;", "initializer", "Lcom/adapty/internal/di/DIObject$InitType;", "initType", "", "singleVariantDiObject", "(Lte0;Lcom/adapty/internal/di/DIObject$InitType;)Ljava/util/Map;", "", "Lkotlin/Pair;", "deps", "LTi2;", "contribute", "(Ljava/lang/Iterable;)V", "dep", "(Lkotlin/Pair;)V", "Landroid/content/Context;", "appContext", "Lcom/adapty/models/AdaptyConfig;", "config", "init$adapty_release", "(Landroid/content/Context;Lcom/adapty/models/AdaptyConfig;)V", "init", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", AdaptyImmutableMapTypeAdapterFactory.MAP, "Ljava/util/HashMap;", "getMap$adapty_release", "()Ljava/util/HashMap;", "BASE", "Ljava/lang/String;", "ANALYTICS", "RECORD_ONLY", "LOCAL", "REMOTE", CacheKeysKt.CROSS_PLACEMENT_INFO, "PRODUCT_PAL_MAPPING", "VALIDATE_DATA", "NET_CONFIG", "OBSERVER_MODE", "onInitialDepsCreated", "Lte0;", "getOnInitialDepsCreated", "()Lte0;", "setOnInitialDepsCreated", "(Lte0;)V", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InternalAdaptyApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Dependencies {
    private static final String ANALYTICS = "analytics";
    private static final String BASE = "base";
    private static final String CROSS_PLACEMENT_INFO = "cross_placement_info";
    private static final String LOCAL = "local";
    private static final String NET_CONFIG = "net_config";
    public static final String OBSERVER_MODE = "observer_mode";
    private static final String PRODUCT_PAL_MAPPING = "product_pal_mapping";
    private static final String RECORD_ONLY = "record_only";
    private static final String REMOTE = "remote";
    private static final String VALIDATE_DATA = "validate_data";
    private static InterfaceC13254te0 onInitialDepsCreated;
    public static final Dependencies INSTANCE = new Dependencies();
    private static final HashMap<XD0, Map<String, DIObject<?>>> map = new HashMap<>();

    private Dependencies() {
    }

    public static Lazy inject$default(Dependencies dependencies, String str, InterfaceC13254te0 interfaceC13254te0, int i, Object obj) {
        OM0 om0 = OM0.f10861a;
        AbstractC10379bz0.m10849c0();
        throw null;
    }

    public static Object injectInternal$default(Dependencies dependencies, String str, InterfaceC13254te0 interfaceC13254te0, int i, Object obj) {
        AbstractC10379bz0.m10849c0();
        throw null;
    }

    public static /* synthetic */ Object resolve$default(Dependencies dependencies, String str, XD0 xd0, InterfaceC13254te0 interfaceC13254te0, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return dependencies.resolve(str, xd0, interfaceC13254te0);
    }

    public static /* synthetic */ Map singleVariantDiObject$default(Dependencies dependencies, InterfaceC13254te0 interfaceC13254te0, DIObject.InitType initType, int i, Object obj) {
        if ((i & 2) != 0) {
            initType = DIObject.InitType.SINGLETON;
        }
        return dependencies.singleVariantDiObject(interfaceC13254te0, initType);
    }

    public final void contribute(Iterable<? extends Pair<? extends XD0, ? extends Map<String, ? extends DIObject<?>>>> deps) {
        AbstractC10379bz0.m10865q(deps, "deps");
        AbstractC10949fW0.m29443p0(map, deps);
    }

    public final /* synthetic */ HashMap getMap$adapty_release() {
        return map;
    }

    public final InterfaceC13254te0 getOnInitialDepsCreated() {
        return onInitialDepsCreated;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void init$adapty_release(Context appContext, AdaptyConfig config) {
        AbstractC10379bz0.m10865q(appContext, "appContext");
        AbstractC10379bz0.m10865q(config, "config");
        HashMap<XD0, Map<String, DIObject<?>>> hashMap = map;
        JF1 jf1 = IF1.f6249a;
        int i = 2;
        Pair pair = new Pair(jf1.mo3768b(Context.class), singleVariantDiObject$default(this, new Dependencies$init$1(appContext), null, 2, null));
        Pair pair2 = new Pair(jf1.mo3768b(C9696Ti0.class), AbstractC10949fW0.m29437j0(new Pair(BASE, new DIObject(new Dependencies$init$2(config), null, i, 0 == true ? 1 : 0)), new Pair(ANALYTICS, new DIObject(Dependencies$init$3.INSTANCE, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0))));
        Pair pair3 = new Pair(jf1.mo3768b(Boolean.TYPE), AbstractC11112gW0.m29787f0(new Pair(OBSERVER_MODE, new DIObject(new Dependencies$init$4(config), 0 == true ? 1 : 0, i, 0 == true ? 1 : 0))));
        Pair pair4 = new Pair(jf1.mo3768b(PreferenceManager.class), singleVariantDiObject$default(this, new Dependencies$init$5(appContext), null, 2, null));
        Pair pair5 = new Pair(jf1.mo3768b(CloudRepository.class), singleVariantDiObject$default(this, Dependencies$init$6.INSTANCE, null, 2, null));
        Pair pair6 = new Pair(jf1.mo3768b(CacheRepository.class), singleVariantDiObject$default(this, new Dependencies$init$7(config), null, 2, null));
        Pair pair7 = new Pair(jf1.mo3768b(RequestBlockingManager.class), singleVariantDiObject$default(this, new Dependencies$init$8(config), null, 2, null));
        Pair pair8 = new Pair(jf1.mo3768b(HttpClient.class), AbstractC10949fW0.m29437j0(new Pair(BASE, new DIObject(Dependencies$init$9.INSTANCE, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0)), new Pair(ANALYTICS, new DIObject(Dependencies$init$10.INSTANCE, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0))));
        Pair pair9 = new Pair(jf1.mo3768b(InterfaceC10122aQ1.class), AbstractC10949fW0.m29437j0(new Pair("local", new DIObject(Dependencies$init$11.INSTANCE, 0 == true ? 1 : 0, i, 0 == true ? 1 : 0)), new Pair("remote", new DIObject(Dependencies$init$12.INSTANCE, null, i, 0 == true ? 1 : 0))));
        int i2 = 2;
        int i3 = 2;
        int i4 = 2;
        AbstractC10949fW0.m29443p0(hashMap, Uv2.m7484S(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, new Pair(jf1.mo3768b(AnalyticsEventQueueDispatcher.class), singleVariantDiObject$default(this, Dependencies$init$13.INSTANCE, null, 2, null)), new Pair(jf1.mo3768b(AnalyticsTracker.class), AbstractC10949fW0.m29437j0(new Pair(BASE, new DIObject(Dependencies$init$14.INSTANCE, 0 == true ? 1 : 0, i2, 0 == true ? 1 : 0)), new Pair(RECORD_ONLY, new DIObject(Dependencies$init$15.INSTANCE, 0 == true ? 1 : 0, i2, 0 == true ? 1 : 0)))), new Pair(jf1.mo3768b(NetworkConnectionCreator.class), singleVariantDiObject$default(this, Dependencies$init$16.INSTANCE, null, 2, null)), new Pair(jf1.mo3768b(NetConfigManager.class), singleVariantDiObject$default(this, Dependencies$init$17.INSTANCE, null, 2, null)), new Pair(jf1.mo3768b(HttpResponseManager.class), AbstractC10949fW0.m29437j0(new Pair(BASE, new DIObject(Dependencies$init$18.INSTANCE, 0 == true ? 1 : 0, i3, 0 == true ? 1 : 0)), new Pair(ANALYTICS, new DIObject(Dependencies$init$19.INSTANCE, 0 == true ? 1 : 0, i3, 0 == true ? 1 : 0)))), new Pair(jf1.mo3768b(ResponseBodyConverter.class), singleVariantDiObject$default(this, Dependencies$init$20.INSTANCE, null, 2, null)), new Pair(jf1.mo3768b(ResponseCacheKeyProvider.class), singleVariantDiObject$default(this, Dependencies$init$21.INSTANCE, null, 2, null)), new Pair(jf1.mo3768b(PayloadProvider.class), singleVariantDiObject$default(this, Dependencies$init$22.INSTANCE, null, 2, null)), new Pair(jf1.mo3768b(MainRequestFactory.class), singleVariantDiObject$default(this, new Dependencies$init$23(config), null, 2, null)), new Pair(jf1.mo3768b(AuxRequestFactory.class), singleVariantDiObject$default(this, new Dependencies$init$24(config), null, 2, null)), new Pair(jf1.mo3768b(InstallationMetaCreator.class), singleVariantDiObject$default(this, Dependencies$init$25.INSTANCE, null, 2, null)), new Pair(jf1.mo3768b(MetaInfoRetriever.class), singleVariantDiObject$default(this, new Dependencies$init$26(appContext), null, 2, null)), new Pair(jf1.mo3768b(CrossplatformMetaRetriever.class), singleVariantDiObject$default(this, Dependencies$init$27.INSTANCE, null, 2, null)), new Pair(jf1.mo3768b(AdaptyUiAccessor.class), singleVariantDiObject$default(this, Dependencies$init$28.INSTANCE, null, 2, null)), new Pair(jf1.mo3768b(AdIdRetriever.class), singleVariantDiObject$default(this, new Dependencies$init$29(config, appContext), null, 2, null)), new Pair(jf1.mo3768b(AppSetIdRetriever.class), singleVariantDiObject$default(this, new Dependencies$init$30(appContext), null, 2, null)), new Pair(jf1.mo3768b(StoreCountryRetriever.class), singleVariantDiObject$default(this, Dependencies$init$31.INSTANCE, null, 2, null)), new Pair(jf1.mo3768b(UserAgentRetriever.class), singleVariantDiObject$default(this, new Dependencies$init$32(appContext), null, 2, null)), new Pair(jf1.mo3768b(IPv4Retriever.class), singleVariantDiObject$default(this, new Dependencies$init$33(config), null, 2, null)), new Pair(jf1.mo3768b(FallbackPaywallRetriever.class), singleVariantDiObject$default(this, new Dependencies$init$34(appContext), null, 2, null)), new Pair(jf1.mo3768b(CustomAttributeValidator.class), singleVariantDiObject$default(this, Dependencies$init$35.INSTANCE, null, 2, null)), new Pair(jf1.mo3768b(VariationPicker.class), singleVariantDiObject$default(this, Dependencies$init$36.INSTANCE, null, 2, null)), new Pair(jf1.mo3768b(AttributionHelper.class), singleVariantDiObject$default(this, Dependencies$init$37.INSTANCE, null, 2, null)), new Pair(jf1.mo3768b(PriceFormatter.class), singleVariantDiObject$default(this, Dependencies$init$38.INSTANCE, null, 2, null)), new Pair(jf1.mo3768b(HashingHelper.class), singleVariantDiObject$default(this, Dependencies$init$39.INSTANCE, null, 2, null)), new Pair(jf1.mo3768b(ProfileStateChangeChecker.class), singleVariantDiObject$default(this, Dependencies$init$40.INSTANCE, null, 2, null)), new Pair(jf1.mo3768b(RemoteConfigMapper.class), singleVariantDiObject$default(this, Dependencies$init$41.INSTANCE, null, 2, null)), new Pair(jf1.mo3768b(PlacementMapper.class), singleVariantDiObject$default(this, Dependencies$init$42.INSTANCE, null, 2, null)), new Pair(jf1.mo3768b(FlowMapper.class), singleVariantDiObject$default(this, Dependencies$init$43.INSTANCE, null, 2, null)), new Pair(jf1.mo3768b(ProductMapper.class), singleVariantDiObject$default(this, new Dependencies$init$44(appContext), null, 2, null)), new Pair(jf1.mo3768b(OnboardingMapper.class), singleVariantDiObject$default(this, Dependencies$init$45.INSTANCE, null, 2, null)), new Pair(jf1.mo3768b(ReplacementModeMapper.class), singleVariantDiObject$default(this, Dependencies$init$46.INSTANCE, null, 2, null)), new Pair(jf1.mo3768b(InstallRegistrationResponseDataMapper.class), singleVariantDiObject$default(this, Dependencies$init$47.INSTANCE, null, 2, null)), new Pair(jf1.mo3768b(InstallationPayloadMapper.class), singleVariantDiObject$default(this, Dependencies$init$48.INSTANCE, null, 2, null)), new Pair(jf1.mo3768b(ProfileMapper.class), singleVariantDiObject$default(this, Dependencies$init$49.INSTANCE, null, 2, null)), new Pair(jf1.mo3768b(StoreManager.class), singleVariantDiObject$default(this, new Dependencies$init$50(appContext, config), null, 2, null)), new Pair(jf1.mo3768b(ReferrerManager.class), singleVariantDiObject$default(this, new Dependencies$init$51(appContext), null, 2, null)), new Pair(jf1.mo3768b(LifecycleAwareRequestRunner.class), singleVariantDiObject$default(this, Dependencies$init$52.INSTANCE, null, 2, null)), new Pair(jf1.mo3768b(LifecycleManager.class), singleVariantDiObject$default(this, new Dependencies$init$53(appContext), null, 2, null)), new Pair(jf1.mo3768b(ReentrantReadWriteLock.class), AbstractC10949fW0.m29437j0(new Pair(CROSS_PLACEMENT_INFO, new DIObject(Dependencies$init$54.INSTANCE, 0 == true ? 1 : 0, 2, 0 == true ? 1 : 0)), new Pair(PRODUCT_PAL_MAPPING, new DIObject(Dependencies$init$55.INSTANCE, 0 == true ? 1 : 0, i4, 0 == true ? 1 : 0)), new Pair(VALIDATE_DATA, new DIObject(Dependencies$init$56.INSTANCE, null, i4, 0 == true ? 1 : 0)), new Pair(NET_CONFIG, new DIObject(Dependencies$init$57.INSTANCE, 0 == true ? 1 : 0, 2, 0 == true ? 1 : 0)))), new Pair(jf1.mo3768b(BasePlacementFetcher.class), singleVariantDiObject$default(this, Dependencies$init$58.INSTANCE, null, 2, null)), new Pair(jf1.mo3768b(PaywallInteractor.class), singleVariantDiObject$default(this, new Dependencies$init$59(config), null, 2, null)), new Pair(jf1.mo3768b(OnboardingInteractor.class), singleVariantDiObject$default(this, Dependencies$init$60.INSTANCE, null, 2, null)), new Pair(jf1.mo3768b(FlowInteractor.class), singleVariantDiObject$default(this, Dependencies$init$61.INSTANCE, null, 2, null)), new Pair(jf1.mo3768b(OfflineProfileManager.class), singleVariantDiObject$default(this, Dependencies$init$62.INSTANCE, null, 2, null)), new Pair(jf1.mo3768b(ProfileInteractor.class), singleVariantDiObject$default(this, new Dependencies$init$63(config), null, 2, null)), new Pair(jf1.mo3768b(PurchasesInteractor.class), singleVariantDiObject$default(this, new Dependencies$init$64(config), null, 2, null)), new Pair(jf1.mo3768b(AuthInteractor.class), singleVariantDiObject$default(this, Dependencies$init$65.INSTANCE, null, 2, null)), new Pair(jf1.mo3768b(UserAcquisitionInteractor.class), singleVariantDiObject$default(this, Dependencies$init$66.INSTANCE, null, 2, null)), new Pair(jf1.mo3768b(BrowserLauncher.class), singleVariantDiObject$default(this, Dependencies$init$67.INSTANCE, null, 2, null)), new Pair(jf1.mo3768b(WebPaywallUrlCreator.class), singleVariantDiObject$default(this, Dependencies$init$68.INSTANCE, null, 2, null)), new Pair(jf1.mo3768b(AdaptyInternal.class), singleVariantDiObject$default(this, new Dependencies$init$69(config), null, 2, null)), new Pair(jf1.mo3768b(ConnectivityHelper.class), singleVariantDiObject$default(this, new Dependencies$init$70(appContext), null, 2, null))));
        InterfaceC13254te0 interfaceC13254te0 = onInitialDepsCreated;
        if (interfaceC13254te0 != null) {
            interfaceC13254te0.invoke();
        }
    }

    public final <T> Lazy inject(String named, InterfaceC13254te0 putIfAbsent) {
        OM0 om0 = OM0.f10861a;
        AbstractC10379bz0.m10849c0();
        throw null;
    }

    public final <T> T injectInternal(String named, InterfaceC13254te0 putIfAbsent) {
        AbstractC10379bz0.m10849c0();
        throw null;
    }

    public final <T> T resolve(String named, XD0 classOfT, InterfaceC13254te0 putIfAbsent) {
        AbstractC10379bz0.m10865q(classOfT, "classOfT");
        if (putIfAbsent == null) {
            Map<String, DIObject<?>> map2 = map.get(classOfT);
            AbstractC10379bz0.m10862n(map2);
            DIObject<?> dIObject = map2.get(named);
            AbstractC10379bz0.m10863o(dIObject, "null cannot be cast to non-null type com.adapty.internal.di.DIObject<T of com.adapty.internal.di.Dependencies.resolve>");
            return (T) dIObject.provide$adapty_release();
        }
        Map<String, DIObject<?>> map3 = map.get(classOfT);
        if (map3 == null) {
            DIObject dIObject2 = (DIObject) putIfAbsent.invoke();
            INSTANCE.contribute(new Pair<>(classOfT, AbstractC11112gW0.m29787f0(new Pair(named, dIObject2))));
            return (T) dIObject2.provide$adapty_release();
        }
        DIObject<?> dIObject3 = map3.get(named);
        DIObject<?> dIObject4 = dIObject3 instanceof DIObject ? dIObject3 : null;
        if (dIObject4 != null) {
            return (T) dIObject4.provide$adapty_release();
        }
        DIObject dIObject5 = (DIObject) putIfAbsent.invoke();
        Dependencies dependencies = INSTANCE;
        LinkedHashMap m29450w0 = AbstractC10949fW0.m29450w0(map3);
        m29450w0.put(named, dIObject5);
        dependencies.contribute(new Pair<>(classOfT, m29450w0));
        return (T) dIObject5.provide$adapty_release();
    }

    public final void setOnInitialDepsCreated(InterfaceC13254te0 interfaceC13254te0) {
        onInitialDepsCreated = interfaceC13254te0;
    }

    public final <T> Map<String, DIObject<T>> singleVariantDiObject(InterfaceC13254te0 initializer, DIObject.InitType initType) {
        AbstractC10379bz0.m10865q(initializer, "initializer");
        AbstractC10379bz0.m10865q(initType, "initType");
        return AbstractC11112gW0.m29787f0(new Pair(null, new DIObject(initializer, initType)));
    }

    public final void contribute(Pair<? extends XD0, ? extends Map<String, ? extends DIObject<?>>> dep) {
        AbstractC10379bz0.m10865q(dep, "dep");
        map.put(dep.f51157a, dep.f51158b);
    }
}
