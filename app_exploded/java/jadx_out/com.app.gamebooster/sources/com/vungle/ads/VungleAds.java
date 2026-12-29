package com.vungle.ads;

import android.app.Application;
import android.content.Context;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.vungle.ads.fpd.FirstPartyData;
import com.vungle.ads.internal.C5850a3;
import com.vungle.ads.internal.C6379x2;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.model.C6124w3;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, m32050d2 = {"Lcom/vungle/ads/VungleAds;", "", "()V", "Companion", "vungle-ads_release"}, m32051k = 1, m32052mv = {1, 7, 1}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class VungleAds {
    public static final String TAG = "VungleAds";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a */
    public static C5850a3 f41527a = new C5850a3();

    /* renamed from: b */
    public static C6379x2 f41528b = new C6379x2();
    public static final FirstPartyData firstPartyData = new FirstPartyData();

    @Metadata(m32049d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006'"}, m32050d2 = {"Lcom/vungle/ads/VungleAds$Companion;", "", "Landroid/content/Context;", "context", "", RemoteConfigConstants.RequestFieldKey.APP_ID, "Lcom/vungle/ads/InitializationListener;", "callback", "LTi2;", "init", "(Landroid/content/Context;Ljava/lang/String;Lcom/vungle/ads/InitializationListener;)V", "", "isInitialized", "()Z", "Lcom/vungle/ads/BidTokenCallback;", "getBiddingToken", "(Landroid/content/Context;Lcom/vungle/ads/BidTokenCallback;)V", "getSdkVersion", "()Ljava/lang/String;", "placementId", "isInline", "(Ljava/lang/String;)Z", "integrationName", "version", "setIntegrationName", "(Ljava/lang/String;Ljava/lang/String;)V", "deInit", "(Landroid/content/Context;)V", "TAG", "Ljava/lang/String;", "Lcom/vungle/ads/fpd/FirstPartyData;", "firstPartyData", "Lcom/vungle/ads/fpd/FirstPartyData;", "Lcom/vungle/ads/internal/x2;", "initializer", "Lcom/vungle/ads/internal/x2;", "Lcom/vungle/ads/internal/a3;", "vungleInternal", "Lcom/vungle/ads/internal/a3;", "vungle-ads_release"}, m32051k = 1, m32052mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void deInit(Context context) {
            AbstractC10379bz0.m10865q(context, "context");
            VungleAds.f41528b.m28604a(context);
        }

        public final void getBiddingToken(Context context, BidTokenCallback callback) {
            AbstractC10379bz0.m10865q(context, "context");
            AbstractC10379bz0.m10865q(callback, "callback");
            VungleAds.f41527a.getClass();
            C5850a3.m27627a(context, callback);
        }

        public final String getSdkVersion() {
            VungleAds.f41527a.getClass();
            return BuildConfig.VERSION_NAME;
        }

        public final void init(Context context, String appId, InitializationListener callback) {
            AbstractC10379bz0.m10865q(context, "context");
            AbstractC10379bz0.m10865q(appId, RemoteConfigConstants.RequestFieldKey.APP_ID);
            AbstractC10379bz0.m10865q(callback, "callback");
            if (!(context instanceof Application)) {
                context = context.getApplicationContext();
            }
            C6379x2 c6379x2 = VungleAds.f41528b;
            AbstractC10379bz0.m10864p(context, "appContext");
            c6379x2.m28605a(context, appId, callback);
        }

        public final boolean isInitialized() {
            return VungleAds.f41528b.f42806a.get();
        }

        public final boolean isInline(String placementId) {
            AbstractC10379bz0.m10865q(placementId, "placementId");
            ConfigManager.INSTANCE.getClass();
            C6124w3 m27587b = ConfigManager.m27587b(placementId);
            if (m27587b != null) {
                return m27587b.m28051f();
            }
            return true;
        }

        public final void setIntegrationName(String integrationName, String version) {
            AbstractC10379bz0.m10865q(integrationName, "integrationName");
            AbstractC10379bz0.m10865q(version, "version");
            VungleAds.f41528b.m28607a(integrationName, version);
        }

        public Companion() {
        }
    }

    public static final void deInit(Context context) {
        INSTANCE.deInit(context);
    }

    public static final void getBiddingToken(Context context, BidTokenCallback bidTokenCallback) {
        INSTANCE.getBiddingToken(context, bidTokenCallback);
    }

    public static final String getSdkVersion() {
        return INSTANCE.getSdkVersion();
    }

    public static final void init(Context context, String str, InitializationListener initializationListener) {
        INSTANCE.init(context, str, initializationListener);
    }

    public static final boolean isInitialized() {
        return INSTANCE.isInitialized();
    }

    public static final boolean isInline(String str) {
        return INSTANCE.isInline(str);
    }

    public static final void setIntegrationName(String str, String str2) {
        INSTANCE.setIntegrationName(str, str2);
    }
}
