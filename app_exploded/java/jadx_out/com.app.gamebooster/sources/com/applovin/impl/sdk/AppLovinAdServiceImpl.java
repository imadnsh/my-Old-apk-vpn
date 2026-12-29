package com.applovin.impl.sdk;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.net.Uri;
import android.os.StrictMode;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiDialog;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.AbstractC2621j8;
import com.applovin.impl.AbstractC2710p0;
import com.applovin.impl.AbstractC2734q7;
import com.applovin.impl.AbstractC2747s0;
import com.applovin.impl.AbstractC2817t7;
import com.applovin.impl.AbstractC2850x2;
import com.applovin.impl.AbstractC2858y1;
import com.applovin.impl.AbstractRunnableC2695n5;
import com.applovin.impl.C2548c5;
import com.applovin.impl.C2559d6;
import com.applovin.impl.C2562e;
import com.applovin.impl.C2568e5;
import com.applovin.impl.C2579f6;
import com.applovin.impl.C2595h2;
import com.applovin.impl.C2609i6;
import com.applovin.impl.C2619j6;
import com.applovin.impl.C2622k;
import com.applovin.impl.C2819u;
import com.applovin.impl.InterfaceC2729q2;
import com.applovin.impl.InterfaceC2821u1;
import com.applovin.impl.adview.C2508a;
import com.applovin.impl.sdk.AppLovinAdServiceImpl;
import com.applovin.impl.sdk.C2768a;
import com.applovin.impl.sdk.C2775e;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.applovin.impl.sdk.network.C2800d;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.impl.sdk.p011ad.AppLovinAdImpl;
import com.applovin.impl.sdk.p011ad.C2771c;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdService;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinBidTokenCollectionListener;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC1204S2;
import p000.AbstractC8432xM;
import p000.RunnableC0400G7;
import p000.RunnableC7579l;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class AppLovinAdServiceImpl implements AppLovinAdService, C2768a.a {

    /* renamed from: a */
    private final C2782l f25492a;

    /* renamed from: b */
    private final C2803p f25493b;

    /* renamed from: c */
    private final Map f25494c;

    /* renamed from: d */
    private final Object f25495d = new Object();

    /* renamed from: e */
    private final Map f25496e = AbstractC8432xM.m35727m();

    /* renamed from: f */
    private final AtomicReference f25497f = new AtomicReference();

    /* renamed from: com.applovin.impl.sdk.AppLovinAdServiceImpl$b */
    public class C2757b implements InterfaceC2729q2 {

        /* renamed from: a */
        private final C2758c f25498a;

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void adReceived(AppLovinAd appLovinAd) {
            if (!(appLovinAd instanceof C2771c)) {
                AppLovinAdImpl appLovinAdImpl = (AppLovinAdImpl) appLovinAd;
                AppLovinAdServiceImpl.this.f25492a.m14689j().m14485a(appLovinAdImpl);
                if (appLovinAdImpl.canExpire()) {
                    AppLovinAdServiceImpl.this.f25492a.m14681f().m14229a(appLovinAdImpl, AppLovinAdServiceImpl.this);
                }
                appLovinAd = new C2771c(appLovinAdImpl.getAdZone(), AppLovinAdServiceImpl.this.f25492a);
            }
            Collection collection = Collections.EMPTY_SET;
            synchronized (this.f25498a.f25500a) {
                try {
                    if (!this.f25498a.f25502c) {
                        collection = new HashSet(this.f25498a.f25503d);
                        this.f25498a.f25503d.clear();
                    }
                    C2758c c2758c = this.f25498a;
                    c2758c.f25501b = false;
                    c2758c.f25502c = false;
                } catch (Throwable th) {
                    throw th;
                }
            }
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                AppLovinAdServiceImpl.this.m14170a(appLovinAd, (AppLovinAdLoadListener) it.next());
            }
        }

        @Override // com.applovin.sdk.AppLovinAdLoadListener
        public void failedToReceiveAd(int i) {
            failedToReceiveAdV2(new AppLovinError(i, ""));
        }

        @Override // com.applovin.impl.InterfaceC2729q2
        public void failedToReceiveAdV2(AppLovinError appLovinError) {
            Collection collection = Collections.EMPTY_SET;
            synchronized (this.f25498a.f25500a) {
                try {
                    if (!this.f25498a.f25502c) {
                        collection = new HashSet(this.f25498a.f25503d);
                        this.f25498a.f25503d.clear();
                    }
                    C2758c c2758c = this.f25498a;
                    c2758c.f25501b = false;
                    c2758c.f25502c = false;
                } catch (Throwable th) {
                    throw th;
                }
            }
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                AppLovinAdServiceImpl.this.m14177b(appLovinError, (AppLovinAdLoadListener) it.next());
            }
        }

        private C2757b(C2758c c2758c) {
            this.f25498a = c2758c;
        }
    }

    /* renamed from: com.applovin.impl.sdk.AppLovinAdServiceImpl$c */
    public static class C2758c {

        /* renamed from: a */
        final Object f25500a;

        /* renamed from: b */
        boolean f25501b;

        /* renamed from: c */
        boolean f25502c;

        /* renamed from: d */
        final Collection f25503d;

        private C2758c() {
            this.f25500a = new Object();
            this.f25503d = new HashSet();
        }

        public String toString() {
            return "AdLoadState{, isWaitingForAd=" + this.f25501b + ", isReloadingExpiredAd=" + this.f25502c + ", pendingAdListeners=" + this.f25503d + '}';
        }
    }

    public AppLovinAdServiceImpl(C2782l c2782l) {
        this.f25492a = c2782l;
        this.f25493b = c2782l.m14635Q();
        HashMap hashMap = new HashMap(6);
        this.f25494c = hashMap;
        hashMap.put(C2819u.m15259c(), new C2758c());
        hashMap.put(C2819u.m15262k(), new C2758c());
        hashMap.put(C2819u.m15261j(), new C2758c());
        hashMap.put(C2819u.m15264m(), new C2758c());
        hashMap.put(C2819u.m15257b(), new C2758c());
        hashMap.put(C2819u.m15260h(), new C2758c());
    }

    public void addCustomQueryParams(Map<String, String> map) {
        this.f25496e.putAll(map);
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public void collectBidToken(AppLovinBidTokenCollectionListener appLovinBidTokenCollectionListener) {
        if (C2803p.m15039a()) {
            this.f25493b.m15050a("AppLovinAdService", "collectBidToken(listener=" + appLovinBidTokenCollectionListener + ")");
        }
        this.f25492a.m14612B().m14802a(appLovinBidTokenCollectionListener);
    }

    public AppLovinAd dequeueAd(C2819u c2819u) {
        AppLovinAdImpl m14484a = this.f25492a.m14689j().m14484a(c2819u);
        if (C2803p.m15039a()) {
            this.f25493b.m15050a("AppLovinAdService", "Dequeued ad: " + m14484a + " for zone: " + c2819u + "...");
        }
        return m14484a;
    }

    public JSONObject getAndResetCustomPostBody() {
        return (JSONObject) this.f25497f.getAndSet(null);
    }

    public Map<String, String> getAndResetCustomQueryParams() {
        Map<String, String> map;
        synchronized (this.f25496e) {
            map = CollectionUtils.map(this.f25496e);
            this.f25496e.clear();
        }
        return map;
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public String getBidToken() {
        if (C2803p.m15039a()) {
            this.f25493b.m15050a("AppLovinAdService", "getBidToken()");
        }
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        String m14796J = this.f25492a.m14612B().m14796J();
        StrictMode.setThreadPolicy(allowThreadDiskReads);
        if (StringUtils.isValidString(m14796J) && C2803p.m15039a()) {
            this.f25493b.m15050a("AppLovinAdService", "Successfully retrieved bid token");
        }
        return m14796J;
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public void loadNextAd(AppLovinAdSize appLovinAdSize, AppLovinAdLoadListener appLovinAdLoadListener) {
        m14169a(C2819u.m15251a(appLovinAdSize, AppLovinAdType.REGULAR), appLovinAdLoadListener);
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public void loadNextAdForAdToken(String str, final AppLovinAdLoadListener appLovinAdLoadListener) {
        String trim = str != null ? str.trim() : null;
        if (TextUtils.isEmpty(trim)) {
            C2803p.m15046h("AppLovinAdService", "Empty ad token");
            m14180c(new AppLovinError(-8, "Empty ad token"), appLovinAdLoadListener);
            return;
        }
        C2622k c2622k = new C2622k(trim, this.f25492a);
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        if (c2622k.m12766c() == C2622k.a.REGULAR) {
            if (C2803p.m15039a()) {
                this.f25493b.m15050a("AppLovinAdService", "Loading next ad for token: " + c2622k);
            }
            m14160a(new C2579f6(c2622k, elapsedRealtime, appLovinAdLoadListener, this.f25492a));
            return;
        }
        if (c2622k.m12766c() != C2622k.a.AD_RESPONSE_JSON) {
            AppLovinError appLovinError = new AppLovinError(-8, "Invalid token type");
            C2803p.m15046h("AppLovinAdService", "Invalid token type");
            m14180c(appLovinError, appLovinAdLoadListener);
            return;
        }
        final JSONObject m12764a = c2622k.m12764a();
        if (m12764a == null) {
            String str2 = "Unable to retrieve ad response JSON from token: " + c2622k.m12765b();
            AppLovinError appLovinError2 = new AppLovinError(-8, str2);
            C2803p.m15046h("AppLovinAdService", str2);
            m14180c(appLovinError2, appLovinAdLoadListener);
            return;
        }
        AbstractC2747s0.m14043c(m12764a, this.f25492a);
        AbstractC2747s0.m14041b(m12764a, this.f25492a);
        AbstractC2747s0.m14032a(m12764a, this.f25492a);
        this.f25492a.m14697n().m14530a();
        if (JsonUtils.getJSONArray(m12764a, "ads", new JSONArray()).length() <= 0) {
            if (C2803p.m15039a()) {
                this.f25493b.m15053b("AppLovinAdService", "No ad returned from the server for token: " + c2622k);
            }
            m14180c(AppLovinError.NO_FILL, appLovinAdLoadListener);
            return;
        }
        if (C2803p.m15039a()) {
            this.f25493b.m15050a("AppLovinAdService", "Rendering ad for token: " + c2622k);
        }
        final C2819u m15146a = AbstractC2817t7.m15146a(m12764a, this.f25492a);
        MaxAdFormat m15265d = m15146a.m15265d();
        if (((Boolean) this.f25492a.m14652a(C2548c5.f23648c1)).booleanValue() && m15265d != null && m15265d.isFullscreenAd()) {
            this.f25492a.m14687i().m14476a(m15146a, new C2775e.a() { // from class: tg
                @Override // com.applovin.impl.sdk.C2775e.a
                /* renamed from: a */
                public final void mo14480a(AbstractC2770b abstractC2770b) {
                    AppLovinAdServiceImpl.this.m14173a(appLovinAdLoadListener, m12764a, m15146a, elapsedRealtime, abstractC2770b);
                }
            });
        } else {
            m14160a(new C2619j6(m12764a, m15146a, elapsedRealtime, appLovinAdLoadListener, this.f25492a));
        }
    }

    @Override // com.applovin.sdk.AppLovinAdService
    public void loadNextAdForZoneId(String str, AppLovinAdLoadListener appLovinAdLoadListener) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("No zone id specified");
        }
        if (C2803p.m15039a()) {
            this.f25493b.m15050a("AppLovinAdService", "Loading next ad of zone {" + str + "}");
        }
        m14169a(C2819u.m15254a(str), appLovinAdLoadListener);
    }

    public void loadNextIncentivizedAd(String str, AppLovinAdLoadListener appLovinAdLoadListener) {
        if (C2803p.m15039a()) {
            this.f25493b.m15050a("AppLovinAdService", "Loading next incentivized ad of zone {" + str + "}");
        }
        m14169a(C2819u.m15258b(str), appLovinAdLoadListener);
    }

    public void maybeFireAppKilledWhilePlayingAdPostback() {
        Long l;
        if (((Boolean) this.f25492a.m14652a(C2548c5.f23465F2)).booleanValue() && (l = (Long) this.f25492a.m14668b(C2568e5.f24000N)) != null && System.currentTimeMillis() - l.longValue() <= ((Long) this.f25492a.m14652a(C2548c5.f23497J2)).longValue()) {
            if (((Boolean) this.f25492a.m14652a(C2548c5.f23489I2)).booleanValue() || m14178b()) {
                m14155a();
            }
        }
    }

    public void maybeSubmitPersistentPostbacks(List<C2562e> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<C2562e> it = list.iterator();
        while (it.hasNext()) {
            m14159a(it.next());
        }
    }

    @Override // com.applovin.impl.sdk.C2768a.a
    public void onAdExpired(InterfaceC2821u1 interfaceC2821u1) {
        AppLovinAdImpl appLovinAdImpl = (AppLovinAdImpl) interfaceC2821u1;
        C2819u adZone = appLovinAdImpl.getAdZone();
        if (C2803p.m15039a()) {
            this.f25493b.m15057k("AppLovinAdService", "Ad expired for zone: " + adZone);
        }
        this.f25492a.m14689j().m14486b(appLovinAdImpl);
        if (this.f25492a.m14625I0() || !((Boolean) this.f25492a.m14652a(C2548c5.f23702i1)).booleanValue()) {
            return;
        }
        C2758c m14150a = m14150a(adZone);
        synchronized (m14150a.f25500a) {
            try {
                if (!m14150a.f25501b) {
                    this.f25492a.m14635Q();
                    if (C2803p.m15039a()) {
                        this.f25492a.m14635Q().m15050a("AppLovinAdService", "Reloading ad after expiration for zone {" + adZone + "}...");
                    }
                    m14150a.f25501b = true;
                    m14150a.f25502c = true;
                    m14168a(adZone, new C2757b(m14150a));
                } else if (C2803p.m15039a()) {
                    this.f25493b.m15050a("AppLovinAdService", "Cancelled expired ad reload. Already waiting on an ad load...");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setCustomPostBody(JSONObject jSONObject) {
        this.f25497f.set(jSONObject);
    }

    public String toString() {
        return "AppLovinAdService{adLoadStates=" + this.f25494c + '}';
    }

    public void trackAndLaunchClick(AbstractC2770b abstractC2770b, AppLovinAdView appLovinAdView, C2508a c2508a, Uri uri, MotionEvent motionEvent) {
        if (abstractC2770b == null) {
            if (C2803p.m15039a()) {
                this.f25493b.m15053b("AppLovinAdService", "Unable to track ad view click. No ad specified");
                return;
            }
            return;
        }
        if (C2803p.m15039a()) {
            this.f25493b.m15050a("AppLovinAdService", "Tracking click on an ad...");
        }
        maybeSubmitPersistentPostbacks(abstractC2770b.m14349a(motionEvent));
        if (appLovinAdView != null && uri != null) {
            m14167a(abstractC2770b, appLovinAdView, c2508a, uri);
        } else if (C2803p.m15039a()) {
            this.f25493b.m15053b("AppLovinAdService", "Unable to launch click - adView has been prematurely destroyed");
        }
    }

    public void trackAndLaunchVideoClick(AbstractC2770b abstractC2770b, Uri uri, MotionEvent motionEvent, AbstractC2858y1 abstractC2858y1, Context context) {
        if (abstractC2770b == null) {
            if (C2803p.m15039a()) {
                this.f25493b.m15053b("AppLovinAdService", "Unable to track video click. No ad specified");
            }
        } else {
            if (C2803p.m15039a()) {
                this.f25493b.m15050a("AppLovinAdService", "Tracking VIDEO click on an ad...");
            }
            maybeSubmitPersistentPostbacks(abstractC2770b.m14357b(motionEvent));
            m14158a(abstractC2858y1.m15749b().getController(), uri, context);
        }
    }

    public void trackCustomTabsNavigationAborted(AbstractC2770b abstractC2770b) {
        if (C2803p.m15039a()) {
            this.f25493b.m15050a("AppLovinAdService", "Tracking Custom Tabs navigation aborted on ad...");
        }
        maybeSubmitPersistentPostbacks(abstractC2770b.getCustomTabsNavigationAbortedPostbacks());
    }

    public void trackCustomTabsNavigationFailed(AbstractC2770b abstractC2770b) {
        if (C2803p.m15039a()) {
            this.f25493b.m15050a("AppLovinAdService", "Tracking Custom Tabs navigation failed on ad...");
        }
        maybeSubmitPersistentPostbacks(abstractC2770b.getCustomTabsNavigationFailedPostbacks());
    }

    public void trackCustomTabsNavigationFinished(AbstractC2770b abstractC2770b) {
        if (C2803p.m15039a()) {
            this.f25493b.m15050a("AppLovinAdService", "Tracking Custom Tabs navigation finished on ad...");
        }
        maybeSubmitPersistentPostbacks(abstractC2770b.getCustomTabsNavigationFinishedPostbacks());
    }

    public void trackCustomTabsNavigationStarted(AbstractC2770b abstractC2770b) {
        if (C2803p.m15039a()) {
            this.f25493b.m15050a("AppLovinAdService", "Tracking Custom Tabs navigation started on ad...");
        }
        maybeSubmitPersistentPostbacks(abstractC2770b.getCustomTabsNavigationStartedPostbacks());
    }

    public void trackCustomTabsTabHidden(AbstractC2770b abstractC2770b) {
        if (C2803p.m15039a()) {
            this.f25493b.m15050a("AppLovinAdService", "Tracking Custom Tabs tab hidden on ad...");
        }
        maybeSubmitPersistentPostbacks(abstractC2770b.getCustomTabsTabHiddenPostbacks());
    }

    public void trackCustomTabsTabShown(AbstractC2770b abstractC2770b) {
        if (C2803p.m15039a()) {
            this.f25493b.m15050a("AppLovinAdService", "Tracking Custom Tabs tab shown on ad...");
        }
        maybeSubmitPersistentPostbacks(abstractC2770b.getCustomTabsTabShownPostbacks());
    }

    public void trackFullScreenAdClosed(AbstractC2770b abstractC2770b, long j, List<Long> list, long j2, boolean z, int i) {
        if (abstractC2770b == null) {
            if (C2803p.m15039a()) {
                this.f25493b.m15053b("AppLovinAdService", "Unable to track ad closed. No ad specified.");
                return;
            }
            return;
        }
        if (C2803p.m15039a()) {
            this.f25493b.m15050a("AppLovinAdService", "Tracking ad closed...");
        }
        List<C2562e> m14369e = abstractC2770b.m14369e();
        if (m14369e == null || m14369e.isEmpty()) {
            if (C2803p.m15039a()) {
                this.f25493b.m15057k("AppLovinAdService", "Unable to track ad closed for AD #" + abstractC2770b.getAdIdNumber() + ". Missing ad close tracking URL." + abstractC2770b.getAdIdNumber());
                return;
            }
            return;
        }
        for (C2562e c2562e : m14369e) {
            String m14153a = m14153a(c2562e.m12122c(), j, j2, list, abstractC2770b.m14402w(), z, i);
            String m14153a2 = m14153a(c2562e.m12120a(), j, j2, list, abstractC2770b.m14402w(), z, i);
            if (StringUtils.isValidString(m14153a)) {
                m14159a(new C2562e(m14153a, m14153a2));
            } else if (C2803p.m15039a()) {
                this.f25493b.m15053b("AppLovinAdService", "Failed to parse url: " + c2562e.m12122c());
            }
        }
    }

    public void trackImpression(AbstractC2770b abstractC2770b) {
        if (abstractC2770b == null) {
            if (C2803p.m15039a()) {
                this.f25493b.m15053b("AppLovinAdService", "Unable to track impression click. No ad specified");
            }
        } else {
            if (C2803p.m15039a()) {
                this.f25493b.m15050a("AppLovinAdService", "Tracking impression on ad...");
            }
            maybeSubmitPersistentPostbacks(abstractC2770b.mo14302B());
        }
    }

    public void trackNativeAdCustomTabsNavigationAborted(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        if (C2803p.m15039a()) {
            this.f25493b.m15050a("AppLovinAdService", "Tracking Custom Tabs navigation aborted on native ad...");
        }
        maybeSubmitPersistentPostbacks(appLovinNativeAdImpl.getCustomTabsNavigationAbortedPostbacks());
    }

    public void trackNativeAdCustomTabsNavigationFailed(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        if (C2803p.m15039a()) {
            this.f25493b.m15050a("AppLovinAdService", "Tracking Custom Tabs navigation failed on native ad...");
        }
        maybeSubmitPersistentPostbacks(appLovinNativeAdImpl.getCustomTabsNavigationFailedPostbacks());
    }

    public void trackNativeAdCustomTabsNavigationFinished(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        if (C2803p.m15039a()) {
            this.f25493b.m15050a("AppLovinAdService", "Tracking Custom Tabs navigation finished on native ad...");
        }
        maybeSubmitPersistentPostbacks(appLovinNativeAdImpl.getCustomTabsNavigationFinishedPostbacks());
    }

    public void trackNativeAdCustomTabsNavigationStarted(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        if (C2803p.m15039a()) {
            this.f25493b.m15050a("AppLovinAdService", "Tracking Custom Tabs navigation started on native ad...");
        }
        maybeSubmitPersistentPostbacks(appLovinNativeAdImpl.getCustomTabsNavigationStartedPostbacks());
    }

    public void trackNativeAdCustomTabsTabHidden(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        if (C2803p.m15039a()) {
            this.f25493b.m15050a("AppLovinAdService", "Tracking Custom Tabs tab hidden on native ad...");
        }
        maybeSubmitPersistentPostbacks(appLovinNativeAdImpl.getCustomTabsTabHiddenPostbacks());
    }

    public void trackNativeAdCustomTabsTabShown(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        if (C2803p.m15039a()) {
            this.f25493b.m15050a("AppLovinAdService", "Tracking Custom Tabs tab shown on native ad...");
        }
        maybeSubmitPersistentPostbacks(appLovinNativeAdImpl.getCustomTabsTabShownPostbacks());
    }

    public void trackVideoEnd(AbstractC2770b abstractC2770b, long j, int i, boolean z) {
        if (abstractC2770b == null) {
            if (C2803p.m15039a()) {
                this.f25493b.m15053b("AppLovinAdService", "Unable to track video end. No ad specified");
                return;
            }
            return;
        }
        if (C2803p.m15039a()) {
            this.f25493b.m15050a("AppLovinAdService", "Tracking video end on ad...");
        }
        List<C2562e> m14377i0 = abstractC2770b.m14377i0();
        if (m14377i0 == null || m14377i0.isEmpty()) {
            if (C2803p.m15039a()) {
                this.f25493b.m15057k("AppLovinAdService", "Unable to submit persistent postback for AD #" + abstractC2770b.getAdIdNumber() + ". Missing video end tracking URL.");
                return;
            }
            return;
        }
        String l = Long.toString(System.currentTimeMillis());
        for (C2562e c2562e : m14377i0) {
            if (StringUtils.isValidString(c2562e.m12122c())) {
                String m14152a = m14152a(c2562e.m12122c(), j, i, l, z);
                String m14152a2 = m14152a(c2562e.m12120a(), j, i, l, z);
                if (m14152a != null) {
                    m14159a(new C2562e(m14152a, m14152a2));
                } else if (C2803p.m15039a()) {
                    this.f25493b.m15053b("AppLovinAdService", "Failed to parse url: " + c2562e.m12122c());
                }
            } else if (C2803p.m15039a()) {
                this.f25493b.m15057k("AppLovinAdService", "Requested a postback dispatch for an empty video end URL; nothing to do...");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m14177b(AppLovinError appLovinError, AppLovinAdLoadListener appLovinAdLoadListener) {
        AppLovinSdkUtils.runOnUiThread(true, new RunnableC0400G7(this, appLovinError, appLovinAdLoadListener, 3));
    }

    /* renamed from: c */
    private void m14180c(AppLovinError appLovinError, AppLovinAdLoadListener appLovinAdLoadListener) {
        if (appLovinAdLoadListener instanceof InterfaceC2729q2) {
            ((InterfaceC2729q2) appLovinAdLoadListener).failedToReceiveAdV2(appLovinError);
        } else {
            appLovinAdLoadListener.failedToReceiveAd(appLovinError.getCode());
        }
    }

    public void loadNextAd(String str, AppLovinAdSize appLovinAdSize, AppLovinAdLoadListener appLovinAdLoadListener) {
        if (C2803p.m15039a()) {
            this.f25493b.m15050a("AppLovinAdService", "Loading next ad of zone {" + str + "} with size " + appLovinAdSize);
        }
        m14169a(C2819u.m15252a(appLovinAdSize, AppLovinAdType.REGULAR, str), appLovinAdLoadListener);
    }

    /* renamed from: b */
    private Uri m14175b(Uri uri, String str) {
        try {
            return Uri.parse(uri.getQueryParameter(str));
        } catch (Throwable th) {
            this.f25492a.m14635Q();
            if (C2803p.m15039a()) {
                this.f25492a.m14635Q().m15057k("AppLovinAdService", "Unable to parse query parameter into Uri: " + str);
            }
            this.f25492a.m14617E().m14049a("AppLovinAdService", "buildDeepLinkPlusUrl", th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m14173a(AppLovinAdLoadListener appLovinAdLoadListener, JSONObject jSONObject, C2819u c2819u, long j, AbstractC2770b abstractC2770b) {
        if (abstractC2770b != null) {
            AppLovinSdkUtils.runOnUiThread(new RunnableC7579l(11, appLovinAdLoadListener, abstractC2770b));
        } else {
            m14160a(new C2619j6(jSONObject, c2819u, j, appLovinAdLoadListener, this.f25492a));
        }
    }

    /* renamed from: b */
    private boolean m14178b() {
        List historicalProcessExitReasons;
        int reason;
        int reason2;
        if (!AbstractC2710p0.m13656b()) {
            return true;
        }
        Context m14609p = C2782l.m14609p();
        historicalProcessExitReasons = ((ActivityManager) m14609p.getSystemService("activity")).getHistoricalProcessExitReasons(m14609p.getPackageName(), 0, 1);
        ApplicationExitInfo m6585i = AbstractC1204S2.m6585i(historicalProcessExitReasons.get(0));
        reason = m6585i.getReason();
        if (reason == 10) {
            return true;
        }
        reason2 = m6585i.getReason();
        return reason2 == 11;
    }

    /* renamed from: a */
    private void m14169a(C2819u c2819u, AppLovinAdLoadListener appLovinAdLoadListener) {
        if (c2819u == null) {
            throw new IllegalArgumentException("No zone specified");
        }
        if (appLovinAdLoadListener != null) {
            this.f25492a.m14635Q();
            if (C2803p.m15039a()) {
                this.f25492a.m14635Q().m15050a("AppLovinAdService", "Loading next ad of zone {" + c2819u + "}...");
            }
            C2758c m14150a = m14150a(c2819u);
            synchronized (m14150a.f25500a) {
                try {
                    m14150a.f25503d.add(appLovinAdLoadListener);
                    if (!m14150a.f25501b) {
                        m14150a.f25501b = true;
                        m14168a(c2819u, new C2757b(m14150a));
                    } else if (C2803p.m15039a()) {
                        this.f25493b.m15050a("AppLovinAdService", "Already waiting on an ad load...");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        throw new IllegalArgumentException("No callback specified");
    }

    /* renamed from: a */
    private void m14160a(AbstractRunnableC2695n5 abstractRunnableC2695n5) {
        if (!this.f25492a.m14616D0()) {
            C2803p.m15048j("AppLovinSdk", "Attempted to load ad before SDK initialization. Please wait until after the SDK has initialized, e.g. AppLovinSdk.initializeSdk(Context, SdkInitializationListener).");
        }
        this.f25492a.m14675c();
        this.f25492a.m14706s0().m12642a(abstractRunnableC2695n5, C2609i6.b.CORE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m14170a(AppLovinAd appLovinAd, AppLovinAdLoadListener appLovinAdLoadListener) {
        AppLovinSdkUtils.runOnUiThread(true, new RunnableC0400G7(this, appLovinAdLoadListener, appLovinAd, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m14172a(AppLovinAdLoadListener appLovinAdLoadListener, AppLovinAd appLovinAd) {
        try {
            appLovinAdLoadListener.adReceived(appLovinAd);
        } catch (Throwable th) {
            C2803p.m15043c("AppLovinAdService", "Unable to notify listener about a newly loaded ad", th);
            this.f25492a.m14617E().m14049a("AppLovinAdService", "notifyAdLoadedCallback", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m14166a(AppLovinError appLovinError, AppLovinAdLoadListener appLovinAdLoadListener) {
        try {
            m14180c(appLovinError, appLovinAdLoadListener);
        } catch (Throwable th) {
            C2803p.m15043c("AppLovinAdService", "Unable to notify listener about ad load failure", th);
            this.f25492a.m14617E().m14049a("AppLovinAdService", "notifyAdLoadFailedCallback".concat(appLovinAdLoadListener instanceof InterfaceC2729q2 ? "V2" : ""), th);
        }
    }

    /* renamed from: a */
    private void m14158a(C2508a c2508a, Uri uri, Context context) {
        AbstractC2770b m11698g = c2508a.m11698g();
        if (AbstractC2734q7.m13869a(uri)) {
            m14157a(uri, m11698g, c2508a.m11700i(), c2508a, context, this.f25492a);
        } else if (m11698g != null && m11698g.isCustomTabsEnabled()) {
            this.f25492a.m14610A().m12335a(uri, c2508a, this.f25492a.m14714w0());
        } else {
            AbstractC2734q7.m13875b(uri, m11698g, context, this.f25492a);
        }
    }

    /* renamed from: a */
    private void m14167a(AbstractC2770b abstractC2770b, AppLovinAdView appLovinAdView, C2508a c2508a, Uri uri) {
        Context context;
        if (((Boolean) this.f25492a.m14652a(C2548c5.f23826w)).booleanValue()) {
            context = AbstractC2621j8.m12757b(appLovinAdView, this.f25492a);
            if (context == null) {
                context = appLovinAdView.getContext();
            }
        } else {
            context = appLovinAdView.getContext();
        }
        Context context2 = context;
        if (AbstractC2734q7.m13869a(uri)) {
            m14157a(uri, abstractC2770b, appLovinAdView, c2508a, context2, this.f25492a);
        } else if (abstractC2770b != null && abstractC2770b.isCustomTabsEnabled()) {
            this.f25492a.m14610A().m12335a(uri, c2508a, this.f25492a.m14714w0());
        } else {
            m14156a(uri, abstractC2770b, appLovinAdView, c2508a, context2);
        }
    }

    /* renamed from: a */
    private String m14152a(String str, long j, int i, String str2, boolean z) {
        try {
            if (!StringUtils.isValidString(str)) {
                return null;
            }
            if (i < 0 || i > 100) {
                i = 0;
            }
            return Uri.parse(str).buildUpon().appendQueryParameter("et_s", Long.toString(j)).appendQueryParameter("pv", Integer.toString(i)).appendQueryParameter("vid_ts", str2).appendQueryParameter("uvs", Boolean.toString(z)).build().toString();
        } catch (Throwable th) {
            if (C2803p.m15039a()) {
                this.f25493b.m15051a("AppLovinAdService", "Unknown error parsing the video end url: " + str, th);
            }
            this.f25492a.m14617E().m14049a("AppLovinAdService", "buildVideoEndUrl", th);
            return null;
        }
    }

    /* renamed from: a */
    private void m14156a(Uri uri, AbstractC2770b abstractC2770b, AppLovinAdView appLovinAdView, C2508a c2508a, Context context) {
        if (AbstractC2734q7.m13875b(uri, abstractC2770b, context, this.f25492a)) {
            AbstractC2850x2.m15581b(c2508a.m11696e(), abstractC2770b, appLovinAdView);
        }
        c2508a.m11705v();
    }

    /* renamed from: a */
    private void m14157a(Uri uri, AbstractC2770b abstractC2770b, AppLovinAdView appLovinAdView, C2508a c2508a, Context context, C2782l c2782l) {
        if (uri != null && StringUtils.isValidString(uri.getQuery())) {
            Uri m14175b = m14175b(uri, "primaryUrl");
            List m14154a = m14154a(uri, "primaryTrackingUrl");
            Uri m14175b2 = m14175b(uri, "fallbackUrl");
            List m14154a2 = m14154a(uri, "fallbackTrackingUrl");
            if (m14175b == null && m14175b2 == null) {
                c2782l.m14635Q();
                if (C2803p.m15039a()) {
                    c2782l.m14635Q().m15053b("AppLovinAdService", "Failed to parse both primary and backup URLs for Deep Link+ command");
                    return;
                }
                return;
            }
            if (!m14174a(m14175b, AdaptyUiDialog.PRIMARY_ACTION, m14154a, abstractC2770b, appLovinAdView, c2508a, context, c2782l)) {
                m14174a(m14175b2, "backup", m14154a2, abstractC2770b, appLovinAdView, c2508a, context, c2782l);
            }
            if (c2508a != null) {
                c2508a.m11705v();
                return;
            }
            return;
        }
        c2782l.m14635Q();
        if (C2803p.m15039a()) {
            c2782l.m14635Q().m15053b("AppLovinAdService", "Failed to execute Deep Link+ command - no query parameters found");
        }
    }

    /* renamed from: a */
    private boolean m14174a(Uri uri, String str, List list, AbstractC2770b abstractC2770b, AppLovinAdView appLovinAdView, C2508a c2508a, Context context, C2782l c2782l) {
        c2782l.m14635Q();
        if (C2803p.m15039a()) {
            c2782l.m14635Q().m15050a("AppLovinAdService", "Opening " + str + " URL: " + uri);
        }
        boolean m13875b = AbstractC2734q7.m13875b(uri, abstractC2770b, context, c2782l);
        if (m13875b) {
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                c2782l.m14635Q().m15050a("AppLovinAdService", "URL opened successfully, dispatching tracking URLs: " + list);
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                c2782l.m14688i0().dispatchPostbackAsync(((Uri) it.next()).toString(), null);
            }
            if (c2508a != null) {
                AbstractC2850x2.m15581b(c2508a.m11696e(), abstractC2770b, appLovinAdView);
                return m13875b;
            }
        } else {
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                c2782l.m14635Q().m15053b("AppLovinAdService", "URL failed to open");
            }
        }
        return m13875b;
    }

    /* renamed from: a */
    private List m14154a(Uri uri, String str) {
        List<String> queryParameters = uri.getQueryParameters(str);
        ArrayList arrayList = new ArrayList(queryParameters.size());
        Iterator<String> it = queryParameters.iterator();
        while (it.hasNext()) {
            try {
                arrayList.add(Uri.parse(it.next()));
            } catch (Throwable th) {
                this.f25492a.m14635Q();
                if (C2803p.m15039a()) {
                    this.f25492a.m14635Q().m15057k("AppLovinAdService", "Unable to parse query parameter into Uri: " + str);
                }
                this.f25492a.m14617E().m14049a("AppLovinAdService", "buildDeepLinkPlusUrlList", th);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private String m14153a(String str, long j, long j2, List list, String str2, boolean z, int i) {
        if (!StringUtils.isValidString(str)) {
            return null;
        }
        Uri.Builder appendQueryParameter = Uri.parse(str).buildUpon().appendQueryParameter("et_ms", Long.toString(j)).appendQueryParameter("vs_ms", Long.toString(j2));
        if (list != null && list.size() > 0) {
            appendQueryParameter.appendQueryParameter("ec_ms", list.toString());
        }
        if (StringUtils.isValidString(str2)) {
            appendQueryParameter.appendQueryParameter("ds", str2);
        }
        if (i != C2780j.f25680h) {
            appendQueryParameter.appendQueryParameter("musw_ch", Boolean.toString(z));
            appendQueryParameter.appendQueryParameter("musw_st", Boolean.toString(C2780j.m14534a(i)));
        }
        return appendQueryParameter.build().toString();
    }

    /* renamed from: a */
    private void m14155a() {
        Map<String, String> tryToStringMap;
        if (C2803p.m15039a()) {
            this.f25493b.m15050a("AppLovinAdService", "Tracking app killed during ad from previous run.");
        }
        String str = (String) this.f25492a.m14668b(C2568e5.f24003Q);
        if (TextUtils.isEmpty(str)) {
            if (C2803p.m15039a()) {
                this.f25493b.m15050a("AppLovinAdService", "Couldn't get last ad data. Tracking event with empty data.");
            }
            tryToStringMap = null;
        } else {
            tryToStringMap = JsonUtils.tryToStringMap(JsonUtils.jsonObjectFromJsonString(str, new JSONObject()));
        }
        this.f25492a.m14617E().m12568d(C2595h2.f24273T0, tryToStringMap);
        String str2 = (String) this.f25492a.m14668b(C2568e5.f24002P);
        if (str2 != null) {
            JSONObject jsonObjectFromJsonString = JsonUtils.jsonObjectFromJsonString(str2, null);
            String string = JsonUtils.getString(jsonObjectFromJsonString, "app_killed_postback_url", null);
            String string2 = JsonUtils.getString(jsonObjectFromJsonString, "app_killed_postback_backup_url", null);
            Long l = (Long) this.f25492a.m14668b(C2568e5.f24001O);
            if (l != null) {
                string = StringUtils.appendQueryParameter(string, "imp_duration_ms", String.valueOf(l));
                string2 = StringUtils.appendQueryParameter(string2, "imp_duration_ms", String.valueOf(l));
            }
            m14159a(new C2562e(string, string2));
            return;
        }
        if (C2803p.m15039a()) {
            this.f25493b.m15057k("AppLovinAdService", "Unable to track app killed during ad from previous run. Missing app killed tracking URLs.");
        }
    }

    /* renamed from: a */
    private void m14159a(C2562e c2562e) {
        if (StringUtils.isValidString(c2562e.m12122c())) {
            this.f25492a.m14686h0().m14950e(C2800d.m14953b().m14993d(c2562e.m12122c()).m14983a(StringUtils.isValidString(c2562e.m12120a()) ? c2562e.m12120a() : null).m14984a(c2562e.m12121b()).m14985a(false).m14989b(c2562e.m12123d()).m14986a());
        } else if (C2803p.m15039a()) {
            this.f25493b.m15057k("AppLovinAdService", "Requested a postback dispatch for a null URL; nothing to do...");
        }
    }

    /* renamed from: a */
    private void m14168a(final C2819u c2819u, final C2757b c2757b) {
        AppLovinAdImpl m14487e = this.f25492a.m14689j().m14487e(c2819u);
        if (m14487e != null && !m14487e.isExpired()) {
            if (C2803p.m15039a()) {
                this.f25493b.m15050a("AppLovinAdService", "Using pre-loaded ad: " + m14487e + " for " + c2819u);
            }
            c2757b.adReceived(m14487e);
            return;
        }
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        MaxAdFormat m15265d = c2819u.m15265d();
        if (((Boolean) this.f25492a.m14652a(C2548c5.f23648c1)).booleanValue() && m15265d != null && m15265d.isFullscreenAd()) {
            this.f25492a.m14687i().m14476a(c2819u, new C2775e.a() { // from class: com.applovin.impl.sdk.t
                @Override // com.applovin.impl.sdk.C2775e.a
                /* renamed from: a */
                public final void mo14480a(AbstractC2770b abstractC2770b) {
                    AppLovinAdServiceImpl.this.m14162a(c2757b, c2819u, elapsedRealtime, abstractC2770b);
                }
            });
        } else {
            m14160a(new C2559d6(c2819u, elapsedRealtime, c2757b, this.f25492a));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m14162a(final C2757b c2757b, C2819u c2819u, long j, final AbstractC2770b abstractC2770b) {
        if (abstractC2770b != null) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.s
                @Override // java.lang.Runnable
                public final void run() {
                    AppLovinAdServiceImpl.C2757b.this.adReceived(abstractC2770b);
                }
            });
        } else {
            m14160a(new C2559d6(c2819u, j, c2757b, this.f25492a));
        }
    }

    /* renamed from: a */
    private C2758c m14150a(C2819u c2819u) {
        C2758c c2758c;
        synchronized (this.f25495d) {
            try {
                c2758c = (C2758c) this.f25494c.get(c2819u);
                if (c2758c == null) {
                    c2758c = new C2758c();
                    this.f25494c.put(c2819u, c2758c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c2758c;
    }
}
