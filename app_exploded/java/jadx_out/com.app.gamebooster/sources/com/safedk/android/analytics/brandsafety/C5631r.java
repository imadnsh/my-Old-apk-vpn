package com.safedk.android.analytics.brandsafety;

import android.app.Activity;
import android.os.Bundle;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.BannerFinder;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.internal.C5649b;
import com.safedk.android.utils.C5663e;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: com.safedk.android.analytics.brandsafety.r */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C5631r extends BannerFinder {
    public C5631r(int i) {
        super(BrandSafetyUtils.AdType.MREC, Arrays.asList(BrandSafetyUtils.f38781o), "MrecFinder", i);
    }

    @Override // com.safedk.android.analytics.brandsafety.BannerFinder, com.safedk.android.analytics.brandsafety.AbstractC5572b
    /* renamed from: a */
    protected C5573c mo25302a(String str, String str2, String str3, BrandSafetyUtils.ScreenShotOrientation screenShotOrientation, String str4, String str5) {
        return new C5632s(str, str2, str3, screenShotOrientation, str4, str5);
    }

    @Override // com.safedk.android.analytics.brandsafety.BannerFinder
    /* renamed from: a */
    protected C5618e mo25303a(Activity activity, String str, int i, String str2, Bundle bundle, String str3) {
        C5632s c5632s = new C5632s(m25680a(C5649b.getInstance().getForegroundActivity()), str, i, str2, bundle, str3);
        c5632s.f40334ag = new WeakReference<>(activity);
        return c5632s;
    }

    @Override // com.safedk.android.analytics.brandsafety.BannerFinder
    /* renamed from: f */
    protected boolean mo25334f(String str, String str2) {
        boolean m25904a = CreativeInfoManager.m25904a(str2, AdNetworkConfiguration.SUPPORTS_MREC_IMPRESSION_TRACKING, false);
        String m25870a = CreativeInfoManager.m25870a(str2, AdNetworkConfiguration.AD_NETWORK_TO_IGNORE, (String) null);
        Logger.m26788d(this.f39106a, "sdk ", str2, ": config item SUPPORTS_MREC_IMPRESSION_TRACKING is ", Boolean.valueOf(m25904a), ", config item AD_NETWORK_TO_IGNORE is ", m25870a, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        if (m25904a && !str.equals(m25870a)) {
            return true;
        }
        Logger.m26788d(this.f39106a, "MREC tracking is not supported for this ad network (", str, ")");
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.BannerFinder
    /* renamed from: a */
    protected boolean mo25317a(C5618e c5618e, long j) {
        if (c5618e == null || C5663e.m26854a((C5573c) c5618e)) {
            Logger.m26787d(this.f39106a, Logger.FeatureTag.MEMORY_LOAD, "don't take screenshot, ad info: ", c5618e, ", low memory");
            return false;
        }
        int m25861a = ((int) CreativeInfoManager.m25861a(c5618e.m25735c(), AdNetworkConfiguration.MREC_SCREENSHOT_TAKING_DELAY, 0L)) / SafeDK.getInstance().m25113Z();
        Logger.m26788d(this.f39106a, "should take screenshot started for ", c5618e.m25735c(), ", iterationDelay = ", Integer.valueOf(m25861a), ",  timerIterationCounter = ", Long.valueOf(j));
        if (m25861a > 0 && j <= m25861a) {
            Logger.m26787d(this.f39106a, Logger.FeatureTag.AD_CAPTURE, "don't take screenshot, delay interval for sdk ", c5618e.m25735c(), " not reached, current iteration : ", Long.valueOf(j), ", skipping");
            c5618e.f40341an.f38733c--;
            return false;
        }
        if (!SafeDK.getInstance().m25097I()) {
            AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(c5618e.m25735c());
            if (!c5618e.m25747i().f40417l && m25939j != null && m25939j.mo25798a((C5573c) c5618e)) {
                c5618e.m25747i().f40417l = true;
                Logger.m26787d(this.f39106a, Logger.FeatureTag.AD_CAPTURE, "don't take screenshot - found a media player");
            }
            CreativeInfo j2 = c5618e.m25748j();
            if (j2 == null) {
                Logger.m26787d(this.f39106a, Logger.FeatureTag.AD_CAPTURE, "don't take screenshot, no creative info yet");
                return false;
            }
            if (BrandSafetyUtils.f38781o.equals(j2.m26309I())) {
                boolean m25904a = CreativeInfoManager.m25904a(c5618e.f39167v, AdNetworkConfiguration.DETECT_MULTIPLE_ADS_BY_WEB_VIEW_CHANGE, false);
                if (j2.m26359an() && !m25904a) {
                    Logger.m26787d(this.f39106a, Logger.FeatureTag.AD_CAPTURE, "don't take screenshot, multi ad, sdk: ", c5618e.f39167v);
                    return false;
                }
                if (!mo25340n(c5618e.m25735c())) {
                    Logger.m26787d(this.f39106a, Logger.FeatureTag.AD_CAPTURE, "take screenshot, sdk ", c5618e.m25735c(), " Mrec EoV is not supported");
                    return true;
                }
                if (!c5618e.m25747i().f40417l) {
                    Logger.m26787d(this.f39106a, Logger.FeatureTag.AD_CAPTURE, "take screenshot, MREC ad is not a video ad");
                    return true;
                }
                if (c5618e.m25747i().f40416k) {
                    Logger.m26787d(this.f39106a, Logger.FeatureTag.AD_CAPTURE, "take screenshot, MREC video ad finished playing or sdk configured to take screenshots throughout the impression. ");
                    return true;
                }
                Logger.m26787d(this.f39106a, Logger.FeatureTag.AD_CAPTURE, "don't take screenshot, MREC video hasn't finished playing yet, waiting for video completed event");
                return false;
            }
            Logger.m26787d(this.f39106a, Logger.FeatureTag.AD_CAPTURE, "take screenshot, MREC ad");
            return true;
        }
        Logger.m26787d(this.f39106a, Logger.FeatureTag.AD_CAPTURE, "take screenshot, SafeDK Config item 'AlwaysTakeScreenshot' is true");
        return true;
    }

    @Override // com.safedk.android.analytics.brandsafety.BannerFinder
    /* renamed from: n */
    protected boolean mo25340n(String str) {
        boolean m25904a = CreativeInfoManager.m25904a(str, AdNetworkConfiguration.SUPPORTS_MREC_IMPRESSION_EOV, false);
        if (!m25904a) {
            Logger.m26787d(this.f39106a, Logger.FeatureTag.AD_CAPTURE, "take screenshot, MREC EoV is not supported for this SDK: ", str);
        }
        return m25904a;
    }

    @Override // com.safedk.android.analytics.brandsafety.BannerFinder, com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: a */
    public boolean mo25321a(String str, String str2, boolean z, String str3) {
        C5573c c5573c;
        synchronized (f38700L) {
            String str4 = this.f39106a;
            Object[] objArr = new Object[6];
            objArr[0] = "on video ";
            objArr[1] = z ? "completed" : "start";
            objArr[2] = ", keys : ";
            objArr[3] = f38700L.keySet();
            objArr[4] = ", isOnUiThread = ";
            objArr[5] = Boolean.valueOf(C5672n.m26997c());
            Logger.m26788d(str4, objArr);
        }
        if (str2 != null) {
            c5573c = mo25328c(str2);
        } else {
            c5573c = null;
        }
        if (c5573c == null) {
            List<C5573c> m26553t = m26553t(str);
            if (z) {
                c5573c = m26552d(m26553t);
            } else {
                c5573c = m26553t.size() == 1 ? m26553t.get(0) : null;
            }
        }
        Logger.m26788d(this.f39106a, "set on video - ad info is: ", c5573c);
        if (c5573c == null || c5573c.f39161p != BrandSafetyUtils.AdType.MREC) {
            return false;
        }
        Logger.m26788d(this.f39106a, "set on video info is with event id: ", c5573c.f39146L, " is eov triggered: ", Boolean.valueOf(c5573c.m25747i().f40416k), " is video: ", Boolean.valueOf(c5573c.m25747i().f40417l));
        C5632s c5632s = (C5632s) c5573c;
        C5625l i = c5632s.m25747i();
        if (i != null) {
            CreativeInfo m26523j = i.m26523j();
            if (z && !i.f40416k) {
                c5632s.m25732b(C5626m.f40480p, new C5626m.a(C5626m.f40446P, str3));
            } else if (!z && (!i.f40417l || i.f40416k)) {
                c5632s.m25732b(C5626m.f40479o, new C5626m.a(C5626m.f40446P, str3));
            }
            String str5 = this.f39106a;
            Logger.FeatureTag featureTag = Logger.FeatureTag.AD_CAPTURE;
            Object[] objArr2 = new Object[8];
            objArr2[0] = "on video ";
            objArr2[1] = z ? "completed" : "start";
            objArr2[2] = ", view address: ";
            objArr2[3] = str2;
            objArr2[4] = ", ad format: ";
            objArr2[5] = m26523j != null ? m26523j.m26309I() : null;
            objArr2[6] = ", current value: ";
            objArr2[7] = Boolean.valueOf(i.f40416k);
            Logger.m26787d(str5, featureTag, objArr2);
            if (m26523j != null) {
                Logger.m26788d(this.f39106a, "on mrec video event triggered, setting ci ad as video ad.");
                i.f40417l = true;
                if (m26523j.m26309I() == null) {
                    String str6 = this.f39106a;
                    Object[] objArr3 = new Object[3];
                    objArr3[0] = "on video ";
                    objArr3[1] = z ? "completed" : "start";
                    objArr3[2] = ", setting CI ad format, based on view address match";
                    Logger.m26788d(str6, objArr3);
                    m26523j.m26332a(BrandSafetyEvent.AdFormatType.MREC);
                }
                if (!i.f40416k && z) {
                    m25693a((C5573c) c5632s);
                    Logger.m26788d(this.f39106a, "on video completed, setting to: ", Boolean.valueOf(z));
                    i.f40416k = true;
                    i.f40417l = true;
                    if (mo25340n(c5632s.m25735c())) {
                        if (c5632s.f40341an != null) {
                            Logger.m26788d(this.f39106a, "on video completed, impressionHandlerTask = ", c5632s.f40341an, ", taskFuture = ", c5632s.f40341an.f38734d);
                            if (c5632s.f40341an.f38734d != null) {
                                Logger.m26787d(this.f39106a, Logger.FeatureTag.AD_CAPTURE, "on video completed, cancelling existing taskFuture ", c5632s.f40341an.f38734d);
                                c5632s.f40341an.f38734d.cancel(false);
                                c5632s.f40341an.f38734d = null;
                            }
                            int m25113Z = SafeDK.getInstance().m25113Z() * 1000;
                            String str7 = this.f39106a;
                            Object[] objArr4 = new Object[4];
                            objArr4[0] = "on video completed, start taking screenshots for view: ";
                            objArr4[1] = (c5632s.f40341an.f38732b == null || c5632s.f40341an.f38732b.get() == null) ? "null" : c5632s.f40341an.f38732b.get();
                            objArr4[2] = ", samplingInterval = ";
                            objArr4[3] = Integer.valueOf(m25113Z);
                            Logger.m26788d(str7, objArr4);
                            c5632s.f40341an = new BannerFinder.RunnableC5528a(c5632s, c5632s.f40341an.f38732b, this.f39110e, c5632s.f40344av);
                            c5632s.f40341an.f38734d = this.f39103E.scheduleWithFixedDelay(c5632s.f40341an, 500L, m25113Z, TimeUnit.MILLISECONDS);
                        }
                    } else {
                        Logger.m26788d(this.f39106a, "on video completed, Info impressionHandlerTask is null : ", c5632s);
                    }
                } else if (!z) {
                    m25693a((C5573c) c5632s);
                    c5632s.m25747i().f40416k = false;
                }
            }
        }
        return true;
    }

    /* renamed from: t */
    private List<C5573c> m26553t(String str) {
        Logger.m26788d(this.f39106a, "get items by sdk package started, sdk: ", str);
        ArrayList arrayList = new ArrayList();
        synchronized (f38700L) {
            for (C5618e c5618e : f38700L.values()) {
                Logger.m26788d(this.f39106a, "get MREC infos By sdk package, mrec info: ", c5618e);
                if ((c5618e instanceof C5632s) && !c5618e.f39154U && c5618e.f40329ab && c5618e.m25735c() != null && c5618e.m25735c().equals(str)) {
                    Logger.m26788d(this.f39106a, "get MREC infos By sdk package, adding ", c5618e);
                    arrayList.add(c5618e);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    private C5573c m26552d(List<C5573c> list) {
        C5573c c5573c = null;
        for (C5573c c5573c2 : list) {
            if (c5573c2 != null && c5573c2.m25747i() != null && c5573c2.m25747i().f40417l) {
                if (c5573c != null) {
                    Logger.m26788d(this.f39106a, "found more than one video mrec info - not returning");
                    return null;
                }
                c5573c = c5573c2;
            }
        }
        return c5573c;
    }
}
