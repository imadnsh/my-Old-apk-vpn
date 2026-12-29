package com.vungle.ads;

import android.content.Context;
import android.os.Handler;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.C3415H2;
import com.ironsource.C3713Xd;
import com.ironsource.C5216o9;
import com.ironsource.C5242pg;
import com.ironsource.mediationsdk.C5142d;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import com.vungle.ads.internal.AbstractC6295u;
import com.vungle.ads.internal.C6003m2;
import com.vungle.ads.internal.C6256s1;
import com.vungle.ads.internal.executor.FutureC5932b;
import com.vungle.ads.internal.load.InterfaceC5983a;
import com.vungle.ads.internal.model.C6065l;
import com.vungle.ads.internal.model.C6071m0;
import com.vungle.ads.internal.model.C6120w;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.signals.C6269j;
import com.vungle.ads.internal.signals.C6272m;
import com.vungle.ads.internal.task.C6282f;
import com.vungle.ads.internal.util.AbstractC6340a0;
import com.vungle.ads.internal.util.C6362u;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.AbstractC13190tB0;
import p000.OM0;

@Metadata(m32049d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0018\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0003H ¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0016J\u0017\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0017H\u0010¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u0010¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010$\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010!\u001a\u00020 H\u0010¢\u0006\u0004\b\"\u0010#J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b\u0013\u0010'J\r\u0010)\u001a\u00020(¢\u0006\u0004\b)\u0010*J\u0019\u0010,\u001a\u00020\u00122\b\b\u0002\u0010+\u001a\u00020(H\u0007¢\u0006\u0004\b,\u0010-J\u0019\u0010/\u001a\u00020\u00122\b\b\u0002\u0010.\u001a\u00020(H\u0007¢\u0006\u0004\b/\u0010-R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R$\u0010C\u001a\u0004\u0018\u00010<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001b\u0010H\u001a\u00020\u000b8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u001b\u0010M\u001a\u00020I8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010E\u001a\u0004\bK\u0010LR\u001a\u0010S\u001a\u00020N8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u001a\u0010Y\u001a\u00020T8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u001a\u0010\\\u001a\u00020T8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bZ\u0010V\u001a\u0004\b[\u0010XR\u001a\u0010_\u001a\u00020T8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b]\u0010V\u001a\u0004\b^\u0010XR\u001a\u0010b\u001a\u00020T8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b`\u0010V\u001a\u0004\ba\u0010XR\u001a\u0010h\u001a\u00020c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\u001a\u0010k\u001a\u00020c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bi\u0010e\u001a\u0004\bj\u0010gR\u001a\u0010n\u001a\u00020T8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bl\u0010V\u001a\u0004\bm\u0010XR$\u0010v\u001a\u0004\u0018\u00010o8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR(\u0010z\u001a\u0004\u0018\u00010\u00052\b\u0010w\u001a\u0004\u0018\u00010\u00058\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bx\u00105\u001a\u0004\by\u00107R(\u0010}\u001a\u0004\u0018\u00010\u00052\b\u0010w\u001a\u0004\u0018\u00010\u00058\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b{\u00105\u001a\u0004\b|\u00107R1\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010~\u001a\u0004\u0018\u00010\u00058\u0016@VX\u0096\u000e¢\u0006\u0014\n\u0004\b\u007f\u00105\u001a\u0005\b\u0080\u0001\u00107\"\u0005\b\u0081\u0001\u0010\u0016R2\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010~\u001a\u0004\u0018\u00010\u00058\u0016@VX\u0096\u000e¢\u0006\u0015\n\u0005\b\u0083\u0001\u00105\u001a\u0005\b\u0084\u0001\u00107\"\u0005\b\u0085\u0001\u0010\u0016¨\u0006\u0087\u0001"}, m32050d2 = {"Lcom/vungle/ads/BaseAd;", "Lcom/vungle/ads/Ad;", "Lcom/vungle/ads/VungleAdType;", "Landroid/content/Context;", "context", "", "placementId", "Lcom/vungle/ads/AdConfig;", "adConfig", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/vungle/ads/AdConfig;)V", "Lcom/vungle/ads/internal/u;", "constructAdInternal$vungle_ads_release", "(Landroid/content/Context;)Lcom/vungle/ads/internal/u;", "constructAdInternal", "", "canPlayAd", "()Ljava/lang/Boolean;", "LTi2;", "load", "()V", "adMarkup", "(Ljava/lang/String;)V", "Lcom/vungle/ads/internal/model/m0;", "advertisement", "onAdLoaded$vungle_ads_release", "(Lcom/vungle/ads/internal/model/m0;)V", C5242pg.f37035j, "baseAd", "onLoadSuccess$vungle_ads_release", "(Lcom/vungle/ads/BaseAd;Ljava/lang/String;)V", C3713Xd.f30195f, "Lcom/vungle/ads/VungleError;", "vungleError", "onLoadFailure$vungle_ads_release", "(Lcom/vungle/ads/BaseAd;Lcom/vungle/ads/VungleError;)V", "onLoadFailure", "Lcom/vungle/ads/VungleCSBData;", "csbData", "(Lcom/vungle/ads/VungleCSBData;)V", "", "getWinningPrice", "()D", "minBidToWin", "sendWinURL", "(D)V", "settlementPrice", "sendLossURL", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", FutureC5932b.f41786b, "Ljava/lang/String;", "getPlacementId", "()Ljava/lang/String;", "c", "Lcom/vungle/ads/AdConfig;", "getAdConfig", "()Lcom/vungle/ads/AdConfig;", "Lcom/vungle/ads/BaseAdListener;", "d", "Lcom/vungle/ads/BaseAdListener;", "getAdListener", "()Lcom/vungle/ads/BaseAdListener;", "setAdListener", "(Lcom/vungle/ads/BaseAdListener;)V", "adListener", "e", "Lkotlin/Lazy;", "getAdInternal$vungle_ads_release", "()Lcom/vungle/ads/internal/u;", "adInternal", "Lcom/vungle/ads/internal/signals/j;", C6282f.f42590e, "getSignalManager$vungle_ads_release", "()Lcom/vungle/ads/internal/signals/j;", "signalManager", "Lcom/vungle/ads/internal/util/u;", "g", "Lcom/vungle/ads/internal/util/u;", "getLogEntry$vungle_ads_release", "()Lcom/vungle/ads/internal/util/u;", "logEntry", "Lcom/vungle/ads/internal/s1;", "h", "Lcom/vungle/ads/internal/s1;", "getResponseToShowMetric$vungle_ads_release", "()Lcom/vungle/ads/internal/s1;", "responseToShowMetric", "i", "getPresentToDisplayMetric$vungle_ads_release", "presentToDisplayMetric", "j", "getShowToFailMetric$vungle_ads_release", "showToFailMetric", "k", "getDisplayToClickMetric$vungle_ads_release", "displayToClickMetric", "Lcom/vungle/ads/internal/m2;", "l", "Lcom/vungle/ads/internal/m2;", "getLeaveApplicationMetric$vungle_ads_release", "()Lcom/vungle/ads/internal/m2;", "leaveApplicationMetric", "m", "getRewardedMetric$vungle_ads_release", "rewardedMetric", "n", "getShowToCloseMetric$vungle_ads_release", "showToCloseMetric", "Lcom/vungle/ads/internal/signals/m;", "o", "Lcom/vungle/ads/internal/signals/m;", "getSignaledAd$vungle_ads_release", "()Lcom/vungle/ads/internal/signals/m;", "setSignaledAd$vungle_ads_release", "(Lcom/vungle/ads/internal/signals/m;)V", "signaledAd", "<set-?>", "p", "getCreativeId", C5216o9.f36920s, "q", "getEventId", "eventId", "value", AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ, "getAdapterAdFormat", "setAdapterAdFormat", "adapterAdFormat", "s", "getMediationPartnerName", "setMediationPartnerName", "mediationPartnerName", "vungle-ads_release"}, m32051k = 1, m32052mv = {1, 7, 1})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class BaseAd implements InterfaceC5841Ad, VungleAdType {

    /* renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    public final String placementId;

    /* renamed from: c, reason: from kotlin metadata */
    public final AdConfig adConfig;

    /* renamed from: d, reason: from kotlin metadata */
    public BaseAdListener adListener;

    /* renamed from: e, reason: from kotlin metadata */
    public final Lazy adInternal;

    /* renamed from: f, reason: from kotlin metadata */
    public final Lazy signalManager;

    /* renamed from: g, reason: from kotlin metadata */
    public final C6362u logEntry;

    /* renamed from: h, reason: from kotlin metadata */
    public final C6256s1 responseToShowMetric;

    /* renamed from: i, reason: from kotlin metadata */
    public final C6256s1 presentToDisplayMetric;

    /* renamed from: j, reason: from kotlin metadata */
    public final C6256s1 showToFailMetric;

    /* renamed from: k, reason: from kotlin metadata */
    public final C6256s1 displayToClickMetric;

    /* renamed from: l, reason: from kotlin metadata */
    public final C6003m2 leaveApplicationMetric;

    /* renamed from: m, reason: from kotlin metadata */
    public final C6003m2 rewardedMetric;

    /* renamed from: n, reason: from kotlin metadata */
    public final C6256s1 showToCloseMetric;

    /* renamed from: o, reason: from kotlin metadata */
    public C6272m signaledAd;

    /* renamed from: p, reason: from kotlin metadata */
    public String creativeId;

    /* renamed from: q, reason: from kotlin metadata */
    public String eventId;

    /* renamed from: r, reason: from kotlin metadata */
    public String adapterAdFormat;

    /* renamed from: s, reason: from kotlin metadata */
    public String mediationPartnerName;

    public BaseAd(Context context, String str, AdConfig adConfig) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(str, "placementId");
        AbstractC10379bz0.m10865q(adConfig, "adConfig");
        this.context = context;
        this.placementId = str;
        this.adConfig = adConfig;
        this.adInternal = AbstractC13019s81.m34078U(new BaseAd$adInternal$2(this));
        this.signalManager = AbstractC13019s81.m34079V(OM0.f10861a, new BaseAd$special$$inlined$inject$1(context));
        C6362u c6362u = new C6362u();
        c6362u.m28575g(str);
        this.logEntry = c6362u;
        this.responseToShowMetric = new C6256s1(Sdk.SDKMetric.SDKMetricType.AD_RESPONSE_TO_SHOW_DURATION_MS);
        this.presentToDisplayMetric = new C6256s1(Sdk.SDKMetric.SDKMetricType.AD_PRESENT_TO_DISPLAY_DURATION_MS);
        this.showToFailMetric = new C6256s1(Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_FAIL_DURATION_MS);
        this.displayToClickMetric = new C6256s1(Sdk.SDKMetric.SDKMetricType.AD_DISPLAY_TO_CLICK_DURATION_MS);
        this.leaveApplicationMetric = new C6003m2(Sdk.SDKMetric.SDKMetricType.AD_LEAVE_APPLICATION);
        this.rewardedMetric = new C6003m2(Sdk.SDKMetric.SDKMetricType.AD_REWARD_USER);
        this.showToCloseMetric = new C6256s1(Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_CLOSE_DURATION_MS);
    }

    public static /* synthetic */ void sendLossURL$default(BaseAd baseAd, double d, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendLossURL");
        }
        if ((i & 1) != 0) {
            d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        baseAd.sendLossURL(d);
    }

    public static /* synthetic */ void sendWinURL$default(BaseAd baseAd, double d, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendWinURL");
        }
        if ((i & 1) != 0) {
            d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        baseAd.sendWinURL(d);
    }

    @Override // com.vungle.ads.InterfaceC5841Ad
    public Boolean canPlayAd() {
        AbstractC6295u adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        AbstractC13190tB0 abstractC13190tB0 = AbstractC6295u.f42610o;
        return Boolean.valueOf(adInternal$vungle_ads_release.m28390a(false) == null);
    }

    public abstract AbstractC6295u constructAdInternal$vungle_ads_release(Context context);

    public final AdConfig getAdConfig() {
        return this.adConfig;
    }

    public final AbstractC6295u getAdInternal$vungle_ads_release() {
        return (AbstractC6295u) this.adInternal.getValue();
    }

    public final BaseAdListener getAdListener() {
        return this.adListener;
    }

    @Override // com.vungle.ads.VungleAdType
    public String getAdapterAdFormat() {
        return this.adapterAdFormat;
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getCreativeId() {
        return this.creativeId;
    }

    /* renamed from: getDisplayToClickMetric$vungle_ads_release, reason: from getter */
    public final C6256s1 getDisplayToClickMetric() {
        return this.displayToClickMetric;
    }

    public final String getEventId() {
        return this.eventId;
    }

    /* renamed from: getLeaveApplicationMetric$vungle_ads_release, reason: from getter */
    public final C6003m2 getLeaveApplicationMetric() {
        return this.leaveApplicationMetric;
    }

    /* renamed from: getLogEntry$vungle_ads_release, reason: from getter */
    public final C6362u getLogEntry() {
        return this.logEntry;
    }

    @Override // com.vungle.ads.VungleAdType
    public String getMediationPartnerName() {
        return this.mediationPartnerName;
    }

    public final String getPlacementId() {
        return this.placementId;
    }

    /* renamed from: getPresentToDisplayMetric$vungle_ads_release, reason: from getter */
    public final C6256s1 getPresentToDisplayMetric() {
        return this.presentToDisplayMetric;
    }

    /* renamed from: getResponseToShowMetric$vungle_ads_release, reason: from getter */
    public final C6256s1 getResponseToShowMetric() {
        return this.responseToShowMetric;
    }

    /* renamed from: getRewardedMetric$vungle_ads_release, reason: from getter */
    public final C6003m2 getRewardedMetric() {
        return this.rewardedMetric;
    }

    /* renamed from: getShowToCloseMetric$vungle_ads_release, reason: from getter */
    public final C6256s1 getShowToCloseMetric() {
        return this.showToCloseMetric;
    }

    /* renamed from: getShowToFailMetric$vungle_ads_release, reason: from getter */
    public final C6256s1 getShowToFailMetric() {
        return this.showToFailMetric;
    }

    public final C6269j getSignalManager$vungle_ads_release() {
        return (C6269j) this.signalManager.getValue();
    }

    /* renamed from: getSignaledAd$vungle_ads_release, reason: from getter */
    public final C6272m getSignaledAd() {
        return this.signaledAd;
    }

    public final double getWinningPrice() {
        C6065l c6065l;
        C6071m0 c6071m0 = getAdInternal$vungle_ads_release().f42614c;
        if (c6071m0 == null) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        C6120w m27956i = c6071m0.m27956i();
        Double d = (m27956i == null || (c6065l = m27956i.f42216c) == null) ? null : c6065l.f42074a;
        return d != null ? d.doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    @Override // com.vungle.ads.InterfaceC5841Ad
    public void load() {
        load((String) null);
    }

    public void onAdLoaded$vungle_ads_release(C6071m0 advertisement) {
        AbstractC10379bz0.m10865q(advertisement, "advertisement");
        advertisement.m27943a(this.adConfig);
        this.creativeId = advertisement.m27961n();
        String m27955h = advertisement.m27955h();
        this.eventId = m27955h;
        C6272m c6272m = this.signaledAd;
        if (c6272m == null) {
            return;
        }
        c6272m.m28359a(m27955h);
    }

    public void onLoadFailure$vungle_ads_release(BaseAd baseAd, VungleError vungleError) {
        AbstractC10379bz0.m10865q(baseAd, "baseAd");
        AbstractC10379bz0.m10865q(vungleError, "vungleError");
        this.responseToShowMetric.mo28077e();
        Handler handler = AbstractC6340a0.f42746a;
        AbstractC6340a0.m28500a(new BaseAd$onLoadFailure$1(this, vungleError));
    }

    public void onLoadSuccess$vungle_ads_release(BaseAd baseAd, String adMarkup) {
        AbstractC10379bz0.m10865q(baseAd, "baseAd");
        this.responseToShowMetric.mo28077e();
        Handler handler = AbstractC6340a0.f42746a;
        AbstractC6340a0.m28500a(new BaseAd$onLoadSuccess$1(this));
    }

    public final void sendLossURL() {
        sendLossURL$default(this, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 1, null);
    }

    public final void sendWinURL() {
        sendWinURL$default(this, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 1, null);
    }

    public final void setAdListener(BaseAdListener baseAdListener) {
        this.adListener = baseAdListener;
    }

    @Override // com.vungle.ads.VungleAdType
    public void setAdapterAdFormat(String str) {
        this.adapterAdFormat = str;
        this.logEntry.f42788l = str;
    }

    @Override // com.vungle.ads.VungleAdType
    public void setMediationPartnerName(String str) {
        this.mediationPartnerName = str;
        this.logEntry.f42789m = str;
    }

    public final void setSignaledAd$vungle_ads_release(C6272m c6272m) {
        this.signaledAd = c6272m;
    }

    @Override // com.vungle.ads.InterfaceC5841Ad
    public void load(final String adMarkup) {
        getAdInternal$vungle_ads_release().m28398c(this.placementId, adMarkup, null, new InterfaceC5983a() { // from class: com.vungle.ads.BaseAd$load$1
            @Override // com.vungle.ads.internal.load.InterfaceC5983a
            public void onFailure(VungleError error) {
                AbstractC10379bz0.m10865q(error, "error");
                BaseAd baseAd = BaseAd.this;
                baseAd.onLoadFailure$vungle_ads_release(baseAd, error);
            }

            @Override // com.vungle.ads.internal.load.InterfaceC5983a
            public void onSuccess(C6071m0 advertisement) {
                AbstractC10379bz0.m10865q(advertisement, "advertisement");
                BaseAd.this.onAdLoaded$vungle_ads_release(advertisement);
                BaseAd baseAd = BaseAd.this;
                baseAd.onLoadSuccess$vungle_ads_release(baseAd, adMarkup);
            }
        });
    }

    public final void sendLossURL(double settlementPrice) {
        C6065l c6065l;
        AbstractC6295u adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        C6071m0 c6071m0 = adInternal$vungle_ads_release.f42614c;
        if (c6071m0 != null) {
            C6120w m27956i = c6071m0.m27956i();
            List list = (m27956i == null || (c6065l = m27956i.f42216c) == null) ? null : c6065l.f42076c;
            if (list == null) {
                return;
            }
            adInternal$vungle_ads_release.m28394a(list, C5142d.f36196n, settlementPrice, C3415H2.f28565z);
        }
    }

    public final void sendWinURL(double minBidToWin) {
        C6065l c6065l;
        AbstractC6295u adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        C6071m0 c6071m0 = adInternal$vungle_ads_release.f42614c;
        if (c6071m0 != null) {
            C6120w m27956i = c6071m0.m27956i();
            List list = (m27956i == null || (c6065l = m27956i.f42216c) == null) ? null : c6065l.f42075b;
            if (list == null) {
                return;
            }
            adInternal$vungle_ads_release.m28394a(list, "${AUCTION_MIN_TO_WIN}", minBidToWin, C3415H2.f28553A);
        }
    }

    @Override // com.vungle.ads.InterfaceC5841Ad
    public void load(VungleCSBData csbData) {
        AbstractC10379bz0.m10865q(csbData, "csbData");
        getAdInternal$vungle_ads_release().m28398c(this.placementId, null, csbData, new InterfaceC5983a() { // from class: com.vungle.ads.BaseAd$load$2
            @Override // com.vungle.ads.internal.load.InterfaceC5983a
            public void onFailure(VungleError error) {
                AbstractC10379bz0.m10865q(error, "error");
                BaseAd baseAd = BaseAd.this;
                baseAd.onLoadFailure$vungle_ads_release(baseAd, error);
            }

            @Override // com.vungle.ads.internal.load.InterfaceC5983a
            public void onSuccess(C6071m0 advertisement) {
                AbstractC10379bz0.m10865q(advertisement, "advertisement");
                BaseAd.this.onAdLoaded$vungle_ads_release(advertisement);
                BaseAd baseAd = BaseAd.this;
                baseAd.onLoadSuccess$vungle_ads_release(baseAd, null);
            }
        });
    }
}
