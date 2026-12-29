package com.safedk.android.analytics.brandsafety;

import android.app.Activity;
import android.os.Bundle;
import com.safedk.android.analytics.brandsafety.BannerFinder;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.C5649b;
import com.unity3d.services.UnityAdsConstants;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledFuture;

/* renamed from: com.safedk.android.analytics.brandsafety.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C5618e extends C5573c {

    /* renamed from: aq */
    protected static final String f40319aq = "network_name";

    /* renamed from: ar */
    protected static final String f40320ar = "ad_format";

    /* renamed from: as */
    protected static final String f40321as = "BANNER";

    /* renamed from: at */
    protected static final String f40322at = "MREC";

    /* renamed from: au */
    public static final String f40323au = "NATIVE";

    /* renamed from: W */
    public int f40324W;

    /* renamed from: X */
    public int f40325X;

    /* renamed from: Y */
    public int f40326Y;

    /* renamed from: Z */
    public int f40327Z;

    /* renamed from: aa */
    public int f40328aa;

    /* renamed from: ab */
    boolean f40329ab;

    /* renamed from: ac */
    public String f40330ac;

    /* renamed from: ad */
    boolean f40331ad;

    /* renamed from: ae */
    boolean f40332ae;

    /* renamed from: af */
    ScheduledFuture<?> f40333af;

    /* renamed from: ag */
    WeakReference<Activity> f40334ag;

    /* renamed from: ah */
    boolean f40335ah;

    /* renamed from: ai */
    boolean f40336ai;

    /* renamed from: aj */
    long f40337aj;

    /* renamed from: ak */
    long f40338ak;

    /* renamed from: al */
    float f40339al;

    /* renamed from: am */
    String f40340am;

    /* renamed from: an */
    public BannerFinder.RunnableC5528a f40341an;

    /* renamed from: ao */
    String f40342ao;

    /* renamed from: ap */
    String f40343ap;

    /* renamed from: av */
    protected C5617d f40344av;

    public C5618e(String[] strArr, String str, int i, String str2, Bundle bundle, String str3) {
        this(strArr, str, i, str2, bundle, str3, BrandSafetyUtils.AdType.BANNER);
    }

    public C5618e(String str, long j) {
        this(str, j, BrandSafetyUtils.AdType.BANNER);
    }

    protected C5618e(String[] strArr, String str, int i, String str2, Bundle bundle, String str3, BrandSafetyUtils.AdType adType) {
        super(strArr, i, bundle, null, str, null, BrandSafetyUtils.ScreenShotOrientation.NOT_INITIALIZED, adType);
        this.f40324W = 0;
        this.f40325X = 0;
        this.f40326Y = 0;
        this.f40327Z = 0;
        this.f40328aa = 0;
        this.f40329ab = false;
        this.f40330ac = "";
        this.f40331ad = false;
        this.f40332ae = false;
        this.f40335ah = false;
        this.f40336ai = false;
        this.f40337aj = 0L;
        this.f40338ak = 0L;
        this.f40339al = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f40340am = null;
        this.f40341an = null;
        this.f40342ao = null;
        this.f40343ap = null;
        this.f40344av = null;
        this.f40340am = str2;
        if (str3 != null) {
            this.f39146L = str3;
        }
    }

    public C5618e(String str, String str2, String str3, BrandSafetyUtils.ScreenShotOrientation screenShotOrientation, String str4, String str5) {
        this(str, str2, str3, screenShotOrientation, str4, str5, BrandSafetyUtils.AdType.BANNER);
    }

    protected C5618e(String str, String str2, String str3, BrandSafetyUtils.ScreenShotOrientation screenShotOrientation, String str4, String str5, BrandSafetyUtils.AdType adType) {
        super(str, str2, str3, screenShotOrientation, str4, adType);
        this.f40324W = 0;
        this.f40325X = 0;
        this.f40326Y = 0;
        this.f40327Z = 0;
        this.f40328aa = 0;
        this.f40329ab = false;
        this.f40330ac = "";
        this.f40331ad = false;
        this.f40332ae = false;
        this.f40335ah = false;
        this.f40336ai = false;
        this.f40337aj = 0L;
        this.f40338ak = 0L;
        this.f40339al = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f40340am = null;
        this.f40341an = null;
        this.f40342ao = null;
        this.f40343ap = null;
        this.f40344av = null;
        this.f39162q = str5;
    }

    protected C5618e(String str, long j, BrandSafetyUtils.AdType adType) {
        super(str, j, adType);
        this.f40324W = 0;
        this.f40325X = 0;
        this.f40326Y = 0;
        this.f40327Z = 0;
        this.f40328aa = 0;
        this.f40329ab = false;
        this.f40330ac = "";
        this.f40331ad = false;
        this.f40332ae = false;
        this.f40335ah = false;
        this.f40336ai = false;
        this.f40337aj = 0L;
        this.f40338ak = 0L;
        this.f40339al = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f40340am = null;
        this.f40341an = null;
        this.f40342ao = null;
        this.f40343ap = null;
        this.f40344av = null;
    }

    @Override // com.safedk.android.analytics.brandsafety.C5573c
    public String toString() {
        C5624k m = m25751m();
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" webView: ");
        sb.append(this.f39145K);
        sb.append(" isActive: ");
        sb.append(this.f40329ab);
        sb.append(" hash: ");
        sb.append(m != null ? m.f40395a : null);
        sb.append(" url: ");
        sb.append(m25741e());
        sb.append(" isClicked: ");
        sb.append(m25740d());
        sb.append(" touch timestamp: ");
        sb.append(m25760v());
        sb.append(" activity address: ");
        sb.append(this.f39136B);
        sb.append(" activity class name: ");
        sb.append(this.f39137C);
        sb.append(" filename: ");
        sb.append(m != null ? m.f40396b : null);
        sb.append(" type: ");
        sb.append(this.f39161p);
        sb.append(", eventId: ");
        sb.append(this.f39146L);
        sb.append(", requestNoSamplingReceived: ");
        sb.append(this.f39149O);
        sb.append(", onVideoCompletedEventHasBeenTriggered: ");
        sb.append(m25747i() != null ? Boolean.valueOf(m25747i().f40416k) : "null");
        return sb.toString();
    }

    /* renamed from: H */
    public boolean m26476H() {
        if (this.f39135A != null && this.f39135A.containsKey("network_name")) {
            return this.f39135A.getString("network_name").contains("NATIVE");
        }
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.C5573c
    /* renamed from: f */
    public void mo25743f(boolean z) {
        super.mo25743f(z);
        this.f40324W = 0;
        this.f40325X = 0;
        this.f40326Y = 0;
        this.f40327Z = 0;
        this.f40328aa = 0;
        this.f40329ab = false;
        this.f40330ac = "";
        this.f40331ad = false;
        this.f40332ae = false;
        this.f40336ai = false;
        if (z) {
            this.f40339al = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        this.f40340am = null;
        this.f39153T = false;
        if (this.f40341an != null && this.f40341an.f38734d != null) {
            this.f40341an.f38734d.cancel(false);
        }
        this.f40341an = null;
        this.f40334ag = null;
        this.f39155V = false;
        this.f40342ao = null;
        this.f40343ap = null;
    }

    @Override // com.safedk.android.analytics.brandsafety.C5573c
    /* renamed from: C */
    public void mo25715C() {
        super.mo25715C();
        this.f39167v = null;
        this.f40334ag = null;
        this.f40340am = null;
        this.f40329ab = false;
        this.f40335ah = false;
    }

    @Override // com.safedk.android.analytics.brandsafety.C5573c
    /* renamed from: a */
    public void mo25722a(C5617d c5617d, Bundle bundle, int i) {
        super.mo25722a(c5617d, bundle, i);
        Activity foregroundActivity = C5649b.getInstance().getForegroundActivity();
        String[] m25680a = AbstractC5572b.m25680a(foregroundActivity);
        if (foregroundActivity != null) {
            this.f39137C = m25680a[0];
            this.f39136B = m25680a[1];
        }
        this.f39167v = CreativeInfoManager.m25917c(bundle.getString("network_name"));
        this.f40334ag = new WeakReference<>(BannerFinder.m25667a(bundle));
        this.f40340am = BrandSafetyUtils.m25405c().name().toLowerCase();
        this.f40329ab = true;
        this.f40335ah = true;
    }

    /* renamed from: I */
    public boolean m26477I() {
        if (this.f39135A != null && this.f39135A.containsKey("ad_format")) {
            return this.f39135A.getString("ad_format").equals("MREC");
        }
        return false;
    }
}
