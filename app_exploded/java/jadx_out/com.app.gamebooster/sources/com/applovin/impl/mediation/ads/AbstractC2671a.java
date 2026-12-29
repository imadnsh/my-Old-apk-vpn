package com.applovin.impl.mediation.ads;

import android.app.Activity;
import com.adapty.internal.crossplatform.AdaptyInstallationStatusTypeAdapterFactory;
import com.applovin.impl.AbstractC2546c3;
import com.applovin.impl.AbstractC2817t7;
import com.applovin.impl.AbstractRunnableC2695n5;
import com.applovin.impl.C2595h2;
import com.applovin.impl.C2609i6;
import com.applovin.impl.C2854x6;
import com.applovin.impl.C2868z2;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdExpirationListener;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRequestListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdReviewListener;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import p000.AbstractC8432xM;
import p000.RunnableC7631ln;

/* renamed from: com.applovin.impl.mediation.ads.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC2671a {
    protected final MaxAdFormat adFormat;
    protected MaxAdListener adListener;
    protected MaxAdReviewListener adReviewListener;
    protected final String adUnitId;
    protected MaxAdExpirationListener expirationListener;
    protected final C2803p logger;
    protected MaxAdRequestListener requestListener;
    protected MaxAdRevenueListener revenueListener;
    protected final C2782l sdk;
    protected final String tag;
    protected final Map<String, Object> localExtraParameters = AbstractC8432xM.m35727m();
    protected final Map<String, Object> extraParameters = AbstractC8432xM.m35727m();

    /* renamed from: com.applovin.impl.mediation.ads.a$a */
    public interface a extends MaxAdListener, MaxAdRevenueListener, MaxAdRequestListener {
    }

    public AbstractC2671a(String str, MaxAdFormat maxAdFormat, String str2, C2782l c2782l) {
        this.adUnitId = str;
        this.adFormat = maxAdFormat;
        this.sdk = c2782l;
        this.tag = str2;
        this.logger = c2782l.m14635Q();
    }

    /* renamed from: a */
    private void m13253a(String str, String str2, String str3, MaxAdFormat maxAdFormat, String str4, C2782l c2782l) {
        c2782l.m14706s0().m12642a((AbstractRunnableC2695n5) new C2854x6(c2782l, "reportExtraParameter", new RunnableC7631ln(str, str2, maxAdFormat, str3, c2782l, str4, 4)), C2609i6.b.OTHER);
    }

    public void destroy() {
        this.localExtraParameters.clear();
        this.adListener = null;
        this.revenueListener = null;
        this.requestListener = null;
        this.expirationListener = null;
        this.adReviewListener = null;
    }

    public String getAdUnitId() {
        return this.adUnitId;
    }

    public void logApiCall(String str) {
        if (C2803p.m15039a()) {
            this.logger.m15050a(this.tag, str);
        }
    }

    public void setAdReviewListener(MaxAdReviewListener maxAdReviewListener) {
        if (C2803p.m15039a()) {
            this.logger.m15050a(this.tag, "Setting Ad Review creative id listener: " + maxAdReviewListener);
        }
        this.adReviewListener = maxAdReviewListener;
    }

    public void setExpirationListener(MaxAdExpirationListener maxAdExpirationListener) {
        if (C2803p.m15039a()) {
            this.logger.m15050a(this.tag, "Setting expiration listener: " + maxAdExpirationListener);
        }
        this.expirationListener = maxAdExpirationListener;
    }

    public void setExtraParameter(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("No key specified");
        }
        if (AbstractC2817t7.m15214c(this.sdk) && ("amazon_ad_response".equals(str) || "amazon_ad_error".equals(str))) {
            throw new IllegalArgumentException("`setExtraParameter()` is an incorrect method for passing `amazon_ad_response` or `amazon_ad_error`. Please use the following method: `setLocalExtraParameter()`. Also note that this exception occurs in development builds only.");
        }
        if (this.adFormat.isAdViewAd() && "ad_refresh_seconds".equals(str) && StringUtils.isValidString(str2)) {
            int parseInt = Integer.parseInt(str2);
            if (parseInt > TimeUnit.MINUTES.toSeconds(2L)) {
                C2803p.m15046h(this.tag, "Attempting to set extra parameter \"ad_refresh_seconds\" to over 2 minutes (" + parseInt + "s) - this will be ignored");
            }
        }
        m13253a(str, str2, this.adUnitId, this.adFormat, "extraParameter", this.sdk);
        this.extraParameters.put(str, str2);
    }

    public void setListener(MaxAdListener maxAdListener) {
        if (C2803p.m15039a()) {
            this.logger.m15050a(this.tag, "Setting listener: " + maxAdListener);
        }
        this.adListener = maxAdListener;
    }

    public void setLocalExtraParameter(String str, Object obj) {
        if (str == null) {
            throw new IllegalArgumentException("No key specified");
        }
        if (obj instanceof Activity) {
            if (C2803p.m15039a()) {
                this.logger.m15053b(this.tag, "Ignoring setting local extra parameter to Activity instance - please pass a WeakReference of it instead!");
            }
        } else {
            if ("amazon_ad_response".equals(str) || "amazon_ad_error".equals(str)) {
                setExtraParameter("is_amazon_integration", Boolean.toString(true));
            }
            m13253a(str, String.valueOf(obj), this.adUnitId, this.adFormat, "localExtraParameter", this.sdk);
            this.localExtraParameters.put(str, obj);
        }
    }

    public void setRequestListener(MaxAdRequestListener maxAdRequestListener) {
        if (C2803p.m15039a()) {
            this.logger.m15050a(this.tag, "Setting request listener: " + maxAdRequestListener);
        }
        this.requestListener = maxAdRequestListener;
    }

    public void setRevenueListener(MaxAdRevenueListener maxAdRevenueListener) {
        if (C2803p.m15039a()) {
            this.logger.m15050a(this.tag, "Setting revenue listener: " + maxAdRevenueListener);
        }
        this.revenueListener = maxAdRevenueListener;
    }

    public static void logApiCall(String str, String str2) {
        C2782l c2782l = C2782l.f25691E0;
        if (c2782l == null) {
            return;
        }
        c2782l.m14635Q();
        if (C2803p.m15039a()) {
            C2782l.f25691E0.m14635Q().m15050a(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m13252a(String str, String str2, MaxAdFormat maxAdFormat, String str3, C2782l c2782l, String str4) {
        HashMap<String, String> hashMap = CollectionUtils.hashMap(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, str + ":" + str2);
        CollectionUtils.putStringIfValid("ad_format", maxAdFormat.getLabel(), hashMap);
        CollectionUtils.putStringIfValid("ad_unit_id", str3, hashMap);
        c2782l.m14637R().m12564a(C2595h2.f24237B0, str4, hashMap);
    }

    /* renamed from: a */
    public void m13255a(AbstractC2546c3 abstractC2546c3) {
        C2868z2 c2868z2 = new C2868z2();
        c2868z2.m15838a().m15844a("MAX Ad").m15841a(abstractC2546c3).m15838a();
        if (C2803p.m15039a()) {
            this.logger.m15050a(this.tag, c2868z2.toString());
        }
    }
}
