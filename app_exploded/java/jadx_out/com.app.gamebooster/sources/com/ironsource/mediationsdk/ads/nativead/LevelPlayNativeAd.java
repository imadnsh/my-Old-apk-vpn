package com.ironsource.mediationsdk.ads.nativead;

import android.app.Activity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.C3327C4;
import com.ironsource.C3336Cd;
import com.ironsource.C5368uc;
import com.ironsource.C5406wc;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.C5176p;
import com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdDataInterface;
import com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdInterface;
import com.ironsource.mediationsdk.ads.nativead.internal.InternalNativeAdListener;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.RunnableC1027PP;
import p000.RunnableC13868xN0;
import p000.RunnableC1397V5;
import p000.RunnableC1614YN;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class LevelPlayNativeAd implements NativeAdInterface, NativeAdDataInterface, InternalNativeAdListener {

    /* renamed from: a */
    private String f36141a;

    /* renamed from: b */
    private C3336Cd f36142b;

    /* renamed from: c */
    private LevelPlayNativeAdListener f36143c;

    /* renamed from: d */
    private C5368uc f36144d;

    /* renamed from: e */
    private AdapterNativeAdData f36145e;

    /* renamed from: f */
    private AdapterNativeAdViewBinder f36146f;

    /* renamed from: g */
    private final AtomicBoolean f36147g;

    public static final class Builder {

        /* renamed from: a */
        private String f36148a;

        /* renamed from: b */
        private LevelPlayNativeAdListener f36149b;

        public final LevelPlayNativeAd build() {
            return new LevelPlayNativeAd(this, null);
        }

        public final LevelPlayNativeAdListener getMListener$mediationsdk_release() {
            return this.f36149b;
        }

        public final String getMPlacementName$mediationsdk_release() {
            return this.f36148a;
        }

        public final void setMListener$mediationsdk_release(LevelPlayNativeAdListener levelPlayNativeAdListener) {
            this.f36149b = levelPlayNativeAdListener;
        }

        public final void setMPlacementName$mediationsdk_release(String str) {
            this.f36148a = str;
        }

        public final Builder withActivity(Activity activity) {
            ContextProvider.getInstance().updateActivity(activity);
            IronLog.INTERNAL.verbose("activity is updated to: " + (activity != null ? activity.hashCode() : 0));
            return this;
        }

        public final Builder withListener(LevelPlayNativeAdListener levelPlayNativeAdListener) {
            AbstractC10379bz0.m10865q(levelPlayNativeAdListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            this.f36149b = levelPlayNativeAdListener;
            return this;
        }

        public final Builder withPlacementName(String str) {
            this.f36148a = str;
            return this;
        }
    }

    public /* synthetic */ LevelPlayNativeAd(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m22479a(LevelPlayNativeAd levelPlayNativeAd) {
        levelPlayNativeAd.m22483b();
        C5368uc c5368uc = levelPlayNativeAd.f36144d;
        if (c5368uc != null) {
            c5368uc.m24402a(levelPlayNativeAd.f36142b);
        } else {
            levelPlayNativeAd.m22478a();
        }
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdInterface
    public void destroyAd() {
        IronLog.API.info(String.valueOf(this));
        try {
            C5368uc c5368uc = this.f36144d;
            if (c5368uc != null) {
                c5368uc.m24400J();
            }
        } catch (Throwable th) {
            C3327C4.m17884d().m17887a(th);
            IronLog.API.error("destroyNativeAd()");
        }
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdDataInterface
    public String getAdvertiser() {
        AdapterNativeAdData adapterNativeAdData = this.f36145e;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getAdvertiser();
        }
        return null;
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdDataInterface
    public String getBody() {
        AdapterNativeAdData adapterNativeAdData = this.f36145e;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getBody();
        }
        return null;
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdDataInterface
    public String getCallToAction() {
        AdapterNativeAdData adapterNativeAdData = this.f36145e;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getCallToAction();
        }
        return null;
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdDataInterface
    public NativeAdDataInterface.Image getIcon() {
        AdapterNativeAdData adapterNativeAdData = this.f36145e;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getIcon();
        }
        return null;
    }

    public final AdapterNativeAdViewBinder getNativeAdViewBinder() {
        return this.f36146f;
    }

    public final UUID getObjectId() {
        C5368uc c5368uc = this.f36144d;
        if (c5368uc != null) {
            return c5368uc.m24780h();
        }
        return null;
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdDataInterface
    public String getTitle() {
        AdapterNativeAdData adapterNativeAdData = this.f36145e;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getTitle();
        }
        return null;
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdInterface
    public void loadAd() {
        IronLog.API.info(String.valueOf(this));
        String m22919b = C5176p.m22887g().m22919b();
        AbstractC10379bz0.m10862n(m22919b);
        if (m22919b.length() <= 0) {
            IronSourceThreadManager.INSTANCE.getInitHandler().post(new RunnableC1027PP(this, 23));
            return;
        }
        LevelPlayNativeAdListener levelPlayNativeAdListener = this.f36143c;
        if (levelPlayNativeAdListener != null) {
            levelPlayNativeAdListener.onAdLoadFailed(this, ErrorBuilder.buildInitFailedError("loadAd(): ".concat(m22919b), IronSourceConstants.NATIVE_AD_UNIT));
        }
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.internal.InternalNativeAdListener
    public void onNativeAdClicked(AdInfo adInfo) {
        IronLog.CALLBACK.info(String.valueOf(this));
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, new RunnableC13868xN0(this, adInfo, 0), 0L, 2, null);
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.internal.InternalNativeAdListener
    public void onNativeAdImpression(AdInfo adInfo) {
        IronLog.CALLBACK.info(String.valueOf(this));
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, new RunnableC13868xN0(this, adInfo, 1), 0L, 2, null);
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.internal.InternalNativeAdListener
    public void onNativeAdLoadFailed(IronSourceError ironSourceError) {
        IronLog.CALLBACK.info(String.valueOf(this));
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, new RunnableC1614YN(24, this, ironSourceError), 0L, 2, null);
    }

    @Override // com.ironsource.mediationsdk.ads.nativead.internal.InternalNativeAdListener
    public void onNativeAdLoaded(AdInfo adInfo, AdapterNativeAdData adapterNativeAdData, AdapterNativeAdViewBinder adapterNativeAdViewBinder) {
        AbstractC10379bz0.m10865q(adapterNativeAdData, "adapterNativeAdData");
        AbstractC10379bz0.m10865q(adapterNativeAdViewBinder, "nativeAdViewBinder");
        IronLog.CALLBACK.info(String.valueOf(this));
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, new RunnableC1397V5(this, adapterNativeAdData, adapterNativeAdViewBinder, adInfo, 11), 0L, 2, null);
    }

    public final void setListener(LevelPlayNativeAdListener levelPlayNativeAdListener) {
        this.f36143c = levelPlayNativeAdListener;
    }

    private LevelPlayNativeAd(Builder builder) {
        this.f36147g = new AtomicBoolean(false);
        this.f36141a = builder.getMPlacementName$mediationsdk_release();
        this.f36143c = builder.getMListener$mediationsdk_release();
    }

    /* renamed from: b */
    private final void m22483b() {
        if (this.f36147g.compareAndSet(false, true)) {
            C5368uc m22924c = C5176p.m22887g().m22924c();
            this.f36144d = m22924c;
            if (m22924c != null) {
                m22924c.m24403a(this);
                C5406wc m22929i = C5176p.m22887g().m22929i(this.f36141a);
                AbstractC10379bz0.m10864p(m22929i, "getNativeAdPlacement(...)");
                this.f36142b = new C3336Cd(m22929i);
            }
        }
    }

    /* renamed from: a */
    private final void m22478a() {
        LevelPlayNativeAdListener levelPlayNativeAdListener = this.f36143c;
        if (levelPlayNativeAdListener != null) {
            levelPlayNativeAdListener.onAdLoadFailed(this, ErrorBuilder.buildInitFailedError("init() has failed", IronSourceConstants.NATIVE_AD_UNIT));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m22480a(LevelPlayNativeAd levelPlayNativeAd, AdapterNativeAdData adapterNativeAdData, AdapterNativeAdViewBinder adapterNativeAdViewBinder, AdInfo adInfo) {
        levelPlayNativeAd.f36145e = adapterNativeAdData;
        levelPlayNativeAd.f36146f = adapterNativeAdViewBinder;
        LevelPlayNativeAdListener levelPlayNativeAdListener = levelPlayNativeAd.f36143c;
        if (levelPlayNativeAdListener != null) {
            levelPlayNativeAdListener.onAdLoaded(levelPlayNativeAd, adInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final void m22485b(LevelPlayNativeAd levelPlayNativeAd, AdInfo adInfo) {
        LevelPlayNativeAdListener levelPlayNativeAdListener = levelPlayNativeAd.f36143c;
        if (levelPlayNativeAdListener != null) {
            levelPlayNativeAdListener.onAdImpression(levelPlayNativeAd, adInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m22482a(LevelPlayNativeAd levelPlayNativeAd, IronSourceError ironSourceError) {
        LevelPlayNativeAdListener levelPlayNativeAdListener = levelPlayNativeAd.f36143c;
        if (levelPlayNativeAdListener != null) {
            levelPlayNativeAdListener.onAdLoadFailed(levelPlayNativeAd, ironSourceError);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m22481a(LevelPlayNativeAd levelPlayNativeAd, AdInfo adInfo) {
        LevelPlayNativeAdListener levelPlayNativeAdListener = levelPlayNativeAd.f36143c;
        if (levelPlayNativeAdListener != null) {
            levelPlayNativeAdListener.onAdClicked(levelPlayNativeAd, adInfo);
        }
    }
}
