package com.safedk.android.analytics.brandsafety;

import android.R;
import android.app.Activity;
import android.graphics.Bitmap;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.AppLovinBridge;
import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.StatsReporter;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.C5614g;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.ScreenshotHelper;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.brandsafety.creatives.infos.PangleCreativeInfo;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.analytics.events.C5640a;
import com.safedk.android.analytics.reporters.CrashReporter;
import com.safedk.android.internal.SafeDKWebAppInterface;
import com.safedk.android.utils.C5663e;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.C5670l;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.C5673o;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SdksMapping;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class InterstitialFinder extends AbstractC5572b {

    /* renamed from: J */
    private static final String f38960J = "InterstitialFinder";

    /* renamed from: K */
    private static final long f38961K = 500;

    /* renamed from: L */
    private static final long f38962L = 1000;

    /* renamed from: M */
    private static final int f38963M = 2;

    /* renamed from: N */
    private static final int f38964N = 3;

    /* renamed from: I */
    public final InterstitialInfoCollection f38965I;

    /* renamed from: O */
    private final Map<String, List<C5629p>> f38966O;

    /* renamed from: P */
    private final FullScreenActivitiesCollection f38967P;

    /* renamed from: Q */
    private boolean f38968Q;

    /* renamed from: R */
    private String f38969R;

    /* renamed from: S */
    private final Object f38970S;

    /* renamed from: T */
    private final Set<String> f38971T;

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: f */
    public boolean mo25333f(String str) {
        List<C5628o> m25617a = this.f38965I.m25617a(str);
        return m25617a != null && m25617a.size() > 0;
    }

    public InterstitialFinder() {
        super(BrandSafetyUtils.AdType.INTERSTITIAL, Arrays.asList(BrandSafetyUtils.f38776j, BrandSafetyUtils.f38777k, BrandSafetyUtils.f38778l), f38960J, 120);
        this.f38965I = new InterstitialInfoCollection();
        this.f38966O = new HashMap();
        this.f38967P = new FullScreenActivitiesCollection();
        this.f38968Q = false;
        this.f38970S = new Object();
        this.f38971T = new HashSet(Arrays.asList(CreativeInfo.f40181j, CreativeInfo.f40180i));
        this.f39105H = new HashMap();
    }

    @Override // com.safedk.android.analytics.brandsafety.AbstractC5572b
    /* renamed from: a */
    protected C5573c mo25302a(String str, String str2, String str3, BrandSafetyUtils.ScreenShotOrientation screenShotOrientation, String str4, String str5) {
        return new C5628o(str, str2, str3, screenShotOrientation, str4, str5);
    }

    /* renamed from: m */
    public void m25603m(String str) {
        for (C5628o c5628o : this.f38965I.m25617a(str)) {
            CreativeInfo j = c5628o.m25748j();
            if (j != null) {
                if (j.m26419x()) {
                    Logger.m26788d(f38960J, "set on endcard displayed - setting ci endcard detected. ci= ", j.m26346aa());
                    c5628o.m25747i().f40424s = true;
                    c5628o.f40526at = true;
                } else if (j.m26307H() != null || c5628o.m25747i().f40417l) {
                    Logger.m26788d(f38960J, "set on endcard displayed - ci is video ad, setting video complete. ci= ", j.m26346aa());
                    c5628o.m25747i().f40424s = true;
                    m25546a(c5628o, true, "endcard");
                }
            }
        }
    }

    /* renamed from: n */
    public void m25604n(String str) {
        for (C5628o c5628o : this.f38965I.m25617a(str)) {
            if (c5628o.m25747i() != null && c5628o.m25747i().m26516c()) {
                c5628o.m25747i().f40425t = true;
            }
        }
    }

    /* renamed from: o */
    public void m25605o(String str) {
        for (C5628o c5628o : this.f38965I.m25617a(str)) {
            if (c5628o.m25747i() != null && c5628o.m25747i().m26517d()) {
                c5628o.m25747i().f40426u = true;
                m25693a((C5573c) c5628o);
            }
        }
    }

    /* renamed from: f */
    public void m25600f(String str, String str2) {
        List<C5628o> m25617a;
        Logger.m26788d(f38960J, "on video completed - sdk = ", str, ", originatedBy = ", str2);
        if (str != null && (m25617a = this.f38965I.m25617a(str)) != null && !m25617a.isEmpty()) {
            Iterator<C5628o> it = m25617a.iterator();
            if (it.hasNext()) {
                C5628o next = it.next();
                Logger.m26788d(f38960J, "on video completed - sdk = ", str, ", found interstitialInfo by sdkPackage : ", next);
                m25546a(next, true, str2);
                return;
            }
        }
        ArrayList<C5628o> arrayList = new ArrayList();
        synchronized (this.f38965I) {
            for (C5628o c5628o : this.f38965I.values()) {
                if (c5628o != null && c5628o.f39167v.equals(str)) {
                    arrayList.add(c5628o);
                }
            }
        }
        for (C5628o c5628o2 : arrayList) {
            Logger.m26788d(f38960J, "on video completed - sdk = ", str, ", found interstitialInfo by eventId : ", c5628o2);
            m25546a(c5628o2, true, str2);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: a */
    public boolean mo25321a(String str, String str2, boolean z, String str3) {
        C5628o m25616a;
        Logger.m26788d(f38960J, "on video completed triggered started - for view address  : ", str2, ", sdkPackageName : ", str, ", completed: ", Boolean.valueOf(z));
        if (str2 != null && (m25616a = this.f38965I.m25616a(str2, !z)) != null) {
            m25546a(m25616a, z, str3);
            C5625l i = m25616a.m25747i();
            if (i != null) {
                Logger.m26787d(f38960J, Logger.FeatureTag.AD_CAPTURE, "on interstitial video event triggered - setting impression as video ad.");
                i.f40417l = true;
            }
            return true;
        }
        for (C5628o c5628o : this.f38965I.m25617a(str)) {
            Logger.m26788d(f38960J, "on video completed triggered - sdkPackageName : ", str, ", view address: ", str2, ", completed: ", Boolean.valueOf(z));
            m25546a(c5628o, z, str3);
        }
        return !r5.isEmpty();
    }

    /* renamed from: a */
    private void m25546a(C5628o c5628o, boolean z, String str) {
        Logger.m26787d(f38960J, Logger.FeatureTag.AD_CAPTURE, "set on video completed started, eventId: ", c5628o.f39146L, ", completed = ", Boolean.valueOf(z));
        synchronized (c5628o.f40527au) {
            C5625l i = c5628o.m25747i();
            if (i != null) {
                if (!i.f40416k && z) {
                    if (i.f40417l) {
                        m25693a((C5573c) c5628o);
                    } else {
                        i.f40417l = true;
                    }
                    Logger.m26788d(f38960J, "set on video completed started, onVideoCompletedEventHasBeenTriggered set to true ");
                    c5628o.m26543e(str);
                } else if (!z) {
                    m25693a((C5573c) c5628o);
                    if (!i.f40417l || i.f40416k) {
                        c5628o.m25732b(C5626m.f40479o, new C5626m.a(C5626m.f40446P, str));
                    }
                    if (!i.f40417l) {
                        i.f40417l = true;
                        Logger.m26788d(f38960J, "set on video completed - impression is set to be a video impression");
                    }
                    Logger.m26788d(f38960J, "set on video completed - eovEventTriggered set to false");
                    i.f40416k = false;
                    c5628o.f40508ab = false;
                    c5628o.f40520an = false;
                }
            }
        }
    }

    /* renamed from: a */
    public void m25593a(String str, String str2, boolean z) {
        if (str2 != null && this.f38965I.m25616a(str2, false) != null) {
            m25590a(this.f38965I.m25616a(str2, false), z);
            return;
        }
        List<C5628o> m25617a = this.f38965I.m25617a(str);
        if (m25617a != null) {
            Iterator<C5628o> it = m25617a.iterator();
            while (it.hasNext()) {
                m25590a(it.next(), z);
            }
        }
    }

    /* renamed from: a */
    public void m25590a(C5628o c5628o, boolean z) {
        if (c5628o == null || c5628o.f40512af) {
            Logger.m26788d(f38960J, "stop taking screenshots for impression. info is null or already handled");
            return;
        }
        Logger.m26787d(f38960J, Logger.FeatureTag.AD_CAPTURE, "stop taking screenshots for impression. starting. address = ", c5628o.f39145K);
        if (z || this.f38968Q) {
            c5628o.f40512af = true;
            m25695a(c5628o.m25747i());
            Logger.m26788d(f38960J, "stop taking screenshots for impression. attempting to clear image hash and files");
            C5624k m = c5628o.m25751m();
            if (m != null && m.f40396b != null) {
                m25543a(c5628o, m);
            } else {
                Logger.m26788d(f38960J, "stop taking screenshots for impression. no active ci or no image taken.");
            }
            m25573c(c5628o, "stopTakingScreenshotsForImpression");
            return;
        }
        Logger.m26788d(f38960J, "stop taking screenshots for impression. no max ad is active. ignoring");
    }

    /* renamed from: a */
    private void m25543a(C5628o c5628o, C5624k c5624k) {
        Logger.m26788d(f38960J, "remove file and report event, file: ", c5624k.f40396b);
        BrandSafetyUtils.m25414d(c5624k.f40396b);
        c5624k.f40395a = null;
        c5624k.f40396b = null;
        BrandSafetyUtils.m25414d(c5628o.m25730b());
        c5624k.f40397c = 0L;
        c5628o.f39164s = null;
        c5624k.f40398d = 0;
        m25573c(c5628o, "removeFileAndReportEvent");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0197  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m25545a(com.safedk.android.analytics.brandsafety.C5628o r22, java.lang.String r23, android.view.ViewGroup r24, java.util.List<java.lang.ref.WeakReference<android.webkit.WebView>> r25, java.util.List<java.lang.String> r26, java.util.List<java.lang.String> r27, int r28) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.InterstitialFinder.m25545a(com.safedk.android.analytics.brandsafety.o, java.lang.String, android.view.ViewGroup, java.util.List, java.util.List, java.util.List, int):void");
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage message) {
        String string;
        String str;
        C5628o m25623d;
        if (SafeDK.getInstance() == null || !SafeDK.getInstance().m25143p()) {
            return;
        }
        Bundle messageData = message.getMessageData();
        if (messageData.containsKey("revenue_event") && messageData.containsKey("ad_format") && this.f39107b.contains(messageData.getString("ad_format"))) {
            Logger.m26788d(f38960J, "Revenue event detected : ", messageData);
            string = "revenue_event";
        } else {
            string = messageData.getString("type");
        }
        String string2 = messageData.getString("ad_format");
        String string3 = messageData.getString(BrandSafetyEvent.f40643k);
        String string4 = messageData.getString(BrandSafetyEvent.f40617ad);
        String string5 = messageData.getString("dsp_name");
        String m25917c = CreativeInfoManager.m25917c(string4);
        long m26980b = C5672n.m26980b(System.currentTimeMillis());
        String string6 = messageData.containsKey("creative_id") ? messageData.getString("creative_id") : null;
        String str2 = m25917c;
        C5640a c5640a = new C5640a(string, m26980b, string2, string4, string6, string5);
        C5630q.m26545a().m26548a(c5640a);
        boolean contains = this.f39107b.contains(string2);
        String m25870a = CreativeInfoManager.m25870a(str2, AdNetworkConfiguration.AD_NETWORK_TO_IGNORE, (String) null);
        if (contains) {
            str = string4;
            if (str != null && str.equals(m25870a)) {
                Logger.m26788d(f38960J, "full screen type but ad network not supported (", m25870a, ")");
                return;
            }
        } else {
            str = string4;
        }
        String string7 = messageData.getString("id", null);
        if (string7 == null) {
            Logger.m26788d(f38960J, "No eventId in data bundle.");
        }
        if (!contains) {
            return;
        }
        Logger.m26788d(f38960J, "Max message received, package: ", str2, ", ts (seconds): ", Long.valueOf(m26980b), ", message received: ", message.getMessageData(), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        if ("WILL_DISPLAY".equals(string)) {
            Logger.m26788d(f38960J, "Number of InterstitialInfo objects : ", Integer.valueOf(this.f38965I.size()));
            Logger.m26788d(f38960J, "adInfoCollectionForUpload count: ", Integer.valueOf(this.f39101C.size()));
            m25582j();
            this.f39109d++;
            if (str2 != null) {
                C5630q.m26545a().m26550b(c5640a);
                this.f38968Q = true;
                m25678a(string7, C5626m.f40470f, new C5626m.a[0]);
                BrandSafetyUtils.m25437p(str2);
                m25594a(str2, new AtomicReference<>(messageData));
                CreativeInfoManager.m25893a(str2, string3, string6, (String) null, string2);
                C5564a c5564a = new C5564a(string3, string7);
                Logger.m26788d(f38960J, "WILL_DISPLAY event for package: ", str2, " placement: ", string3, " ad type: ", string2, ", event id: ", string7);
                m25548a(str2, c5564a);
                return;
            }
            return;
        }
        if ("revenue_event".equals(string)) {
            Logger.m26788d(f38960J, "REVENUE_EVENT event for package: ", str2, " placement: ", string3, " ad type: ", string2, ", event id: ", string7);
            m25678a(string7, C5626m.f40475k, new C5626m.a("typ", messageData.getString("revenue_event")));
            m25591a(string7, messageData);
            return;
        }
        if ("DID_CLICKED".equals(string)) {
            C5628o m25623d2 = this.f38965I.m25623d(string7);
            if (m25623d2 != null) {
                Object[] objArr = new Object[2];
                objArr[0] = "DID_CLICKED event for package: ";
                if (str2 == null) {
                    str2 = str;
                }
                objArr[1] = str2;
                Logger.m26788d(f38960J, objArr);
                m25678a(string7, C5626m.f40472h, new C5626m.a[0]);
                m25565b(m25623d2);
                if (!TextUtils.isEmpty(m25623d2.m25741e())) {
                    m25573c(m25623d2, "onMessageReceived");
                    return;
                }
                return;
            }
            return;
        }
        if ("WILL_LOAD".equals(string)) {
            if (str2 != null) {
                Logger.m26788d(f38960J, "WILL_LOAD event for package: ", str2, " placement: ", string3);
                m25678a(string7, C5626m.f40468d, new C5626m.a(C5626m.f40444N, str));
                CreativeInfoManager.m25893a(str2, string3, string6, (String) null, string2);
                return;
            }
            return;
        }
        if ("DID_HIDE".equals(string)) {
            if (str2 != null) {
                BrandSafetyUtils.m25438q(str2);
                Logger.m26788d(f38960J, "DID_HIDE event for package: ", str2, " placement: ", string3, ", event id: ", string7);
                C5628o m25623d3 = this.f38965I.m25623d(string7);
                if (m25623d3 != null) {
                    m25678a(string7, C5626m.f40473i, new C5626m.a[0]);
                    m25588a(m25623d3, (String) null);
                    return;
                }
                return;
            }
            return;
        }
        if ("DID_LOAD".equals(string)) {
            if (str2 != null) {
                Logger.m26788d(f38960J, "DID_LOAD event for package: ", str2, " placement: ", string3);
                m25678a(string7, C5626m.f40469e, new C5626m.a(C5626m.f40444N, str));
                return;
            }
            return;
        }
        if ("DID_DISPLAY".equals(string)) {
            if (str2 != null) {
                Logger.m26788d(f38960J, "DID_DISPLAY event for package: ", str2, " placement: ", string3);
                m25678a(string7, C5626m.f40471g, new C5626m.a[0]);
                if (string6 != null && (m25623d = this.f38965I.m25623d(string7)) != null) {
                    if (m25623d.f39135A != null && m25623d.f39135A.containsKey("id") && m25623d.f39135A.getString("id") != null && m25623d.f39135A.getString("id").equals(string7)) {
                        Logger.m26788d(f38960J, "setting Max creative id to: ", string6, " for event id: ", string7);
                        m25623d.f39147M = string6;
                        return;
                    } else {
                        Logger.m26788d(f38960J, "cannot update Max creative id. event id check failed.");
                        return;
                    }
                }
                return;
            }
            return;
        }
        if ("DID_FAIL_DISPLAY".equals(string)) {
            Logger.m26788d(f38960J, "DID_FAIL_DISPLAY event for package: ", str2, " placement: ", string3);
            m25678a(string7, C5626m.f40474j, new C5626m.a[0]);
            m25581h(str2, string7);
        }
    }

    /* renamed from: h */
    private void m25581h(String str, String str2) {
        List<C5629p> remove;
        C5628o m25623d = this.f38965I.m25623d(str2);
        if (m25623d != null) {
            m25623d.f39148N = true;
            if (m25623d.f39136B == null && StatsCollector.m25206c() != null) {
                Logger.m26788d(f38960J, "DID_FAIL_DISPLAY received for an impression that was not displayed, removing event from repository. impression id: ", m25623d.m25747i().f40407a);
                StatsCollector.m25206c().m25215a(m25623d.m25752n());
                if (CreativeInfoManager.m25904a(str, AdNetworkConfiguration.CLEAR_FULLSCREEN_PENDING_CANDIDATES_ON_DID_FAIL_DISPLAY, false) && (remove = this.f38966O.remove(str)) != null) {
                    synchronized (remove) {
                        Iterator<C5629p> it = remove.iterator();
                        while (it.hasNext()) {
                            Logger.m26788d(f38960J, "DID_FAIL_DISPLAY event, removed pending CI: ", it.next().f40530a);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: j */
    private void m25582j() {
        ArrayList<C5628o> arrayList = new ArrayList();
        synchronized (this.f38965I) {
            for (C5628o c5628o : this.f38965I.values()) {
                if (c5628o.f39148N && c5628o.f39136B == null) {
                    arrayList.add(c5628o);
                }
            }
        }
        for (C5628o c5628o2 : arrayList) {
            Logger.m26788d(f38960J, "report previous failed impression, event ID: ", c5628o2.f39146L);
            m25573c(c5628o2, "reportPreviousFailedImpressions");
            m25683b((C5573c) c5628o2);
            mo25314a(c5628o2.f39146L);
            m25586w(c5628o2.f39146L);
        }
    }

    /* renamed from: a */
    private void m25548a(String str, C5564a c5564a) {
        Logger.m26788d(f38960J, "match CI started, sdk = ", str, ", interstitial key = ", c5564a, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        if (c5564a.f39002b != null) {
            Logger.m26788d(f38960J, "match CI - interstitial key: ", c5564a);
            AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(str);
            if (m25939j != null && m25939j.mo25822d() != null && m25939j.mo25822d().m25995a(AdNetworkConfiguration.SUPPORTS_BIDDING_INTERSTITIAL_IMPRESSION_MATCHING_BY_MAX, false)) {
                Logger.m26788d(f38960J, "match CI - discovery configuration: ", m25939j.mo25822d());
                String str2 = c5564a.f39001a + "_" + c5564a.f39002b + "_" + str;
                CreativeInfo mo25769a = m25939j.mo25769a((Object) str2);
                if (mo25769a != null) {
                    Logger.m26787d(f38960J, Logger.FeatureTag.CI_MATCHING, "match CI - discovery class returned a ci: ", mo25769a.m26346aa());
                    if (mo25769a.m26398n() == null) {
                        mo25769a.m26387h(c5564a.f39002b);
                    }
                    mo25769a.m26332a(BrandSafetyEvent.AdFormatType.INTER);
                    mo25769a.m26413u("ad_type_upd(matchCI):" + BrandSafetyEvent.AdFormatType.INTER);
                    mo25318a(new C5629p(mo25769a, CreativeInfo.f40185n, null, str2));
                    return;
                }
                Logger.m26788d(f38960J, "match CI - ci not found");
                return;
            }
            Logger.m26788d(f38960J, "match CI - sdk not configured to allow max events based matching");
        }
    }

    /* renamed from: a */
    public void m25594a(String str, AtomicReference<Bundle> atomicReference) {
        if (atomicReference != null && atomicReference.get() != null) {
            Logger.m26788d(f38960J, "start ad monitoring - slot = ", Integer.valueOf(this.f39109d), ", max package name = ", str, ", AppLovin data bundle is ", atomicReference.get(), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
            if (CreativeInfoManager.m25939j(str) != null) {
                C5628o c5628o = new C5628o(str, this.f39109d, atomicReference.get());
                c5628o.f39146L = atomicReference.get().getString("id");
                synchronized (this.f38965I) {
                    this.f38965I.put(c5628o.f39146L, c5628o);
                }
                Logger.m26788d(f38960J, "start ad monitoring - new interstitial info created : ", c5628o);
                m25572c(c5628o);
                return;
            }
            Logger.m26788d(f38960J, "start ad monitoring - slot = ", Integer.valueOf(this.f39109d), ", max package name = ", str, ", ad network is not supported");
        }
    }

    /* renamed from: c */
    public void m25595c(final Activity activity) {
        this.f39103E.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.InterstitialFinder.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Logger.m26788d(InterstitialFinder.f38960J, "start ad monitoring - activity : ", activity, ", current interstitial infos :", InterstitialFinder.this.f38965I.toString());
                    if (activity == null) {
                        return;
                    }
                    if (!InterstitialFinder.this.f38965I.m25622c(activity.toString())) {
                        synchronized (InterstitialFinder.this.f38967P) {
                            InterstitialFinder.this.f38967P.put(activity.toString(), new WeakReference<>(activity));
                        }
                        if (!InterstitialFinder.this.f38968Q) {
                            InterstitialFinder.this.f38968Q = true;
                        }
                        Logger.m26788d(InterstitialFinder.f38960J, "start ad monitoring - activity added : ", activity.toString());
                    } else {
                        Logger.m26788d(InterstitialFinder.f38960J, "start ad monitoring - activity null or already registered.");
                    }
                    if (InterstitialFinder.this.m25583t(activity.toString())) {
                        Logger.m26788d(InterstitialFinder.f38960J, "start ad monitoring - sdk: ", InterstitialFinder.this.f38965I.m25620b(), ", activity ", activity, " started but this is not the start of impression. not starting ad monitoring");
                    } else {
                        Logger.m26788d(InterstitialFinder.f38960J, "start ad monitoring calling 'start', activity is ", activity);
                        InterstitialFinder.this.m25578f(activity);
                    }
                } catch (Exception e) {
                    Logger.m26788d(InterstitialFinder.f38960J, "start ad monitoring failed: ", e);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public boolean m25583t(String str) {
        C5628o m25619b = this.f38965I.m25619b(str);
        if (str != null && m25619b != null && m25619b.m25735c() != null) {
            Logger.m26788d(f38960J, "instances of same activity - current activity class name = ", m25619b.m25754p(), ",  current activity address = ", m25619b.m25753o());
            AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(m25619b.m25735c());
            if (m25939j != null && m25939j.mo25822d() != null && m25939j.mo25822d().m25995a(AdNetworkConfiguration.AD_NETWORK_INTERNAL_BROWSER_OPENS_IN_SAME_ACTIVITY, false)) {
                Logger.m26788d(f38960J, "instances of same activity - discovery configuration = ", m25939j.mo25822d());
                String str2 = m25619b.m25754p() + "@" + m25619b.m25753o();
                Logger.m26788d(f38960J, "instances of same activity - current activity = ", str2);
                if (!str.equals(str2)) {
                    Logger.m26788d(f38960J, "instances of same activity - activityClass ", str2, " is a different instance of the same activity");
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    private void m25565b(C5628o c5628o) {
        Logger.m26788d(f38960J, "handle DID_CLICKED started ", ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        if (c5628o == null) {
            Logger.m26788d(f38960J, "current activity interstitial is null");
            return;
        }
        c5628o.m25728a(true);
        Logger.m26788d(f38960J, "current activity interstitial setIsClicked true");
        if (c5628o.m25741e() != null) {
            Logger.m26788d(f38960J, "current activity interstitial already have click url");
            return;
        }
        if (c5628o.f40516aj == null) {
            Logger.m26788d(f38960J, "current activity interstitial doesn't have click url candidate");
            return;
        }
        if (c5628o.f40516aj.f40353a == 0) {
            Logger.m26788d(f38960J, "current click url candidate has zero timestamp");
            return;
        }
        Logger.m26788d(f38960J, "handle DID_CLICKED checking click url candidate");
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - c5628o.f40516aj.f40353a < 20000) {
            Logger.m26788d(f38960J, "handle DID_CLICKED setting click url");
            Logger.m26788d(f38960J, "handle DID_CLICKED setting click url returned ", Boolean.valueOf(c5628o.mo25737c(c5628o.f40516aj.f40354b)));
        } else {
            Logger.m26788d(f38960J, "handle DID_CLICKED click url candidate's timestamp is not within the time range, currentTime :", Long.valueOf(currentTimeMillis), " , currentClickUrlCandidate.ts : ", Long.valueOf(c5628o.f40516aj.f40353a), " , diff : ", Long.valueOf(currentTimeMillis - c5628o.f40516aj.f40353a));
        }
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return AppLovinBridge.f38617a;
    }

    /* renamed from: d */
    public C5628o m25597d(Activity activity) {
        if (activity == null) {
            Logger.m26788d(f38960J, "get activity interstitial by activity, activity is null");
            return null;
        }
        return this.f38965I.m25619b(activity.toString());
    }

    /* renamed from: p */
    public C5628o m25606p(String str) {
        return this.f38965I.m25623d(str);
    }

    /* renamed from: f */
    public C5628o m25599f() {
        synchronized (this.f38965I) {
            for (C5628o c5628o : this.f38965I.values()) {
                if (c5628o != null && !c5628o.f39154U) {
                    return c5628o;
                }
            }
            return null;
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.AbstractC5572b
    /* renamed from: l */
    public C5573c mo25338l(String str) {
        return m25606p(str);
    }

    /* renamed from: q */
    public C5628o m25607q(String str) {
        return this.f38965I.m25616a(str, true);
    }

    /* renamed from: r */
    public C5628o m25608r(String str) {
        if (str == null) {
            Logger.m26788d(f38960J, "get activity interstitial by package, package is null");
            return null;
        }
        List<C5628o> m25617a = this.f38965I.m25617a(str);
        if (m25617a.size() == 1) {
            Logger.m26788d(f38960J, "get activity interstitial by package, ci found : ", m25617a.get(0));
            return m25617a.get(0);
        }
        Logger.m26788d(f38960J, "there are ", Integer.valueOf(m25617a.size()), " interstitial infos, exiting");
        return null;
    }

    /* renamed from: c */
    private void m25572c(C5628o c5628o) {
        WeakReference<Activity> m25525b;
        if (c5628o == null) {
            return;
        }
        Activity activity = null;
        if (this.f38967P != null && (m25525b = this.f38967P.m25525b(c5628o.f39167v)) != null && m25525b.get() != null) {
            activity = m25525b.get();
            Logger.m26788d(f38960J, "start - activity set to ", activity);
        }
        m25541a(c5628o, activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m25578f(Activity activity) {
        if (activity == null) {
            return;
        }
        String m25397b = BrandSafetyUtils.m25397b(activity.getClass());
        Logger.m26788d(f38960J, "start - activity name = ", activity, ", sdk = ", m25397b, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        C5628o m25619b = this.f38965I.m25619b(BrandSafetyUtils.m25366a((Object) activity));
        Logger.m26788d(f38960J, "start - attempt to find by activity address, currentActivityInterstitial = ", m25619b);
        if (m25619b == null) {
            Iterator<C5628o> it = this.f38965I.m25621c().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C5628o next = it.next();
                Logger.m26788d(f38960J, "start - activity : ", activity, ", activitySdk : ", m25397b, ", InterstitialInfo sdk : ", next.f39167v);
                if (m25397b != null && m25397b.equals(next.f39167v)) {
                    m25619b = next;
                    break;
                }
            }
        }
        if (m25619b == null) {
            Iterator<C5628o> it2 = this.f38965I.m25621c().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                C5628o next2 = it2.next();
                if (C5666h.f41169h.equals(m25397b) && f39078B.contains(next2.f39167v)) {
                    Logger.m26788d(f38960J, "start - activity SDK is not compatible with interstitial SDK, may be scar-admob");
                    m25619b = next2;
                    break;
                }
            }
        }
        if (m25619b != null) {
            m25541a(m25619b, activity);
        } else {
            Logger.m26788d(f38960J, "start - failed to find interstitial info for activity : ", activity);
        }
    }

    /* renamed from: a */
    private void m25541a(C5628o c5628o, Activity activity) {
        String str;
        String str2;
        String str3;
        if (c5628o == null) {
            return;
        }
        Set<String> set = null;
        if (activity != null) {
            str = BrandSafetyUtils.m25368a(activity.toString(), true);
            str2 = BrandSafetyUtils.m25368a(activity.toString(), false);
            str3 = BrandSafetyUtils.m25397b(activity.getClass());
        } else {
            str = null;
            str2 = null;
            str3 = null;
        }
        Logger.m26788d(f38960J, "start - activity address: ", str, ", interstitial info activity address: ", c5628o.f39136B);
        if (str != null && str.equals(c5628o.f39136B)) {
            boolean m25904a = CreativeInfoManager.m25904a(str3, AdNetworkConfiguration.DETECT_MULTIPLE_ADS_BY_WEB_VIEW_CHANGE, false);
            C5624k m = c5628o.m25751m();
            if (!m25904a && m != null && !TextUtils.isEmpty(m.f40395a) && m25551a(m.f40398d, m.f40397c)) {
                Logger.m26788d(f38960J, "start - Not starting timer on activity ", c5628o.f40510ad, " -- impression already logged");
                return;
            } else {
                Logger.m26788d(f38960J, "start - Starting counter from previous value ", Integer.valueOf(c5628o.m25757s()));
                c5628o.m26538I();
            }
        } else {
            Logger.m26788d(f38960J, "start - activity class: ", str2, ", interstitial info activity address: ", c5628o.f39137C);
            if (str2 != null && str2.equals(c5628o.f39137C)) {
                Logger.m26788d(f38960J, "start - current activity interstitial class name = ", c5628o.f39137C, ", activity class name = ", str2);
            } else {
                set = c5628o.f40504X;
                if (set.contains(str)) {
                    Logger.m26788d(f38960J, "start - Ignoring restart of suspected mediation ", c5628o.f40510ad);
                    return;
                } else if (c5628o.f39136B != null) {
                    set.add(c5628o.f39136B);
                }
            }
            List<C5629p> arrayList = new ArrayList<>();
            Logger.m26788d(f38960J, "interstitial finder start - current activity interstitial is ", c5628o);
            if (!c5628o.f39139E && !c5628o.m25749k().isEmpty()) {
                Logger.m26788d(f38960J, "interstitial finder start - current activity interstitial != null : ", c5628o);
                List<CreativeInfo> k = c5628o.m25749k();
                if (!k.isEmpty()) {
                    for (CreativeInfo creativeInfo : k) {
                        if (creativeInfo != null) {
                            Logger.m26788d(f38960J, "interstitial finder start - setting current activity interstitials CI: ", creativeInfo);
                            arrayList.add(new C5629p(creativeInfo, creativeInfo.m26325X(), creativeInfo.m26326Y(), creativeInfo.m26324W()));
                        } else {
                            Logger.m26788d(f38960J, "interstitial finder start - current CI matching method not equal, current CI: ", creativeInfo);
                        }
                    }
                } else {
                    Logger.m26788d(f38960J, "interstitial finder start - current CI is null");
                }
                Logger.m26788d(f38960J, "interstitial finder start - current activity interstitial impression reported? ", Boolean.valueOf(c5628o.f39139E));
                m25590a(c5628o, true);
            }
            if (activity != null) {
                c5628o.f40511ae = SystemClock.elapsedRealtime();
                m25532a(activity, c5628o);
                m25566b(c5628o, activity);
            }
            if (c5628o.f39167v != null) {
                Logger.m26788d(f38960J, "start - current Max package name: ", c5628o.f39167v);
                if (!CreativeInfoManager.m25904a(c5628o.f39167v, AdNetworkConfiguration.SDK_INTERSTITIALS_RUN_ON_APP_ACTIVITY, false) && activity != null) {
                    if (!BrandSafetyUtils.m25415d(activity.getClass())) {
                        Logger.m26788d(f38960J, "start - current foreground activity is not a supported ad activity");
                        return;
                    }
                    Logger.m26788d(f38960J, "start - checking pending ci for no activity sdk ", c5628o.f39167v);
                    arrayList = m25531a(c5628o.f39167v, c5628o);
                    for (C5629p c5629p : arrayList) {
                        Logger.m26788d(f38960J, "start - found pending ci(s) for no activity sdk, mi : ", c5629p);
                        m25570b(c5629p, c5628o);
                    }
                }
            }
            c5628o.m26541L();
            Logger.m26788d(f38960J, "start - no CI so adding the noCIDebug to CIDebugInfo");
            if (c5628o.f40523aq != null && c5628o.f40523aq.get() != null) {
                m25579f(c5628o);
                if (arrayList.isEmpty()) {
                    arrayList = m25531a(str3, c5628o);
                }
                c5628o.f40507aa = 0L;
            }
            if (CreativeInfoManager.m25904a(c5628o.m25735c(), AdNetworkConfiguration.SDK_INTERSTITIALS_RUN_ON_APP_ACTIVITY, false)) {
                c5628o.f40511ae = SystemClock.elapsedRealtime();
                Logger.m26788d(f38960J, "interstitial finder inter runs on app activity, checking for pending CIs. sdk = ", c5628o.m25735c());
                arrayList = m25531a(c5628o.m25735c(), c5628o);
                Logger.m26788d(f38960J, "interstitial finder inter runs on app activity, checking for pending CIs. found ", Integer.valueOf(arrayList.size()), " items");
            }
            for (C5629p c5629p2 : arrayList) {
                if (c5629p2 != null && c5629p2.f40530a != null) {
                    m25570b(c5629p2, c5628o);
                }
            }
            if (set != null) {
                c5628o.f40504X = set;
            }
        }
        Logger.m26788d(f38960J, "start - before timer, time interstitial info event id is: ", c5628o.f39146L);
        synchronized (c5628o.f40528av) {
            if (m25575d(c5628o)) {
                Logger.m26788d(f38960J, "start - starting timer for interstitial info with eventId ", c5628o.f39146L);
                c5628o.f40518al = this.f39103E.scheduleWithFixedDelay(new RunnableC5565b(c5628o.f39146L, c5628o.f39167v), 500L, 1000L, TimeUnit.MILLISECONDS);
            }
        }
    }

    /* renamed from: d */
    private boolean m25575d(C5628o c5628o) {
        ScheduledFuture<?> scheduledFuture = c5628o != null ? c5628o.f40518al : null;
        Object[] objArr = new Object[4];
        objArr[0] = "should start timer started, task future = ";
        objArr[1] = scheduledFuture;
        objArr[2] = ", is cancelled = ";
        objArr[3] = scheduledFuture != null ? Boolean.valueOf(scheduledFuture.isCancelled()) : null;
        Logger.m26788d(f38960J, objArr);
        if (c5628o != null && c5628o.f40523aq != null) {
            Logger.m26788d(f38960J, "should start timer - inter activity is: ", c5628o.f40523aq.get());
            Logger.m26788d(f38960J, "should start timer - inter activity CI is: ", c5628o.m25748j());
        }
        boolean z = c5628o != null && (scheduledFuture == null || scheduledFuture.isCancelled()) && !((c5628o.f40523aq == null || c5628o.f40523aq.get() == null) && (c5628o.m25748j() == null || c5628o.m25748j().m26380f() == null));
        Logger.m26788d(f38960J, "should start timer returned: ", Boolean.valueOf(z));
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m25532a(Activity activity, C5628o c5628o) {
        if (activity != null) {
            String[] strArr = {BrandSafetyUtils.m25368a(activity.toString(), false), BrandSafetyUtils.m25368a(activity.toString(), true)};
            String obj = activity.toString();
            c5628o.f40510ad = obj;
            c5628o.f40523aq = new WeakReference<>(activity);
            c5628o.m25729a(strArr);
            synchronized (this.f38967P) {
                this.f38967P.remove((Object) activity.toString());
            }
            Logger.m26788d(f38960J, "interstitial info activity details set : ", activity.getClass(), ", sdk = ", c5628o.f39167v, ", activity name = ", obj, ", activities = ", this.f38967P.m25522a(), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
            return;
        }
        Logger.m26788d(f38960J, "cannot set interstitial info activity details, activity is null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public List<C5629p> m25531a(String str, C5628o c5628o) {
        ArrayList arrayList = new ArrayList();
        List<C5629p> list = this.f38966O.get(str);
        Object[] objArr = new Object[4];
        objArr[0] = "pending ci check, number of pending CIs: ";
        objArr[1] = Integer.valueOf(list != null ? list.size() : 0);
        objArr[2] = ", isOnUiThread = ";
        objArr[3] = Boolean.valueOf(C5672n.m26997c());
        Logger.printFullVerboseLog(f38960J, objArr);
        Logger.m26788d(f38960J, "pending ci check, pending object addresses are: ", m25691a(list));
        if (list != null) {
            synchronized (list) {
                Iterator<C5629p> it = list.iterator();
                while (it.hasNext()) {
                    C5629p next = it.next();
                    Logger.m26788d(f38960J, "pending ci check, matching method: ", next.f40531b, ", ci: ", next.f40530a.m26346aa());
                    if (m25555a(next.f40530a, c5628o) && next.f40530a != null) {
                        c5628o.m25738d("pcim|ts=" + System.currentTimeMillis() + "|ls=" + list.size() + ";" + next.f40531b + "|o=" + next.f40530a.m26355aj() + ";" + next.f40530a.m26356ak());
                        it.remove();
                        Logger.m26788d(f38960J, "pending ci check, creative info is the pending creative info: ", next);
                        arrayList.add(next);
                    }
                }
            }
            AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(str);
            if (m25939j != null && m25939j.mo25805b() == AdNetworkDiscovery.WebViewResourceMatchingMethod.DIRECT_CREATIVE_INFO) {
                list.clear();
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private boolean m25555a(CreativeInfo creativeInfo, C5628o c5628o) {
        if (creativeInfo == null || c5628o == null) {
            return false;
        }
        Logger.m26788d(f38960J, "verify matching - current activity interstitial: ", c5628o, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        if (c5628o.f39146L != null && !TextUtils.isEmpty(creativeInfo.m26398n()) && !c5628o.f39146L.equals(creativeInfo.m26398n())) {
            Logger.m26788d(f38960J, "verify matching - incompatible event ID, ci: ", creativeInfo.m26398n(), ", info: ", c5628o.f39146L);
            if (!CreativeInfoManager.m25904a(c5628o.f39167v, AdNetworkConfiguration.SHOULD_ALLOW_CI_MATCHING_WITH_INCOMPATIBLE_EVENT_IDS, false)) {
                return false;
            }
            creativeInfo.m26413u("cim-iei=true");
        }
        String m26318Q = TextUtils.isEmpty(creativeInfo.m26319R()) ? creativeInfo.m26318Q() : creativeInfo.m26319R();
        AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(m26318Q);
        if (m25939j != null) {
            if (m25939j.mo25805b() == AdNetworkDiscovery.WebViewResourceMatchingMethod.DIRECT_CREATIVE_INFO) {
                if (c5628o.m25756r() != null) {
                    String string = c5628o.m25756r().getString(BrandSafetyEvent.f40643k);
                    String string2 = c5628o.m25756r().getString("ad_format");
                    if (creativeInfo.m26303F() == null || (string != null && string.equals(creativeInfo.m26303F()))) {
                        Logger.m26787d(f38960J, Logger.FeatureTag.CI_MATCHING, "verify matching DIRECT_CREATIVE_INFO, CI placement: ", creativeInfo.m26303F(), ", CI format: ", creativeInfo.m26309I());
                        return true;
                    }
                    Logger.m26787d(f38960J, Logger.FeatureTag.CI_MATCHING, "verify matching DIRECT_CREATIVE_INFO, verification failed for CI placement: ", creativeInfo.m26303F(), ", CI format: ", creativeInfo.m26309I());
                    c5628o.m25738d("verifyMatchingFailed|placement=(" + string + "," + creativeInfo.m26303F() + ")|format=(" + string2 + "," + creativeInfo.m26303F() + ")");
                    return false;
                }
            } else {
                return m25558a(creativeInfo.m26355aj(), creativeInfo.m26356ak(), c5628o);
            }
        }
        Logger.m26788d(f38960J, "verify matching, no InterstitialInfo or no discovery for ", m26318Q);
        return false;
    }

    /* renamed from: a */
    private boolean m25558a(String str, String str2, C5628o c5628o) {
        if (c5628o == null) {
            return false;
        }
        Logger.m26788d(f38960J, "verify matching object started, event ID: ", c5628o.f39146L, ", object address: ", str2, ", webview address: ", c5628o.f39145K, ", object type: ", str, ", currentActivityInterstitial = ", c5628o, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        boolean m25904a = CreativeInfoManager.m25904a(c5628o.f39167v, AdNetworkConfiguration.SDK_INTERSTITIALS_RUN_ON_APP_ACTIVITY, false);
        if (str2 == null || MediaPlayer.class.getCanonicalName().equals(str) || m25904a) {
            Logger.m26787d(f38960J, Logger.FeatureTag.CI_MATCHING, "verify matching object skipped, event ID: ", c5628o.f39146L, ", object address: ", str2, ", object type: ", str, ", sdkInterstitialsRunOnAppActivity: ", Boolean.valueOf(m25904a));
            return true;
        }
        if (c5628o.m25762x() != null && c5628o.m25762x().contains(str2)) {
            Logger.m26787d(f38960J, Logger.FeatureTag.CI_MATCHING, "verify matching object done, event ID: ", c5628o.f39146L, ", object address: ", str2, ", views hierarchy: ", c5628o.m25762x());
            return true;
        }
        Logger.m26787d(f38960J, Logger.FeatureTag.CI_MATCHING, "verify matching object failed, event ID: ", c5628o.f39146L, ", object address: ", str2, ", views hierarchy: ", c5628o.m25762x());
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: a */
    public void mo25314a(final String str) {
        if (C5672n.m26997c()) {
            this.f39103E.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.InterstitialFinder.3
                @Override // java.lang.Runnable
                public void run() {
                    InterstitialFinder.this.m25584u(str);
                }
            });
        } else {
            m25584u(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public void m25584u(String str) {
        Logger.m26788d(f38960J, "stop timers - canceling timer for interstitials, eventId = ", str, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        C5628o m25623d = this.f38965I.m25623d(str);
        if (m25623d != null) {
            if (m25623d.m25757s() == 0) {
                m25623d.f40509ac = null;
            }
            if (m25623d.f40518al != null) {
                Logger.m26788d(f38960J, "stop timers - calling timer cancel");
                if (!m25623d.f40518al.cancel(true)) {
                    Logger.m26788d(f38960J, "stop timers - failed to call timer cancel");
                }
            }
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: a */
    public List<CreativeInfo> mo25305a(String str, String str2) {
        List<CreativeInfo> list = null;
        for (C5628o c5628o : this.f38965I.values()) {
            if (c5628o != null && !c5628o.f39154U) {
                boolean z = false;
                boolean z2 = c5628o.f39145K != null && c5628o.f39145K.equals(str2);
                if (c5628o.f39158m != null && c5628o.f39158m.contains(str2)) {
                    z = true;
                }
                if (z2 || z) {
                    list = c5628o.m25750l();
                }
            }
        }
        return list;
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: b */
    public List<CreativeInfo> mo25322b(String str) {
        List<CreativeInfo> list = null;
        for (C5628o c5628o : this.f38965I.values()) {
            if (c5628o != null && !c5628o.f39154U && c5628o.m25735c().equals(str)) {
                list = c5628o.m25750l();
                Logger.m26788d(f38960J, "get CreativeInfo By Sdk Package Name returned ", list);
            }
        }
        return list;
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: b */
    public List<CreativeInfo> mo25323b(String str, String str2) {
        ArrayList arrayList;
        List<CreativeInfo> k;
        synchronized (this.f38965I) {
            for (C5628o c5628o : this.f38965I.values()) {
                if (c5628o != null && (k = c5628o.m25749k()) != null && !k.isEmpty() && k.get(0) != null && k.get(0).m26313L() != null && k.get(0).m26313L().equals(str2)) {
                    return k;
                }
            }
            List<C5629p> list = this.f38966O.get(str);
            if (list != null) {
                synchronized (list) {
                    arrayList = new ArrayList();
                    for (C5629p c5629p : list) {
                        if (c5629p.f40530a != null && c5629p.f40530a.m26313L() != null && c5629p.f40530a.m26313L().equals(str2)) {
                            arrayList.add(c5629p.f40530a);
                        }
                    }
                }
                return arrayList;
            }
            return new ArrayList();
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.AbstractC5572b, com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: c */
    public C5573c mo25328c(String str) {
        synchronized (this.f38965I) {
            for (C5628o c5628o : this.f38965I.values()) {
                if (c5628o != null && c5628o.f39158m != null && c5628o.f39158m.contains(str)) {
                    return c5628o;
                }
            }
            return null;
        }
    }

    /* renamed from: e */
    public void m25598e(final Activity activity) {
        if (C5672n.m26997c()) {
            this.f39103E.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.InterstitialFinder.4
                @Override // java.lang.Runnable
                public void run() {
                    InterstitialFinder.this.m25580g(activity);
                }
            });
        } else {
            m25580g(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m25580g(Activity activity) {
        try {
            Logger.m26788d(f38960J, "interstitial finder stop, activity = ", activity.toString(), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
            C5628o m25619b = this.f38965I.m25619b(activity.toString());
            if (m25619b != null) {
                if (m25619b.f40510ad == null || activity.toString().equals(m25619b.f40510ad)) {
                    Logger.m26788d(f38960J, "Stopping interstitial finder for activity ", m25619b.f40510ad);
                    mo25314a(m25619b.f39146L);
                    Logger.m26788d(f38960J, "interstitial finder, viewing time (ms) = ", Long.valueOf(m25619b.f40507aa));
                }
            }
        } catch (Throwable th) {
            Logger.m26790e(f38960J, th.getMessage(), th);
            new CrashReporter().caughtException(th);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: e */
    public void mo25332e(final String str) {
        if (C5672n.m26997c()) {
            this.f39103E.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.InterstitialFinder.5
                @Override // java.lang.Runnable
                public void run() {
                    InterstitialFinder.this.m25585v(str);
                }
            });
        } else {
            m25585v(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public void m25585v(String str) {
        if (str != null) {
            synchronized (this.f38967P) {
                Logger.m26788d(f38960J, "Activity destroyed activity class: ", str, ", activities: ", this.f38967P.toString(), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                this.f38967P.remove((Object) str);
            }
            String sdkPackageByClass = SdksMapping.getSdkPackageByClass(str);
            C5628o m25619b = this.f38965I.m25619b(str);
            if (m25619b != null) {
                if (sdkPackageByClass != null && m25619b.f39167v != null && !sdkPackageByClass.equals(m25619b.f39167v)) {
                    Logger.m26788d(f38960J, "Activity destroyed, activity SDK does not fit the WILL_DISPLAY msg: ", sdkPackageByClass);
                } else if (m25619b.f40510ad != null && !m25619b.f40510ad.equals(str)) {
                    Logger.m26788d(f38960J, "Activity destroyed, activity address (", str, " ) does not match the address of the ad's activity (", m25619b.f40510ad, ")");
                } else {
                    m25619b.m25726a(C5626m.f40433C, new C5626m.a[0]);
                    m25588a(m25619b, str);
                }
            }
        }
    }

    /* renamed from: a */
    public void m25591a(String str, Bundle bundle) {
        C5628o c5628o;
        if (this.f38965I.containsKey(str) && (c5628o = this.f38965I.get(str)) != null) {
            if (bundle.getString("revenue_event") != null) {
                c5628o.f39150P = bundle.getString("revenue_event");
            } else {
                c5628o.f39150P = "unknown";
            }
            m25573c(c5628o, "handleRevenueEvent");
            Logger.m26788d(f38960J, "Revenue event set to ", bundle.getString("revenue_event"), " for eventId: ", str);
            return;
        }
        Logger.m26788d(f38960J, "Revenue event - no interstitial info found for event ", str, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
    }

    /* renamed from: a */
    public void m25588a(final C5628o c5628o, final String str) {
        Object[] objArr = new Object[6];
        objArr[0] = "Ad hidden started, activityClass=";
        objArr[1] = str == null ? "null" : str;
        objArr[2] = ", interstitial infos=";
        objArr[3] = this.f38965I.toString();
        objArr[4] = ", isOnUiThread = ";
        objArr[5] = Boolean.valueOf(C5672n.m26997c());
        Logger.m26788d(f38960J, objArr);
        if (c5628o != null) {
            if (m25583t(str)) {
                Logger.m26788d(f38960J, "Ad hidden ", c5628o.m25735c(), " activity ", str, " unloaded but this is not the end of impression. not calling cleanAndReport");
                return;
            }
            m25573c(c5628o, "onAdHidden");
            c5628o.f39154U = true;
            this.f39103E.schedule(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.InterstitialFinder.6
                @Override // java.lang.Runnable
                public void run() {
                    InterstitialFinder.this.m25567b(c5628o, str);
                }
            }, 3L, TimeUnit.SECONDS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m25567b(C5628o c5628o, String str) {
        String str2;
        if (c5628o == null) {
            Logger.m26788d(f38960J, "clean and report - current interstitial info is NULL, SKIPPING");
            return;
        }
        if (c5628o.m26537H()) {
            Logger.m26788d(f38960J, "clean and report - already run, SKIPPING");
            return;
        }
        c5628o.m26544g(true);
        try {
            try {
                int i = 6;
                char c = 5;
                Logger.m26788d(f38960J, "clean and report started, activity class=", str, ", eventId = ", c5628o.f39146L, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                if (str == null) {
                    str2 = c5628o.f40510ad;
                    Logger.m26788d(f38960J, "clean and report - activity class set to (curr intractname) ", c5628o.f40510ad);
                } else {
                    str2 = str;
                }
                String sdkPackageByClass = SdksMapping.getSdkPackageByClass(str2);
                for (C5625l c5625l : c5628o.m25745g()) {
                    if (c5625l.m26523j() != null) {
                        Object[] objArr = new Object[i];
                        objArr[0] = "clean and report - activity SDK = ";
                        objArr[1] = sdkPackageByClass;
                        objArr[2] = ", CI SDK = ";
                        objArr[3] = c5625l.m26523j().m26318Q();
                        objArr[4] = ", interstitial activity name=";
                        objArr[5] = c5628o.f40510ad;
                        Logger.m26788d(f38960J, objArr);
                        Logger.m26788d(f38960J, "clean and report - currentMaxPackageName = ", c5628o.f39167v, ", activitySdk = ", sdkPackageByClass);
                        if (c5628o.f39167v != null && !c5628o.f39167v.equals(sdkPackageByClass) && !c5628o.f39167v.equals(c5625l.m26523j().m26318Q()) && !c5628o.f40517ak) {
                            Logger.m26788d(f38960J, "clean and report - skip reporting as no related WILL_DISPLAY message received, current Max package name: ", c5628o.f39167v, ", activity SDK: ", sdkPackageByClass, ", CI SDK: ", c5625l.m26523j().m26318Q());
                            c5625l.m26507a((CreativeInfo) null);
                        }
                    }
                    if (c5625l.f40408c != null && c5625l.f40408c.f40396b != null) {
                        c5625l.f40409d = c5625l.f40408c.f40396b;
                    } else if (c5628o.m25730b() != null) {
                        c5625l.f40409d = c5628o.m25730b();
                    }
                    Logger.m26788d(f38960J, "clean and report - last impression screenshot filename set to ", c5625l.f40409d);
                    i = 6;
                }
                C5614g.m26233a(m25576e(c5628o));
                if ((c5628o.f39136B == null || !c5628o.f39136B.equals(BrandSafetyUtils.m25368a(str2, true))) && !CreativeInfoManager.m25904a(c5628o.m25735c(), AdNetworkConfiguration.SDK_INTERSTITIALS_RUN_ON_APP_ACTIVITY, false)) {
                    Logger.m26788d(f38960J, "clean and report - DID NOT enter unload logic, current interstitial info=", c5628o);
                } else {
                    for (C5625l c5625l2 : c5628o.m25745g()) {
                        if (c5625l2 != null) {
                            if (c5625l2.f40408c != null && c5625l2.f40408c.f40396b != null && c5628o.m25730b() != null) {
                                if (this.f39101C.size() < SafeDK.getInstance().m25098J()) {
                                    Object[] objArr2 = new Object[8];
                                    objArr2[0] = "clean and report - image files: ";
                                    objArr2[1] = c5625l2.f40408c.f40396b;
                                    objArr2[2] = ", ";
                                    objArr2[3] = c5628o.f39165t;
                                    objArr2[4] = ", impression ID: ";
                                    objArr2[c] = c5625l2.f40407a;
                                    objArr2[6] = ", count = ";
                                    objArr2[7] = Integer.valueOf(this.f39101C.size());
                                    Logger.m26788d(f38960J, objArr2);
                                    m25694a(c5628o, c5625l2);
                                } else if (!m25703c(c5628o.f39164s, c5625l2.f40407a)) {
                                    BrandSafetyUtils.m25414d(c5628o.f39165t);
                                    c5628o.f40509ac = null;
                                    c5628o.f39165t = null;
                                    Logger.m26788d(f38960J, "clean and report - hash value: ", c5625l2.f40408c.f40395a, " orientation: ", c5625l2.f40408c.f40400f);
                                    if (c5625l2.f40408c.f40395a == null && !c5628o.f40512af) {
                                        Logger.m26788d(f38960J, "clean and report - assigning last captured hash to interstitial: ", c5628o.f40509ac);
                                        c5625l2.f40408c.f40395a = c5628o.f40509ac;
                                        c5625l2.f40408c.f40400f = c5628o.f39166u;
                                    }
                                    this.f38969R = c5625l2.f40408c.f40395a;
                                }
                                Logger.m26788d(f38960J, "clean and report - hash value: ", c5625l2.f40408c.f40395a, " orientation: ", c5625l2.f40408c.f40400f);
                                if (c5625l2.f40408c.f40395a == null) {
                                    Logger.m26788d(f38960J, "clean and report - assigning last captured hash to interstitial: ", c5628o.f40509ac);
                                    c5625l2.f40408c.f40395a = c5628o.f40509ac;
                                    c5625l2.f40408c.f40400f = c5628o.f39166u;
                                }
                                this.f38969R = c5625l2.f40408c.f40395a;
                            }
                            if (!c5625l2.m26518e().isEmpty()) {
                                for (String str3 : c5625l2.m26518e()) {
                                    Logger.m26788d(f38960J, "clean and report - attach resources to CI for webview/adId: ", str3);
                                    C5614g.m26229a(c5628o.m25735c(), str3, c5625l2);
                                    if (CreativeInfoManager.m25904a(c5628o.m25735c(), AdNetworkConfiguration.SHOULD_USE_RESOURCES_COLLECTION_SCRIPT_FULLSCREEN, true)) {
                                        try {
                                            if (c5625l2.f40428w > 0) {
                                                c5628o.m25738d("aiw" + c5625l2.f40428w);
                                            }
                                        } catch (Exception e) {
                                            Logger.m26790e(f38960J, "caught exception: ", e);
                                        }
                                    }
                                }
                                C5614g.m26240b(c5625l2.m26518e());
                            }
                            c = 5;
                        }
                    }
                    c5628o.f40513ag = SystemClock.elapsedRealtime();
                    c5628o.f40507aa += c5628o.f40513ag - c5628o.f40511ae;
                    Logger.m26788d(f38960J, "clean and report - Viewing time (ms) = ", Long.valueOf(c5628o.f40507aa));
                    if (CreativeInfoManager.m25939j(c5628o.f39167v) == null) {
                        mo25314a(c5628o.f39146L);
                        m25586w(c5628o.f39146L);
                        return;
                    }
                    Logger.m26788d(f38960J, "clean and report - number of CIs to report: ", Integer.valueOf(c5628o.m25749k().size()));
                    m25573c(c5628o, "onAdHiddenTask");
                    for (C5625l c5625l3 : c5628o.m25745g()) {
                        if (c5625l3 != null && c5625l3.m26523j() != null && c5625l3.m26523j().m26325X() != null) {
                            Logger.m26788d(f38960J, "clean and report - resetting CI matching method for ci ", c5625l3.m26523j());
                            c5625l3.m26523j().m26322U();
                        }
                    }
                }
                if (str2 != null) {
                    Logger.m26788d(f38960J, "clean and report - removing from activities : ", str2);
                    synchronized (this.f38967P) {
                        this.f38967P.remove((Object) str2);
                    }
                }
                m25683b((C5573c) c5628o);
            } catch (Throwable th) {
                Logger.m26790e(f38960J, "Exception in clean and report : ", th.getMessage(), th);
            }
            mo25314a(c5628o.f39146L);
            m25586w(c5628o.f39146L);
        } catch (Throwable th2) {
            mo25314a(c5628o.f39146L);
            m25586w(c5628o.f39146L);
            throw th2;
        }
    }

    /* renamed from: w */
    private void m25586w(String str) {
        Logger.m26788d(f38960J, "clearing AppLovin bundle, eventId = ", str);
        this.f38968Q = this.f38965I.size() != 0;
        Logger.m26788d(f38960J, "clear variables, maxAdIsActive set to ", Boolean.valueOf(this.f38968Q));
        if (str != null) {
            synchronized (this.f38965I) {
                this.f38965I.remove(str);
            }
            Logger.m26788d(f38960J, "clear variables, removing ", str, " from currentInterstitialInfos");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m25573c(C5628o c5628o, String str) {
        String str2;
        ArrayList arrayList;
        InterstitialFinder interstitialFinder;
        String str3;
        Iterator it;
        ArrayList arrayList2;
        CreativeInfo creativeInfo;
        if (c5628o == null || !c5628o.f40506Z) {
            Logger.m26788d(f38960J, "reporting event - info is not interstitial, don't report info");
            return;
        }
        int i = 6;
        char c = 5;
        Logger.printFullVerboseLog(f38960J, "reporting event started, root=", str, ", info event id =", c5628o.f39146L, " , isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        boolean z = !c5628o.f39139E;
        boolean z2 = !c5628o.f39140F && c5628o.m25740d();
        CreativeInfo creativeInfo2 = null;
        if (c5628o.f39135A != null && c5628o.f39135A.containsKey("id")) {
            String string = c5628o.f39135A.getString("id");
            Logger.m26788d(f38960J, "reporting event - event ID: ", string);
            str2 = string;
        } else {
            Logger.m26788d(f38960J, "reporting event - no event ID");
            str2 = null;
        }
        ArrayList arrayList3 = new ArrayList();
        if (c5628o.m25749k().isEmpty()) {
            arrayList3.add(m25528a(c5628o, c5628o.m25747i(), z2, str2, (String) null));
            arrayList = arrayList3;
        } else {
            Logger.m26788d(f38960J, "reporting event - number of CIs: ", Integer.valueOf(c5628o.m25749k().size()));
            Iterator it2 = new ArrayList(c5628o.m25745g()).iterator();
            while (it2.hasNext()) {
                C5625l c5625l = (C5625l) it2.next();
                if (c5625l.m26523j() != null && !c5628o.m25735c().equals(c5625l.m26523j().m26318Q())) {
                    Object[] objArr = new Object[i];
                    objArr[0] = "reporting event without CI - sdk: ";
                    objArr[1] = c5628o.m25735c();
                    objArr[2] = ", CI sdk: ";
                    objArr[3] = c5625l.m26523j().m26318Q();
                    objArr[4] = ", CI actual sdk: ";
                    objArr[c] = c5625l.m26523j().m26319R();
                    Logger.m26788d(f38960J, objArr);
                    c5625l.m26507a(creativeInfo2);
                }
                Logger.m26788d(f38960J, "reporting event (Check) root = ", str, ", debug info = ", c5628o.m25714B());
                List asList = Arrays.asList(C5666h.f41170i, C5666h.f41163b, "com.unity3d.ads");
                if (!TextUtils.isEmpty(c5628o.m25714B()) && str.equals("onAdHidden") && c5625l.m26523j() != null && asList.contains(c5625l.m26523j().m26318Q()) && c5628o.f39135A != null && c5628o.f39135A.containsKey("ad_format") && c5628o.f39135A.getString("ad_format") != null && c5628o.f39135A.getString("ad_format").equals(BrandSafetyUtils.f38778l)) {
                    c5625l.m26523j().m26413u(c5628o.m25714B());
                    String maxEvents = C5630q.m26545a().m26551c().toString();
                    Logger.printFullVerboseLog(f38960J, "reporting event Invalid AppOpen impression detected ciDebugInfo = ", c5628o.m25714B(), " , lastMaxEvents = ", maxEvents);
                    c5625l.m26523j().m26413u(maxEvents);
                }
                if (c5625l.f40408c != null) {
                    Logger.m26788d(f38960J, "reporting event - image uniformity: ", Float.valueOf(c5625l.f40408c.m26504a(1000)));
                    if (c5625l.f40408c.f40395a != null && !c5628o.f40512af) {
                        str3 = c5625l.f40408c.f40395a + "_" + c5625l.f40407a;
                    } else {
                        str3 = null;
                    }
                    interstitialFinder = this;
                    interstitialFinder.m25574d(c5628o, str3);
                } else {
                    interstitialFinder = this;
                    str3 = null;
                }
                if (c5628o.m25744f() && CreativeInfoManager.m25904a(c5628o.m25735c(), AdNetworkConfiguration.ALLOW_FULL_SCREEN_MULTI_CLICK_URL_UPDATES, false)) {
                    it = it2;
                    arrayList2 = arrayList3;
                    creativeInfo = null;
                    arrayList2.add(interstitialFinder.m25528a(c5628o, c5625l, c5625l.m26511a(), str2, str3));
                } else {
                    it = it2;
                    arrayList2 = arrayList3;
                    creativeInfo = null;
                    arrayList2.add(interstitialFinder.m25528a(c5628o, c5625l, z2, str2, str3));
                }
                arrayList3 = arrayList2;
                creativeInfo2 = creativeInfo;
                it2 = it;
                i = 6;
                c = 5;
            }
            arrayList = arrayList3;
        }
        Logger.m26788d(f38960J, "reporting event ", str2, ", viewingTime = ", Long.valueOf(c5628o.f40507aa));
        if (StatsCollector.m25206c() != null) {
            StatsCollector.m25206c().m25216a(arrayList);
        } else {
            Logger.m26796w(f38960J, "reporting event - stats collector instance is null, cannot report brand safety event");
        }
        if (z) {
            c5628o.m25736c(true);
        }
        if (z2) {
            c5628o.m25739d(true);
        }
    }

    /* renamed from: a */
    private BrandSafetyEvent m25528a(C5628o c5628o, C5625l c5625l, boolean z, String str, String str2) {
        Bundle bundle;
        long j;
        C5626m b = m25681b(c5628o, c5625l);
        String c = c5628o.m25735c();
        int i = c5628o.f39171z;
        String e = c5628o.m25740d() ? c5628o.m25741e() : null;
        CreativeInfo m26523j = c5625l.m26523j();
        long a = c5628o.m25720a();
        String str3 = c5628o.f39137C;
        String str4 = c5625l.f40407a != null ? c5625l.f40407a : "";
        String str5 = c5628o.f39138D;
        long j2 = c5628o.f40507aa;
        boolean z2 = c5628o.f40507aa > 0;
        Bundle bundle2 = c5628o.f39135A;
        BrandSafetyUtils.ScreenShotOrientation screenShotOrientation = c5625l.f40408c != null ? c5625l.f40408c.f40400f : null;
        boolean z3 = c5625l.f40408c != null ? c5625l.f40408c.f40401g : false;
        if (c5625l.f40408c != null) {
            bundle = bundle2;
            j = c5625l.f40408c.f40397c;
        } else {
            bundle = bundle2;
            j = 0;
        }
        return new BrandSafetyEvent(c, i, str2, z, e, m26523j, a, str3, str4, str5, j2, z2, bundle, screenShotOrientation, z3, j, c5625l.f40408c != null ? c5625l.f40408c.m26504a(1000) : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, c5628o.f39170y, c5628o.f39153T, SafeDK.getInstance().m25133e(), str, c5628o.f39147M, c5628o.f39148N, c5628o.f39150P, c5628o.f39151Q, b.toString(), c5625l.f40410e, c5625l.f40411f, c5625l.f40412g, c5625l.f40418m, c5625l.f40419n, c5625l.f40420o, c5625l.f40421p, c5625l.f40422q, c5625l.f40429x, c5625l.f40423r);
    }

    /* renamed from: d */
    private void m25574d(C5628o c5628o, String str) {
        Logger.m26788d(f38960J, "add CI debug info started, hashValue ", str, ", info=", c5628o.toString(), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        for (C5625l c5625l : c5628o.m25745g()) {
            if (c5625l.m26523j() != null && c5625l.f40408c != null && str != null && c5625l.f40408c.f40395a != null && c5625l.f40408c.f40400f != null && c5628o.m25752n() != null) {
                String m25364a = BrandSafetyUtils.m25364a(BrandSafetyUtils.AdType.INTERSTITIAL, c5625l.f40408c.f40395a, c5628o.m25735c(), c5628o.m25752n(), c5625l.f40408c.f40400f);
                if (new File(m25364a).exists()) {
                    if (c5625l.m26523j().m26324W() == null || !c5625l.m26523j().m26324W().contains("screenshot_datetime")) {
                        long currentTimeMillis = System.currentTimeMillis();
                        c5625l.m26523j().m26413u("screenshot_datetime=" + currentTimeMillis);
                        Logger.m26788d(f38960J, "add CI debug info: ", Long.valueOf(currentTimeMillis));
                    } else {
                        Logger.m26788d(f38960J, "add CI debug info - stats repo is null or already contains this event");
                    }
                } else {
                    Logger.m26788d(f38960J, "add CI debug info - screenshot file path doesn't exist: ", m25364a);
                }
            } else {
                Logger.m26788d(f38960J, "add CI debug info - no creative info or hash is null");
            }
        }
    }

    /* renamed from: a */
    public void m25587a(C5628o c5628o) {
        if (c5628o == null || C5663e.m26854a((C5573c) c5628o)) {
            Logger.m26787d(f38960J, Logger.FeatureTag.MEMORY_LOAD, "don't take screenshot, ad info: ", c5628o, ", low memory");
            return;
        }
        Logger.m26788d(f38960J, "take screenshot - currentActivityInterstitial = ", c5628o, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        if (c5628o.f40523aq == null || c5628o.f40523aq.get() == null) {
            Logger.m26788d(f38960J, "take screenshot - activity instance is null");
            return;
        }
        Activity activity = c5628o.f40523aq.get();
        if (c5628o.m26539J()) {
            Logger.m26788d(f38960J, "take screenshot - sdk Interstitials Run On App Activity = ", Boolean.valueOf(c5628o.f40517ak));
            if (c5628o.f40523aq != null && c5628o.f40523aq.get() != null && !BrandSafetyUtils.m25415d(activity.getClass()) && !c5628o.f40517ak) {
                Logger.m26787d(f38960J, Logger.FeatureTag.AD_CAPTURE, "take screenshot - The activity is not supported : ", activity.getClass());
                return;
            }
            String str = c5628o.f39167v;
            Activity m27029a = C5673o.m27029a(c5628o);
            Logger.m26788d(f38960J, "take screenshot - activity = ", m27029a);
            AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(c5628o.f39167v);
            try {
                Logger.m26788d(f38960J, "take screenshot - Run on UI thread in ", c5628o.f40510ad);
                View m26540K = c5628o.m26540K();
                Logger.m26787d(f38960J, Logger.FeatureTag.AD_CAPTURE, "take screenshot - screenshot view: ", m26540K);
                if (!ScreenshotHelper.m25971a(c5628o)) {
                    Logger.m26787d(f38960J, Logger.FeatureTag.AD_CAPTURE, "take screenshot - cannot take screenshot using PC");
                    int E = c5628o.m25717E();
                    if (E > 0 && (m26540K instanceof ViewGroup)) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new WeakReference(m26540K));
                        m25686c((ViewGroup) m26540K, arrayList);
                        Logger.m26788d(f38960J, "take screenshot (for screenshots) - views hierarchy : ", arrayList);
                        if (E < arrayList.size()) {
                            m26540K = (View) ((WeakReference) arrayList.get(E)).get();
                            Logger.m26788d(f38960J, "take screenshot - get screenshot view, index: ", Integer.valueOf(E), ", view: ", m26540K);
                        } else {
                            c5628o.m25719G();
                            Logger.m26788d(f38960J, "take screenshot - reset screenshot view: ", m26540K);
                        }
                    }
                }
                CreativeInfo j = c5628o.m25748j();
                boolean equals = C5666h.f41169h.equals((j == null || j.m26319R() == null) ? c5628o.m25735c() : j.m26319R());
                if (j != null) {
                    Logger.m26787d(f38960J, Logger.FeatureTag.AD_CAPTURE, "take screenshot - is video ad ? ", Boolean.valueOf(c5628o.m25747i().f40417l), ", is multi ad ? ", Boolean.valueOf(j.m26359an()));
                }
                boolean m25904a = CreativeInfoManager.m25904a(str, AdNetworkConfiguration.DETECT_MULTIPLE_ADS_BY_WEB_VIEW_CHANGE, false);
                if (!SafeDK.getInstance().m25097I() && !equals) {
                    if (!c5628o.m25747i().f40417l && m25939j != null && m25939j.mo25798a((C5573c) c5628o)) {
                        c5628o.m25747i().f40417l = true;
                        Logger.m26787d(f38960J, Logger.FeatureTag.AD_CAPTURE, "don't take screenshot - found a media player");
                    }
                    if (j == null) {
                        Logger.m26787d(f38960J, Logger.FeatureTag.AD_CAPTURE, "don't take screenshot - no creative info yet");
                        return;
                    }
                    if (j.m26359an() && !m25904a) {
                        Logger.m26787d(f38960J, Logger.FeatureTag.AD_CAPTURE, "don't take screenshot - multi ad, sdk: ", str);
                        return;
                    }
                    if (c5628o.m25747i().f40417l) {
                        if (c5628o.m25747i().m26516c()) {
                            if (c5628o.m25747i().f40425t) {
                                Logger.m26787d(f38960J, Logger.FeatureTag.AD_CAPTURE, "take screenshot - ecommerce collage end card is displayed");
                                m25542a(c5628o, m26540K, m27029a);
                                return;
                            } else {
                                Logger.m26787d(f38960J, Logger.FeatureTag.AD_CAPTURE, "take screenshot - ecommerce collage end card is not displayed yet, don't take screenshot");
                                return;
                            }
                        }
                        if (!m25556a(c5628o, m26540K) && !c5628o.m25747i().f40416k) {
                            Logger.m26787d(f38960J, Logger.FeatureTag.AD_CAPTURE, "don't take screenshot - video is currently playing, isNativeVideoPlayerCompleted ? ", Boolean.valueOf(m25556a(c5628o, m26540K)), ", eovEventTriggered ? ", Boolean.valueOf(c5628o.m25747i().f40416k));
                            return;
                        }
                        Logger.m26787d(f38960J, Logger.FeatureTag.AD_CAPTURE, "take screenshot - video finished playing, isNativeVideoPlayerCompleted ? ", Boolean.valueOf(m25556a(c5628o, m26540K)), ", eovEventTriggered ? ", Boolean.valueOf(c5628o.m25747i().f40416k));
                        m25542a(c5628o, m26540K, m27029a);
                        return;
                    }
                    if (c5628o.m25747i().m26517d() && !c5628o.m25747i().f40426u) {
                        Logger.m26787d(f38960J, Logger.FeatureTag.AD_CAPTURE, "take screenshot - ad has video loading screen being displayed now, don't take screenshot");
                        return;
                    } else {
                        Logger.m26787d(f38960J, Logger.FeatureTag.AD_CAPTURE, "take screenshot - this is not a video ad - take screenshot");
                        m25542a(c5628o, m26540K, m27029a);
                        return;
                    }
                }
                if (SafeDK.getInstance().m25097I()) {
                    Logger.m26787d(f38960J, Logger.FeatureTag.AD_CAPTURE, "take screenshot - SafeDK Config item 'AlwaysTakeScreenshot' is true");
                    m25542a(c5628o, m26540K, m27029a);
                } else if (j == null) {
                    Logger.m26787d(f38960J, Logger.FeatureTag.AD_CAPTURE, "don't take screenshot - Admob SDK but no ci yet");
                } else if (j.m26359an() && !m25904a) {
                    Logger.m26787d(f38960J, Logger.FeatureTag.AD_CAPTURE, "don't take screenshot - multi ad, sdk: ", str);
                } else {
                    Logger.m26787d(f38960J, Logger.FeatureTag.AD_CAPTURE, "take screenshot - Admob SDK");
                    m25542a(c5628o, m26540K, m27029a);
                }
            } catch (Throwable th) {
                Logger.m26789e(f38960J, Logger.FeatureTag.AD_CAPTURE, "Failed while taking screenshot", th);
                new CrashReporter().caughtException(th);
            }
        }
    }

    /* renamed from: a */
    private boolean m25556a(C5628o c5628o, View view) {
        AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(c5628o.m25735c());
        if (m25939j == null || !c5628o.f40503W || !m25939j.mo25812b(view)) {
            return false;
        }
        if (!c5628o.m25747i().f40416k) {
            Logger.m26787d(f38960J, Logger.FeatureTag.AD_CAPTURE, "is native video player completed - native video end, info:", c5628o);
            c5628o.m26543e("native");
        }
        return true;
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: a */
    public boolean mo25318a(C5629p c5629p) {
        Logger.m26788d(f38960J, "set CI details started, matchingInfo = ", c5629p.toString(), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        CreativeInfo creativeInfo = c5629p.f40530a;
        if (creativeInfo == null) {
            return false;
        }
        creativeInfo.m26384g(BrandSafetyUtils.ScreenShotOrientation.PORTRAIT.equals(BrandSafetyUtils.m25405c()));
        C5628o c5628o = null;
        if (creativeInfo.m26398n() != null) {
            c5628o = this.f38965I.m25623d(creativeInfo.m26398n());
            Object[] objArr = new Object[4];
            objArr[0] = "set CI details, attempt to locate interstitial info by eventId ";
            objArr[1] = creativeInfo.m26398n();
            objArr[2] = ", success? ";
            objArr[3] = Boolean.valueOf(c5628o != null);
            Logger.m26788d(f38960J, objArr);
        }
        if (c5628o == null && creativeInfo.m26356ak() != null) {
            c5628o = this.f38965I.m25616a(creativeInfo.m26356ak(), true);
            Object[] objArr2 = new Object[4];
            objArr2[0] = "set CI details, attempt to locate interstitial info by matching object address ";
            objArr2[1] = creativeInfo.m26356ak();
            objArr2[2] = ", success ? ";
            objArr2[3] = Boolean.valueOf(c5628o != null);
            Logger.m26788d(f38960J, objArr2);
        }
        if (c5628o != null) {
            return m25557a(c5629p, c5628o);
        }
        List<C5628o> m25617a = this.f38965I.m25617a(creativeInfo.m26318Q());
        if (m25617a.size() > 0) {
            Logger.m26788d(f38960J, "set CI details, attempt to locate interstitial info, list size: ", Integer.valueOf(m25617a.size()));
            Iterator<C5628o> it = this.f38965I.m25617a(creativeInfo.m26318Q()).iterator();
            while (it.hasNext()) {
                if (m25557a(c5629p, it.next())) {
                    List<C5629p> list = this.f38966O.get(creativeInfo.m26318Q());
                    if (list != null) {
                        synchronized (this.f38966O) {
                            list.remove(c5629p);
                        }
                    }
                    return true;
                }
            }
        } else {
            Logger.m26788d(f38960J, "set CI details, failed to locate interstitial info");
            m25547a(c5629p, creativeInfo.m26318Q());
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m25557a(C5629p c5629p, C5628o c5628o) {
        if (c5628o == null) {
            return false;
        }
        CreativeInfo creativeInfo = c5629p.f40530a;
        Logger.m26787d(f38960J, Logger.FeatureTag.CI_MATCHING, "set CI details - ad info sdk: ", c5628o.m25735c(), ", CI sdk: ", creativeInfo.m26318Q(), " ad info webview address: ", c5628o.f39145K, ", ci matching object address: ", creativeInfo.m26356ak());
        if (c5628o.f39167v != null && (c5628o.f39167v.equals(creativeInfo.m26318Q()) || c5628o.f39167v.equals(creativeInfo.m26319R()))) {
            if (c5628o.f39154U) {
                Logger.m26788d(f38960J, "set CI details - ad is already finished, cannot set creative info");
                return false;
            }
            Logger.m26788d(f38960J, "set CI details - currentMaxPackageName: ", c5628o.f39167v);
            if (m25555a(creativeInfo, c5628o)) {
                Logger.m26788d(f38960J, "set CI details - setting as current CI for SDK: ", creativeInfo.m26318Q());
                if (c5628o.f39135A != null) {
                    Logger.m26788d(f38960J, "set CI details - CI ad format: ", creativeInfo.m26309I(), ", max ad type: ", c5628o.f39135A.getString("ad_format"));
                    BrandSafetyEvent.AdFormatType m25359a = BrandSafetyUtils.m25359a(c5628o.f39135A);
                    if ((creativeInfo.m26309I() == null || !creativeInfo.m26309I().equals(m25359a.name())) && m25359a != null) {
                        Logger.m26788d(f38960J, "set CI details - updating ad format value to ", m25359a);
                        creativeInfo.m26332a(m25359a);
                        c5628o.m25738d("ad_type_upd(sCrInfoDtls):" + m25359a);
                    }
                }
                m25564b(creativeInfo, c5628o);
                if (CreativeInfoManager.m25904a(creativeInfo.m26318Q(), AdNetworkConfiguration.SDK_USES_PLACEMENT_ID_ARRAY, false) && creativeInfo.m26303F() != null && c5628o.m25763y() != null && creativeInfo.m26303F().contains(c5628o.m25763y())) {
                    Logger.m26788d(f38960J, "set CI details - replacing ci placement ", creativeInfo.m26303F(), " with Max placement ", c5628o.m25763y());
                    creativeInfo.m26391j(c5628o.m25763y());
                }
                try {
                    boolean m25904a = CreativeInfoManager.m25904a(c5628o.m25735c(), AdNetworkConfiguration.DETECT_MULTIPLE_ADS_BY_WEB_VIEW_CHANGE, false);
                    Object[] objArr = new Object[10];
                    objArr[0] = "set CI details - Multi ad detectMultipleAdsByWebview =  ";
                    objArr[1] = Boolean.valueOf(m25904a);
                    objArr[2] = ", currentActivityInterstitial.isMultiAd() = ";
                    objArr[3] = Boolean.valueOf(c5628o.m25744f());
                    objArr[4] = ", currentActivityInterstitial.getImpression() != null ?";
                    objArr[5] = Boolean.valueOf(c5628o.m25747i() != null);
                    objArr[6] = ", currentActivityInterstitial.getImpression().getCreativeInfo() != null ? ";
                    objArr[7] = Boolean.valueOf(c5628o.m25747i().m26523j() != null);
                    objArr[8] = ", getImpressionList = ";
                    objArr[9] = c5628o.m25745g();
                    Logger.printFullVerboseLog(f38960J, objArr);
                    if (m25904a && c5628o.m25744f() && c5628o.m25747i() != null && c5628o.m25747i().m26523j() != null) {
                        Logger.m26788d(f38960J, "set CI details - Multi ad, current impression already has a CI. not calling setCreativeInfo.");
                        return false;
                    }
                } catch (Throwable th) {
                    Logger.m26788d(f38960J, "Exception in set CI details - Multi ad : ", th.getMessage(), th);
                }
                return m25570b(c5629p, c5628o);
            }
        }
        m25547a(c5629p, creativeInfo.m26318Q());
        creativeInfo.m26413u("apci|ts=" + System.currentTimeMillis() + ";" + c5629p.f40531b + "|o=" + c5629p.f40530a.m26355aj() + ";" + c5629p.f40530a.m26356ak());
        m25564b(creativeInfo, c5628o);
        return false;
    }

    /* renamed from: b */
    private void m25564b(CreativeInfo creativeInfo, C5628o c5628o) {
        if (c5628o != null) {
            synchronized (c5628o.f40528av) {
                if (c5628o.f40518al == null || c5628o.f40518al.isCancelled()) {
                    Logger.m26788d(f38960J, "start late scanning - task future is: ", c5628o.f40518al, ", is scanning? ", Boolean.valueOf(c5628o.f40519am), " is ad finished? ", Boolean.valueOf(c5628o.f39154U));
                    if (!c5628o.f40519am) {
                        Logger.m26788d(f38960J, "start late scanning - starting timer for InterstitialInfo with event id: ", c5628o.m25761w());
                        m25579f(c5628o);
                        c5628o.f40507aa = 0L;
                        c5628o.f40518al = this.f39103E.scheduleWithFixedDelay(new RunnableC5565b(c5628o.f39146L, c5628o.f39167v), 500L, 1000L, TimeUnit.MILLISECONDS);
                    } else {
                        Logger.m26788d(f38960J, "start late scanning - avoid recursive call to web view scanning");
                        creativeInfo.m26413u("avoidRecWebScan");
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private void m25547a(C5629p c5629p, String str) {
        if (c5629p != null && c5629p.f40530a != null) {
            List<C5629p> list = this.f38966O.get(str);
            if (list == null) {
                list = new ArrayList<>();
                synchronized (this.f38966O) {
                    this.f38966O.put(str, list);
                }
            } else {
                synchronized (list) {
                    for (C5629p c5629p2 : list) {
                        if (c5629p2.f40530a != null && c5629p2.f40530a.equals(c5629p.f40530a)) {
                            Logger.m26788d(f38960J, "add CI as pending match - already in pending list: ", c5629p);
                            return;
                        }
                    }
                    Logger.m26788d(f38960J, "add CI as pending match - number of pending candidates: ", Integer.valueOf(list.size()));
                }
            }
            if (!CreativeInfoManager.m25904a(str, AdNetworkConfiguration.DO_NOT_ADD_CI_TO_FINDER_PENDING_CI_LIST, false)) {
                Logger.m26787d(f38960J, Logger.FeatureTag.CI_MATCHING, "adding as pending for SDK: ", c5629p.f40530a.m26318Q(), " matching info: ", c5629p);
                synchronized (list) {
                    list.add(c5629p);
                }
                return;
            }
            Logger.m26788d(f38960J, "NOT adding as pending (config based), sdk: ", str, " matching info: ", c5629p);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public boolean m25570b(C5629p c5629p, C5628o c5628o) {
        Logger.printFullVerboseLog(f38960J, Logger.FeatureTag.CI_MATCHING, "set CI started, matching info=", c5629p, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        if (c5629p == null) {
            Logger.m26788d(f38960J, "set CI, matching info is null");
            return false;
        }
        synchronized (this.f38970S) {
            CreativeInfo creativeInfo = c5629p.f40530a;
            AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(creativeInfo.m26318Q());
            if (m25939j != null) {
                Logger.m26788d(f38960J, "set CI, matching info is ", c5629p);
                if (c5628o != null) {
                    if (c5628o.m25748j() != null && !c5628o.m25748j().m26359an()) {
                        m25939j.mo25827d(creativeInfo);
                        Logger.printFullVerboseLog(f38960J, "set CI, already matched! ignore matching attempt CI: ", creativeInfo);
                        return false;
                    }
                    creativeInfo.m26337a(c5629p.f40531b, c5629p.f40532c, c5629p.f40533d);
                    Logger.m26788d(f38960J, "set CI: ", creativeInfo);
                    c5628o.m25721a(creativeInfo);
                    m25540a(creativeInfo);
                    m25939j.mo25852s(creativeInfo.m26313L());
                    if (CreativeInfoManager.m25904a(creativeInfo.m26318Q(), AdNetworkConfiguration.NOTIFY_DISCOVERY_CLASS_ABOUT_FULL_SCREEN_MATCHING, false)) {
                        m25939j.mo25808b(creativeInfo);
                    }
                    if (c5628o.f39145K != null) {
                        C5614g.m26229a(c5628o.m25735c(), c5628o.m25747i().m26512b(), c5628o.m25747i());
                    }
                    if (c5629p.f40531b.startsWith(CreativeInfo.f40179h)) {
                        c5628o.m25759u();
                    }
                    m25702b(c5628o, creativeInfo);
                    m25573c(c5628o, "setCreativeInfo");
                    C5625l i = c5628o.m25747i();
                    if (i != null && i.f40417l) {
                        i.f40416k = false;
                    }
                    if (!c5628o.f40515ai && StatsReporter.m25226b().m25229a(creativeInfo, c5628o)) {
                        c5628o.f40515ai = true;
                    }
                    return true;
                }
            }
            return false;
        }
    }

    /* renamed from: a */
    private void m25540a(CreativeInfo creativeInfo) {
        List<C5629p> list;
        if (creativeInfo != null && (list = this.f38966O.get(creativeInfo.m26318Q())) != null) {
            synchronized (list) {
                Iterator<C5629p> it = list.iterator();
                while (it.hasNext()) {
                    C5629p next = it.next();
                    if (next.f40530a != null && next.f40530a.m26398n() != null && next.f40530a.m26398n().equals(creativeInfo.m26398n())) {
                        Logger.m26788d(f38960J, "remove pending creative info - removing creative info from pending list: ", creativeInfo);
                        it.remove();
                    }
                }
            }
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: a */
    public boolean mo25320a(String str, String str2, String str3, boolean z, String str4) {
        Logger.m26788d(f38960J, "set ad click URL started, sdk: ", str2, ", url: ", str, ", view address: ", str3, ", viewTag: ", str4, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        String mainSdkPackage = SdksMapping.getMainSdkPackage(str2);
        C5628o m25616a = this.f38965I.m25616a(str3, false);
        if (m25616a == null && this.f38965I.m25617a(mainSdkPackage).size() == 1) {
            Logger.m26788d(f38960J, "InterstitialInfo not found by address, trying by SdkPackageName ", mainSdkPackage);
            m25616a = this.f38965I.m25617a(mainSdkPackage).get(0);
        }
        if (m25616a != null && m25616a.m25735c() != null && SdksMapping.isSameSdkByPackages(m25616a.m25735c(), mainSdkPackage)) {
            if (z) {
                m25616a.f40521ao = true;
            }
            Logger.m26788d(f38960J, "set ad click URL - applying clickUrl candidate logic. url: ", str);
            if (!m25616a.m25740d() && ((z || m25616a.f40516aj == null) && !CreativeInfoManager.m25904a(m25616a.m25735c(), AdNetworkConfiguration.ALLOW_FULL_SCREEN_MULTI_CLICK_URL_UPDATES, false))) {
                Logger.m26788d(f38960J, "set ad click URL - current Activity Interstitial is not marked as clicked, setting click URL: ", str);
                m25589a(m25616a, str, str4);
                return true;
            }
            if ((m25616a.f40516aj == null && str != null) || CreativeInfoManager.m25904a(m25616a.m25735c(), AdNetworkConfiguration.ALLOW_FULL_SCREEN_MULTI_CLICK_URL_UPDATES, false)) {
                m25589a(m25616a, str, str4);
            }
            Logger.m26788d(f38960J, "set ad click URL - diag currentClickUrlCandidate: ", m25616a.f40516aj);
            if (m25616a.f40516aj != null && str4 != null) {
                m25616a.f40516aj.f40356d = str4;
                Logger.m26788d(f38960J, "set ad click URL - no click URL yet, setting click url candidate tag : ", str4);
            }
            if (m25616a.m25741e() == null) {
                Logger.m26788d(f38960J, "set ad click URL - no click URL yet, setting clickUrl: ", str);
                m25616a.mo25737c(str);
                return true;
            }
            Logger.m26788d(f38960J, "set ad click URL - click URL already set: ", m25616a.m25741e());
            return false;
        }
        Object[] objArr = new Object[2];
        objArr[0] = "set ad click URL skipped, SDK: ";
        objArr[1] = m25616a != null ? m25616a.m25735c() : "null";
        Logger.m26788d(f38960J, objArr);
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: a */
    public void mo25315a(String str, String str2, String str3) {
        C5628o m25616a = this.f38965I.m25616a(str3, false);
        if (m25616a != null && m25616a.m25740d() && str2 != null && str2.equals(m25616a.m25735c()) && m25616a.f40523aq != null && m25616a.f40523aq.get() != null) {
            String obj = m25616a.f40523aq.get().toString();
            Logger.m26788d(f38960J, "set previous activity click url, click activity: ", obj, ", ad activity: ", m25616a.f40510ad);
            String m25368a = BrandSafetyUtils.m25368a(obj, true);
            if (m25368a != null && !m25368a.equals(m25616a.f39136B)) {
                Logger.m26788d(f38960J, "set previous activity click url - detected URL for click in previous activity (not yet destroyed), url: ", str);
                if (m25616a.mo25737c(str)) {
                    m25573c(m25616a, "setPreviousActivityClickUrl");
                }
            }
        }
    }

    /* renamed from: a */
    private void m25542a(final C5628o c5628o, final View view, final Activity activity) {
        try {
            if (c5628o == null || activity == null) {
                Logger.m26788d(f38960J, "taking screenshot, currentActivityInterstitial or activity are null");
                return;
            }
            CreativeInfo j = c5628o.m25748j();
            if (j != null && j.m26362aq()) {
                Logger.m26787d(f38960J, Logger.FeatureTag.AD_CAPTURE, "taking screenshot, skip website endcard");
                return;
            }
            c5628o.f39170y++;
            Logger.m26788d(f38960J, "taking screenshot on UIThread, view=", view, ", isOnUiThread : ", Boolean.valueOf(C5672n.m26997c()));
            if (ScreenshotHelper.m25971a(c5628o)) {
                Runnable runnable = new Runnable() { // from class: com.safedk.android.analytics.brandsafety.InterstitialFinder.7
                    @Override // java.lang.Runnable
                    public void run() {
                        ScreenshotHelper.m25967a(activity, c5628o, view, SafeDK.getInstance().m25094F());
                    }
                };
                Logger.m26788d(f38960J, "Taking screenshot - network supports copying bitmap using PC");
                C5670l.m26938a(this.f39103E, runnable);
            } else {
                activity.runOnUiThread(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.InterstitialFinder.8
                    @Override // java.lang.Runnable
                    public void run() {
                        Logger.m26788d(InterstitialFinder.f38960J, "taking screenshot - using old method");
                        Bitmap m25962a = ScreenshotHelper.m25962a(view, SafeDK.getInstance().m25093E(), c5628o);
                        if (m25962a == null) {
                            c5628o.m25718F();
                            Logger.m26788d(InterstitialFinder.f38960J, "taking screenshot, black screenshot detected index = ", Integer.valueOf(c5628o.m25717E()));
                        } else {
                            InterstitialFinder.this.mo25306a(m25962a, c5628o);
                        }
                    }
                });
            }
        } catch (Throwable th) {
            Logger.m26790e(f38960J, "taking screenshot taking screenshot exception:", th);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.AbstractC5572b, com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: a */
    public void mo25306a(final Bitmap bitmap, final C5573c c5573c) {
        this.f39103E.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.InterstitialFinder.9
            @Override // java.lang.Runnable
            public void run() {
                InterstitialFinder.this.m25544a((C5628o) c5573c, c5573c.m25735c(), bitmap);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01cc  */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m25544a(com.safedk.android.analytics.brandsafety.C5628o r25, java.lang.String r26, android.graphics.Bitmap r27) {
        /*
            Method dump skipped, instructions count: 1097
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.InterstitialFinder.m25544a(com.safedk.android.analytics.brandsafety.o, java.lang.String, android.graphics.Bitmap):void");
    }

    /* renamed from: a */
    private boolean m25550a(int i, int i2) {
        return i == BrandSafetyUtils.m25348a() && i2 == BrandSafetyUtils.m25390b();
    }

    /* renamed from: a */
    private boolean m25551a(int i, long j) {
        Logger.m26788d(f38960J, "should stop sampling started, maxUniformedPixelsCount=", Integer.valueOf(i), ", fileSize=", Long.valueOf(j), " (bytes), stopSamplingFileSize=", Long.valueOf(SafeDK.getInstance().m25099K()));
        boolean z = BrandSafetyUtils.m25383a(i) && j > SafeDK.getInstance().m25099K();
        Logger.m26788d(f38960J, "should stop sampling returned ", Boolean.valueOf(z));
        return z;
    }

    @Override // com.safedk.android.internal.InterfaceC5648a
    /* renamed from: g */
    public void mo25222g() {
        if (this.f38965I != null) {
            for (C5628o c5628o : this.f38965I.values()) {
                if (c5628o != null && c5628o.f40506Z) {
                    c5628o.m25726a(C5626m.f40490z, new C5626m.a[0]);
                    m25573c(c5628o, "onBackground");
                }
            }
        }
    }

    @Override // com.safedk.android.internal.InterfaceC5648a
    /* renamed from: h */
    public void mo25223h() {
        ArrayList<C5628o> arrayList;
        if (this.f38965I != null) {
            synchronized (this.f38965I) {
                arrayList = new ArrayList(this.f38965I.values());
            }
            for (C5628o c5628o : arrayList) {
                if (c5628o != null) {
                    c5628o.m25726a(C5626m.f40431A, new C5626m.a[0]);
                    m25573c(c5628o, "onForeground");
                    if (!c5628o.m25747i().f40416k) {
                        c5628o.f40508ab = true;
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private void m25549a(List<WeakReference<WebView>> list, C5628o c5628o) {
        Iterator<WeakReference<WebView>> it = list.iterator();
        while (it.hasNext()) {
            WebView webView = it.next().get();
            if (webView != null) {
                String m25365a = BrandSafetyUtils.m25365a((Class) webView.getClass());
                if (!TextUtils.isEmpty(m25365a) && !m25365a.equals(c5628o.m25735c()) && m25365a.equals(C5666h.f41169h)) {
                    Logger.m26788d(f38960J, "identify scar-admob - webView is Admob: ", webView, ", current interstitial info: ", c5628o);
                    c5628o.f39153T = true;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public List<WeakReference<WebView>> m25576e(C5628o c5628o) {
        if (c5628o == null || c5628o.f40523aq == null || c5628o.f40523aq.get() == null || c5628o.f40519am) {
            Logger.m26788d(f38960J, "scan for webViews activity is null, skipping");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Activity activity = c5628o.f40523aq.get();
        if (activity != null && BrandSafetyUtils.m25427i(activity.getClass().getName())) {
            try {
                c5628o.f40519am = true;
                View findViewById = activity.getWindow().getDecorView().findViewById(R.id.content);
                if (findViewById != null) {
                    m25701b((ViewGroup) findViewById, arrayList);
                }
                c5628o.f40519am = false;
            } catch (Throwable th) {
                Logger.m26788d(f38960J, "caught exception: ", th);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public void m25592a(String str, View view, long j) {
        if (CreativeInfoManager.m25904a(str, AdNetworkConfiguration.ALLOW_FULL_SCREEN_MULTI_CLICK_URL_UPDATES, false)) {
            int hashCode = view.hashCode();
            Logger.m26788d(f38960J, "handle Ad Stage Switch Signal started, ", str, ",", view, ", hashCode : ", Integer.valueOf(hashCode));
            C5628o m25607q = m25607q(BrandSafetyUtils.m25366a(view));
            if (m25607q != null) {
                if (!m25607q.f40529aw.containsKey(Integer.valueOf(hashCode)) && m25607q.f40529aw.size() <= m25607q.m25745g().size() + 1) {
                    m25607q.f40529aw.put(Integer.valueOf(hashCode), Long.valueOf(j));
                    Logger.m26788d(f38960J, "handle Ad Stage Switch Signal added to set, ts : ", Long.valueOf(j));
                }
                Logger.m26788d(f38960J, "handle Ad Stage Switch Signal, current stage : ", Integer.valueOf(m25607q.f40529aw.size()), ", keys : ", m25607q.f40529aw);
                if (m25607q.f40529aw.size() >= m25607q.m25745g().size() && !m25607q.m25747i().f40416k) {
                    Logger.m26788d(f38960J, "handle Ad Stage Switch Signal, end card detected, eov ? ", Boolean.valueOf(m25607q.m25747i().f40416k));
                    if (!m25607q.m25747i().f40416k) {
                        m25603m(str);
                        return;
                    }
                    return;
                }
                return;
            }
            Logger.m26788d(f38960J, "handle Ad Stage Switch Signal interstitialInfo not found ");
            return;
        }
        Logger.m26788d(f38960J, "handle Ad Stage Switch Signal, config does not allow this feature for this sdk. skipping.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m25579f(final C5628o c5628o) {
        String str;
        Object[] objArr;
        String str2;
        Object[] objArr2;
        ArrayList arrayList;
        ArrayList arrayList2;
        AdNetworkDiscovery adNetworkDiscovery;
        View view;
        if (c5628o == null || c5628o.f40523aq == null || c5628o.f40523aq.get() == null || c5628o.f40519am) {
            Logger.m26788d(f38960J, "scan for webViews activity is null, skipping");
            return;
        }
        Activity activity = c5628o.f40523aq.get();
        Object[] objArr3 = new Object[6];
        objArr3[0] = "scan for webViews started, activity: ";
        objArr3[1] = activity == null ? "null" : activity.toString();
        objArr3[2] = ", currentActivityInterstitial.resourceMatching: ";
        objArr3[3] = c5628o.f39144J;
        objArr3[4] = ", isOnUiThread = ";
        objArr3[5] = Boolean.valueOf(C5672n.m26997c());
        Logger.m26788d(f38960J, objArr3);
        if (activity != null) {
            try {
                if (BrandSafetyUtils.m25427i(activity.getClass().getName())) {
                    try {
                        c5628o.f40519am = true;
                    } catch (Throwable th) {
                        Logger.m26790e(f38960J, "scan for webViews execution: ", th);
                        str2 = f38960J;
                        objArr2 = new Object[]{"scan for webViews - exit scanning"};
                    }
                    try {
                        View findViewById = activity.getWindow().getDecorView().findViewById(R.id.content);
                        AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(c5628o.m25735c());
                        String c = c5628o.m25735c() != null ? c5628o.m25735c() : "";
                        if (m25939j == null) {
                            Logger.m26788d(f38960J, "scan for webViews - exit scanning");
                            c5628o.f40519am = false;
                            return;
                        }
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        if (findViewById != null) {
                            arrayList4.add(BrandSafetyUtils.m25366a(findViewById));
                            arrayList5.add("h1c1:" + findViewById);
                            arrayList = arrayList4;
                            arrayList2 = arrayList3;
                            adNetworkDiscovery = m25939j;
                            view = findViewById;
                            m25545a(c5628o, c, (ViewGroup) findViewById, arrayList3, arrayList, arrayList5, 1);
                            m25549a(arrayList2, c5628o);
                            Logger.printFullVerboseLog(f38960J, "scan for webViews found views hierarchy : ", arrayList5);
                        } else {
                            arrayList = arrayList4;
                            arrayList2 = arrayList3;
                            adNetworkDiscovery = m25939j;
                            view = findViewById;
                        }
                        if (c5628o.f39144J == AdNetworkDiscovery.WebViewResourceMatchingMethod.WEBVIEW_LOOKUP) {
                            String m26313L = c5628o.m25748j() != null ? c5628o.m25748j().m26313L() : null;
                            ArrayList arrayList6 = arrayList;
                            Iterator<String> it = arrayList6.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                String next = it.next();
                                if (CreativeInfoManager.f39333d.remove(next)) {
                                    Logger.m26788d(f38960J, "scan for webViews - video start received for ", next);
                                    c5628o.m25747i().f40417l = true;
                                    break;
                                }
                            }
                            final WeakReference<WebView> mo25776a = adNetworkDiscovery.mo25776a((List<WeakReference<WebView>>) arrayList2, m26313L);
                            if (mo25776a == null || mo25776a.get() == null) {
                                Logger.m26788d(f38960J, "scan for webViews - WebView not found");
                                if (c5628o.f39158m == null) {
                                    c5628o.m25726a(C5626m.f40476l, new C5626m.a(C5626m.f40442L, "none"));
                                }
                                c5628o.m25727a(arrayList6);
                            } else {
                                c5628o.m25727a(arrayList6);
                                c5628o.m25733b(arrayList2);
                                final String m25366a = BrandSafetyUtils.m25366a((Object) mo25776a.get());
                                if (c5628o.f39145K == null) {
                                    m25678a(m25366a, C5626m.f40476l, new C5626m.a(C5626m.f40442L, m25366a));
                                }
                                SafeDKWebAppInterface.m26662a(m25366a);
                                if (c5628o.f39145K != null && c5628o.f39145K.equals(m25366a)) {
                                    Logger.m26788d(f38960J, "scan for webViews - exit scanning");
                                    c5628o.f40519am = false;
                                    return;
                                }
                                Logger.m26788d(f38960J, "scan for webViews found ", mo25776a.get());
                                if (this.f39104G != null) {
                                    Iterator<InterfaceC5635v> it2 = this.f39104G.iterator();
                                    while (it2.hasNext()) {
                                        it2.next().m26562a(mo25776a);
                                    }
                                }
                                boolean m25904a = CreativeInfoManager.m25904a(c5628o.m25735c(), AdNetworkConfiguration.DETECT_MULTIPLE_ADS_BY_WEB_VIEW_CHANGE, false);
                                Logger.m26788d(f38960J, "scan for webViews, should detect multiple ads by web view change? ", Boolean.valueOf(m25904a));
                                if (m25904a && c5628o.f39145K != null && !c5628o.f39145K.equals(m25366a)) {
                                    m25577e(c5628o, m25366a);
                                }
                                c5628o.f39145K = m25366a;
                                c5628o.m25747i().m26508a(m25366a);
                                Logger.m26788d(f38960J, "scan for webViews address set to ", m25366a);
                                for (C5625l c5625l : c5628o.m25745g()) {
                                    CreativeInfo m26523j = c5625l.m26523j();
                                    if (m26523j != null) {
                                        Logger.m26788d(f38960J, "scan for webViews - current ci is: ", m26523j.m26346aa());
                                    }
                                    if (arrayList6.contains(c5625l.m26512b())) {
                                        Logger.m26788d(f38960J, "scan for webViews attempting to collect resources for ", m25366a);
                                        C5614g.m26229a(c5628o.m25735c(), m25366a, c5625l);
                                    } else if (m26523j != null) {
                                        Logger.m26788d(f38960J, "scan for webViews skip resources collection for address: ", m25366a, ", CI: ", m26523j.m26346aa());
                                    }
                                    if (m26523j == null) {
                                        Logger.m26788d(f38960J, "scan for webViews will check for pending CIs for package ", c5628o.m25735c());
                                        Iterator<C5629p> it3 = m25531a(c5628o.m25735c(), c5628o).iterator();
                                        while (it3.hasNext()) {
                                            m25570b(it3.next(), c5628o);
                                        }
                                    }
                                }
                                if (adNetworkDiscovery.mo25822d() != null && adNetworkDiscovery.mo25822d().m25995a(AdNetworkConfiguration.APP_OPEN_IMPRESSION_TRACKING_ENABLED, false) && c5628o.f39135A != null && c5628o.f39135A.containsKey("ad_format") && c5628o.f39135A.getString("ad_format").equals(BrandSafetyUtils.f38778l)) {
                                    final AdNetworkDiscovery adNetworkDiscovery2 = adNetworkDiscovery;
                                    this.f39103E.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.InterstitialFinder.10
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            if (mo25776a != null && mo25776a.get() != null) {
                                                List<CreativeInfo> mo25781a = adNetworkDiscovery2.mo25781a(new WeakReference<>((View) mo25776a.get()), (String) null, BrandSafetyUtils.AdType.INTERSTITIAL);
                                                if (mo25781a != null) {
                                                    for (CreativeInfo creativeInfo : mo25781a) {
                                                        Logger.printFullVerboseLog(InterstitialFinder.f38960J, "scan for webViews ci returned : ", creativeInfo.m26346aa());
                                                        if (creativeInfo.m26398n() == null) {
                                                            creativeInfo.m26387h(c5628o.f39146L);
                                                        }
                                                        if (c5628o.f39135A != null && c5628o.f39135A.containsKey("ad_format")) {
                                                            BrandSafetyEvent.AdFormatType m25359a = BrandSafetyUtils.m25359a(c5628o.f39135A);
                                                            creativeInfo.m26332a(m25359a);
                                                            c5628o.m25738d("ad_type_upd(scnFrWVs):" + m25359a);
                                                            Logger.m26788d(InterstitialFinder.f38960J, "scan for webViews ad_format set to  : ", m25359a);
                                                        }
                                                        InterstitialFinder.this.mo25318a(new C5629p(creativeInfo, CreativeInfo.f40185n, null, m25366a));
                                                    }
                                                    return;
                                                }
                                                Logger.m26788d(InterstitialFinder.f38960J, "scan for webViews ci not found by View");
                                            }
                                        }
                                    });
                                }
                            }
                        } else {
                            ArrayList arrayList7 = arrayList;
                            if (view != null && c5628o.f39144J == AdNetworkDiscovery.WebViewResourceMatchingMethod.DIRECT_CREATIVE_INFO) {
                                WeakReference<WebView> mo25776a2 = adNetworkDiscovery.mo25776a((List<WeakReference<WebView>>) arrayList2, (String) null);
                                if (mo25776a2 == null || mo25776a2.get() == null) {
                                    Logger.m26788d(f38960J, "scan for webViews (DIRECT_CREATIVE_INFO) - WebView not found");
                                } else {
                                    String m25366a2 = BrandSafetyUtils.m25366a((Object) mo25776a2.get());
                                    if (c5628o.f39145K == null) {
                                        m25678a(m25366a2, C5626m.f40476l, new C5626m.a(C5626m.f40442L, m25366a2));
                                    }
                                    Logger.m26788d(f38960J, "scan for webViews found (DIRECT_CREATIVE_INFO) ", m25366a2);
                                    c5628o.f39145K = m25366a2;
                                    c5628o.m25747i().m26508a(m25366a2);
                                    C5625l i = c5628o.m25747i();
                                    if (i != null) {
                                        Logger.m26788d(f38960J, "scan for webViews (DIRECT_CREATIVE_INFO) attempting to collect resources for ", m25366a2);
                                        C5614g.m26229a(c5628o.m25735c(), m25366a2, i);
                                    }
                                    c5628o.m25727a(arrayList7);
                                }
                            } else if (c5628o.f39144J == AdNetworkDiscovery.WebViewResourceMatchingMethod.DEFAULT) {
                                if (c5628o.f39158m == null) {
                                    c5628o.m25726a(C5626m.f40476l, new C5626m.a(C5626m.f40442L, "none"));
                                }
                                c5628o.m25727a(arrayList7);
                            }
                        }
                        str2 = f38960J;
                        objArr2 = new Object[]{"scan for webViews - exit scanning"};
                        Logger.m26788d(str2, objArr2);
                        c5628o.f40519am = false;
                        return;
                    } catch (RuntimeException e) {
                        Logger.m26788d(f38960J, "Window/layout not ready yet, skipping.", e.getMessage());
                        Logger.m26788d(f38960J, "scan for webViews - exit scanning");
                        c5628o.f40519am = false;
                        return;
                    }
                }
            } catch (Throwable th2) {
                Logger.m26788d(f38960J, "scan for webViews - exit scanning");
                c5628o.f40519am = false;
                throw th2;
            }
        }
        if (c5628o.f39144J == AdNetworkDiscovery.WebViewResourceMatchingMethod.DEFAULT) {
            try {
                try {
                    Logger.m26788d(f38960J, "scan for webViews : resourceMatching DEFAULT");
                    if (c5628o.m25748j() != null) {
                        View m26380f = c5628o.m25748j().m26380f();
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        arrayList9.add(BrandSafetyUtils.m25366a(m26380f));
                        arrayList10.add("h1c1:" + m26380f);
                        String c2 = c5628o.m25735c() != null ? c5628o.m25735c() : "";
                        m25545a(c5628o, c2, (ViewGroup) m26380f, arrayList8, arrayList9, arrayList10, 1);
                        Logger.m26788d(f38960J, "scan for webViews resourceMatching DEFAULT found viewHierarchy ", arrayList10);
                        if (c5628o.m25762x() != null) {
                            Logger.m26788d(f38960J, "scan for webViews resourceMatching DEFAULT previous ViewsHierarchy size :  ", Integer.valueOf(c5628o.m25762x().size()), " , current : ", Integer.valueOf(arrayList9.size()));
                            long m25861a = CreativeInfoManager.m25861a(c2, AdNetworkConfiguration.NUMBER_OF_VIEWS_REMOVED_IN_FULL_SCREEN_AD_THAT_INDICATES_EOV, 0L);
                            if (m25861a > 0 && c5628o.m25762x().size() >= arrayList9.size() + m25861a) {
                                Logger.m26788d(f38960J, "scan for webViews resourceMatching DEFAULT End of video detected");
                                mo25321a(c2, BrandSafetyUtils.m25366a(m26380f), true, "native");
                            }
                        } else {
                            c5628o.m25726a(C5626m.f40476l, new C5626m.a(C5626m.f40442L, "none"));
                        }
                        c5628o.m25727a(arrayList9);
                    }
                    str = f38960J;
                    objArr = new Object[]{"scan for webViews resourceMatching DEFAULT exit scanning"};
                } catch (Throwable th3) {
                    Logger.m26790e(f38960J, "scan for webViews resourceMatching DEFAULT exception : ", th3);
                    str = f38960J;
                    objArr = new Object[]{"scan for webViews resourceMatching DEFAULT exit scanning"};
                }
                Logger.m26788d(str, objArr);
                c5628o.f40519am = false;
            } catch (Throwable th4) {
                Logger.m26788d(f38960J, "scan for webViews resourceMatching DEFAULT exit scanning");
                c5628o.f40519am = false;
                throw th4;
            }
        }
    }

    /* renamed from: e */
    private void m25577e(C5628o c5628o, String str) {
        Logger.m26788d(f38960J, "handle web view change, web view change detected from: ", c5628o.f39145K, ", to: ", str, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        C5625l i = c5628o.m25747i();
        if (i != null && i.m26523j() != null && !i.m26523j().m26359an()) {
            i.m26523j().m26360ao();
            String m26386h = i.m26523j().m26386h();
            if (m26386h != null) {
                i.m26523j().m26378e(m26386h + CreativeInfo.f40153aI);
            }
        }
        c5628o.m25745g().add(new C5625l(UUID.randomUUID().toString(), str));
        Logger.m26788d(f38960J, "handle WebView Change - new Impression info object created. number of impressions in ad : ", Integer.valueOf(c5628o.m25745g().size()));
        if (c5628o.f39138D == null) {
            c5628o.f39138D = UUID.randomUUID().toString();
        }
        c5628o.f40512af = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m25566b(final C5628o c5628o, final Activity activity) {
        this.f39103E.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.InterstitialFinder.2
            @Override // java.lang.Runnable
            public void run() {
                BrandSafetyUtils.AdType m25392b;
                BrandSafetyUtils.AdType m25352a;
                ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView().findViewById(R.id.content);
                String m25397b = BrandSafetyUtils.m25397b(activity.getClass());
                try {
                    if (c5628o != null && c5628o.m25749k().isEmpty() && CreativeInfoManager.m25905b(m25397b) == AdNetworkDiscovery.WebViewResourceMatchingMethod.WEBVIEW_LOOKUP && c5628o.f39135A != null && c5628o.f39135A.containsKey("ad_format") && c5628o.f39135A.get("ad_format") != null && CreativeInfoManager.m25904a(m25397b, AdNetworkConfiguration.SHOULD_SCAN_INTERSTITIAL_VIEW_HIERARCHY_FOR_CI, false)) {
                        String y = c5628o.m25763y();
                        BrandSafetyEvent.AdFormatType m25359a = BrandSafetyUtils.m25359a(c5628o.f39135A);
                        Logger.m26788d(InterstitialFinder.f38960J, "try to find CI, ad format = ", m25359a, ", placement = ", y, ", activity sdk = ", m25397b);
                        List<CreativeInfo> m25559b = InterstitialFinder.this.m25559b(viewGroup, m25397b);
                        if (m25559b != null) {
                            Logger.m26788d(InterstitialFinder.f38960J, "try to find CI, updating ad format value to ", m25359a);
                            InterstitialFinder.this.m25532a(activity, c5628o);
                            for (CreativeInfo creativeInfo : m25559b) {
                                if (creativeInfo.m26309I() != null && m25359a != null && (m25392b = BrandSafetyUtils.m25392b(creativeInfo.m26309I())) != (m25352a = BrandSafetyUtils.m25352a(m25359a))) {
                                    Logger.m26788d(InterstitialFinder.f38960J, "try to find CI, skipping CI due to incompatible ad type - CI:", m25392b, ", max: ", m25352a);
                                } else {
                                    creativeInfo.m26332a(m25359a);
                                    c5628o.m25738d("ad_type_upd(tryTFndCI):" + m25359a);
                                    creativeInfo.m26387h(c5628o.f39135A.getString("id"));
                                    creativeInfo.m26391j(c5628o.f39135A.getString(BrandSafetyEvent.f40643k));
                                    Logger.m26788d(InterstitialFinder.f38960J, "try to find CI - ci event id : ", creativeInfo.m26398n(), ", placement id : ", creativeInfo.m26303F());
                                    InterstitialFinder.this.mo25318a(new C5629p(creativeInfo, CreativeInfo.f40185n));
                                }
                            }
                            return;
                        }
                        Logger.m26788d(InterstitialFinder.f38960J, "try to find CI - did not find CIs for event id: ", c5628o.f39146L);
                    }
                } catch (Throwable th) {
                    Logger.m26788d(InterstitialFinder.f38960J, "Exception while attempting to find CI : ", th.getMessage(), th);
                }
            }
        });
    }

    /* renamed from: a */
    public void m25589a(C5628o c5628o, String str, String str2) {
        c5628o.f40516aj = new C5621h(System.currentTimeMillis(), str, null, str2);
    }

    /* renamed from: g */
    public void m25601g(String str, String str2) {
        Logger.m26788d(f38960J, "set current interstitial downstream struct started");
        List<C5628o> m25617a = this.f38965I.m25617a(str);
        if (m25617a.size() == 1) {
            C5628o c5628o = m25617a.get(0);
            if (c5628o != null) {
                List<CreativeInfo> k = c5628o.m25749k();
                if (!k.isEmpty() && str2 != null) {
                    for (CreativeInfo creativeInfo : k) {
                        String m26386h = creativeInfo.m26386h();
                        if (m26386h != null && !m26386h.endsWith(str2)) {
                            creativeInfo.m26378e(m26386h + "/" + str2);
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        Logger.m26788d(f38960J, "set current interstitial downstream struct, number of Infos for ", str, " is ", Integer.valueOf(m25617a.size()), ", cannot set downstream struct");
    }

    /* renamed from: s */
    public void m25609s(String str) {
        List<CreativeInfo> k;
        Logger.m26788d(f38960J, "stop collecting resources started");
        List<C5628o> m25617a = this.f38965I.m25617a(str);
        if (m25617a.size() == 1) {
            C5628o c5628o = m25617a.get(0);
            if (c5628o != null && (k = c5628o.m25749k()) != null && !k.isEmpty()) {
                for (CreativeInfo creativeInfo : k) {
                    String m26386h = creativeInfo.m26386h();
                    if (m26386h != null && m26386h.contains(PangleCreativeInfo.f40274E)) {
                        creativeInfo.m26344a(true);
                    }
                }
                return;
            }
            return;
        }
        Logger.m26788d(f38960J, "stop collecting resources, number of Infos for ", str, " is ", Integer.valueOf(m25617a.size()), ", cannot stop collecting resources");
    }

    /* renamed from: com.safedk.android.analytics.brandsafety.InterstitialFinder$b */
    private class RunnableC5565b implements Runnable {

        /* renamed from: b */
        private final String f39005b;

        /* renamed from: c */
        private boolean f39006c;

        /* renamed from: d */
        private boolean f39007d = true;

        /* renamed from: e */
        private int f39008e = 0;

        /* renamed from: f */
        private boolean f39009f = true;

        public RunnableC5565b(String str, String str2) {
            boolean z = true;
            this.f39005b = str;
            if (!CreativeInfoManager.m25904a(str2, AdNetworkConfiguration.SHOULD_USE_RESOURCES_COLLECTION_SCRIPT_FULLSCREEN, false) && !CreativeInfoManager.m25904a(str2, AdNetworkConfiguration.SHOULD_VIDEO_OBSERVER_TRAVERSE_IFRAMES, false)) {
                z = false;
            }
            this.f39006c = z;
        }

        /* renamed from: a */
        private void m25611a(C5628o c5628o) {
            Object[] objArr = new Object[8];
            objArr[0] = "scan for screenshots, info ";
            objArr[1] = c5628o.f39146L;
            objArr[2] = ", isCancelled = ";
            objArr[3] = c5628o.f40518al != null ? Boolean.valueOf(c5628o.f40518al.isCancelled()) : "?";
            objArr[4] = ", isDone = ";
            objArr[5] = c5628o.f40518al != null ? Boolean.valueOf(c5628o.f40518al.isDone()) : "?";
            objArr[6] = ", isOnUiThread = ";
            objArr[7] = Boolean.valueOf(C5672n.m26997c());
            Logger.m26788d(InterstitialFinder.f38960J, objArr);
            if (c5628o.m25748j() == null && c5628o.f40523aq != null && c5628o.f40523aq.get() != null && CreativeInfoManager.m25904a(BrandSafetyUtils.m25397b(c5628o.f40523aq.get().getClass()), AdNetworkConfiguration.SHOULD_SCAN_INTERSTITIAL_VIEW_HIERARCHY_FOR_CI, false)) {
                Logger.m26788d(InterstitialFinder.f38960J, "scan for screenshots, info ", c5628o.f39146L, " calling tryToFindCI");
                InterstitialFinder.this.m25566b(c5628o, c5628o.f40523aq.get());
            }
            if (c5628o.f40523aq != null && c5628o.f40523aq.get() != null) {
                Logger.m26788d(InterstitialFinder.f38960J, "scan for screenshots, activity sdk is ", BrandSafetyUtils.m25397b(c5628o.f40523aq.get().getClass()));
            }
            if (!c5628o.f39139E && c5628o.f39170y == 2) {
                InterstitialFinder.this.m25573c(c5628o, "scanForScreenshots");
            }
            if (!c5628o.f40512af) {
                InterstitialFinder.this.m25587a(c5628o);
            } else {
                Logger.m26788d(InterstitialFinder.f38960J, "scan for screenshots, request to stop taking screenshots has been received, skipping.");
            }
            CreativeInfo j = c5628o.m25748j();
            if (c5628o.f39170y != 120 && (j == null || !j.m26362aq())) {
                InterstitialFinder.this.m25579f(c5628o);
                if (c5628o.m25749k().isEmpty()) {
                    Logger.m26788d(InterstitialFinder.f38960J, "scan for screenshots, checking for pending CIs");
                    for (C5629p c5629p : InterstitialFinder.this.m25531a(c5628o.f39167v, c5628o)) {
                        if (c5629p != null && c5629p.f40530a != null) {
                            Logger.m26788d(InterstitialFinder.f38960J, "scan for screenshots, calling set CI");
                            InterstitialFinder.this.m25570b(c5629p, c5628o);
                        }
                    }
                    return;
                }
                return;
            }
            if (j != null && j.m26362aq()) {
                Logger.m26788d(InterstitialFinder.f38960J, "scan for screenshots, website end card detected, stop taking screenshots for event id ", this.f39005b);
            } else {
                Logger.m26788d(InterstitialFinder.f38960J, "scan for screenshots, max number of screenshots threshold reached, stop taking screenshots for event id ", this.f39005b);
            }
            this.f39007d = false;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0038 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0080 A[Catch: Throwable -> 0x017d, TryCatch #0 {Throwable -> 0x017d, blocks: (B:3:0x0008, B:5:0x0012, B:10:0x0025, B:16:0x0176, B:20:0x003a, B:22:0x0042, B:24:0x0080, B:26:0x008f, B:27:0x0096, B:29:0x00a1, B:33:0x00bf, B:35:0x00da, B:38:0x00e4, B:41:0x00ec, B:43:0x00f2, B:44:0x00f8, B:46:0x010b, B:48:0x0113, B:50:0x012a, B:53:0x0133, B:55:0x0147, B:57:0x015b), top: B:2:0x0008 }] */
        /* JADX WARN: Removed duplicated region for block: B:55:0x0147 A[Catch: Throwable -> 0x017d, TryCatch #0 {Throwable -> 0x017d, blocks: (B:3:0x0008, B:5:0x0012, B:10:0x0025, B:16:0x0176, B:20:0x003a, B:22:0x0042, B:24:0x0080, B:26:0x008f, B:27:0x0096, B:29:0x00a1, B:33:0x00bf, B:35:0x00da, B:38:0x00e4, B:41:0x00ec, B:43:0x00f2, B:44:0x00f8, B:46:0x010b, B:48:0x0113, B:50:0x012a, B:53:0x0133, B:55:0x0147, B:57:0x015b), top: B:2:0x0008 }] */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private void m25612a(com.safedk.android.analytics.brandsafety.C5628o r20, boolean r21, boolean r22) {
            /*
                Method dump skipped, instructions count: 405
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.InterstitialFinder.RunnableC5565b.m25612a(com.safedk.android.analytics.brandsafety.o, boolean, boolean):void");
        }

        /* renamed from: b */
        private void m25613b(C5628o c5628o) {
            try {
                if (C5672n.m26976a((Reference<?>) c5628o.f40523aq)) {
                    String str = c5628o.f39167v;
                    List<WeakReference<WebView>> b = InterstitialFinder.this.m25699b(AbstractC5572b.m25670a((ViewGroup) c5628o.f40523aq.get().getWindow().getDecorView().findViewById(R.id.content)));
                    AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(str);
                    if (m25939j != null) {
                        WeakReference<WebView> mo25776a = m25939j.mo25776a(b, (String) null);
                        Object[] objArr = new Object[2];
                        objArr[0] = "inject dsp pp click detection script, webView: ";
                        objArr[1] = mo25776a != null ? mo25776a.get() : "null";
                        Logger.m26788d(InterstitialFinder.f38960J, objArr);
                        if (C5672n.m26976a((Reference<?>) mo25776a)) {
                            String m25366a = BrandSafetyUtils.m25366a((Object) mo25776a.get());
                            if (!(mo25776a.get().getVisibility() == 0)) {
                                Logger.m26788d(InterstitialFinder.f38960J, "inject dsp pp click detection script webView: ", mo25776a.get(), " is not visible - will not inject");
                                return;
                            }
                            SafeDKWebAppInterface.m26663a(str, mo25776a.get(), SafeDKWebAppInterface.m26666b(str, m25366a));
                            this.f39009f = false;
                            Logger.m26788d(InterstitialFinder.f38960J, "inject dsp pp click detection script webView: ", mo25776a.get(), " injected");
                        }
                    }
                }
            } catch (Throwable th) {
                Logger.m26790e(InterstitialFinder.f38960J, "nject dsp pp click detection interstitial finder task execution: ", th.getMessage(), th);
            }
        }

        /* renamed from: c */
        private CreativeInfo m25614c(C5628o c5628o) {
            AdNetworkDiscovery m25939j;
            CreativeInfo creativeInfo = null;
            try {
                String str = c5628o.f39167v;
                Logger.m26787d(InterstitialFinder.f38960J, Logger.FeatureTag.CI_MATCHING, "try periodic ci matching, sdk: ", str, ", event id: ", c5628o.f39146L);
                if (str == null || (m25939j = CreativeInfoManager.m25939j(str)) == null) {
                    return null;
                }
                C5625l i = c5628o.m25747i();
                if (i == null || i.f40419n == null || i.f40419n.isEmpty()) {
                    return null;
                }
                CreativeInfo mo25768a = m25939j.mo25768a(i.f40419n);
                if (mo25768a == null) {
                    return mo25768a;
                }
                try {
                    mo25768a.m26337a(CreativeInfo.f40183l, null, null);
                    return mo25768a;
                } catch (Throwable th) {
                    creativeInfo = mo25768a;
                    th = th;
                    Logger.m26790e(InterstitialFinder.f38960J, "interstitial finder task execution: ", th);
                    return creativeInfo;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            CreativeInfo m25614c;
            boolean z;
            try {
                if (this.f39005b == null) {
                    Logger.m26788d(InterstitialFinder.f38960J, "interstitial finder task, event id is null, skipping.");
                    return;
                }
                C5628o c5628o = InterstitialFinder.this.f38965I.get(this.f39005b);
                if (c5628o == null) {
                    Logger.m26788d(InterstitialFinder.f38960J, "interstitial finder task, did not find interstitial info for event id: ", this.f39005b);
                    return;
                }
                if (c5628o.f40526at) {
                    Logger.m26788d(InterstitialFinder.f38960J, "interstitial finder task, restart periodic script injection");
                    this.f39008e = 0;
                    if (!CreativeInfoManager.m25904a(c5628o.f39167v, AdNetworkConfiguration.SHOULD_USE_RESOURCES_COLLECTION_SCRIPT_FULLSCREEN, true) && !CreativeInfoManager.m25904a(c5628o.f39167v, AdNetworkConfiguration.SHOULD_VIDEO_OBSERVER_TRAVERSE_IFRAMES, false)) {
                        z = false;
                        this.f39006c = z;
                        c5628o.f40526at = false;
                    }
                    z = true;
                    this.f39006c = z;
                    c5628o.f40526at = false;
                }
                if (this.f39007d && !c5628o.f40520an) {
                    m25611a(c5628o);
                }
                if (this.f39006c) {
                    m25612a(c5628o, false, false);
                }
                if (this.f39009f) {
                    m25613b(c5628o);
                }
                C5614g.m26234a((List<WeakReference<WebView>>) InterstitialFinder.this.m25576e(c5628o), c5628o);
                if (c5628o.m25748j() == null && (m25614c = m25614c(c5628o)) != null) {
                    m25614c.m26384g(BrandSafetyUtils.ScreenShotOrientation.PORTRAIT.equals(BrandSafetyUtils.m25405c()));
                    m25614c.m26364b(c5628o.f39145K, WebView.class.getCanonicalName());
                    InterstitialFinder.this.m25557a(new C5629p(m25614c, m25614c.m26325X()), c5628o);
                }
            } catch (Throwable th) {
                Logger.m26790e(InterstitialFinder.f38960J, "interstitial finder task execution: ", th);
            }
        }
    }

    /* renamed from: com.safedk.android.analytics.brandsafety.InterstitialFinder$a */
    private class C5564a {

        /* renamed from: a */
        String f39001a;

        /* renamed from: b */
        String f39002b;

        public C5564a(String str, String str2) {
            this.f39001a = str;
            this.f39002b = str2;
        }

        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            C5564a c5564a = (C5564a) o;
            boolean equals = this.f39001a.equals(c5564a.f39001a);
            if (this.f39002b != null) {
                return equals && this.f39002b.equals(c5564a.f39002b);
            }
            return equals;
        }

        public int hashCode() {
            if (this.f39002b != null) {
                return this.f39001a.hashCode() * this.f39002b.hashCode();
            }
            return this.f39001a.hashCode();
        }

        public String toString() {
            return "{placementId=" + this.f39001a + ", eventId=" + this.f39002b + "}";
        }

        /* renamed from: a */
        public String m25610a() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.f39001a != null ? this.f39001a : "");
            sb.append("_");
            sb.append(this.f39002b != null ? this.f39002b : "");
            return sb.toString();
        }
    }

    /* renamed from: a */
    private static View m25526a(ViewGroup viewGroup, String str) {
        Logger.m26788d(f38960J, "find views ", viewGroup.toString());
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            Logger.m26788d(f38960J, "find views child ", childAt.toString());
            if (str != null && childAt.getClass().getName().equals(str)) {
                Logger.m26788d(f38960J, "find views found ", str, " : ", childAt.toString());
                return childAt;
            }
            if (childAt instanceof ViewGroup) {
                return m25526a((ViewGroup) childAt, str);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public List<CreativeInfo> m25559b(ViewGroup viewGroup, String str) {
        List<CreativeInfo> mo25781a;
        Logger.m26788d(f38960J, "get creative info from ad view started : ", viewGroup.toString(), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            Logger.m26788d(f38960J, "get creative info from ad view - child ", childAt.toString());
            AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(str);
            if (m25939j != null && (mo25781a = m25939j.mo25781a(new WeakReference<>(childAt), (String) null, BrandSafetyUtils.AdType.INTERSTITIAL)) != null) {
                for (CreativeInfo creativeInfo : mo25781a) {
                    creativeInfo.m26335a((Object) childAt);
                    creativeInfo.m26413u("ci_source_sdk_class=" + childAt.getClass().getName());
                    Logger.m26787d(f38960J, Logger.FeatureTag.CI_MATCHING, "get creative info from ad view - ci found, object : ", childAt.toString());
                }
                return mo25781a;
            }
            if (childAt instanceof ViewGroup) {
                return m25559b((ViewGroup) childAt, str);
            }
        }
        return null;
    }

    /* renamed from: a */
    public static void m25533a(View view, int i) {
        Logger.m26788d(f38960J, "find views view : ", new String(new char[i * 2]).replace(WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR, "-"), view.getClass().toString(), new StringBuilder().toString());
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5619f
    /* renamed from: b */
    public void mo25326b(C5625l c5625l) {
        m25695a(c5625l);
        synchronized (this.f39101C) {
            Logger.printFullVerboseLog(f38960J, "adInfoCollectionForUpload count = ", Integer.valueOf(this.f39101C.size()), " : ", this.f39101C);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: a */
    public boolean mo25319a(String str, C5639z c5639z) {
        C5573c b = m25698b(str, c5639z);
        if (b instanceof C5628o) {
            m25573c((C5628o) b, "handleWebsiteOpened");
            return true;
        }
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: b */
    public boolean mo25327b(String str, String str2, String str3) {
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.AbstractC5572b, com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: c */
    public void mo25596c(String str, String str2, String str3) {
        C5628o m25616a = this.f38965I.m25616a(str, false);
        if (m25616a != null) {
            if (AbstractC5572b.f39099y.equals(str3)) {
                m25616a.m26542a(str2, true);
            } else {
                m25616a.m25738d(str2);
            }
            Logger.m26788d(f38960J, "pass message to ad info - message: ", str2, " has passed to info: ", m25616a);
            return;
        }
        Logger.m26788d(f38960J, "pass message to ad info - info is null");
    }

    /* renamed from: i */
    public boolean m25602i() {
        synchronized (this.f38965I) {
            Iterator<C5628o> it = this.f38965I.values().iterator();
            while (it.hasNext()) {
                if (!it.next().f39154U) {
                    return true;
                }
            }
            return false;
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.AbstractC5572b, com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: a */
    public void mo25310a(C5573c c5573c, String str, boolean z) {
        if (c5573c instanceof C5628o) {
            m25573c((C5628o) c5573c, str);
        }
    }
}
