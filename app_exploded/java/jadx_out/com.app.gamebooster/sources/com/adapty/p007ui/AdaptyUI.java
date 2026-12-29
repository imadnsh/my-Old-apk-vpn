package com.adapty.p007ui;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.adapty.Adapty;
import com.adapty.internal.crossplatform.AdaptyCustomAssetTypeAdapterFactory;
import com.adapty.internal.crossplatform.AdaptyFlowPaywallTypeAdapterFactory;
import com.adapty.internal.p006di.DIObject;
import com.adapty.internal.p006di.Dependencies;
import com.adapty.internal.utils.InternalAdaptyApi;
import com.adapty.models.AdaptyFlow;
import com.adapty.models.AdaptyOnboarding;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.models.AdaptyWebPresentation;
import com.adapty.p007ui.internal.cache.CacheCleanupService;
import com.adapty.p007ui.internal.cache.CacheFileManager;
import com.adapty.p007ui.internal.cache.MediaCacheConfigManager;
import com.adapty.p007ui.internal.cache.MediaFetchService;
import com.adapty.p007ui.internal.mapping.viewconfig.ConfigNormalizerKt;
import com.adapty.p007ui.internal.mapping.viewconfig.ViewConfigurationMapper;
import com.adapty.p007ui.internal.p008ui.attributes.AppearanceAnimation;
import com.adapty.p007ui.internal.p008ui.attributes.ScreenTransition;
import com.adapty.p007ui.internal.p008ui.element.BoxElement;
import com.adapty.p007ui.internal.p008ui.element.OverlayItem;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.adapty.p007ui.internal.script.JSActionBridge;
import com.adapty.p007ui.internal.script.JSStateMachine;
import com.adapty.p007ui.internal.script.StateHandler;
import com.adapty.p007ui.internal.store.FlowRuntimeState;
import com.adapty.p007ui.internal.utils.AdaptyUiVideoAccessor;
import com.adapty.p007ui.internal.utils.ContentWrapper;
import com.adapty.p007ui.internal.utils.FlowMode;
import com.adapty.p007ui.internal.utils.TwoWayBinding;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.p007ui.internal.utils.VisualValue;
import com.adapty.p007ui.listeners.AdaptyFlowEventListener;
import com.adapty.p007ui.listeners.AdaptyUiObserverModeHandler;
import com.adapty.p007ui.listeners.AdaptyUiTagResolver;
import com.adapty.p007ui.listeners.AdaptyUiTimerResolver;
import com.adapty.p007ui.onboardings.AdaptyOnboardingConfiguration;
import com.adapty.p007ui.onboardings.AdaptyOnboardingView;
import com.adapty.p007ui.onboardings.internal.serialization.OnboardingCommonDeserializer;
import com.adapty.p007ui.onboardings.listeners.AdaptyOnboardingEventListener;
import com.adapty.utils.AdaptyLogLevel;
import com.adapty.utils.ResultCallback;
import com.adapty.utils.TimeInterval;
import com.facebook.react.modules.appstate.AppStateModule;
import com.google.android.gms.ads.RequestConfiguration;
import com.ironsource.C3415H2;
import com.ironsource.C5126m4;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.apache.commons.net.nntp.NNTPReply;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.AbstractC13186t92;
import p000.AbstractC13426uh0;
import p000.AbstractC7626li;
import p000.C11411iI1;
import p000.C12994s00;
import p000.C9696Ti0;
import p000.GD0;
import p000.IF1;
import p000.InterfaceC7607lR;
import p000.JF1;
import p000.OM0;
import p000.Uv2;
import p000.XD0;

@Metadata(m32049d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001:\u0004OPQRB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jk\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J1\u0010 \u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b \u0010!J;\u0010+\u001a\u00020*2\u0006\u0010#\u001a\u00020\"2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$2\b\b\u0002\u0010'\u001a\u00020&2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00060(H\u0007¢\u0006\u0004\b+\u0010,J!\u00101\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020-2\b\b\u0002\u00100\u001a\u00020/H\u0007¢\u0006\u0004\b1\u00102J#\u00105\u001a\u00020*2\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u000103H\u0002¢\u0006\u0004\b5\u00106J\u0017\u00109\u001a\u00020*2\u0006\u00108\u001a\u000207H\u0007¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020*2\u0006\u0010<\u001a\u00020;H\u0007¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020*H\u0002¢\u0006\u0004\b?\u0010\u0003J\u0017\u0010B\u001a\u00020*2\u0006\u0010A\u001a\u00020@H\u0002¢\u0006\u0004\bB\u0010CR\u001b\u0010I\u001a\u00020D8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001b\u0010N\u001a\u00020J8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u0010F\u001a\u0004\bL\u0010M¨\u0006S"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;", "flowConfiguration", "", "Lcom/adapty/models/AdaptyPaywallProduct;", AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS, "Lcom/adapty/ui/listeners/AdaptyFlowEventListener;", "eventListener", "Lcom/adapty/ui/AdaptyFlowInsets;", "insets", "Lcom/adapty/ui/AdaptyCustomAssets;", "customAssets", "Lcom/adapty/ui/listeners/AdaptyUiTagResolver;", "tagResolver", "Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;", "timerResolver", "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;", "observerModeHandler", "Lcom/adapty/ui/AdaptyFlowView;", "getFlowView", "(Landroid/app/Activity;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;)Lcom/adapty/ui/AdaptyFlowView;", "Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;", "viewConfig", "Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;", "", "safeAreaPaddings", "Lcom/adapty/ui/onboardings/AdaptyOnboardingView;", "getOnboardingView", "(Landroid/app/Activity;Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;Z)Lcom/adapty/ui/onboardings/AdaptyOnboardingView;", "Lcom/adapty/models/AdaptyFlow;", "flow", "", "locale", "Lcom/adapty/utils/TimeInterval;", C3415H2.f28559t, "Lcom/adapty/utils/ResultCallback;", "callback", "LTi2;", "getFlowConfiguration", "(Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;Lcom/adapty/utils/TimeInterval;Lcom/adapty/utils/ResultCallback;)V", "Lcom/adapty/models/AdaptyOnboarding;", "onboarding", "Lcom/adapty/models/AdaptyWebPresentation;", "externalUrlsPresentation", "getOnboardingConfiguration", "(Lcom/adapty/models/AdaptyOnboarding;Lcom/adapty/models/AdaptyWebPresentation;)Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;", "", "rawConfig", "preloadMedia", "(Ljava/util/Map;)V", "Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration;", "config", "configureMediaCache", "(Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration;)V", "Lcom/adapty/ui/AdaptyUI$ClearCacheStrategy;", C5126m4.f.f35843e, "clearMediaCache", "(Lcom/adapty/ui/AdaptyUI$ClearCacheStrategy;)V", "initAllDeps", "Landroid/content/Context;", "appContext", "contributeDepsOnAdaptyReady", "(Landroid/content/Context;)V", "Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;", "viewConfigMapper$delegate", "Lkotlin/Lazy;", "getViewConfigMapper", "()Lcom/adapty/ui/internal/mapping/viewconfig/ViewConfigurationMapper;", "viewConfigMapper", "Lcom/adapty/ui/internal/cache/MediaFetchService;", "mediaFetchService$delegate", "getMediaFetchService", "()Lcom/adapty/ui/internal/cache/MediaFetchService;", "mediaFetchService", "Action", "ClearCacheStrategy", "FlowConfiguration", "MediaCacheConfiguration", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyUI {
    public static final int $stable;
    public static final AdaptyUI INSTANCE;

    /* renamed from: mediaFetchService$delegate, reason: from kotlin metadata */
    private static final Lazy mediaFetchService;

    /* renamed from: viewConfigMapper$delegate, reason: from kotlin metadata */
    private static final Lazy viewConfigMapper;

    @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$Action;", "", "()V", "Close", "Custom", "OpenUrl", "Lcom/adapty/ui/AdaptyUI$Action$Close;", "Lcom/adapty/ui/AdaptyUI$Action$Custom;", "Lcom/adapty/ui/AdaptyUI$Action$OpenUrl;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static abstract class Action {
        public static final int $stable = 0;

        @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$Action$Close;", "Lcom/adapty/ui/AdaptyUI$Action;", "()V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Close extends Action {
            public static final int $stable = 0;
            public static final Close INSTANCE = new Close();

            private Close() {
                super(null);
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$Action$Custom;", "Lcom/adapty/ui/AdaptyUI$Action;", "customId", "", "(Ljava/lang/String;)V", "getCustomId", "()Ljava/lang/String;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Custom extends Action {
            public static final int $stable = 0;
            private final String customId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Custom(String str) {
                super(null);
                AbstractC10379bz0.m10865q(str, "customId");
                this.customId = str;
            }

            public final String getCustomId() {
                return this.customId;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$Action$OpenUrl;", "Lcom/adapty/ui/AdaptyUI$Action;", "url", "", "presentation", "Lcom/adapty/models/AdaptyWebPresentation;", "(Ljava/lang/String;Lcom/adapty/models/AdaptyWebPresentation;)V", "getPresentation", "()Lcom/adapty/models/AdaptyWebPresentation;", "getUrl", "()Ljava/lang/String;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class OpenUrl extends Action {
            public static final int $stable = 8;
            private final AdaptyWebPresentation presentation;
            private final String url;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OpenUrl(String str, AdaptyWebPresentation adaptyWebPresentation) {
                super(null);
                AbstractC10379bz0.m10865q(str, "url");
                AbstractC10379bz0.m10865q(adaptyWebPresentation, "presentation");
                this.url = str;
                this.presentation = adaptyWebPresentation;
            }

            public final AdaptyWebPresentation getPresentation() {
                return this.presentation;
            }

            public final String getUrl() {
                return this.url;
            }

            public /* synthetic */ OpenUrl(String str, AdaptyWebPresentation adaptyWebPresentation, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? AdaptyWebPresentation.ExternalBrowser : adaptyWebPresentation);
            }
        }

        public /* synthetic */ Action(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Action() {
        }
    }

    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$ClearCacheStrategy;", "", "(Ljava/lang/String;I)V", "CLEAR_ALL", "CLEAR_EXPIRED_ONLY", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public enum ClearCacheStrategy {
        CLEAR_ALL,
        CLEAR_EXPIRED_ONLY
    }

    @Metadata(m32049d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001:\u0006<=>?@AB£\u0001\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\f\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f0\f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00130\f\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0006\u0012\u0006\u0010\u0017\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b\u0007\u0010%R\u001a\u0010\b\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b&\u0010%R\u001a\u0010\n\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b(\u0010)R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001e\u001a\u0004\b*\u0010 R&\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010+\u001a\u0004\b,\u0010-R&\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f0\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010+\u001a\u0004\b.\u0010-R\u001a\u0010\u0012\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010/\u001a\u0004\b0\u00101R&\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00130\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010+\u001a\u0004\b2\u0010-R\u001a\u0010\u0015\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u001e\u001a\u0004\b3\u0010 R\u001a\u0010\u0016\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010$\u001a\u0004\b4\u0010%R\u001a\u0010\u0017\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010$\u001a\u0004\b5\u0010%R\u001a\u0010\u0018\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010$\u001a\u0004\b6\u0010%R\u001a\u00108\u001a\u0002078@X\u0080\u0004¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;¨\u0006B"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration;", "", "", "id", "Lcom/adapty/ui/internal/utils/FlowMode;", C5126m4.a.f35779t, "", "isHard", "isRtl", "Ljava/util/Locale;", "locale", "localizationId", "", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", ViewConfigurationMapper.ASSETS, "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$TextItem;", "texts", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;", ConfigNormalizerKt.SCREENS, "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;", "navigators", "initialScript", "showPurchaseLoader", "showRestoreLoader", "isLegacyFormat", "<init>", "(Ljava/lang/String;Lcom/adapty/ui/internal/utils/FlowMode;ZZLjava/util/Locale;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;Ljava/util/Map;Ljava/lang/String;ZZZ)V", "LTi2;", "prepareForReuse", "()V", "Ljava/lang/String;", "getId$adapty_ui_release", "()Ljava/lang/String;", "Lcom/adapty/ui/internal/utils/FlowMode;", "getMode$adapty_ui_release", "()Lcom/adapty/ui/internal/utils/FlowMode;", "Z", "()Z", "isRtl$adapty_ui_release", "Ljava/util/Locale;", "getLocale$adapty_ui_release", "()Ljava/util/Locale;", "getLocalizationId$adapty_ui_release", "Ljava/util/Map;", "getAssets$adapty_ui_release", "()Ljava/util/Map;", "getTexts$adapty_ui_release", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;", "getScreens$adapty_ui_release", "()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;", "getNavigators$adapty_ui_release", "getInitialScript$adapty_ui_release", "getShowPurchaseLoader$adapty_ui_release", "getShowRestoreLoader$adapty_ui_release", "isLegacyFormat$adapty_ui_release", "Lcom/adapty/ui/internal/store/FlowRuntimeState;", "runtimeState", "Lcom/adapty/ui/internal/store/FlowRuntimeState;", "getRuntimeState$adapty_ui_release", "()Lcom/adapty/ui/internal/store/FlowRuntimeState;", "Asset", "NavigatorConfig", "RichText", "Screen", "ScreenBundle", "TextItem", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class FlowConfiguration {
        public static final int $stable = 8;
        private final Map<String, Asset> assets;
        private final String id;
        private final String initialScript;
        private final boolean isHard;
        private final boolean isLegacyFormat;
        private final boolean isRtl;
        private final Locale locale;
        private final String localizationId;
        private final FlowMode mode;
        private final Map<String, NavigatorConfig> navigators;
        private final FlowRuntimeState runtimeState;
        private final ScreenBundle screens;
        private final boolean showPurchaseLoader;
        private final boolean showRestoreLoader;
        private final Map<String, TextItem> texts;

        @Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\t\u0007\b\t\n\u000b\f\r\u000e\u000fB\u0011\b\u0004\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0003\u0010\u0011\u0012¨\u0006\u0013"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "", "customId", "", "(Ljava/lang/String;)V", "getCustomId$adapty_ui_release", "()Ljava/lang/String;", "Color", "Composite", "Filling", "Font", "Gradient", "Image", "RemoteImage", "Unknown", "Video", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Unknown;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static abstract class Asset {
            public static final int $stable = 0;
            private final String customId;

            @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0000\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;", "value", "", "customId", "", "(ILjava/lang/String;)V", "getValue$adapty_ui_release", "()I", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Color extends Filling.Local {
                public static final int $stable = 0;
                private final int value;

                public /* synthetic */ Color(int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                    this(i, (i2 & 2) != 0 ? null : str);
                }

                /* renamed from: getValue$adapty_ui_release, reason: from getter */
                public final int getValue() {
                    return this.value;
                }

                public Color(int i, String str) {
                    super(str, null);
                    this.value = i;
                }
            }

            @Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0005B\u0011\b\u0004\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "customId", "", "(Ljava/lang/String;)V", "Local", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$RemoteImage;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static abstract class Filling extends Asset {
                public static final int $stable = 0;

                @Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling;", "customId", "", "(Ljava/lang/String;)V", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                public static abstract class Local extends Filling {
                    public static final int $stable = 0;

                    public /* synthetic */ Local(String str, DefaultConstructorMarker defaultConstructorMarker) {
                        this(str);
                    }

                    private Local(String str) {
                        super(str, null);
                    }
                }

                public /* synthetic */ Filling(String str, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str);
                }

                private Filling(String str) {
                    super(str, null);
                }
            }

            @Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001Ba\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0010R\u0018\u0010\f\u001a\u0004\u0018\u00010\u0007X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\b\u001a\u00020\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\r\u001a\u0004\u0018\u00010\u000bX\u0080\u0004¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000bX\u0080\u0004¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001b\u0010\u0019R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\n\u001a\u00020\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006\""}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "familyName", "", "resources", "", "weight", "", "isItalic", "", "size", "", C5126m4.i.f35949V, "letterSpacing", "lineHeight", "customId", "(Ljava/lang/String;Ljava/util/List;IZFLjava/lang/Integer;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;)V", "getColor$adapty_ui_release", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFamilyName$adapty_ui_release", "()Ljava/lang/String;", "isItalic$adapty_ui_release", "()Z", "getLetterSpacing$adapty_ui_release", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getLineHeight$adapty_ui_release", "getResources$adapty_ui_release", "()Ljava/util/List;", "getSize$adapty_ui_release", "()F", "getWeight$adapty_ui_release", "()I", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Font extends Asset {
                public static final int $stable = 8;
                private final Integer color;
                private final String familyName;
                private final boolean isItalic;
                private final Float letterSpacing;
                private final Float lineHeight;
                private final List<String> resources;
                private final float size;
                private final int weight;

                public /* synthetic */ Font(String str, List list, int i, boolean z, float f, Integer num, Float f2, Float f3, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str, list, i, z, f, num, f2, f3, (i2 & 256) != 0 ? null : str2);
                }

                /* renamed from: getColor$adapty_ui_release, reason: from getter */
                public final Integer getColor() {
                    return this.color;
                }

                /* renamed from: getFamilyName$adapty_ui_release, reason: from getter */
                public final String getFamilyName() {
                    return this.familyName;
                }

                /* renamed from: getLetterSpacing$adapty_ui_release, reason: from getter */
                public final Float getLetterSpacing() {
                    return this.letterSpacing;
                }

                /* renamed from: getLineHeight$adapty_ui_release, reason: from getter */
                public final Float getLineHeight() {
                    return this.lineHeight;
                }

                public final List<String> getResources$adapty_ui_release() {
                    return this.resources;
                }

                /* renamed from: getSize$adapty_ui_release, reason: from getter */
                public final float getSize() {
                    return this.size;
                }

                /* renamed from: getWeight$adapty_ui_release, reason: from getter */
                public final int getWeight() {
                    return this.weight;
                }

                /* renamed from: isItalic$adapty_ui_release, reason: from getter */
                public final boolean getIsItalic() {
                    return this.isItalic;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Font(String str, List<String> list, int i, boolean z, float f, Integer num, Float f2, Float f3, String str2) {
                    super(str2, null);
                    AbstractC10379bz0.m10865q(str, "familyName");
                    AbstractC10379bz0.m10865q(list, "resources");
                    this.familyName = str;
                    this.resources = list;
                    this.weight = i;
                    this.isItalic = z;
                    this.size = f;
                    this.color = num;
                    this.letterSpacing = f2;
                    this.lineHeight = f3;
                }
            }

            @Metadata(m32049d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001:\u0003\u0012\u0013\u0014B1\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bR\u0014\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;", "type", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Type;", AdaptyCustomAssetTypeAdapterFactory.VALUES, "", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Value;", AdaptyCustomAssetTypeAdapterFactory.POINTS, "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Points;", "customId", "", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Type;Ljava/util/List;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Points;Ljava/lang/String;)V", "getPoints$adapty_ui_release", "()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Points;", "getType$adapty_ui_release", "()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Type;", "getValues$adapty_ui_release", "()Ljava/util/List;", "Points", "Type", "Value", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Gradient extends Filling.Local {
                public static final int $stable = 8;
                private final Points points;
                private final Type type;
                private final List<Value> values;

                @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u0086\u0002J\t\u0010\u000e\u001a\u00020\u0003H\u0086\u0002J\t\u0010\u000f\u001a\u00020\u0003H\u0086\u0002J\t\u0010\u0010\u001a\u00020\u0003H\u0086\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Points;", "", "x0", "", "y0", "x1", "y1", "(FFFF)V", "getX0", "()F", "getX1", "getY0", "getY1", "component1", "component2", "component3", "component4", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                public static final class Points {
                    private final float x0;
                    private final float x1;
                    private final float y0;
                    private final float y1;

                    public Points(float f, float f2, float f3, float f4) {
                        this.x0 = f;
                        this.y0 = f2;
                        this.x1 = f3;
                        this.y1 = f4;
                    }

                    /* renamed from: component1, reason: from getter */
                    public final float getX0() {
                        return this.x0;
                    }

                    /* renamed from: component2, reason: from getter */
                    public final float getY0() {
                        return this.y0;
                    }

                    /* renamed from: component3, reason: from getter */
                    public final float getX1() {
                        return this.x1;
                    }

                    /* renamed from: component4, reason: from getter */
                    public final float getY1() {
                        return this.y1;
                    }

                    public final float getX0() {
                        return this.x0;
                    }

                    public final float getX1() {
                        return this.x1;
                    }

                    public final float getY0() {
                        return this.y0;
                    }

                    public final float getY1() {
                        return this.y1;
                    }
                }

                @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Type;", "", "(Ljava/lang/String;I)V", "LINEAR", "RADIAL", "CONIC", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                public enum Type {
                    LINEAR,
                    RADIAL,
                    CONIC
                }

                @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u0086\u0002J\t\u0010\f\u001a\u00020\u0005H\u0086\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\r"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient$Value;", "", "p", "", C5126m4.i.f35949V, "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;", "(FLcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;)V", "getColor", "()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;", "getP", "()F", "component1", "component2", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                public static final class Value {
                    private final Color color;
                    private final float p;

                    public Value(float f, Color color) {
                        AbstractC10379bz0.m10865q(color, C5126m4.i.f35949V);
                        this.p = f;
                        this.color = color;
                    }

                    /* renamed from: component1, reason: from getter */
                    public final float getP() {
                        return this.p;
                    }

                    /* renamed from: component2, reason: from getter */
                    public final Color getColor() {
                        return this.color;
                    }

                    public final Color getColor() {
                        return this.color;
                    }

                    public final float getP() {
                        return this.p;
                    }
                }

                public /* synthetic */ Gradient(Type type, List list, Points points, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this(type, list, points, (i & 8) != 0 ? null : str);
                }

                /* renamed from: getPoints$adapty_ui_release, reason: from getter */
                public final Points getPoints() {
                    return this.points;
                }

                /* renamed from: getType$adapty_ui_release, reason: from getter */
                public final Type getType() {
                    return this.type;
                }

                public final List<Value> getValues$adapty_ui_release() {
                    return this.values;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Gradient(Type type, List<Value> list, Points points, String str) {
                    super(str, null);
                    AbstractC10379bz0.m10865q(type, "type");
                    AbstractC10379bz0.m10865q(list, AdaptyCustomAssetTypeAdapterFactory.VALUES);
                    AbstractC10379bz0.m10865q(points, AdaptyCustomAssetTypeAdapterFactory.POINTS);
                    this.type = type;
                    this.values = list;
                    this.points = points;
                }
            }

            @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0003\t\n\u000bB\u001b\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling$Local;", "source", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Source;", "customId", "", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Source;Ljava/lang/String;)V", "getSource$adapty_ui_release", "()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Source;", "Dimension", "ScaleType", "Source", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Image extends Filling.Local {
                public static final int $stable = 0;
                private final Source source;

                @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Dimension;", "", "(Ljava/lang/String;I)V", "WIDTH", "HEIGHT", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                public enum Dimension {
                    WIDTH,
                    HEIGHT
                }

                @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$ScaleType;", "", "(Ljava/lang/String;I)V", "FIT_MIN", "FIT_MAX", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                public enum ScaleType {
                    FIT_MIN,
                    FIT_MAX
                }

                @Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Source;", "", "()V", "AndroidAsset", "Base64Str", "Bitmap", "Uri", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Source$AndroidAsset;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Source$Base64Str;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Source$Bitmap;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Source$Uri;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                public static abstract class Source {
                    public static final int $stable = 0;

                    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Source$AndroidAsset;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Source;", "path", "", "(Ljava/lang/String;)V", "getPath$adapty_ui_release", "()Ljava/lang/String;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                    public static final class AndroidAsset extends Source {
                        public static final int $stable = 0;
                        private final String path;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AndroidAsset(String str) {
                            super(null);
                            AbstractC10379bz0.m10865q(str, "path");
                            this.path = str;
                        }

                        /* renamed from: getPath$adapty_ui_release, reason: from getter */
                        public final String getPath() {
                            return this.path;
                        }
                    }

                    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Source$Base64Str;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Source;", "imageBase64", "", "(Ljava/lang/String;)V", "getImageBase64$adapty_ui_release", "()Ljava/lang/String;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                    public static final class Base64Str extends Source {
                        public static final int $stable = 0;
                        private final String imageBase64;

                        public Base64Str(String str) {
                            super(null);
                            this.imageBase64 = str;
                        }

                        /* renamed from: getImageBase64$adapty_ui_release, reason: from getter */
                        public final String getImageBase64() {
                            return this.imageBase64;
                        }
                    }

                    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Source$Bitmap;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Source;", "bitmap", "Landroid/graphics/Bitmap;", "(Landroid/graphics/Bitmap;)V", "getBitmap$adapty_ui_release", "()Landroid/graphics/Bitmap;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                    public static final class Bitmap extends Source {
                        public static final int $stable = 8;
                        private final android.graphics.Bitmap bitmap;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public Bitmap(android.graphics.Bitmap bitmap) {
                            super(null);
                            AbstractC10379bz0.m10865q(bitmap, "bitmap");
                            this.bitmap = bitmap;
                        }

                        /* renamed from: getBitmap$adapty_ui_release, reason: from getter */
                        public final android.graphics.Bitmap getBitmap() {
                            return this.bitmap;
                        }
                    }

                    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Source$Uri;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image$Source;", "uri", "Landroid/net/Uri;", "(Landroid/net/Uri;)V", "getUri$adapty_ui_release", "()Landroid/net/Uri;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                    public static final class Uri extends Source {
                        public static final int $stable = 8;
                        private final android.net.Uri uri;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public Uri(android.net.Uri uri) {
                            super(null);
                            AbstractC10379bz0.m10865q(uri, "uri");
                            this.uri = uri;
                        }

                        /* renamed from: getUri$adapty_ui_release, reason: from getter */
                        public final android.net.Uri getUri() {
                            return this.uri;
                        }
                    }

                    public /* synthetic */ Source(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    private Source() {
                    }
                }

                public /* synthetic */ Image(Source source, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this(source, (i & 2) != 0 ? null : str);
                }

                /* renamed from: getSource$adapty_ui_release, reason: from getter */
                public final Source getSource() {
                    return this.source;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Image(Source source, String str) {
                    super(str, null);
                    AbstractC10379bz0.m10865q(source, "source");
                    this.source = source;
                }
            }

            @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B%\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$RemoteImage;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling;", "url", "", "preview", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;", "customId", "(Ljava/lang/String;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;Ljava/lang/String;)V", "getPreview$adapty_ui_release", "()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;", "getUrl$adapty_ui_release", "()Ljava/lang/String;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class RemoteImage extends Filling {
                public static final int $stable = 0;
                private final Image preview;
                private final String url;

                public /* synthetic */ RemoteImage(String str, Image image, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str, image, (i & 4) != 0 ? null : str2);
                }

                /* renamed from: getPreview$adapty_ui_release, reason: from getter */
                public final Image getPreview() {
                    return this.preview;
                }

                /* renamed from: getUrl$adapty_ui_release, reason: from getter */
                public final String getUrl() {
                    return this.url;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public RemoteImage(String str, Image image, String str2) {
                    super(str2, null);
                    AbstractC10379bz0.m10865q(str, "url");
                    this.url = str;
                    this.preview = image;
                }
            }

            @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u001d\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Unknown;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "fallbackAssetId", "", "customId", "(Ljava/lang/String;Ljava/lang/String;)V", "getFallbackAssetId$adapty_ui_release", "()Ljava/lang/String;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Unknown extends Asset {
                private final String fallbackAssetId;

                public /* synthetic */ Unknown(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str, (i & 2) != 0 ? null : str2);
                }

                /* renamed from: getFallbackAssetId$adapty_ui_release, reason: from getter */
                public final String getFallbackAssetId() {
                    return this.fallbackAssetId;
                }

                public Unknown(String str, String str2) {
                    super(str2, null);
                    this.fallbackAssetId = str;
                }
            }

            @Metadata(m32049d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0013B/\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tR\u0014\u0010\u0006\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\f\u001a\u0004\u0018\u00010\r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000b¨\u0006\u0014"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling;", "source", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video$Source;", "vRes", "", "hRes", "customId", "", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video$Source;IILjava/lang/String;)V", "getHRes$adapty_ui_release", "()I", "ratio", "", "getRatio$adapty_ui_release", "()Ljava/lang/Float;", "getSource", "()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video$Source;", "getVRes$adapty_ui_release", "Source", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Video extends Filling {
                public static final int $stable = 0;
                private final int hRes;
                private final Source source;
                private final int vRes;

                @Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video$Source;", "", "()V", "AndroidAsset", "Uri", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video$Source$AndroidAsset;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video$Source$Uri;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                public static abstract class Source {
                    public static final int $stable = 0;

                    @Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\r"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video$Source$AndroidAsset;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video$Source;", "path", "", "(Ljava/lang/String;)V", "getPath", "()Ljava/lang/String;", "equals", "", C5266r2.f37146d, "", "hashCode", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                    public static final class AndroidAsset extends Source {
                        public static final int $stable = 0;
                        private final String path;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AndroidAsset(String str) {
                            super(null);
                            AbstractC10379bz0.m10865q(str, "path");
                            this.path = str;
                        }

                        public boolean equals(Object other) {
                            if (this == other) {
                                return true;
                            }
                            if (!AndroidAsset.class.equals(other != null ? other.getClass() : null)) {
                                return false;
                            }
                            AbstractC10379bz0.m10863o(other, "null cannot be cast to non-null type com.adapty.ui.AdaptyUI.FlowConfiguration.Asset.Video.Source.AndroidAsset");
                            return AbstractC10379bz0.m10859k(this.path, ((AndroidAsset) other).path);
                        }

                        public final String getPath() {
                            return this.path;
                        }

                        public int hashCode() {
                            return this.path.hashCode();
                        }
                    }

                    @Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\r"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video$Source$Uri;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video$Source;", "uri", "Landroid/net/Uri;", "(Landroid/net/Uri;)V", "getUri", "()Landroid/net/Uri;", "equals", "", C5266r2.f37146d, "", "hashCode", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                    public static final class Uri extends Source {
                        public static final int $stable = 8;
                        private final android.net.Uri uri;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public Uri(android.net.Uri uri) {
                            super(null);
                            AbstractC10379bz0.m10865q(uri, "uri");
                            this.uri = uri;
                        }

                        public boolean equals(Object other) {
                            if (this == other) {
                                return true;
                            }
                            if (!Uri.class.equals(other != null ? other.getClass() : null)) {
                                return false;
                            }
                            AbstractC10379bz0.m10863o(other, "null cannot be cast to non-null type com.adapty.ui.AdaptyUI.FlowConfiguration.Asset.Video.Source.Uri");
                            return AbstractC10379bz0.m10859k(this.uri, ((Uri) other).uri);
                        }

                        public final android.net.Uri getUri() {
                            return this.uri;
                        }

                        public int hashCode() {
                            return this.uri.hashCode();
                        }
                    }

                    public /* synthetic */ Source(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    private Source() {
                    }
                }

                public /* synthetic */ Video(Source source, int i, int i2, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
                    this(source, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? null : str);
                }

                /* renamed from: getHRes$adapty_ui_release, reason: from getter */
                public final int getHRes() {
                    return this.hRes;
                }

                public final Float getRatio$adapty_ui_release() {
                    int i;
                    int i2 = this.hRes;
                    if (i2 <= 0 || (i = this.vRes) <= 0) {
                        return null;
                    }
                    return Float.valueOf(i2 / i);
                }

                public final Source getSource() {
                    return this.source;
                }

                /* renamed from: getVRes$adapty_ui_release, reason: from getter */
                public final int getVRes() {
                    return this.vRes;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Video(Source source, int i, int i2, String str) {
                    super(str, null);
                    AbstractC10379bz0.m10865q(source, "source");
                    this.source = source;
                    this.vRes = i;
                    this.hRes = i2;
                }
            }

            public /* synthetic */ Asset(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }

            /* renamed from: getCustomId$adapty_ui_release, reason: from getter */
            public final String getCustomId() {
                return this.customId;
            }

            private Asset(String str) {
                this.customId = str;
            }

            @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u0019\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u0006J \u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00010\u0000\"\n\b\u0001\u0010\u0001\u0018\u0001*\u00020\u0002H\u0080\b¢\u0006\u0002\b\fJ\"\u0010\r\u001a\n\u0012\u0004\u0012\u0002H\u0001\u0018\u00010\u0000\"\n\b\u0001\u0010\u0001\u0018\u0001*\u00020\u0002H\u0080\b¢\u0006\u0002\b\u000eR\u0015\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u000f"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "", C5126m4.i.f35958c0, "fallback", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;)V", "getFallback", "()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "getMain", "cast", "cast$adapty_ui_release", "castOrNull", "castOrNull$adapty_ui_release", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Composite<T extends Asset> {
                public static final int $stable = 0;
                private final T fallback;
                private final T main;

                public Composite(T t, T t2) {
                    AbstractC10379bz0.m10865q(t, C5126m4.i.f35958c0);
                    this.main = t;
                    this.fallback = t2;
                }

                public final /* synthetic */ <T extends Asset> Composite<T> cast$adapty_ui_release() {
                    return this;
                }

                public final <T extends Asset> Composite<T> castOrNull$adapty_ui_release() {
                    getMain();
                    AbstractC10379bz0.m10849c0();
                    throw null;
                }

                public final T getFallback() {
                    return this.fallback;
                }

                public final T getMain() {
                    return this.main;
                }

                public /* synthetic */ Composite(Asset asset, Asset asset2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this(asset, (i & 2) != 0 ? null : asset2);
                }
            }
        }

        @Metadata(m32049d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u001f !\"B½\u0001\b\u0004\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0003\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0003¢\u0006\u0002\u0010\u0011R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\r\u001a\u0004\u0018\u00010\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u001c\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u001c\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u001c\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u001c\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u001c\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u001c\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013\u0082\u0001\u0004#$%&¨\u0006'"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;", "", "onSystemBack", "", "Lcom/adapty/ui/internal/ui/element/Action;", "onOutsideTap", "onFocusChange", "onWillAppear", "onDidAppear", "onWillDisappear", "onDidDisappear", "contentScrollValue", "Lcom/adapty/ui/internal/utils/TwoWayBinding;", "footerScrollValue", "overlays", "Lcom/adapty/ui/internal/ui/element/OverlayItem;", "backgrounds", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/adapty/ui/internal/utils/TwoWayBinding;Lcom/adapty/ui/internal/utils/TwoWayBinding;Ljava/util/List;Ljava/util/List;)V", "getBackgrounds$adapty_ui_release", "()Ljava/util/List;", "getContentScrollValue$adapty_ui_release", "()Lcom/adapty/ui/internal/utils/TwoWayBinding;", "getFooterScrollValue$adapty_ui_release", "getOnDidAppear$adapty_ui_release", "getOnDidDisappear$adapty_ui_release", "getOnFocusChange$adapty_ui_release", "getOnOutsideTap$adapty_ui_release", "getOnSystemBack$adapty_ui_release", "getOnWillAppear$adapty_ui_release", "getOnWillDisappear$adapty_ui_release", "getOverlays$adapty_ui_release", "Flat", "Hero", "Plain", "Transparent", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Flat;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Hero;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Plain;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Transparent;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        @InternalAdaptyApi
        public static abstract class Screen {
            public static final int $stable = 8;
            private final List<OverlayItem> backgrounds;
            private final TwoWayBinding contentScrollValue;
            private final TwoWayBinding footerScrollValue;
            private final List<com.adapty.p007ui.internal.p008ui.element.Action> onDidAppear;
            private final List<com.adapty.p007ui.internal.p008ui.element.Action> onDidDisappear;
            private final List<com.adapty.p007ui.internal.p008ui.element.Action> onFocusChange;
            private final List<com.adapty.p007ui.internal.p008ui.element.Action> onOutsideTap;
            private final List<com.adapty.p007ui.internal.p008ui.element.Action> onSystemBack;
            private final List<com.adapty.p007ui.internal.p008ui.element.Action> onWillAppear;
            private final List<com.adapty.p007ui.internal.p008ui.element.Action> onWillDisappear;
            private final List<OverlayItem> overlays;

            @Metadata(m32049d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001BÙ\u0001\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\t\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\t¢\u0006\u0002\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Flat;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;", "cover", "Lcom/adapty/ui/internal/ui/element/BoxElement;", "contentWrapper", "Lcom/adapty/ui/internal/utils/ContentWrapper;", "footer", "Lcom/adapty/ui/internal/ui/element/UIElement;", "onSystemBack", "", "Lcom/adapty/ui/internal/ui/element/Action;", "onOutsideTap", "onFocusChange", "onWillAppear", "onDidAppear", "onWillDisappear", "onDidDisappear", "contentScrollValue", "Lcom/adapty/ui/internal/utils/TwoWayBinding;", "footerScrollValue", "overlays", "Lcom/adapty/ui/internal/ui/element/OverlayItem;", "backgrounds", "(Lcom/adapty/ui/internal/ui/element/BoxElement;Lcom/adapty/ui/internal/utils/ContentWrapper;Lcom/adapty/ui/internal/ui/element/UIElement;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/adapty/ui/internal/utils/TwoWayBinding;Lcom/adapty/ui/internal/utils/TwoWayBinding;Ljava/util/List;Ljava/util/List;)V", "getContentWrapper$adapty_ui_release", "()Lcom/adapty/ui/internal/utils/ContentWrapper;", "getCover$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/element/BoxElement;", "getFooter$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/element/UIElement;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Flat extends Screen {
                public static final int $stable = 8;
                private final ContentWrapper contentWrapper;
                private final BoxElement cover;
                private final UIElement footer;

                /* JADX WARN: Illegal instructions before constructor call */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* synthetic */ Flat(com.adapty.p007ui.internal.p008ui.element.BoxElement r19, com.adapty.p007ui.internal.utils.ContentWrapper r20, com.adapty.p007ui.internal.p008ui.element.UIElement r21, java.util.List r22, java.util.List r23, java.util.List r24, java.util.List r25, java.util.List r26, java.util.List r27, java.util.List r28, com.adapty.p007ui.internal.utils.TwoWayBinding r29, com.adapty.p007ui.internal.utils.TwoWayBinding r30, java.util.List r31, java.util.List r32, int r33, kotlin.jvm.internal.DefaultConstructorMarker r34) {
                    /*
                        r18 = this;
                        r0 = r33
                        r1 = r0 & 8
                        r2 = 0
                        if (r1 == 0) goto L9
                        r7 = r2
                        goto Lb
                    L9:
                        r7 = r22
                    Lb:
                        r1 = r0 & 16
                        if (r1 == 0) goto L11
                        r8 = r2
                        goto L13
                    L11:
                        r8 = r23
                    L13:
                        r1 = r0 & 32
                        if (r1 == 0) goto L19
                        r9 = r2
                        goto L1b
                    L19:
                        r9 = r24
                    L1b:
                        r1 = r0 & 64
                        if (r1 == 0) goto L21
                        r10 = r2
                        goto L23
                    L21:
                        r10 = r25
                    L23:
                        r1 = r0 & 128(0x80, float:1.794E-43)
                        if (r1 == 0) goto L29
                        r11 = r2
                        goto L2b
                    L29:
                        r11 = r26
                    L2b:
                        r1 = r0 & 256(0x100, float:3.59E-43)
                        if (r1 == 0) goto L31
                        r12 = r2
                        goto L33
                    L31:
                        r12 = r27
                    L33:
                        r1 = r0 & 512(0x200, float:7.175E-43)
                        if (r1 == 0) goto L39
                        r13 = r2
                        goto L3b
                    L39:
                        r13 = r28
                    L3b:
                        r1 = r0 & 1024(0x400, float:1.435E-42)
                        if (r1 == 0) goto L41
                        r14 = r2
                        goto L43
                    L41:
                        r14 = r29
                    L43:
                        r1 = r0 & 2048(0x800, float:2.87E-42)
                        if (r1 == 0) goto L49
                        r15 = r2
                        goto L4b
                    L49:
                        r15 = r30
                    L4b:
                        r1 = r0 & 4096(0x1000, float:5.74E-42)
                        s00 r2 = p000.C12994s00.f56619a
                        if (r1 == 0) goto L54
                        r16 = r2
                        goto L56
                    L54:
                        r16 = r31
                    L56:
                        r0 = r0 & 8192(0x2000, float:1.14794E-41)
                        if (r0 == 0) goto L65
                        r17 = r2
                    L5c:
                        r3 = r18
                        r4 = r19
                        r5 = r20
                        r6 = r21
                        goto L68
                    L65:
                        r17 = r32
                        goto L5c
                    L68:
                        r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.ui.AdaptyUI.FlowConfiguration.Screen.Flat.<init>(com.adapty.ui.internal.ui.element.BoxElement, com.adapty.ui.internal.utils.ContentWrapper, com.adapty.ui.internal.ui.element.UIElement, java.util.List, java.util.List, java.util.List, java.util.List, java.util.List, java.util.List, java.util.List, com.adapty.ui.internal.utils.TwoWayBinding, com.adapty.ui.internal.utils.TwoWayBinding, java.util.List, java.util.List, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
                }

                /* renamed from: getContentWrapper$adapty_ui_release, reason: from getter */
                public final ContentWrapper getContentWrapper() {
                    return this.contentWrapper;
                }

                /* renamed from: getCover$adapty_ui_release, reason: from getter */
                public final BoxElement getCover() {
                    return this.cover;
                }

                /* renamed from: getFooter$adapty_ui_release, reason: from getter */
                public final UIElement getFooter() {
                    return this.footer;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Flat(BoxElement boxElement, ContentWrapper contentWrapper, UIElement uIElement, List<com.adapty.p007ui.internal.p008ui.element.Action> list, List<com.adapty.p007ui.internal.p008ui.element.Action> list2, List<com.adapty.p007ui.internal.p008ui.element.Action> list3, List<com.adapty.p007ui.internal.p008ui.element.Action> list4, List<com.adapty.p007ui.internal.p008ui.element.Action> list5, List<com.adapty.p007ui.internal.p008ui.element.Action> list6, List<com.adapty.p007ui.internal.p008ui.element.Action> list7, TwoWayBinding twoWayBinding, TwoWayBinding twoWayBinding2, List<OverlayItem> list8, List<OverlayItem> list9) {
                    super(list, list2, list3, list4, list5, list6, list7, twoWayBinding, twoWayBinding2, list8, list9, null);
                    AbstractC10379bz0.m10865q(contentWrapper, "contentWrapper");
                    AbstractC10379bz0.m10865q(list8, "overlays");
                    AbstractC10379bz0.m10865q(list9, "backgrounds");
                    this.cover = boxElement;
                    this.contentWrapper = contentWrapper;
                    this.footer = uIElement;
                }
            }

            @Metadata(m32049d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B×\u0001\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\t\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\t¢\u0006\u0002\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Hero;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;", "cover", "Lcom/adapty/ui/internal/ui/element/BoxElement;", "contentWrapper", "Lcom/adapty/ui/internal/utils/ContentWrapper;", "footer", "Lcom/adapty/ui/internal/ui/element/UIElement;", "onSystemBack", "", "Lcom/adapty/ui/internal/ui/element/Action;", "onOutsideTap", "onFocusChange", "onWillAppear", "onDidAppear", "onWillDisappear", "onDidDisappear", "contentScrollValue", "Lcom/adapty/ui/internal/utils/TwoWayBinding;", "footerScrollValue", "overlays", "Lcom/adapty/ui/internal/ui/element/OverlayItem;", "backgrounds", "(Lcom/adapty/ui/internal/ui/element/BoxElement;Lcom/adapty/ui/internal/utils/ContentWrapper;Lcom/adapty/ui/internal/ui/element/UIElement;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/adapty/ui/internal/utils/TwoWayBinding;Lcom/adapty/ui/internal/utils/TwoWayBinding;Ljava/util/List;Ljava/util/List;)V", "getContentWrapper$adapty_ui_release", "()Lcom/adapty/ui/internal/utils/ContentWrapper;", "getCover$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/element/BoxElement;", "getFooter$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/element/UIElement;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Hero extends Screen {
                public static final int $stable = 8;
                private final ContentWrapper contentWrapper;
                private final BoxElement cover;
                private final UIElement footer;

                /* JADX WARN: Illegal instructions before constructor call */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* synthetic */ Hero(com.adapty.p007ui.internal.p008ui.element.BoxElement r19, com.adapty.p007ui.internal.utils.ContentWrapper r20, com.adapty.p007ui.internal.p008ui.element.UIElement r21, java.util.List r22, java.util.List r23, java.util.List r24, java.util.List r25, java.util.List r26, java.util.List r27, java.util.List r28, com.adapty.p007ui.internal.utils.TwoWayBinding r29, com.adapty.p007ui.internal.utils.TwoWayBinding r30, java.util.List r31, java.util.List r32, int r33, kotlin.jvm.internal.DefaultConstructorMarker r34) {
                    /*
                        r18 = this;
                        r0 = r33
                        r1 = r0 & 8
                        r2 = 0
                        if (r1 == 0) goto L9
                        r7 = r2
                        goto Lb
                    L9:
                        r7 = r22
                    Lb:
                        r1 = r0 & 16
                        if (r1 == 0) goto L11
                        r8 = r2
                        goto L13
                    L11:
                        r8 = r23
                    L13:
                        r1 = r0 & 32
                        if (r1 == 0) goto L19
                        r9 = r2
                        goto L1b
                    L19:
                        r9 = r24
                    L1b:
                        r1 = r0 & 64
                        if (r1 == 0) goto L21
                        r10 = r2
                        goto L23
                    L21:
                        r10 = r25
                    L23:
                        r1 = r0 & 128(0x80, float:1.794E-43)
                        if (r1 == 0) goto L29
                        r11 = r2
                        goto L2b
                    L29:
                        r11 = r26
                    L2b:
                        r1 = r0 & 256(0x100, float:3.59E-43)
                        if (r1 == 0) goto L31
                        r12 = r2
                        goto L33
                    L31:
                        r12 = r27
                    L33:
                        r1 = r0 & 512(0x200, float:7.175E-43)
                        if (r1 == 0) goto L39
                        r13 = r2
                        goto L3b
                    L39:
                        r13 = r28
                    L3b:
                        r1 = r0 & 1024(0x400, float:1.435E-42)
                        if (r1 == 0) goto L41
                        r14 = r2
                        goto L43
                    L41:
                        r14 = r29
                    L43:
                        r1 = r0 & 2048(0x800, float:2.87E-42)
                        if (r1 == 0) goto L49
                        r15 = r2
                        goto L4b
                    L49:
                        r15 = r30
                    L4b:
                        r1 = r0 & 4096(0x1000, float:5.74E-42)
                        s00 r2 = p000.C12994s00.f56619a
                        if (r1 == 0) goto L54
                        r16 = r2
                        goto L56
                    L54:
                        r16 = r31
                    L56:
                        r0 = r0 & 8192(0x2000, float:1.14794E-41)
                        if (r0 == 0) goto L65
                        r17 = r2
                    L5c:
                        r3 = r18
                        r4 = r19
                        r5 = r20
                        r6 = r21
                        goto L68
                    L65:
                        r17 = r32
                        goto L5c
                    L68:
                        r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.ui.AdaptyUI.FlowConfiguration.Screen.Hero.<init>(com.adapty.ui.internal.ui.element.BoxElement, com.adapty.ui.internal.utils.ContentWrapper, com.adapty.ui.internal.ui.element.UIElement, java.util.List, java.util.List, java.util.List, java.util.List, java.util.List, java.util.List, java.util.List, com.adapty.ui.internal.utils.TwoWayBinding, com.adapty.ui.internal.utils.TwoWayBinding, java.util.List, java.util.List, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
                }

                /* renamed from: getContentWrapper$adapty_ui_release, reason: from getter */
                public final ContentWrapper getContentWrapper() {
                    return this.contentWrapper;
                }

                /* renamed from: getCover$adapty_ui_release, reason: from getter */
                public final BoxElement getCover() {
                    return this.cover;
                }

                /* renamed from: getFooter$adapty_ui_release, reason: from getter */
                public final UIElement getFooter() {
                    return this.footer;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Hero(BoxElement boxElement, ContentWrapper contentWrapper, UIElement uIElement, List<com.adapty.p007ui.internal.p008ui.element.Action> list, List<com.adapty.p007ui.internal.p008ui.element.Action> list2, List<com.adapty.p007ui.internal.p008ui.element.Action> list3, List<com.adapty.p007ui.internal.p008ui.element.Action> list4, List<com.adapty.p007ui.internal.p008ui.element.Action> list5, List<com.adapty.p007ui.internal.p008ui.element.Action> list6, List<com.adapty.p007ui.internal.p008ui.element.Action> list7, TwoWayBinding twoWayBinding, TwoWayBinding twoWayBinding2, List<OverlayItem> list8, List<OverlayItem> list9) {
                    super(list, list2, list3, list4, list5, list6, list7, twoWayBinding, twoWayBinding2, list8, list9, null);
                    AbstractC10379bz0.m10865q(boxElement, "cover");
                    AbstractC10379bz0.m10865q(contentWrapper, "contentWrapper");
                    AbstractC10379bz0.m10865q(list8, "overlays");
                    AbstractC10379bz0.m10865q(list9, "backgrounds");
                    this.cover = boxElement;
                    this.contentWrapper = contentWrapper;
                    this.footer = uIElement;
                }
            }

            @Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001BÅ\u0001\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0005\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0005¢\u0006\u0002\u0010\u0013R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Plain;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;", "content", "Lcom/adapty/ui/internal/ui/element/UIElement;", "onSystemBack", "", "Lcom/adapty/ui/internal/ui/element/Action;", "onOutsideTap", "onFocusChange", "onWillAppear", "onDidAppear", "onWillDisappear", "onDidDisappear", "contentScrollValue", "Lcom/adapty/ui/internal/utils/TwoWayBinding;", "footerScrollValue", "overlays", "Lcom/adapty/ui/internal/ui/element/OverlayItem;", "backgrounds", "(Lcom/adapty/ui/internal/ui/element/UIElement;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/adapty/ui/internal/utils/TwoWayBinding;Lcom/adapty/ui/internal/utils/TwoWayBinding;Ljava/util/List;Ljava/util/List;)V", "getContent$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/element/UIElement;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Plain extends Screen {
                public static final int $stable = 0;
                private final UIElement content;

                /* JADX WARN: Illegal instructions before constructor call */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* synthetic */ Plain(com.adapty.p007ui.internal.p008ui.element.UIElement r2, java.util.List r3, java.util.List r4, java.util.List r5, java.util.List r6, java.util.List r7, java.util.List r8, java.util.List r9, com.adapty.p007ui.internal.utils.TwoWayBinding r10, com.adapty.p007ui.internal.utils.TwoWayBinding r11, java.util.List r12, java.util.List r13, int r14, kotlin.jvm.internal.DefaultConstructorMarker r15) {
                    /*
                        r1 = this;
                        r15 = r14 & 2
                        r0 = 0
                        if (r15 == 0) goto L6
                        r3 = r0
                    L6:
                        r15 = r14 & 4
                        if (r15 == 0) goto Lb
                        r4 = r0
                    Lb:
                        r15 = r14 & 8
                        if (r15 == 0) goto L10
                        r5 = r0
                    L10:
                        r15 = r14 & 16
                        if (r15 == 0) goto L15
                        r6 = r0
                    L15:
                        r15 = r14 & 32
                        if (r15 == 0) goto L1a
                        r7 = r0
                    L1a:
                        r15 = r14 & 64
                        if (r15 == 0) goto L1f
                        r8 = r0
                    L1f:
                        r15 = r14 & 128(0x80, float:1.794E-43)
                        if (r15 == 0) goto L24
                        r9 = r0
                    L24:
                        r15 = r14 & 256(0x100, float:3.59E-43)
                        if (r15 == 0) goto L29
                        r10 = r0
                    L29:
                        r15 = r14 & 512(0x200, float:7.175E-43)
                        if (r15 == 0) goto L2e
                        r11 = r0
                    L2e:
                        r15 = r14 & 1024(0x400, float:1.435E-42)
                        s00 r0 = p000.C12994s00.f56619a
                        if (r15 == 0) goto L35
                        r12 = r0
                    L35:
                        r14 = r14 & 2048(0x800, float:2.87E-42)
                        if (r14 == 0) goto L47
                        r14 = r0
                    L3a:
                        r13 = r12
                        r12 = r11
                        r11 = r10
                        r10 = r9
                        r9 = r8
                        r8 = r7
                        r7 = r6
                        r6 = r5
                        r5 = r4
                        r4 = r3
                        r3 = r2
                        r2 = r1
                        goto L49
                    L47:
                        r14 = r13
                        goto L3a
                    L49:
                        r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.ui.AdaptyUI.FlowConfiguration.Screen.Plain.<init>(com.adapty.ui.internal.ui.element.UIElement, java.util.List, java.util.List, java.util.List, java.util.List, java.util.List, java.util.List, java.util.List, com.adapty.ui.internal.utils.TwoWayBinding, com.adapty.ui.internal.utils.TwoWayBinding, java.util.List, java.util.List, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
                }

                /* renamed from: getContent$adapty_ui_release, reason: from getter */
                public final UIElement getContent() {
                    return this.content;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Plain(UIElement uIElement, List<com.adapty.p007ui.internal.p008ui.element.Action> list, List<com.adapty.p007ui.internal.p008ui.element.Action> list2, List<com.adapty.p007ui.internal.p008ui.element.Action> list3, List<com.adapty.p007ui.internal.p008ui.element.Action> list4, List<com.adapty.p007ui.internal.p008ui.element.Action> list5, List<com.adapty.p007ui.internal.p008ui.element.Action> list6, List<com.adapty.p007ui.internal.p008ui.element.Action> list7, TwoWayBinding twoWayBinding, TwoWayBinding twoWayBinding2, List<OverlayItem> list8, List<OverlayItem> list9) {
                    super(list, list2, list3, list4, list5, list6, list7, twoWayBinding, twoWayBinding2, list8, list9, null);
                    AbstractC10379bz0.m10865q(uIElement, "content");
                    AbstractC10379bz0.m10865q(list8, "overlays");
                    AbstractC10379bz0.m10865q(list9, "backgrounds");
                    this.content = uIElement;
                }
            }

            @Metadata(m32049d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001BÙ\u0001\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\b\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\b¢\u0006\u0002\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018¨\u0006\u001c"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen$Transparent;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;", "cover", "Lcom/adapty/ui/internal/ui/element/BoxElement;", "content", "Lcom/adapty/ui/internal/ui/element/UIElement;", "footer", "onSystemBack", "", "Lcom/adapty/ui/internal/ui/element/Action;", "onOutsideTap", "onFocusChange", "onWillAppear", "onDidAppear", "onWillDisappear", "onDidDisappear", "contentScrollValue", "Lcom/adapty/ui/internal/utils/TwoWayBinding;", "footerScrollValue", "overlays", "Lcom/adapty/ui/internal/ui/element/OverlayItem;", "backgrounds", "(Lcom/adapty/ui/internal/ui/element/BoxElement;Lcom/adapty/ui/internal/ui/element/UIElement;Lcom/adapty/ui/internal/ui/element/UIElement;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/adapty/ui/internal/utils/TwoWayBinding;Lcom/adapty/ui/internal/utils/TwoWayBinding;Ljava/util/List;Ljava/util/List;)V", "getContent$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/element/UIElement;", "getCover$adapty_ui_release", "()Lcom/adapty/ui/internal/ui/element/BoxElement;", "getFooter$adapty_ui_release", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Transparent extends Screen {
                public static final int $stable = 0;
                private final UIElement content;
                private final BoxElement cover;
                private final UIElement footer;

                /* JADX WARN: Illegal instructions before constructor call */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* synthetic */ Transparent(com.adapty.p007ui.internal.p008ui.element.BoxElement r19, com.adapty.p007ui.internal.p008ui.element.UIElement r20, com.adapty.p007ui.internal.p008ui.element.UIElement r21, java.util.List r22, java.util.List r23, java.util.List r24, java.util.List r25, java.util.List r26, java.util.List r27, java.util.List r28, com.adapty.p007ui.internal.utils.TwoWayBinding r29, com.adapty.p007ui.internal.utils.TwoWayBinding r30, java.util.List r31, java.util.List r32, int r33, kotlin.jvm.internal.DefaultConstructorMarker r34) {
                    /*
                        r18 = this;
                        r0 = r33
                        r1 = r0 & 8
                        r2 = 0
                        if (r1 == 0) goto L9
                        r7 = r2
                        goto Lb
                    L9:
                        r7 = r22
                    Lb:
                        r1 = r0 & 16
                        if (r1 == 0) goto L11
                        r8 = r2
                        goto L13
                    L11:
                        r8 = r23
                    L13:
                        r1 = r0 & 32
                        if (r1 == 0) goto L19
                        r9 = r2
                        goto L1b
                    L19:
                        r9 = r24
                    L1b:
                        r1 = r0 & 64
                        if (r1 == 0) goto L21
                        r10 = r2
                        goto L23
                    L21:
                        r10 = r25
                    L23:
                        r1 = r0 & 128(0x80, float:1.794E-43)
                        if (r1 == 0) goto L29
                        r11 = r2
                        goto L2b
                    L29:
                        r11 = r26
                    L2b:
                        r1 = r0 & 256(0x100, float:3.59E-43)
                        if (r1 == 0) goto L31
                        r12 = r2
                        goto L33
                    L31:
                        r12 = r27
                    L33:
                        r1 = r0 & 512(0x200, float:7.175E-43)
                        if (r1 == 0) goto L39
                        r13 = r2
                        goto L3b
                    L39:
                        r13 = r28
                    L3b:
                        r1 = r0 & 1024(0x400, float:1.435E-42)
                        if (r1 == 0) goto L41
                        r14 = r2
                        goto L43
                    L41:
                        r14 = r29
                    L43:
                        r1 = r0 & 2048(0x800, float:2.87E-42)
                        if (r1 == 0) goto L49
                        r15 = r2
                        goto L4b
                    L49:
                        r15 = r30
                    L4b:
                        r1 = r0 & 4096(0x1000, float:5.74E-42)
                        s00 r2 = p000.C12994s00.f56619a
                        if (r1 == 0) goto L54
                        r16 = r2
                        goto L56
                    L54:
                        r16 = r31
                    L56:
                        r0 = r0 & 8192(0x2000, float:1.14794E-41)
                        if (r0 == 0) goto L65
                        r17 = r2
                    L5c:
                        r3 = r18
                        r4 = r19
                        r5 = r20
                        r6 = r21
                        goto L68
                    L65:
                        r17 = r32
                        goto L5c
                    L68:
                        r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.ui.AdaptyUI.FlowConfiguration.Screen.Transparent.<init>(com.adapty.ui.internal.ui.element.BoxElement, com.adapty.ui.internal.ui.element.UIElement, com.adapty.ui.internal.ui.element.UIElement, java.util.List, java.util.List, java.util.List, java.util.List, java.util.List, java.util.List, java.util.List, com.adapty.ui.internal.utils.TwoWayBinding, com.adapty.ui.internal.utils.TwoWayBinding, java.util.List, java.util.List, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
                }

                /* renamed from: getContent$adapty_ui_release, reason: from getter */
                public final UIElement getContent() {
                    return this.content;
                }

                /* renamed from: getCover$adapty_ui_release, reason: from getter */
                public final BoxElement getCover() {
                    return this.cover;
                }

                /* renamed from: getFooter$adapty_ui_release, reason: from getter */
                public final UIElement getFooter() {
                    return this.footer;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Transparent(BoxElement boxElement, UIElement uIElement, UIElement uIElement2, List<com.adapty.p007ui.internal.p008ui.element.Action> list, List<com.adapty.p007ui.internal.p008ui.element.Action> list2, List<com.adapty.p007ui.internal.p008ui.element.Action> list3, List<com.adapty.p007ui.internal.p008ui.element.Action> list4, List<com.adapty.p007ui.internal.p008ui.element.Action> list5, List<com.adapty.p007ui.internal.p008ui.element.Action> list6, List<com.adapty.p007ui.internal.p008ui.element.Action> list7, TwoWayBinding twoWayBinding, TwoWayBinding twoWayBinding2, List<OverlayItem> list8, List<OverlayItem> list9) {
                    super(list, list2, list3, list4, list5, list6, list7, twoWayBinding, twoWayBinding2, list8, list9, null);
                    AbstractC10379bz0.m10865q(uIElement, "content");
                    AbstractC10379bz0.m10865q(list8, "overlays");
                    AbstractC10379bz0.m10865q(list9, "backgrounds");
                    this.cover = boxElement;
                    this.content = uIElement;
                    this.footer = uIElement2;
                }
            }

            public /* synthetic */ Screen(List list, List list2, List list3, List list4, List list5, List list6, List list7, TwoWayBinding twoWayBinding, TwoWayBinding twoWayBinding2, List list8, List list9, DefaultConstructorMarker defaultConstructorMarker) {
                this(list, list2, list3, list4, list5, list6, list7, twoWayBinding, twoWayBinding2, list8, list9);
            }

            public final List<OverlayItem> getBackgrounds$adapty_ui_release() {
                return this.backgrounds;
            }

            /* renamed from: getContentScrollValue$adapty_ui_release, reason: from getter */
            public final TwoWayBinding getContentScrollValue() {
                return this.contentScrollValue;
            }

            /* renamed from: getFooterScrollValue$adapty_ui_release, reason: from getter */
            public final TwoWayBinding getFooterScrollValue() {
                return this.footerScrollValue;
            }

            public final List<com.adapty.p007ui.internal.p008ui.element.Action> getOnDidAppear$adapty_ui_release() {
                return this.onDidAppear;
            }

            public final List<com.adapty.p007ui.internal.p008ui.element.Action> getOnDidDisappear$adapty_ui_release() {
                return this.onDidDisappear;
            }

            public final List<com.adapty.p007ui.internal.p008ui.element.Action> getOnFocusChange$adapty_ui_release() {
                return this.onFocusChange;
            }

            public final List<com.adapty.p007ui.internal.p008ui.element.Action> getOnOutsideTap$adapty_ui_release() {
                return this.onOutsideTap;
            }

            public final List<com.adapty.p007ui.internal.p008ui.element.Action> getOnSystemBack$adapty_ui_release() {
                return this.onSystemBack;
            }

            public final List<com.adapty.p007ui.internal.p008ui.element.Action> getOnWillAppear$adapty_ui_release() {
                return this.onWillAppear;
            }

            public final List<com.adapty.p007ui.internal.p008ui.element.Action> getOnWillDisappear$adapty_ui_release() {
                return this.onWillDisappear;
            }

            public final List<OverlayItem> getOverlays$adapty_ui_release() {
                return this.overlays;
            }

            private Screen(List<com.adapty.p007ui.internal.p008ui.element.Action> list, List<com.adapty.p007ui.internal.p008ui.element.Action> list2, List<com.adapty.p007ui.internal.p008ui.element.Action> list3, List<com.adapty.p007ui.internal.p008ui.element.Action> list4, List<com.adapty.p007ui.internal.p008ui.element.Action> list5, List<com.adapty.p007ui.internal.p008ui.element.Action> list6, List<com.adapty.p007ui.internal.p008ui.element.Action> list7, TwoWayBinding twoWayBinding, TwoWayBinding twoWayBinding2, List<OverlayItem> list8, List<OverlayItem> list9) {
                this.onSystemBack = list;
                this.onOutsideTap = list2;
                this.onFocusChange = list3;
                this.onWillAppear = list4;
                this.onDidAppear = list5;
                this.onWillDisappear = list6;
                this.onDidDisappear = list7;
                this.contentScrollValue = twoWayBinding;
                this.footerScrollValue = twoWayBinding2;
                this.overlays = list8;
                this.backgrounds = list9;
            }

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* synthetic */ Screen(java.util.List r10, java.util.List r11, java.util.List r12, java.util.List r13, java.util.List r14, java.util.List r15, java.util.List r16, com.adapty.p007ui.internal.utils.TwoWayBinding r17, com.adapty.p007ui.internal.utils.TwoWayBinding r18, java.util.List r19, java.util.List r20, int r21, kotlin.jvm.internal.DefaultConstructorMarker r22) {
                /*
                    r9 = this;
                    r0 = r21
                    r1 = r0 & 1
                    r2 = 0
                    if (r1 == 0) goto L8
                    r10 = r2
                L8:
                    r1 = r0 & 2
                    if (r1 == 0) goto Ld
                    r11 = r2
                Ld:
                    r1 = r0 & 4
                    if (r1 == 0) goto L12
                    r12 = r2
                L12:
                    r1 = r0 & 8
                    if (r1 == 0) goto L18
                    r1 = r2
                    goto L19
                L18:
                    r1 = r13
                L19:
                    r3 = r0 & 16
                    if (r3 == 0) goto L1f
                    r3 = r2
                    goto L20
                L1f:
                    r3 = r14
                L20:
                    r4 = r0 & 32
                    if (r4 == 0) goto L26
                    r4 = r2
                    goto L27
                L26:
                    r4 = r15
                L27:
                    r5 = r0 & 64
                    if (r5 == 0) goto L2d
                    r5 = r2
                    goto L2f
                L2d:
                    r5 = r16
                L2f:
                    r6 = r0 & 128(0x80, float:1.794E-43)
                    if (r6 == 0) goto L35
                    r6 = r2
                    goto L37
                L35:
                    r6 = r17
                L37:
                    r7 = r0 & 256(0x100, float:3.59E-43)
                    if (r7 == 0) goto L3c
                    goto L3e
                L3c:
                    r2 = r18
                L3e:
                    r7 = r0 & 512(0x200, float:7.175E-43)
                    s00 r8 = p000.C12994s00.f56619a
                    if (r7 == 0) goto L46
                    r7 = r8
                    goto L48
                L46:
                    r7 = r19
                L48:
                    r0 = r0 & 1024(0x400, float:1.435E-42)
                    if (r0 == 0) goto L4d
                    goto L4f
                L4d:
                    r8 = r20
                L4f:
                    r0 = 0
                    r13 = r12
                    r22 = r0
                    r14 = r1
                    r19 = r2
                    r15 = r3
                    r16 = r4
                    r17 = r5
                    r18 = r6
                    r20 = r7
                    r21 = r8
                    r12 = r11
                    r11 = r10
                    r10 = r9
                    r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.adapty.ui.AdaptyUI.FlowConfiguration.Screen.<init>(java.util.List, java.util.List, java.util.List, java.util.List, java.util.List, java.util.List, java.util.List, com.adapty.ui.internal.utils.TwoWayBinding, com.adapty.ui.internal.utils.TwoWayBinding, java.util.List, java.util.List, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
            }
        }

        @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\u0010\u0007R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;", "", ConfigNormalizerKt.SCREENS, "", "", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;", "initialState", "(Ljava/util/Map;Ljava/util/Map;)V", "getInitialState", "()Ljava/util/Map;", "getScreens", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class ScreenBundle {
            private final Map<String, Object> initialState;
            private final Map<String, Screen> screens;

            /* JADX WARN: Multi-variable type inference failed */
            public ScreenBundle(Map<String, ? extends Screen> map, Map<String, ? extends Object> map2) {
                AbstractC10379bz0.m10865q(map, ConfigNormalizerKt.SCREENS);
                AbstractC10379bz0.m10865q(map2, "initialState");
                this.screens = map;
                this.initialState = map2;
            }

            public final Map<String, Object> getInitialState() {
                return this.initialState;
            }

            public final Map<String, Screen> getScreens() {
                return this.screens;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$TextItem;", "", "value", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;", "fallback", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;)V", "getFallback$adapty_ui_release", "()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;", "getValue$adapty_ui_release", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        @InternalAdaptyApi
        public static final class TextItem {
            public static final int $stable = 8;
            private final RichText fallback;
            private final RichText value;

            public TextItem(RichText richText, RichText richText2) {
                AbstractC10379bz0.m10865q(richText, "value");
                this.value = richText;
                this.fallback = richText2;
            }

            /* renamed from: getFallback$adapty_ui_release, reason: from getter */
            public final RichText getFallback() {
                return this.fallback;
            }

            /* renamed from: getValue$adapty_ui_release, reason: from getter */
            public final RichText getValue() {
                return this.value;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public FlowConfiguration(String str, FlowMode flowMode, boolean z, boolean z2, Locale locale, String str2, Map<String, ? extends Asset> map, Map<String, TextItem> map2, ScreenBundle screenBundle, Map<String, NavigatorConfig> map3, String str3, boolean z3, boolean z4, boolean z5) {
            AbstractC10379bz0.m10865q(str, "id");
            AbstractC10379bz0.m10865q(flowMode, C5126m4.a.f35779t);
            AbstractC10379bz0.m10865q(locale, "locale");
            AbstractC10379bz0.m10865q(map, ViewConfigurationMapper.ASSETS);
            AbstractC10379bz0.m10865q(map2, "texts");
            AbstractC10379bz0.m10865q(screenBundle, ConfigNormalizerKt.SCREENS);
            AbstractC10379bz0.m10865q(map3, "navigators");
            AbstractC10379bz0.m10865q(str3, "initialScript");
            this.id = str;
            this.mode = flowMode;
            this.isHard = z;
            this.isRtl = z2;
            this.locale = locale;
            this.localizationId = str2;
            this.assets = map;
            this.texts = map2;
            this.screens = screenBundle;
            this.navigators = map3;
            this.initialScript = str3;
            this.showPurchaseLoader = z3;
            this.showRestoreLoader = z4;
            this.isLegacyFormat = z5;
            this.runtimeState = new FlowRuntimeState();
        }

        /* renamed from: getAssets$adapty_ui_release, reason: from getter */
        public final /* synthetic */ Map getAssets() {
            return this.assets;
        }

        /* renamed from: getId$adapty_ui_release, reason: from getter */
        public final /* synthetic */ String getId() {
            return this.id;
        }

        /* renamed from: getInitialScript$adapty_ui_release, reason: from getter */
        public final /* synthetic */ String getInitialScript() {
            return this.initialScript;
        }

        /* renamed from: getLocale$adapty_ui_release, reason: from getter */
        public final /* synthetic */ Locale getLocale() {
            return this.locale;
        }

        /* renamed from: getLocalizationId$adapty_ui_release, reason: from getter */
        public final /* synthetic */ String getLocalizationId() {
            return this.localizationId;
        }

        /* renamed from: getMode$adapty_ui_release, reason: from getter */
        public final /* synthetic */ FlowMode getMode() {
            return this.mode;
        }

        /* renamed from: getNavigators$adapty_ui_release, reason: from getter */
        public final /* synthetic */ Map getNavigators() {
            return this.navigators;
        }

        /* renamed from: getRuntimeState$adapty_ui_release, reason: from getter */
        public final /* synthetic */ FlowRuntimeState getRuntimeState() {
            return this.runtimeState;
        }

        /* renamed from: getScreens$adapty_ui_release, reason: from getter */
        public final /* synthetic */ ScreenBundle getScreens() {
            return this.screens;
        }

        /* renamed from: getShowPurchaseLoader$adapty_ui_release, reason: from getter */
        public final /* synthetic */ boolean getShowPurchaseLoader() {
            return this.showPurchaseLoader;
        }

        /* renamed from: getShowRestoreLoader$adapty_ui_release, reason: from getter */
        public final /* synthetic */ boolean getShowRestoreLoader() {
            return this.showRestoreLoader;
        }

        /* renamed from: getTexts$adapty_ui_release, reason: from getter */
        public final /* synthetic */ Map getTexts() {
            return this.texts;
        }

        /* renamed from: isHard, reason: from getter */
        public final boolean getIsHard() {
            return this.isHard;
        }

        /* renamed from: isLegacyFormat$adapty_ui_release, reason: from getter */
        public final /* synthetic */ boolean getIsLegacyFormat() {
            return this.isLegacyFormat;
        }

        /* renamed from: isRtl$adapty_ui_release, reason: from getter */
        public final /* synthetic */ boolean getIsRtl() {
            return this.isRtl;
        }

        public final void prepareForReuse() {
            Object m34972o;
            this.runtimeState.clear();
            try {
                m34972o = (StateHandler) Dependencies.INSTANCE.resolve(null, IF1.f6249a.mo3768b(StateHandler.class), null);
            } catch (Throwable th) {
                m34972o = AbstractC13426uh0.m34972o(th);
            }
            if (m34972o instanceof C11411iI1) {
                m34972o = null;
            }
            StateHandler stateHandler = (StateHandler) m34972o;
            if (stateHandler == null || stateHandler.getStateOwner() != this) {
                return;
            }
            stateHandler.setStateOwner(null);
        }

        @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0002\n\u000bB\u000f\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0015\b\u0000\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0002\u0010\u0007R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\f"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;", "", "item", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item;", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item;)V", "items", "", "(Ljava/util/List;)V", "getItems$adapty_ui_release", "()Ljava/util/List;", "Attributes", "Item", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        @InternalAdaptyApi
        public static final class RichText {
            public static final int $stable = 8;
            private final List<Item> items;

            @Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\f\r\u000eB!\b\u0004\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u0082\u0001\u0003\u000f\u0010\u0011¨\u0006\u0012"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item;", "", "attrs", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;", "actions", "", "Lcom/adapty/ui/internal/ui/element/Action;", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;Ljava/util/List;)V", "getActions$adapty_ui_release", "()Ljava/util/List;", "getAttrs$adapty_ui_release", "()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;", "Image", "Tag", "Text", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Image;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Text;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static abstract class Item {
                public static final int $stable = 8;
                private final List<com.adapty.p007ui.internal.p008ui.element.Action> actions;
                private final Attributes attrs;

                @Metadata(m32049d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B)\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Image;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item;", "imageAssetId", "", "attrs", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;", "actions", "", "Lcom/adapty/ui/internal/ui/element/Action;", "(Ljava/lang/String;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;Ljava/util/List;)V", "getImageAssetId$adapty_ui_release", "()Ljava/lang/String;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                public static final class Image extends Item {
                    public static final int $stable = 0;
                    private final String imageAssetId;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public Image(String str, Attributes attributes, List<com.adapty.p007ui.internal.p008ui.element.Action> list) {
                        super(attributes, list, null);
                        AbstractC10379bz0.m10865q(str, "imageAssetId");
                        AbstractC10379bz0.m10865q(list, "actions");
                        this.imageAssetId = str;
                    }

                    /* renamed from: getImageAssetId$adapty_ui_release, reason: from getter */
                    public final String getImageAssetId() {
                        return this.imageAssetId;
                    }

                    public /* synthetic */ Image(String str, Attributes attributes, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
                        this(str, attributes, (i & 4) != 0 ? C12994s00.f56619a : list);
                    }
                }

                @Metadata(m32049d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001BO\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0018\b\u0002\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b¢\u0006\u0002\u0010\rR\u0016\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR$\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u0013"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item;", "tag", "", "attrs", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;", "actions", "", "Lcom/adapty/ui/internal/ui/element/Action;", "converterName", "converterParams", "", "", "(Ljava/lang/String;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;Ljava/util/List;Ljava/lang/String;Ljava/util/Map;)V", "getConverterName$adapty_ui_release", "()Ljava/lang/String;", "getConverterParams$adapty_ui_release", "()Ljava/util/Map;", "getTag$adapty_ui_release", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                public static final class Tag extends Item {
                    public static final int $stable = 8;
                    private final String converterName;
                    private final Map<String, Object> converterParams;
                    private final String tag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public Tag(String str, Attributes attributes, List<com.adapty.p007ui.internal.p008ui.element.Action> list, String str2, Map<String, ? extends Object> map) {
                        super(attributes, list, null);
                        AbstractC10379bz0.m10865q(str, "tag");
                        AbstractC10379bz0.m10865q(list, "actions");
                        this.tag = str;
                        this.converterName = str2;
                        this.converterParams = map;
                    }

                    /* renamed from: getConverterName$adapty_ui_release, reason: from getter */
                    public final String getConverterName() {
                        return this.converterName;
                    }

                    public final Map<String, Object> getConverterParams$adapty_ui_release() {
                        return this.converterParams;
                    }

                    /* renamed from: getTag$adapty_ui_release, reason: from getter */
                    public final String getTag() {
                        return this.tag;
                    }

                    public /* synthetic */ Tag(String str, Attributes attributes, List list, String str2, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
                        this(str, attributes, (i & 4) != 0 ? C12994s00.f56619a : list, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : map);
                    }
                }

                @Metadata(m32049d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B)\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Text;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item;", "text", "", "attrs", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;", "actions", "", "Lcom/adapty/ui/internal/ui/element/Action;", "(Ljava/lang/String;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;Ljava/util/List;)V", "getText$adapty_ui_release", "()Ljava/lang/String;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                public static final class Text extends Item {
                    public static final int $stable = 0;
                    private final String text;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public Text(String str, Attributes attributes, List<com.adapty.p007ui.internal.p008ui.element.Action> list) {
                        super(attributes, list, null);
                        AbstractC10379bz0.m10865q(str, "text");
                        AbstractC10379bz0.m10865q(list, "actions");
                        this.text = str;
                    }

                    /* renamed from: getText$adapty_ui_release, reason: from getter */
                    public final String getText() {
                        return this.text;
                    }

                    public /* synthetic */ Text(String str, Attributes attributes, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
                        this(str, attributes, (i & 4) != 0 ? C12994s00.f56619a : list);
                    }
                }

                public /* synthetic */ Item(Attributes attributes, List list, DefaultConstructorMarker defaultConstructorMarker) {
                    this(attributes, list);
                }

                public final List<com.adapty.p007ui.internal.p008ui.element.Action> getActions$adapty_ui_release() {
                    return this.actions;
                }

                /* renamed from: getAttrs$adapty_ui_release, reason: from getter */
                public final Attributes getAttrs() {
                    return this.attrs;
                }

                private Item(Attributes attributes, List<com.adapty.p007ui.internal.p008ui.element.Action> list) {
                    this.attrs = attributes;
                    this.actions = list;
                }

                public /* synthetic */ Item(Attributes attributes, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this(attributes, (i & 2) != 0 ? C12994s00.f56619a : list, null);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public RichText(List<? extends Item> list) {
                AbstractC10379bz0.m10865q(list, "items");
                this.items = list;
            }

            public final List<Item> getItems$adapty_ui_release() {
                return this.items;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public RichText(Item item) {
                this((List<? extends Item>) Uv2.m7483R(item));
                AbstractC10379bz0.m10865q(item, "item");
            }

            @Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0000\u0018\u00002\u00020\u0001BS\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\rR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0015\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001a"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;", "", "fontAssetId", "Lcom/adapty/ui/internal/utils/VisualValue;", "size", "", "strikethrough", "", "underline", "textColor", AppStateModule.APP_STATE_BACKGROUND, "imageTint", "letterSpacing", "(Lcom/adapty/ui/internal/utils/VisualValue;Ljava/lang/Float;ZZLcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;Ljava/lang/Float;)V", "getBackground", "()Lcom/adapty/ui/internal/utils/VisualValue;", "getFontAssetId", "getImageTint", "getLetterSpacing", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getSize", "getStrikethrough", "()Z", "getTextColor", "getUnderline", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            public static final class Attributes {
                private final VisualValue background;
                private final VisualValue fontAssetId;
                private final VisualValue imageTint;
                private final Float letterSpacing;
                private final Float size;
                private final boolean strikethrough;
                private final VisualValue textColor;
                private final boolean underline;

                public Attributes(VisualValue visualValue, Float f, boolean z, boolean z2, VisualValue visualValue2, VisualValue visualValue3, VisualValue visualValue4, Float f2) {
                    this.fontAssetId = visualValue;
                    this.size = f;
                    this.strikethrough = z;
                    this.underline = z2;
                    this.textColor = visualValue2;
                    this.background = visualValue3;
                    this.imageTint = visualValue4;
                    this.letterSpacing = f2;
                }

                public final VisualValue getBackground() {
                    return this.background;
                }

                public final VisualValue getFontAssetId() {
                    return this.fontAssetId;
                }

                public final VisualValue getImageTint() {
                    return this.imageTint;
                }

                public final Float getLetterSpacing() {
                    return this.letterSpacing;
                }

                public final Float getSize() {
                    return this.size;
                }

                public final boolean getStrikethrough() {
                    return this.strikethrough;
                }

                public final VisualValue getTextColor() {
                    return this.textColor;
                }

                public final boolean getUnderline() {
                    return this.underline;
                }

                public /* synthetic */ Attributes(VisualValue visualValue, Float f, boolean z, boolean z2, VisualValue visualValue2, VisualValue visualValue3, VisualValue visualValue4, Float f2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this(visualValue, f, z, z2, visualValue2, visualValue3, visualValue4, (i & 128) != 0 ? null : f2);
                }
            }
        }

        @Metadata(m32049d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001BÕ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t\u0012\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014\u0012\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00180\u0014¢\u0006\u0002\u0010\u0019J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u0011\u0010-\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\tHÆ\u0003J\u0011\u0010.\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\tHÆ\u0003J\u0015\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014HÆ\u0003J\u0015\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00180\u0014HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0007HÆ\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000f\u00104\u001a\b\u0012\u0004\u0012\u00020\f0\tHÆ\u0003J\u0011\u00105\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\tHÆ\u0003J\u0011\u00106\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\tHÆ\u0003J\u0011\u00107\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\tHÆ\u0003J\u0011\u00108\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\tHÆ\u0003Jß\u0001\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t2\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00142\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00180\u0014HÆ\u0001J\u0013\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010=\u001a\u00020\u0007HÖ\u0001J\t\u0010>\u001a\u00020\u0015HÖ\u0001R\u001d\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0019\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t¢\u0006\b\n\u0000\u001a\u0004\b$\u0010!R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b&\u0010!R\u0019\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b'\u0010!R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b*\u0010!R\u001d\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00180\u0014¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001b¨\u0006?"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;", "", AppStateModule.APP_STATE_BACKGROUND, "Lcom/adapty/ui/internal/utils/VisualValue;", "content", "Lcom/adapty/ui/internal/ui/element/UIElement;", C3415H2.f28560u, "", "overlays", "", "Lcom/adapty/ui/internal/ui/element/OverlayItem;", "onOutsideTap", "Lcom/adapty/ui/internal/ui/element/Action;", "onSystemBack", "onFocusChange", "onWillAppear", "onDidAppear", "onWillDisappear", "onDidDisappear", "appearance", "", "", "Lcom/adapty/ui/internal/ui/attributes/AppearanceAnimation;", "transitions", "Lcom/adapty/ui/internal/ui/attributes/ScreenTransition;", "(Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/ui/element/UIElement;ILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;)V", "getAppearance", "()Ljava/util/Map;", "getBackground", "()Lcom/adapty/ui/internal/utils/VisualValue;", "getContent", "()Lcom/adapty/ui/internal/ui/element/UIElement;", "getOnDidAppear", "()Ljava/util/List;", "getOnDidDisappear", "getOnFocusChange", "getOnOutsideTap", "getOnSystemBack", "getOnWillAppear", "getOnWillDisappear", "getOrder", "()I", "getOverlays", "getTransitions", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", C5266r2.f37146d, "hashCode", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final /* data */ class NavigatorConfig {
            private final Map<String, AppearanceAnimation> appearance;
            private final VisualValue background;
            private final UIElement content;
            private final List<com.adapty.p007ui.internal.p008ui.element.Action> onDidAppear;
            private final List<com.adapty.p007ui.internal.p008ui.element.Action> onDidDisappear;
            private final List<com.adapty.p007ui.internal.p008ui.element.Action> onFocusChange;
            private final List<com.adapty.p007ui.internal.p008ui.element.Action> onOutsideTap;
            private final List<com.adapty.p007ui.internal.p008ui.element.Action> onSystemBack;
            private final List<com.adapty.p007ui.internal.p008ui.element.Action> onWillAppear;
            private final List<com.adapty.p007ui.internal.p008ui.element.Action> onWillDisappear;
            private final int order;
            private final List<OverlayItem> overlays;
            private final Map<String, ScreenTransition> transitions;

            public NavigatorConfig(VisualValue visualValue, UIElement uIElement, int i, List<OverlayItem> list, List<com.adapty.p007ui.internal.p008ui.element.Action> list2, List<com.adapty.p007ui.internal.p008ui.element.Action> list3, List<com.adapty.p007ui.internal.p008ui.element.Action> list4, List<com.adapty.p007ui.internal.p008ui.element.Action> list5, List<com.adapty.p007ui.internal.p008ui.element.Action> list6, List<com.adapty.p007ui.internal.p008ui.element.Action> list7, List<com.adapty.p007ui.internal.p008ui.element.Action> list8, Map<String, AppearanceAnimation> map, Map<String, ScreenTransition> map2) {
                AbstractC10379bz0.m10865q(visualValue, AppStateModule.APP_STATE_BACKGROUND);
                AbstractC10379bz0.m10865q(uIElement, "content");
                AbstractC10379bz0.m10865q(list, "overlays");
                AbstractC10379bz0.m10865q(list2, "onOutsideTap");
                AbstractC10379bz0.m10865q(map, "appearance");
                AbstractC10379bz0.m10865q(map2, "transitions");
                this.background = visualValue;
                this.content = uIElement;
                this.order = i;
                this.overlays = list;
                this.onOutsideTap = list2;
                this.onSystemBack = list3;
                this.onFocusChange = list4;
                this.onWillAppear = list5;
                this.onDidAppear = list6;
                this.onWillDisappear = list7;
                this.onDidDisappear = list8;
                this.appearance = map;
                this.transitions = map2;
            }

            public static /* synthetic */ NavigatorConfig copy$default(NavigatorConfig navigatorConfig, VisualValue visualValue, UIElement uIElement, int i, List list, List list2, List list3, List list4, List list5, List list6, List list7, List list8, Map map, Map map2, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    visualValue = navigatorConfig.background;
                }
                return navigatorConfig.copy(visualValue, (i2 & 2) != 0 ? navigatorConfig.content : uIElement, (i2 & 4) != 0 ? navigatorConfig.order : i, (i2 & 8) != 0 ? navigatorConfig.overlays : list, (i2 & 16) != 0 ? navigatorConfig.onOutsideTap : list2, (i2 & 32) != 0 ? navigatorConfig.onSystemBack : list3, (i2 & 64) != 0 ? navigatorConfig.onFocusChange : list4, (i2 & 128) != 0 ? navigatorConfig.onWillAppear : list5, (i2 & 256) != 0 ? navigatorConfig.onDidAppear : list6, (i2 & 512) != 0 ? navigatorConfig.onWillDisappear : list7, (i2 & 1024) != 0 ? navigatorConfig.onDidDisappear : list8, (i2 & 2048) != 0 ? navigatorConfig.appearance : map, (i2 & 4096) != 0 ? navigatorConfig.transitions : map2);
            }

            /* renamed from: component1, reason: from getter */
            public final VisualValue getBackground() {
                return this.background;
            }

            public final List<com.adapty.p007ui.internal.p008ui.element.Action> component10() {
                return this.onWillDisappear;
            }

            public final List<com.adapty.p007ui.internal.p008ui.element.Action> component11() {
                return this.onDidDisappear;
            }

            public final Map<String, AppearanceAnimation> component12() {
                return this.appearance;
            }

            public final Map<String, ScreenTransition> component13() {
                return this.transitions;
            }

            /* renamed from: component2, reason: from getter */
            public final UIElement getContent() {
                return this.content;
            }

            /* renamed from: component3, reason: from getter */
            public final int getOrder() {
                return this.order;
            }

            public final List<OverlayItem> component4() {
                return this.overlays;
            }

            public final List<com.adapty.p007ui.internal.p008ui.element.Action> component5() {
                return this.onOutsideTap;
            }

            public final List<com.adapty.p007ui.internal.p008ui.element.Action> component6() {
                return this.onSystemBack;
            }

            public final List<com.adapty.p007ui.internal.p008ui.element.Action> component7() {
                return this.onFocusChange;
            }

            public final List<com.adapty.p007ui.internal.p008ui.element.Action> component8() {
                return this.onWillAppear;
            }

            public final List<com.adapty.p007ui.internal.p008ui.element.Action> component9() {
                return this.onDidAppear;
            }

            public final NavigatorConfig copy(VisualValue background, UIElement content, int order, List<OverlayItem> overlays, List<com.adapty.p007ui.internal.p008ui.element.Action> onOutsideTap, List<com.adapty.p007ui.internal.p008ui.element.Action> onSystemBack, List<com.adapty.p007ui.internal.p008ui.element.Action> onFocusChange, List<com.adapty.p007ui.internal.p008ui.element.Action> onWillAppear, List<com.adapty.p007ui.internal.p008ui.element.Action> onDidAppear, List<com.adapty.p007ui.internal.p008ui.element.Action> onWillDisappear, List<com.adapty.p007ui.internal.p008ui.element.Action> onDidDisappear, Map<String, AppearanceAnimation> appearance, Map<String, ScreenTransition> transitions) {
                AbstractC10379bz0.m10865q(background, AppStateModule.APP_STATE_BACKGROUND);
                AbstractC10379bz0.m10865q(content, "content");
                AbstractC10379bz0.m10865q(overlays, "overlays");
                AbstractC10379bz0.m10865q(onOutsideTap, "onOutsideTap");
                AbstractC10379bz0.m10865q(appearance, "appearance");
                AbstractC10379bz0.m10865q(transitions, "transitions");
                return new NavigatorConfig(background, content, order, overlays, onOutsideTap, onSystemBack, onFocusChange, onWillAppear, onDidAppear, onWillDisappear, onDidDisappear, appearance, transitions);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NavigatorConfig)) {
                    return false;
                }
                NavigatorConfig navigatorConfig = (NavigatorConfig) other;
                return AbstractC10379bz0.m10859k(this.background, navigatorConfig.background) && AbstractC10379bz0.m10859k(this.content, navigatorConfig.content) && this.order == navigatorConfig.order && AbstractC10379bz0.m10859k(this.overlays, navigatorConfig.overlays) && AbstractC10379bz0.m10859k(this.onOutsideTap, navigatorConfig.onOutsideTap) && AbstractC10379bz0.m10859k(this.onSystemBack, navigatorConfig.onSystemBack) && AbstractC10379bz0.m10859k(this.onFocusChange, navigatorConfig.onFocusChange) && AbstractC10379bz0.m10859k(this.onWillAppear, navigatorConfig.onWillAppear) && AbstractC10379bz0.m10859k(this.onDidAppear, navigatorConfig.onDidAppear) && AbstractC10379bz0.m10859k(this.onWillDisappear, navigatorConfig.onWillDisappear) && AbstractC10379bz0.m10859k(this.onDidDisappear, navigatorConfig.onDidDisappear) && AbstractC10379bz0.m10859k(this.appearance, navigatorConfig.appearance) && AbstractC10379bz0.m10859k(this.transitions, navigatorConfig.transitions);
            }

            public final Map<String, AppearanceAnimation> getAppearance() {
                return this.appearance;
            }

            public final VisualValue getBackground() {
                return this.background;
            }

            public final UIElement getContent() {
                return this.content;
            }

            public final List<com.adapty.p007ui.internal.p008ui.element.Action> getOnDidAppear() {
                return this.onDidAppear;
            }

            public final List<com.adapty.p007ui.internal.p008ui.element.Action> getOnDidDisappear() {
                return this.onDidDisappear;
            }

            public final List<com.adapty.p007ui.internal.p008ui.element.Action> getOnFocusChange() {
                return this.onFocusChange;
            }

            public final List<com.adapty.p007ui.internal.p008ui.element.Action> getOnOutsideTap() {
                return this.onOutsideTap;
            }

            public final List<com.adapty.p007ui.internal.p008ui.element.Action> getOnSystemBack() {
                return this.onSystemBack;
            }

            public final List<com.adapty.p007ui.internal.p008ui.element.Action> getOnWillAppear() {
                return this.onWillAppear;
            }

            public final List<com.adapty.p007ui.internal.p008ui.element.Action> getOnWillDisappear() {
                return this.onWillDisappear;
            }

            public final int getOrder() {
                return this.order;
            }

            public final List<OverlayItem> getOverlays() {
                return this.overlays;
            }

            public final Map<String, ScreenTransition> getTransitions() {
                return this.transitions;
            }

            public int hashCode() {
                int m34586d = AbstractC13186t92.m34586d(AbstractC13186t92.m34586d(GD0.m2519a(this.order, (this.content.hashCode() + (this.background.hashCode() * 31)) * 31, 31), 31, this.overlays), 31, this.onOutsideTap);
                List<com.adapty.p007ui.internal.p008ui.element.Action> list = this.onSystemBack;
                int hashCode = (m34586d + (list == null ? 0 : list.hashCode())) * 31;
                List<com.adapty.p007ui.internal.p008ui.element.Action> list2 = this.onFocusChange;
                int hashCode2 = (hashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
                List<com.adapty.p007ui.internal.p008ui.element.Action> list3 = this.onWillAppear;
                int hashCode3 = (hashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
                List<com.adapty.p007ui.internal.p008ui.element.Action> list4 = this.onDidAppear;
                int hashCode4 = (hashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31;
                List<com.adapty.p007ui.internal.p008ui.element.Action> list5 = this.onWillDisappear;
                int hashCode5 = (hashCode4 + (list5 == null ? 0 : list5.hashCode())) * 31;
                List<com.adapty.p007ui.internal.p008ui.element.Action> list6 = this.onDidDisappear;
                return this.transitions.hashCode() + AbstractC0804Lz.m4588e((hashCode5 + (list6 != null ? list6.hashCode() : 0)) * 31, 31, this.appearance);
            }

            public String toString() {
                return "NavigatorConfig(background=" + this.background + ", content=" + this.content + ", order=" + this.order + ", overlays=" + this.overlays + ", onOutsideTap=" + this.onOutsideTap + ", onSystemBack=" + this.onSystemBack + ", onFocusChange=" + this.onFocusChange + ", onWillAppear=" + this.onWillAppear + ", onDidAppear=" + this.onDidAppear + ", onWillDisappear=" + this.onWillDisappear + ", onDidDisappear=" + this.onDidDisappear + ", appearance=" + this.appearance + ", transitions=" + this.transitions + ")";
            }

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* synthetic */ NavigatorConfig(com.adapty.p007ui.internal.utils.VisualValue r18, com.adapty.p007ui.internal.p008ui.element.UIElement r19, int r20, java.util.List r21, java.util.List r22, java.util.List r23, java.util.List r24, java.util.List r25, java.util.List r26, java.util.List r27, java.util.List r28, java.util.Map r29, java.util.Map r30, int r31, kotlin.jvm.internal.DefaultConstructorMarker r32) {
                /*
                    r17 = this;
                    r0 = r31
                    r1 = r0 & 8
                    s00 r2 = p000.C12994s00.f56619a
                    if (r1 == 0) goto La
                    r7 = r2
                    goto Lc
                La:
                    r7 = r21
                Lc:
                    r1 = r0 & 16
                    if (r1 == 0) goto L12
                    r8 = r2
                    goto L14
                L12:
                    r8 = r22
                L14:
                    r1 = r0 & 32
                    r2 = 0
                    if (r1 == 0) goto L1b
                    r9 = r2
                    goto L1d
                L1b:
                    r9 = r23
                L1d:
                    r1 = r0 & 64
                    if (r1 == 0) goto L23
                    r10 = r2
                    goto L25
                L23:
                    r10 = r24
                L25:
                    r1 = r0 & 128(0x80, float:1.794E-43)
                    if (r1 == 0) goto L2b
                    r11 = r2
                    goto L2d
                L2b:
                    r11 = r25
                L2d:
                    r1 = r0 & 256(0x100, float:3.59E-43)
                    if (r1 == 0) goto L33
                    r12 = r2
                    goto L35
                L33:
                    r12 = r26
                L35:
                    r1 = r0 & 512(0x200, float:7.175E-43)
                    if (r1 == 0) goto L3b
                    r13 = r2
                    goto L3d
                L3b:
                    r13 = r27
                L3d:
                    r1 = r0 & 1024(0x400, float:1.435E-42)
                    if (r1 == 0) goto L43
                    r14 = r2
                    goto L45
                L43:
                    r14 = r28
                L45:
                    r1 = r0 & 2048(0x800, float:2.87E-42)
                    t00 r2 = p000.C13157t00.f57499a
                    if (r1 == 0) goto L4d
                    r15 = r2
                    goto L4f
                L4d:
                    r15 = r29
                L4f:
                    r0 = r0 & 4096(0x1000, float:5.74E-42)
                    if (r0 == 0) goto L5e
                    r16 = r2
                L55:
                    r3 = r17
                    r4 = r18
                    r5 = r19
                    r6 = r20
                    goto L61
                L5e:
                    r16 = r30
                    goto L55
                L61:
                    r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.adapty.ui.AdaptyUI.FlowConfiguration.NavigatorConfig.<init>(com.adapty.ui.internal.utils.VisualValue, com.adapty.ui.internal.ui.element.UIElement, int, java.util.List, java.util.List, java.util.List, java.util.List, java.util.List, java.util.List, java.util.List, java.util.List, java.util.Map, java.util.Map, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
            }
        }

        public /* synthetic */ FlowConfiguration(String str, FlowMode flowMode, boolean z, boolean z2, Locale locale, String str2, Map map, Map map2, ScreenBundle screenBundle, Map map3, String str3, boolean z3, boolean z4, boolean z5, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, flowMode, z, z2, locale, (i & 32) != 0 ? null : str2, map, map2, screenBundle, map3, str3, z3, z4, (i & 8192) != 0 ? false : z5);
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0002\u000b\fB\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\r"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration;", "", "diskStorageSizeLimit", "", "diskCacheValidityTime", "Lcom/adapty/utils/TimeInterval;", "(JLcom/adapty/utils/TimeInterval;)V", "getDiskCacheValidityTime", "()Lcom/adapty/utils/TimeInterval;", "getDiskStorageSizeLimit", "()J", "Builder", "Companion", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class MediaCacheConfiguration {

        @Deprecated
        private static final TimeInterval DEFAULT_DISK_CACHE_VALIDITY_TIME;

        @Deprecated
        private static final long DEFAULT_DISK_STORAGE_SIZE_LIMIT_BYTES = 104857600;
        private final TimeInterval diskCacheValidityTime;
        private final long diskStorageSizeLimit;
        private static final Companion Companion = new Companion(null);
        public static final int $stable = 8;

        @Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0004J\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration$Builder;", "", "()V", "diskCacheValidityTime", "Lcom/adapty/utils/TimeInterval;", "diskStorageSizeLimit", "", "build", "Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration;", "overrideDiskCacheValidityTime", "time", "overrideDiskStorageSizeLimit", "limitInBytes", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Builder {
            public static final int $stable = 8;
            private long diskStorageSizeLimit = MediaCacheConfiguration.DEFAULT_DISK_STORAGE_SIZE_LIMIT_BYTES;
            private TimeInterval diskCacheValidityTime = MediaCacheConfiguration.DEFAULT_DISK_CACHE_VALIDITY_TIME;

            public final MediaCacheConfiguration build() {
                return new MediaCacheConfiguration(this.diskStorageSizeLimit, this.diskCacheValidityTime, null);
            }

            public final Builder overrideDiskCacheValidityTime(TimeInterval time) {
                AbstractC10379bz0.m10865q(time, "time");
                this.diskCacheValidityTime = time;
                return this;
            }

            public final Builder overrideDiskStorageSizeLimit(long limitInBytes) {
                this.diskStorageSizeLimit = limitInBytes;
                return this;
            }
        }

        @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration$Companion;", "", "()V", "DEFAULT_DISK_CACHE_VALIDITY_TIME", "Lcom/adapty/utils/TimeInterval;", "DEFAULT_DISK_STORAGE_SIZE_LIMIT_BYTES", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }

        static {
            TimeInterval days;
            days = TimeInterval.INSTANCE.days(7);
            DEFAULT_DISK_CACHE_VALIDITY_TIME = days;
        }

        public /* synthetic */ MediaCacheConfiguration(long j, TimeInterval timeInterval, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, timeInterval);
        }

        public final TimeInterval getDiskCacheValidityTime() {
            return this.diskCacheValidityTime;
        }

        public final long getDiskStorageSizeLimit() {
            return this.diskStorageSizeLimit;
        }

        private MediaCacheConfiguration(long j, TimeInterval timeInterval) {
            this.diskStorageSizeLimit = j;
            this.diskCacheValidityTime = timeInterval;
        }
    }

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ClearCacheStrategy.values().length];
            try {
                iArr[ClearCacheStrategy.CLEAR_ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ClearCacheStrategy.CLEAR_EXPIRED_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        AdaptyUI adaptyUI = new AdaptyUI();
        INSTANCE = adaptyUI;
        adaptyUI.initAllDeps();
        Dependencies dependencies = Dependencies.INSTANCE;
        OM0 om0 = OM0.f10863c;
        viewConfigMapper = AbstractC13019s81.m34079V(om0, new AdaptyUI$special$$inlined$inject$default$1(null, null));
        mediaFetchService = AbstractC13019s81.m34079V(om0, new AdaptyUI$special$$inlined$inject$default$2(null, null));
        $stable = 8;
    }

    private AdaptyUI() {
    }

    public static final void clearMediaCache(ClearCacheStrategy strategy) {
        Object m34972o;
        AbstractC10379bz0.m10865q(strategy, C5126m4.f.f35843e);
        UtilsKt.log(AdaptyLogLevel.VERBOSE, new AdaptyUI$clearMediaCache$1(strategy));
        try {
            m34972o = (CacheCleanupService) Dependencies.INSTANCE.resolve(null, IF1.f6249a.mo3768b(CacheCleanupService.class), null);
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        CacheCleanupService cacheCleanupService = (CacheCleanupService) (m34972o instanceof C11411iI1 ? null : m34972o);
        if (cacheCleanupService == null) {
            UtilsKt.log(AdaptyLogLevel.ERROR, AdaptyUI$clearMediaCache$cacheCleanupService$2$1.INSTANCE);
            return;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[strategy.ordinal()];
        if (i == 1) {
            cacheCleanupService.clearAll();
        } else {
            if (i != 2) {
                return;
            }
            cacheCleanupService.clearExpired();
        }
    }

    public static final void configureMediaCache(MediaCacheConfiguration config) {
        Object m34972o;
        AbstractC10379bz0.m10865q(config, "config");
        UtilsKt.log(AdaptyLogLevel.VERBOSE, new AdaptyUI$configureMediaCache$1(config));
        try {
            m34972o = (MediaCacheConfigManager) Dependencies.INSTANCE.resolve(null, IF1.f6249a.mo3768b(MediaCacheConfigManager.class), null);
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        MediaCacheConfigManager mediaCacheConfigManager = (MediaCacheConfigManager) (m34972o instanceof C11411iI1 ? null : m34972o);
        if (mediaCacheConfigManager == null) {
            UtilsKt.log(AdaptyLogLevel.ERROR, AdaptyUI$configureMediaCache$cacheConfigManager$2$1.INSTANCE);
        } else {
            mediaCacheConfigManager.setCurrentCacheConfig(config);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void contributeDepsOnAdaptyReady(Context appContext) {
        Dependencies dependencies = Dependencies.INSTANCE;
        JF1 jf1 = IF1.f6249a;
        C9696Ti0 c9696Ti0 = (C9696Ti0) dependencies.resolve("base", jf1.mo3768b(C9696Ti0.class), null);
        dependencies.contribute(Uv2.m7484S(new Pair(jf1.mo3768b(CacheFileManager.class), Dependencies.singleVariantDiObject$default(dependencies, new AdaptyUI$contributeDepsOnAdaptyReady$1(appContext), null, 2, null)), new Pair(jf1.mo3768b(CacheCleanupService.class), Dependencies.singleVariantDiObject$default(dependencies, AdaptyUI$contributeDepsOnAdaptyReady$2.INSTANCE, null, 2, null)), new Pair(jf1.mo3768b(MediaFetchService.class), Dependencies.singleVariantDiObject$default(dependencies, AdaptyUI$contributeDepsOnAdaptyReady$3.INSTANCE, null, 2, null)), new Pair(jf1.mo3768b(StateHandler.class), Dependencies.singleVariantDiObject$default(dependencies, new AdaptyUI$contributeDepsOnAdaptyReady$4(new JSStateMachine(appContext, new JSActionBridge(c9696Ti0), c9696Ti0), c9696Ti0), null, 2, null))));
        Iterable<Pair<XD0, Map<String, DIObject<?>>>> provideDeps = ((AdaptyUiVideoAccessor) dependencies.resolve(null, jf1.mo3768b(AdaptyUiVideoAccessor.class), null)).provideDeps(appContext);
        if (provideDeps != null) {
            dependencies.contribute(provideDeps);
        }
    }

    public static final void getFlowConfiguration(AdaptyFlow adaptyFlow, ResultCallback<FlowConfiguration> resultCallback) {
        AbstractC10379bz0.m10865q(adaptyFlow, "flow");
        AbstractC10379bz0.m10865q(resultCallback, "callback");
        getFlowConfiguration$default(adaptyFlow, null, null, resultCallback, 6, null);
    }

    public static /* synthetic */ void getFlowConfiguration$default(AdaptyFlow adaptyFlow, String str, TimeInterval timeInterval, ResultCallback resultCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            timeInterval = com.adapty.internal.utils.UtilsKt.getDEFAULT_PLACEMENT_TIMEOUT();
        }
        getFlowConfiguration(adaptyFlow, str, timeInterval, resultCallback);
    }

    public static final AdaptyFlowView getFlowView(Activity activity, FlowConfiguration flowConfiguration, List<AdaptyPaywallProduct> list, AdaptyFlowEventListener adaptyFlowEventListener) {
        AbstractC10379bz0.m10865q(activity, "activity");
        AbstractC10379bz0.m10865q(flowConfiguration, "flowConfiguration");
        AbstractC10379bz0.m10865q(adaptyFlowEventListener, "eventListener");
        return getFlowView$default(activity, flowConfiguration, list, adaptyFlowEventListener, null, null, null, null, null, 496, null);
    }

    public static /* synthetic */ AdaptyFlowView getFlowView$default(Activity activity, FlowConfiguration flowConfiguration, List list, AdaptyFlowEventListener adaptyFlowEventListener, AdaptyFlowInsets adaptyFlowInsets, AdaptyCustomAssets adaptyCustomAssets, AdaptyUiTagResolver adaptyUiTagResolver, AdaptyUiTimerResolver adaptyUiTimerResolver, AdaptyUiObserverModeHandler adaptyUiObserverModeHandler, int i, Object obj) {
        if ((i & 16) != 0) {
            adaptyFlowInsets = AdaptyFlowInsets.Unspecified;
        }
        return getFlowView(activity, flowConfiguration, list, adaptyFlowEventListener, adaptyFlowInsets, (i & 32) != 0 ? AdaptyCustomAssets.Empty : adaptyCustomAssets, (i & 64) != 0 ? AdaptyUiTagResolver.Default : adaptyUiTagResolver, (i & 128) != 0 ? AdaptyUiTimerResolver.Default : adaptyUiTimerResolver, (i & 256) != 0 ? null : adaptyUiObserverModeHandler);
    }

    private final MediaFetchService getMediaFetchService() {
        return (MediaFetchService) mediaFetchService.getValue();
    }

    @InterfaceC7607lR
    public static final AdaptyOnboardingConfiguration getOnboardingConfiguration(AdaptyOnboarding adaptyOnboarding) {
        AbstractC10379bz0.m10865q(adaptyOnboarding, "onboarding");
        return getOnboardingConfiguration$default(adaptyOnboarding, null, 2, null);
    }

    public static /* synthetic */ AdaptyOnboardingConfiguration getOnboardingConfiguration$default(AdaptyOnboarding adaptyOnboarding, AdaptyWebPresentation adaptyWebPresentation, int i, Object obj) {
        if ((i & 2) != 0) {
            adaptyWebPresentation = AdaptyWebPresentation.InAppBrowser;
        }
        return getOnboardingConfiguration(adaptyOnboarding, adaptyWebPresentation);
    }

    @InterfaceC7607lR
    public static final AdaptyOnboardingView getOnboardingView(Activity activity, AdaptyOnboardingConfiguration adaptyOnboardingConfiguration, AdaptyOnboardingEventListener adaptyOnboardingEventListener) {
        AbstractC10379bz0.m10865q(activity, "activity");
        AbstractC10379bz0.m10865q(adaptyOnboardingConfiguration, "viewConfig");
        AbstractC10379bz0.m10865q(adaptyOnboardingEventListener, "eventListener");
        return getOnboardingView$default(activity, adaptyOnboardingConfiguration, adaptyOnboardingEventListener, false, 8, null);
    }

    public static /* synthetic */ AdaptyOnboardingView getOnboardingView$default(Activity activity, AdaptyOnboardingConfiguration adaptyOnboardingConfiguration, AdaptyOnboardingEventListener adaptyOnboardingEventListener, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = true;
        }
        return getOnboardingView(activity, adaptyOnboardingConfiguration, adaptyOnboardingEventListener, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ViewConfigurationMapper getViewConfigMapper() {
        return (ViewConfigurationMapper) viewConfigMapper.getValue();
    }

    private final void initAllDeps() {
        Object m34972o;
        AdaptyUiVideoAccessor adaptyUiVideoAccessor = new AdaptyUiVideoAccessor();
        Dependencies dependencies = Dependencies.INSTANCE;
        JF1 jf1 = IF1.f6249a;
        dependencies.contribute(AbstractC7626li.m32280R0(new Pair[]{new Pair(jf1.mo3768b(ViewConfigurationMapper.class), Dependencies.singleVariantDiObject$default(dependencies, new AdaptyUI$initAllDeps$1(adaptyUiVideoAccessor), null, 2, null)), new Pair(jf1.mo3768b(MediaCacheConfigManager.class), Dependencies.singleVariantDiObject$default(dependencies, AdaptyUI$initAllDeps$2.INSTANCE, null, 2, null)), new Pair(jf1.mo3768b(AdaptyUiVideoAccessor.class), Dependencies.singleVariantDiObject$default(dependencies, new AdaptyUI$initAllDeps$3(adaptyUiVideoAccessor), null, 2, null)), new Pair(jf1.mo3768b(OnboardingCommonDeserializer.class), Dependencies.singleVariantDiObject$default(dependencies, AdaptyUI$initAllDeps$4.INSTANCE, null, 2, null))}));
        try {
            m34972o = (Context) dependencies.resolve(null, jf1.mo3768b(Context.class), null);
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Context context = (Context) (m34972o instanceof C11411iI1 ? null : m34972o);
        if (context == null) {
            Dependencies.INSTANCE.setOnInitialDepsCreated(AdaptyUI$initAllDeps$5.INSTANCE);
        } else {
            contributeDepsOnAdaptyReady(context);
        }
    }

    private final void preloadMedia(Map<String, ? extends Object> rawConfig) {
        try {
            Pair<String, Set<String>> mapToMediaUrls = getViewConfigMapper().mapToMediaUrls(rawConfig);
            getMediaFetchService().preloadMedia((String) mapToMediaUrls.f51157a, (Set) mapToMediaUrls.f51158b);
        } catch (Throwable th) {
            AbstractC13426uh0.m34972o(th);
        }
    }

    public static final void getFlowConfiguration(AdaptyFlow adaptyFlow, String str, ResultCallback<FlowConfiguration> resultCallback) {
        AbstractC10379bz0.m10865q(adaptyFlow, "flow");
        AbstractC10379bz0.m10865q(resultCallback, "callback");
        getFlowConfiguration$default(adaptyFlow, str, null, resultCallback, 4, null);
    }

    public static final AdaptyFlowView getFlowView(Activity activity, FlowConfiguration flowConfiguration, List<AdaptyPaywallProduct> list, AdaptyFlowEventListener adaptyFlowEventListener, AdaptyFlowInsets adaptyFlowInsets) {
        AbstractC10379bz0.m10865q(activity, "activity");
        AbstractC10379bz0.m10865q(flowConfiguration, "flowConfiguration");
        AbstractC10379bz0.m10865q(adaptyFlowEventListener, "eventListener");
        AbstractC10379bz0.m10865q(adaptyFlowInsets, "insets");
        return getFlowView$default(activity, flowConfiguration, list, adaptyFlowEventListener, adaptyFlowInsets, null, null, null, null, NNTPReply.AUTHENTICATION_REQUIRED, null);
    }

    @InterfaceC7607lR
    public static final AdaptyOnboardingConfiguration getOnboardingConfiguration(AdaptyOnboarding onboarding, AdaptyWebPresentation externalUrlsPresentation) {
        AbstractC10379bz0.m10865q(onboarding, "onboarding");
        AbstractC10379bz0.m10865q(externalUrlsPresentation, "externalUrlsPresentation");
        return new AdaptyOnboardingConfiguration(onboarding, externalUrlsPresentation);
    }

    @InterfaceC7607lR
    public static final AdaptyOnboardingView getOnboardingView(Activity activity, AdaptyOnboardingConfiguration viewConfig, AdaptyOnboardingEventListener eventListener, boolean safeAreaPaddings) {
        AbstractC10379bz0.m10865q(activity, "activity");
        AbstractC10379bz0.m10865q(viewConfig, "viewConfig");
        AbstractC10379bz0.m10865q(eventListener, "eventListener");
        AdaptyOnboardingView adaptyOnboardingView = new AdaptyOnboardingView(activity, null, 0, 6, null);
        adaptyOnboardingView.setId(View.generateViewId());
        adaptyOnboardingView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        adaptyOnboardingView.show(viewConfig, eventListener, safeAreaPaddings);
        return adaptyOnboardingView;
    }

    public static final void getFlowConfiguration(AdaptyFlow flow, String locale, TimeInterval loadTimeout, ResultCallback<FlowConfiguration> callback) {
        AbstractC10379bz0.m10865q(flow, "flow");
        AbstractC10379bz0.m10865q(loadTimeout, C3415H2.f28559t);
        AbstractC10379bz0.m10865q(callback, "callback");
        Adapty.INSTANCE.getFlowViewConfiguration$adapty_release(flow, locale, loadTimeout, new AdaptyUI$getFlowConfiguration$1(flow), callback);
    }

    public static final AdaptyFlowView getFlowView(Activity activity, FlowConfiguration flowConfiguration, List<AdaptyPaywallProduct> list, AdaptyFlowEventListener adaptyFlowEventListener, AdaptyFlowInsets adaptyFlowInsets, AdaptyCustomAssets adaptyCustomAssets) {
        AbstractC10379bz0.m10865q(activity, "activity");
        AbstractC10379bz0.m10865q(flowConfiguration, "flowConfiguration");
        AbstractC10379bz0.m10865q(adaptyFlowEventListener, "eventListener");
        AbstractC10379bz0.m10865q(adaptyFlowInsets, "insets");
        AbstractC10379bz0.m10865q(adaptyCustomAssets, "customAssets");
        return getFlowView$default(activity, flowConfiguration, list, adaptyFlowEventListener, adaptyFlowInsets, adaptyCustomAssets, null, null, null, 448, null);
    }

    public static final AdaptyFlowView getFlowView(Activity activity, FlowConfiguration flowConfiguration, List<AdaptyPaywallProduct> list, AdaptyFlowEventListener adaptyFlowEventListener, AdaptyFlowInsets adaptyFlowInsets, AdaptyCustomAssets adaptyCustomAssets, AdaptyUiTagResolver adaptyUiTagResolver) {
        AbstractC10379bz0.m10865q(activity, "activity");
        AbstractC10379bz0.m10865q(flowConfiguration, "flowConfiguration");
        AbstractC10379bz0.m10865q(adaptyFlowEventListener, "eventListener");
        AbstractC10379bz0.m10865q(adaptyFlowInsets, "insets");
        AbstractC10379bz0.m10865q(adaptyCustomAssets, "customAssets");
        AbstractC10379bz0.m10865q(adaptyUiTagResolver, "tagResolver");
        return getFlowView$default(activity, flowConfiguration, list, adaptyFlowEventListener, adaptyFlowInsets, adaptyCustomAssets, adaptyUiTagResolver, null, null, 384, null);
    }

    public static final AdaptyFlowView getFlowView(Activity activity, FlowConfiguration flowConfiguration, List<AdaptyPaywallProduct> list, AdaptyFlowEventListener adaptyFlowEventListener, AdaptyFlowInsets adaptyFlowInsets, AdaptyCustomAssets adaptyCustomAssets, AdaptyUiTagResolver adaptyUiTagResolver, AdaptyUiTimerResolver adaptyUiTimerResolver) {
        AbstractC10379bz0.m10865q(activity, "activity");
        AbstractC10379bz0.m10865q(flowConfiguration, "flowConfiguration");
        AbstractC10379bz0.m10865q(adaptyFlowEventListener, "eventListener");
        AbstractC10379bz0.m10865q(adaptyFlowInsets, "insets");
        AbstractC10379bz0.m10865q(adaptyCustomAssets, "customAssets");
        AbstractC10379bz0.m10865q(adaptyUiTagResolver, "tagResolver");
        AbstractC10379bz0.m10865q(adaptyUiTimerResolver, "timerResolver");
        return getFlowView$default(activity, flowConfiguration, list, adaptyFlowEventListener, adaptyFlowInsets, adaptyCustomAssets, adaptyUiTagResolver, adaptyUiTimerResolver, null, 256, null);
    }

    public static final AdaptyFlowView getFlowView(Activity activity, FlowConfiguration flowConfiguration, List<AdaptyPaywallProduct> products, AdaptyFlowEventListener eventListener, AdaptyFlowInsets insets, AdaptyCustomAssets customAssets, AdaptyUiTagResolver tagResolver, AdaptyUiTimerResolver timerResolver, AdaptyUiObserverModeHandler observerModeHandler) {
        AbstractC10379bz0.m10865q(activity, "activity");
        AbstractC10379bz0.m10865q(flowConfiguration, "flowConfiguration");
        AbstractC10379bz0.m10865q(eventListener, "eventListener");
        AbstractC10379bz0.m10865q(insets, "insets");
        AbstractC10379bz0.m10865q(customAssets, "customAssets");
        AbstractC10379bz0.m10865q(tagResolver, "tagResolver");
        AbstractC10379bz0.m10865q(timerResolver, "timerResolver");
        AdaptyFlowView adaptyFlowView = new AdaptyFlowView(activity, null, 0, 6, null);
        adaptyFlowView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        adaptyFlowView.showFlow(flowConfiguration, products, eventListener, insets, customAssets, tagResolver, timerResolver, observerModeHandler);
        return adaptyFlowView;
    }
}
