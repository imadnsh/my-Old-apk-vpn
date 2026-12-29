package com.ironsource;

import androidx.media3.common.PlaybackException;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.enums.EnumEntries;
import p000.LV1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: com.ironsource.q8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC5253q8 {

    /* renamed from: C */
    private static final /* synthetic */ EnumC5253q8[] f37073C;

    /* renamed from: D */
    private static final /* synthetic */ EnumEntries f37074D;

    /* renamed from: a */
    private final int f37099a;

    /* renamed from: b */
    private final String f37100b;

    /* renamed from: c */
    public static final EnumC5253q8 f37075c = new EnumC5253q8("ISErrorInitNetworkFailed", 0, PlaybackException.ERROR_CODE_VIDEO_FRAME_PROCESSING_FAILED, "Initialization failed due to network failure.");

    /* renamed from: d */
    public static final EnumC5253q8 f37076d = new EnumC5253q8("ISErrorInitDecryptionFailure", 1, 7002, "Initialization failed due to decryption failure.");

    /* renamed from: e */
    public static final EnumC5253q8 f37077e = new EnumC5253q8("ISErrorInitHttpRequestFailed", 2, 7003, "Initialization failed due to HTTP request failure.");

    /* renamed from: f */
    public static final EnumC5253q8 f37078f = new EnumC5253q8("ISErrorInitInvalidResponse", 3, 7004, "Initialization failed due to invalid response.");

    /* renamed from: g */
    public static final EnumC5253q8 f37079g = new EnumC5253q8("ISErrorLoadNetworkFailed", 4, 7101, "Loading failed due to network failure.");

    /* renamed from: h */
    public static final EnumC5253q8 f37080h = new EnumC5253q8("ISErrorLoadADMDecryptionFailure", 5, 7102, "Loading failed due to ADM decryption failure.");

    /* renamed from: i */
    public static final EnumC5253q8 f37081i = new EnumC5253q8("ISErrorLoadADMEmptyServerData", 6, 7103, "Loading failed due to empty server data.");

    /* renamed from: j */
    public static final EnumC5253q8 f37082j = new EnumC5253q8("ISErrorLoadADMEmptyWaterfall", 7, 7104, "Loading failed due to empty waterfall.");

    /* renamed from: k */
    public static final EnumC5253q8 f37083k = new EnumC5253q8("ISErrorLoadADMInvalidJSON", 8, 7105, "Loading failed due to invalid ADM JSON.");

    /* renamed from: l */
    public static final EnumC5253q8 f37084l = new EnumC5253q8("ISErrorLoadADMNoAuctionID", 9, 7106, "Loading failed due to missing auction ID.");

    /* renamed from: m */
    public static final EnumC5253q8 f37085m = new EnumC5253q8("ISErrorLoadADMNoConfigurationForRequestedNetwork", 10, 7107, "Loading failed due to no configuration for requested network.");

    /* renamed from: n */
    public static final EnumC5253q8 f37086n = new EnumC5253q8("ISErrorLoadADMInvalidConfigurationForRequestedNetwork", 11, 7108, "Loading failed due to invalid configuration for requested network.");

    /* renamed from: o */
    public static final EnumC5253q8 f37087o = new EnumC5253q8("ISErrorLoadBiddingInNonBidding", 12, 7109, "Loading failed due to non-bidding in bidding context.");

    /* renamed from: p */
    public static final EnumC5253q8 f37088p = new EnumC5253q8("ISErrorLoadNullADM", 13, 7110, "Loading failed due to null ADM.");

    /* renamed from: q */
    public static final EnumC5253q8 f37089q = new EnumC5253q8("ISErrorLoadInstanceNotInInitResponse", 14, 7111, "Loading failed due to instance not being in init response.");

    /* renamed from: r */
    public static final EnumC5253q8 f37090r = new EnumC5253q8("ISErrorLoadNoAdFormatConfigurations", 15, 7112, "Loading failed due to no ad format configurations.");

    /* renamed from: s */
    public static final EnumC5253q8 f37091s = new EnumC5253q8("ISErrorLoadTimedOut", 16, 7113, "Loading failed due to timeout.");

    /* renamed from: t */
    public static final EnumC5253q8 f37092t = new EnumC5253q8("ISErrorLoadSDKNotInitialized", 17, 7115, "Loading failed due to SDK not being initialized.");

    /* renamed from: u */
    public static final EnumC5253q8 f37093u = new EnumC5253q8("ISErrorLoadBannerNetworkViewIsNull", 18, 7116, "Loading failed due to null network banner view.");

    /* renamed from: v */
    public static final EnumC5253q8 f37094v = new EnumC5253q8("ISErrorLoadBannerSizeIsNull", 19, 7117, "Loading failed because the banner size is null.");

    /* renamed from: w */
    public static final EnumC5253q8 f37095w = new EnumC5253q8("ISErrorLoadBannerNotSupportedSize", 20, 7118, "Loading failed due to banner size not supported.");

    /* renamed from: x */
    public static final EnumC5253q8 f37096x = new EnumC5253q8("ISErrorShowNetworkFailed", 21, 7201, "Showing ad failed due to network failure.");

    /* renamed from: y */
    public static final EnumC5253q8 f37097y = new EnumC5253q8("ISErrorShowNotReadyToShowAd", 22, 7202, "Showing ad failed because the ad is not ready to show.");

    /* renamed from: z */
    public static final EnumC5253q8 f37098z = new EnumC5253q8("ISErrorInterstitialLoadNoConfig", 23, 10000, "Load failed due to no config");

    /* renamed from: A */
    public static final EnumC5253q8 f37071A = new EnumC5253q8("ISErrorBannerLoadNoConfig", 24, Sdk.SDKError.Reason.AD_NO_FILL_VALUE, "Load failed due to no config");

    /* renamed from: B */
    public static final EnumC5253q8 f37072B = new EnumC5253q8("ISErrorRewardedLoadNoConfig", 25, Sdk.SDKError.Reason.AD_LOAD_TOO_FREQUENTLY_VALUE, "Load failed due to no config");

    static {
        EnumC5253q8[] m23458a = m23458a();
        f37073C = m23458a;
        f37074D = LV1.m4405s(m23458a);
    }

    private EnumC5253q8(String str, int i, int i2, String str2) {
        this.f37099a = i2;
        this.f37100b = str2;
    }

    /* renamed from: a */
    private static final /* synthetic */ EnumC5253q8[] m23458a() {
        return new EnumC5253q8[]{f37075c, f37076d, f37077e, f37078f, f37079g, f37080h, f37081i, f37082j, f37083k, f37084l, f37085m, f37086n, f37087o, f37088p, f37089q, f37090r, f37091s, f37092t, f37093u, f37094v, f37095w, f37096x, f37097y, f37098z, f37071A, f37072B};
    }

    /* renamed from: b */
    public static EnumEntries m23459b() {
        return f37074D;
    }

    public static EnumC5253q8 valueOf(String str) {
        return (EnumC5253q8) Enum.valueOf(EnumC5253q8.class, str);
    }

    public static EnumC5253q8[] values() {
        return (EnumC5253q8[]) f37073C.clone();
    }

    /* renamed from: c */
    public final int m23460c() {
        return this.f37099a;
    }

    /* renamed from: d */
    public final String m23461d() {
        return this.f37100b;
    }
}
