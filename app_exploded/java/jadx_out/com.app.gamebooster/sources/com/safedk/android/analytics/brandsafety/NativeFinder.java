package com.safedk.android.analytics.brandsafety;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StatsReporter;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.ScreenshotHelper;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.internal.C5649b;
import com.safedk.android.utils.C5663e;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.LinkedHashSetWithItemLimit;
import com.safedk.android.utils.Logger;
import com.unity3d.services.UnityAdsConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class NativeFinder extends AbstractC5572b {

    /* renamed from: I */
    public static final int f39011I = 5;

    /* renamed from: J */
    protected static final long f39012J = 1000;

    /* renamed from: K */
    protected static final long f39013K = 500;

    /* renamed from: L */
    private static final String f39014L = "NativeFinder";

    /* renamed from: M */
    private static final long f39015M = 10;

    /* renamed from: Q */
    private static final Map<String, WeakReference<ViewGroup>> f39016Q = new HashMap();

    /* renamed from: R */
    private static final Map<String, WeakReference<ViewGroup>> f39017R = new HashMap();

    /* renamed from: S */
    private static final Map<String, String> f39018S = new HashMap();

    /* renamed from: N */
    private final LinkedHashSetWithItemLimit<String> f39019N;

    /* renamed from: O */
    private final Map<C5617d, C5633t> f39020O;

    /* renamed from: P */
    private final Map<String, C5629p> f39021P;

    public NativeFinder(int maxAttemptsToCaptureImage) {
        super(BrandSafetyUtils.AdType.NATIVE, Collections.singletonList("NATIVE"), f39014L, maxAttemptsToCaptureImage);
        this.f39019N = new LinkedHashSetWithItemLimit<>(10L);
        this.f39020O = new HashMap();
        this.f39021P = new HashMap();
    }

    @Override // com.safedk.android.analytics.brandsafety.AbstractC5572b
    /* renamed from: a */
    protected C5573c mo25302a(String str, String str2, String str3, BrandSafetyUtils.ScreenShotOrientation screenShotOrientation, String str4, String str5) {
        return new C5633t(str, str2, str3, screenShotOrientation, str4, str5);
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage message) {
        String string;
        String str;
        if (SafeDK.getInstance() == null || !SafeDK.getInstance().m25143p() || SafeDK.getInstance() == null || !SafeDK.getInstance().m25145r()) {
            return;
        }
        try {
            Bundle messageData = message.getMessageData();
            if (messageData.containsKey("revenue_event") && messageData.containsKey("ad_format") && this.f39107b.contains(messageData.getString("ad_format"))) {
                Logger.m26788d(f39014L, "Revenue event detected : ", messageData);
                string = "revenue_event";
            } else {
                string = messageData.getString("type");
            }
            String string2 = messageData.getString("ad_format");
            String string3 = messageData.getString(BrandSafetyEvent.f40643k);
            String string4 = messageData.getString(BrandSafetyEvent.f40644l);
            String m25436o = BrandSafetyUtils.m25436o(messageData.getString("ad_view"));
            String string5 = messageData.getString("id", null);
            if (string5 == null) {
                Logger.m26788d(f39014L, "No eventId in data bundle, cannot match");
            }
            String string6 = messageData.getString(BrandSafetyEvent.f40617ad);
            String m25917c = CreativeInfoManager.m25917c(string6);
            long currentTimeMillis = System.currentTimeMillis();
            long m26980b = C5672n.m26980b(currentTimeMillis);
            if (messageData.containsKey("creative_id")) {
                str = messageData.getString("creative_id");
            } else {
                str = null;
            }
            if (this.f39107b.contains(string2)) {
                Logger.m26788d(f39014L, "Max message received, package: ", m25917c, ", ts (seconds): ", Long.valueOf(m26980b), ", message received: ", message.getMessageData(), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                String str2 = str;
                C5617d c5617d = new C5617d(string4, string3, string5, m25917c, string6, BrandSafetyUtils.AdType.NATIVE);
                if ("WILL_DISPLAY".equals(string)) {
                    if (m25917c != null && m25658f(string6, m25917c)) {
                        Logger.m26788d(f39014L, "WILL_DISPLAY event for package=", m25917c, ", key=", c5617d, ", view address=", m25436o, ", slot count=", Integer.valueOf(this.f39109d));
                        CreativeInfoManager.m25893a(m25917c, string3, str2, string5, string2);
                        m25678a(string5, C5626m.f40470f, new C5626m.a(C5626m.f40442L, BrandSafetyUtils.m25436o(messageData.getString("ad_view"))));
                    }
                    m25643a(string6, m25917c, str2, c5617d, m25436o, messageData, currentTimeMillis);
                    return;
                }
                if ("revenue_event".equals(string)) {
                    if (m25917c != null && m25658f(string6, m25917c)) {
                        Logger.m26788d(f39014L, "REVENUE_EVENT event for package=", m25917c, ", key=", c5617d, ", view address=", m25436o, ", slot count=", Integer.valueOf(this.f39109d));
                        m25678a(string5, C5626m.f40475k, new C5626m.a("typ", messageData.getString("revenue_event")));
                    }
                    m25642a(string6, m25917c, str2, c5617d, m25436o, messageData);
                    return;
                }
                if ("DID_CLICKED".equals(string)) {
                    if (m25658f(string6, m25917c)) {
                        m25678a(string5, C5626m.f40472h, new C5626m.a[0]);
                        if (this.f39020O.get(c5617d) != null) {
                            Object[] objArr = new Object[4];
                            objArr[0] = "DID_CLICKED event for package=";
                            if (m25917c != null) {
                                string6 = m25917c;
                            }
                            objArr[1] = string6;
                            objArr[2] = ", slot count=";
                            objArr[3] = Integer.valueOf(this.f39109d);
                            Logger.m26788d(f39014L, objArr);
                            m25651c(c5617d);
                        }
                        return;
                    }
                    return;
                }
                if ("WILL_LOAD".equals(string)) {
                    if (m25917c != null && m25658f(string6, m25917c)) {
                        Logger.m26788d(f39014L, "WILL_LOAD event for package=", m25917c, ", key=", c5617d, ", slot count=", Integer.valueOf(this.f39109d));
                        m25678a(string5, C5626m.f40468d, new C5626m.a(C5626m.f40444N, string6));
                        return;
                    }
                    return;
                }
                if ("DID_HIDE".equals(string)) {
                    if (m25917c != null && m25658f(string6, m25917c)) {
                        Logger.m26788d(f39014L, "DID_HIDE event for package=", m25917c, ", key=", c5617d, ", slot count=", Integer.valueOf(this.f39109d));
                        m25678a(string5, C5626m.f40473i, new C5626m.a[0]);
                        m25635a(c5617d);
                        return;
                    }
                    return;
                }
                if ("DID_LOAD".equals(string)) {
                    if (m25917c != null && m25658f(string6, m25917c)) {
                        Logger.m26788d(f39014L, "DID_LOAD event for package=", m25917c, ", key=", c5617d, ", slot count=", Integer.valueOf(this.f39109d));
                        m25678a(string5, C5626m.f40469e, new C5626m.a(C5626m.f40444N, string6));
                        return;
                    }
                    return;
                }
                if ("DID_DISPLAY".equals(string)) {
                    if (m25917c != null && m25658f(string6, m25917c)) {
                        Logger.m26788d(f39014L, "DID_DISPLAY event for package=", m25917c, ", key=", c5617d, ", slot count=", Integer.valueOf(this.f39109d));
                        m25678a(string5, C5626m.f40471g, new C5626m.a[0]);
                        m25641a(m25917c, c5617d, str2, messageData, currentTimeMillis);
                        return;
                    }
                    return;
                }
                if ("DID_FAIL_DISPLAY".equals(string) && m25917c != null && m25658f(string6, m25917c)) {
                    Logger.m26788d(f39014L, "DID_FAIL_DISPLAY event for package=", m25917c, ", key=", c5617d, ", slot count=", Integer.valueOf(this.f39109d));
                    m25678a(string5, C5626m.f40474j, new C5626m.a[0]);
                    m25648b(c5617d);
                }
            }
        } catch (Throwable th) {
            Logger.m26790e(f39014L, "on message received exception", th);
        }
    }

    /* renamed from: a */
    private void m25643a(String str, String str2, String str3, C5617d c5617d, String str4, Bundle bundle, long j) {
        if (this.f39019N.contains(c5617d.f40312c)) {
            Logger.m26788d(f39014L, "handle WILL_DISPLAY - impression with id ", c5617d.f40312c, " has already been reported, ignoring.");
            return;
        }
        Activity foregroundActivity = C5649b.getInstance().getForegroundActivity();
        int m25391b = BrandSafetyUtils.m25391b(this.f39108c);
        synchronized (this.f39101C) {
            Logger.m26788d(f39014L, "handle WILL_DISPLAY - image count for ", this.f39108c.name(), " is ", Integer.valueOf(m25391b), ", impressions to report(", Integer.valueOf(this.f39101C.keySet().size()), ") = ", this.f39101C.keySet());
        }
        if (m25658f(str, str2)) {
            C5633t c5633t = this.f39020O.get(c5617d);
            if (c5633t == null) {
                c5633t = m25627a(foregroundActivity, str2, c5617d.f40312c, bundle);
                synchronized (this.f39020O) {
                    this.f39020O.put(c5617d, c5633t);
                }
                Logger.m26788d(f39014L, "New activity native created for ", str2, ", native key is ", c5617d, ", current activity native size is ", Integer.valueOf(this.f39020O.size()));
            } else {
                if (c5633t.f39135A == null) {
                    c5633t.f39135A = bundle;
                }
                if (c5633t.f39136B == null || c5633t.f39137C == null) {
                    c5633t.m25729a(m25680a(foregroundActivity));
                }
            }
            c5633t.f39145K = TextUtils.isEmpty(str4) ? null : str4;
            c5633t.f40542W = true;
            c5633t.f40549ad = true;
            c5633t.f40550ae = j;
            m25639a(c5633t, false, "handleWillDisplay");
            RunnableC5570a runnableC5570a = new RunnableC5570a(c5633t, c5617d, this.f39110e);
            c5633t.f40546aa = this.f39103E.scheduleWithFixedDelay(runnableC5570a, 500L, SafeDK.getInstance().m25113Z() * 1000, TimeUnit.MILLISECONDS);
            c5633t.f40548ac = runnableC5570a;
            m25638a(c5633t, c5617d);
            m25626a(c5633t, c5617d, (WeakReference<ViewGroup>) m25625a(c5617d, str4, false).first);
            return;
        }
        this.f39109d++;
    }

    /* renamed from: a */
    private C5629p m25626a(C5633t c5633t, C5617d c5617d, WeakReference<ViewGroup> weakReference) {
        C5629p remove;
        if (weakReference != null && weakReference.get() != null) {
            c5633t.f40554ai = true;
            synchronized (this.f39021P) {
                remove = this.f39021P.remove(c5633t.f39145K);
                Logger.m26788d(f39014L, "try setting pending info - view address: ", c5633t.f39145K, " matching info: ", remove);
                if (remove != null) {
                    m25647a(c5617d.f40310a, c5617d.f40314e, remove);
                }
            }
            return remove;
        }
        Logger.m26788d(f39014L, "try setting pending info - ad view reference not valid: ref=", weakReference);
        return null;
    }

    /* renamed from: a */
    private Pair<WeakReference<ViewGroup>, String> m25625a(C5617d c5617d, String str, boolean z) {
        WeakReference<ViewGroup> weakReference;
        synchronized (NativeFinder.class) {
            weakReference = f39016Q.get(c5617d.f40312c);
            if (TextUtils.isEmpty(str) && weakReference != null && weakReference.get() != null) {
                str = BrandSafetyUtils.m25366a(weakReference.get());
            }
            if (!TextUtils.isEmpty(str) && (weakReference == null || weakReference.get() == null)) {
                weakReference = z ? f39017R.remove(str) : f39017R.get(str);
                if (weakReference != null && weakReference.get() != null) {
                    Logger.m26788d(f39014L, "get ad view ref - native ad view found: ", weakReference.get(), " for event ID: ", c5617d.f40312c);
                    m25655a(c5617d.f40312c, c5617d.f40313d, weakReference.get());
                }
            } else if (z) {
                f39017R.remove(str);
            }
        }
        return new Pair<>(weakReference, str);
    }

    /* renamed from: a */
    private void m25642a(String str, String str2, String str3, C5617d c5617d, String str4, Bundle bundle) {
        AdNetworkDiscovery m25939j;
        CreativeInfo mo25769a;
        Activity foregroundActivity = C5649b.getInstance().getForegroundActivity();
        if (this.f39019N.contains(c5617d.f40312c)) {
            Logger.m26788d(f39014L, "handle REVENUE_EVENT - impression with id ", c5617d.f40312c, " has already been reported, ignoring.");
            return;
        }
        Pair<WeakReference<ViewGroup>, String> m25625a = m25625a(c5617d, str4, true);
        WeakReference<ViewGroup> weakReference = (WeakReference) m25625a.first;
        String str5 = (String) m25625a.second;
        m25640a(str5, c5617d);
        if (m25658f(str, str2)) {
            C5633t c5633t = this.f39020O.get(c5617d);
            if (c5633t == null) {
                c5633t = m25627a(foregroundActivity, str2, c5617d.f40312c, bundle);
                synchronized (this.f39020O) {
                    this.f39020O.put(c5617d, c5633t);
                }
                Logger.m26788d(f39014L, "New activity native created for ", str2, ", native key is ", c5617d, ", current activity natives size is ", Integer.valueOf(this.f39020O.size()));
            } else {
                if (c5633t.f39135A == null) {
                    c5633t.f39135A = bundle;
                }
                if (c5633t.f39136B == null || c5633t.f39137C == null) {
                    c5633t.m25729a(m25680a(foregroundActivity));
                }
            }
            if (bundle.getString("revenue_event") != null) {
                c5633t.f39150P = bundle.getString("revenue_event");
            } else {
                c5633t.f39150P = "unknown";
            }
            if (c5633t.f39145K == null) {
                c5633t.f39145K = TextUtils.isEmpty(str5) ? null : str5;
                synchronized (NativeFinder.class) {
                    f39018S.put(str5, str2);
                }
            }
            c5633t.f39147M = str3;
            C5629p m25626a = m25626a(c5633t, c5617d, weakReference);
            if (m25626a == null && (m25939j = CreativeInfoManager.m25939j(c5617d.f40313d)) != null && (mo25769a = m25939j.mo25769a((Object) c5617d.f40312c)) != null && mo25769a.m26325X() == null) {
                m25626a = new C5629p(mo25769a, CreativeInfo.f40196y);
                Logger.m26787d(f39014L, Logger.FeatureTag.CI_MATCHING, "set CI details - try to match by event ID: ", c5617d.f40312c, " matching info: ", m25626a);
                m25647a(c5617d.f40310a, c5617d.f40314e, m25626a);
            }
            if (m25626a == null) {
                m25639a(c5633t, false, "handleRevenueEvent");
            }
            Logger.m26788d(f39014L, "Revenue event set to ", bundle.getString("revenue_event"), " for eventId ", c5617d.f40312c);
            c5633t.f40542W = true;
            return;
        }
        this.f39109d++;
    }

    /* renamed from: a */
    private void m25641a(String str, C5617d c5617d, String str2, Bundle bundle, long j) {
        if (this.f39019N.contains(c5617d.f40312c)) {
            Logger.m26788d(f39014L, "handle DID_DISPLAY - impression with id ", c5617d.f40312c, " has already been reported, ignoring. ");
            return;
        }
        Logger.m26788d(f39014L, "handle DID_DISPLAY package=", str, " key=", c5617d);
        Activity foregroundActivity = C5649b.getInstance().getForegroundActivity();
        C5633t c5633t = this.f39020O.get(c5617d);
        if (c5633t != null) {
            Logger.m26788d(f39014L, "Native info already exists, package=", str, " activity native=", c5633t);
            c5633t.f39171z = this.f39109d;
            if (c5633t.f39136B == null || c5633t.f39137C == null) {
                c5633t.m25729a(m25680a(foregroundActivity));
            }
        } else {
            c5633t = m25627a(foregroundActivity, str, c5617d.f40312c, bundle);
            synchronized (this.f39020O) {
                this.f39020O.put(c5617d, c5633t);
            }
            Logger.m26788d(f39014L, "New activity native created for ", str, ", key=", c5617d, ", current activity ads size=", Integer.valueOf(this.f39020O.size()));
        }
        c5633t.f39147M = str2;
        c5633t.f40551af = j;
        m25639a(c5633t, false, "handleDidDisplay");
    }

    /* renamed from: a */
    private void m25635a(C5617d c5617d) {
        synchronized (this.f39020O) {
            C5633t remove = this.f39020O.remove(c5617d);
            if (remove != null) {
                Logger.m26788d(f39014L, "handle DID_HIDE, placementId=", c5617d.f40311b);
                remove.f40544Y = true;
            }
        }
    }

    /* renamed from: b */
    private void m25648b(C5617d c5617d) {
        C5633t c5633t = this.f39020O.get(c5617d);
        if (c5633t != null) {
            c5633t.f39148N = true;
        }
    }

    /* renamed from: c */
    private void m25651c(C5617d c5617d) {
        Logger.m26788d(f39014L, "handle DID_CLICKED started");
        C5633t c5633t = this.f39020O.get(c5617d);
        if (c5633t != null) {
            c5633t.m25728a(true);
            m25639a(c5633t, false, "handleDidClicked");
        }
    }

    /* renamed from: a */
    private C5633t m25627a(Activity activity, String str, String str2, Bundle bundle) {
        String lowerCase = BrandSafetyUtils.m25405c().name().toLowerCase();
        this.f39109d++;
        Logger.m26788d(f39014L, "slot number incremented to ", Integer.valueOf(this.f39109d), ", eventId is ", str2, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        C5633t c5633t = new C5633t(m25680a(activity), str, this.f39109d, lowerCase, bundle, str2);
        c5633t.f40547ab = new WeakReference<>(activity);
        return c5633t;
    }

    /* renamed from: f */
    protected boolean m25658f(String str, String str2) {
        boolean m25904a = CreativeInfoManager.m25904a(str2, AdNetworkConfiguration.SUPPORTS_NATIVE_IMPRESSION_TRACKING, false);
        String m25870a = CreativeInfoManager.m25870a(str2, AdNetworkConfiguration.AD_NETWORK_TO_IGNORE, (String) null);
        Logger.m26788d(f39014L, "sdk ", str2, ": config item SUPPORTS_NATIVE_IMPRESSION_TRACKING is ", Boolean.valueOf(m25904a), ", config item AD_NETWORK_TO_IGNORE is ", m25870a, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        if (m25904a && !str.equals(m25870a)) {
            return true;
        }
        Logger.m26788d(f39014L, "Native ads tracking is not supported for this ad network (", str, ")");
        return false;
    }

    /* renamed from: a */
    public void m25655a(final String str, final String str2, final ViewGroup viewGroup) {
        if (C5672n.m26997c()) {
            this.f39103E.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.NativeFinder.1
                @Override // java.lang.Runnable
                public void run() {
                    NativeFinder.this.m25649b(str, str2, viewGroup);
                }
            });
        } else {
            m25649b(str, str2, viewGroup);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m25649b(String str, String str2, ViewGroup viewGroup) {
        if (str != null && str2 != null && viewGroup != null) {
            String m25366a = BrandSafetyUtils.m25366a(viewGroup);
            synchronized (NativeFinder.class) {
                if (!f39016Q.containsKey(str)) {
                    m25678a(str, C5626m.f40476l, new C5626m.a(C5626m.f40442L, m25366a));
                }
                f39016Q.put(str, new WeakReference<>(viewGroup));
                f39018S.put(m25366a, str2);
            }
            Logger.m26788d(f39014L, "add native ad view: ", viewGroup, ", eventId: ", str, ", adViewAddress: ", m25366a, ", sdk: ", str2, ", list size: ", Integer.valueOf(f39016Q.size()), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        }
    }

    /* renamed from: b */
    public void m25656b(final ViewGroup viewGroup) {
        if (C5672n.m26997c()) {
            this.f39103E.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.NativeFinder.2
                @Override // java.lang.Runnable
                public void run() {
                    NativeFinder.this.m25650c(viewGroup);
                }
            });
        } else {
            m25650c(viewGroup);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m25650c(ViewGroup viewGroup) {
        String m25366a = BrandSafetyUtils.m25366a(viewGroup);
        synchronized (NativeFinder.class) {
            f39017R.put(m25366a, new WeakReference<>(viewGroup));
        }
        Logger.m26788d(f39014L, "add native ad view: ", viewGroup, ", list size: ", Integer.valueOf(f39017R.size()));
    }

    /* renamed from: a */
    private void m25640a(String str, C5617d c5617d) {
        ArrayList<C5617d> arrayList;
        C5633t c5633t;
        boolean z;
        Logger.m26788d(f39014L, "report completed event started, view address: ", str, ", key: ", c5617d);
        synchronized (this.f39020O) {
            arrayList = new ArrayList(this.f39020O.keySet());
        }
        for (C5617d c5617d2 : arrayList) {
            if (c5617d2.f40310a.equals(c5617d.f40310a) && !c5617d2.f40312c.equals(c5617d.f40312c) && (c5633t = this.f39020O.get(c5617d2)) != null) {
                if (c5633t.f39145K != null && c5633t.f39145K.equals(str)) {
                    Logger.m26788d(f39014L, "report completed event, same view address: ", c5633t.f39145K, ", event id: ", c5617d2.f40312c);
                    z = true;
                } else {
                    synchronized (NativeFinder.class) {
                        WeakReference<ViewGroup> weakReference = f39016Q.get(c5617d2.f40312c);
                        z = weakReference == null || weakReference.get() == null || weakReference.get().getParent() == null;
                        Logger.m26788d(f39014L, "report completed event, closed view address: ", c5633t.f39145K, ", event id: ", c5617d2.f40312c);
                    }
                }
                if (z) {
                    c5633t.m25726a(C5626m.f40433C, new C5626m.a[0]);
                    m25639a(c5633t, true, "reportCompletedEvents");
                    c5633t.f39154U = true;
                    m25636a(c5633t);
                    synchronized (this.f39020O) {
                        this.f39020O.remove(c5617d2);
                    }
                } else {
                    Logger.m26788d(f39014L, "report completed event skipped, view address: ", c5633t.f39145K, ", event id: ", c5617d2.f40312c);
                }
            }
        }
    }

    /* renamed from: a */
    private void m25638a(final C5633t c5633t, final C5617d c5617d) {
        c5633t.f40545Z = this.f39103E.schedule(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.NativeFinder.3
            @Override // java.lang.Runnable
            public void run() {
                synchronized (NativeFinder.this.f39020O) {
                    NativeFinder.this.m25639a(c5633t, true, "handleWillDisplay:reportTimeout");
                    NativeFinder.this.f39020O.remove(c5617d);
                    NativeFinder.this.m25636a(c5633t);
                }
            }
        }, 5L, TimeUnit.MINUTES);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m25636a(C5633t c5633t) {
        try {
            Logger.m26788d(f39014L, "clean started, currentActivityAds size is ", Integer.valueOf(this.f39020O.size()), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
            if (c5633t != null) {
                Logger.m26788d(f39014L, "clean, adding to reported impressions map. id =  ", c5633t.f39146L);
                this.f39019N.add(c5633t.f39146L);
                c5633t.f40544Y = true;
                if (c5633t.f40545Z != null) {
                    c5633t.f40545Z.cancel(false);
                }
                if (c5633t.f40546aa != null) {
                    c5633t.f40546aa.cancel(false);
                }
                for (C5625l c5625l : c5633t.m25745g()) {
                    if (c5625l.f40408c != null && c5625l.f40408c.f40396b != null) {
                        c5625l.f40409d = c5625l.f40408c.f40396b;
                        Logger.m26788d(f39014L, "clean, set last impression screenshot filename to ", c5625l.f40408c.f40396b);
                    }
                }
                synchronized (NativeFinder.class) {
                    f39016Q.remove(c5633t.f39146L);
                }
                m25683b(c5633t);
            }
        } catch (Throwable th) {
            Logger.m26790e(f39014L, "Error in clean ", th.getMessage(), th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m25639a(com.safedk.android.analytics.brandsafety.C5633t r25, boolean r26, java.lang.String r27) {
        /*
            Method dump skipped, instructions count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.NativeFinder.m25639a(com.safedk.android.analytics.brandsafety.t, boolean, java.lang.String):void");
    }

    /* renamed from: a */
    private static BrandSafetyEvent m25628a(C5633t c5633t, C5625l c5625l, boolean z, boolean z2, long j, String str) {
        return new BrandSafetyEvent(c5633t.m25735c(), c5633t.m25755q(), str, z2, c5633t.m25740d() ? c5633t.m25741e() : null, c5625l.m26523j(), c5633t.m25720a(), c5633t.m25754p(), c5625l.f40407a != null ? c5625l.f40407a : "", c5633t.f39138D, z, c5633t.m25756r(), c5625l.f40408c != null ? c5625l.f40408c.f40400f : null, c5625l.f40408c != null ? c5625l.f40408c.f40397c : 0L, c5625l.f40408c != null ? c5625l.f40408c.m26504a(500) : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, c5625l.f40408c != null ? c5625l.f40408c.f40399e : 0, c5633t.f40549ad, c5633t.f40554ai, j, c5633t.f40552ag, c5633t.f40553ah, SafeDK.getInstance().m25133e(), c5633t.m25761w(), c5633t.f39147M, c5633t.f39148N, c5633t.f39150P, c5633t.f39151Q, m25681b(c5633t, c5625l).toString());
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: a */
    public void mo25314a(String str) {
        Iterator<C5633t> it = this.f39020O.values().iterator();
        while (it.hasNext()) {
            it.next().f40544Y = true;
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: a */
    public List<CreativeInfo> mo25305a(String str, String str2) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: b */
    public List<CreativeInfo> mo25322b(String str) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: b */
    public List<CreativeInfo> mo25323b(String str, String str2) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.AbstractC5572b, com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: c */
    public C5573c mo25328c(String str) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: a */
    public boolean mo25318a(C5629p c5629p) {
        try {
            Logger.printFullVerboseLog(f39014L, "set CI details started. matchingInfo = ", c5629p.toString());
            CreativeInfo creativeInfo = c5629p.f40530a;
            if (creativeInfo != null) {
                Logger.m26788d(f39014L, "set CI details - CI exists in matchingInfo, sdk = ", creativeInfo.m26318Q());
                creativeInfo.m26384g(BrandSafetyUtils.ScreenShotOrientation.PORTRAIT.equals(BrandSafetyUtils.m25405c()));
                Logger.m26788d(f39014L, "set CI details - starting to iterate over current activity ads");
                ArrayList<C5617d> arrayList = new ArrayList();
                synchronized (this.f39020O) {
                    arrayList.addAll(this.f39020O.keySet());
                }
                for (C5617d c5617d : arrayList) {
                    if (m25646a(creativeInfo, this.f39020O.get(c5617d))) {
                        Logger.m26787d(f39014L, Logger.FeatureTag.CI_MATCHING, "set CI details - matched by webView/eventID, CI: ", creativeInfo);
                        if (m25647a(c5617d.f40310a, c5617d.f40314e, c5629p)) {
                            return true;
                        }
                    }
                }
                Logger.m26787d(f39014L, Logger.FeatureTag.CI_MATCHING, "set CI details - adding as pending, view address: ", creativeInfo.m26356ak(), " matching info: ", c5629p);
                synchronized (this.f39021P) {
                    this.f39021P.put(creativeInfo.m26356ak(), c5629p);
                }
                return true;
            }
        } catch (Throwable th) {
            Logger.m26790e(f39014L, "set CI details exception: ", th.getMessage(), th);
        }
        return false;
    }

    /* renamed from: a */
    private boolean m25646a(CreativeInfo creativeInfo, C5633t c5633t) {
        if (c5633t == null || creativeInfo == null) {
            Logger.m26788d(f39014L, "verify matching - object is null, nativeInfo: ", c5633t, ", creativeInfo: ", creativeInfo);
            return false;
        }
        String m26318Q = creativeInfo.m26318Q();
        if (c5633t.f39167v == null || !c5633t.f39167v.equals(m26318Q)) {
            Logger.m26788d(f39014L, "verify matching - sdks does not match, ci sdk is: ", m26318Q, " and native sdk is: ", c5633t.f39167v);
            return false;
        }
        Logger.m26788d(f39014L, "verify matching - ci sdk is: ", m26318Q, ", native info: ", c5633t);
        if (c5633t.f39146L != null && creativeInfo.m26398n() != null && !c5633t.f39146L.equals(creativeInfo.m26398n())) {
            Logger.m26788d(f39014L, "verify matching - incompatible event ID, ci: ", creativeInfo.m26398n(), ", info: ", c5633t.f39146L);
            return false;
        }
        String m26356ak = creativeInfo.m26356ak();
        if (c5633t.f39145K != null && c5633t.f39145K.equals(m26356ak)) {
            Logger.m26787d(f39014L, Logger.FeatureTag.CI_MATCHING, "verify matching object done, event ID: ", c5633t.f39146L, ", object address: ", m26356ak, ", view address: ", c5633t.f39145K);
            return true;
        }
        Logger.m26787d(f39014L, Logger.FeatureTag.CI_MATCHING, "verify matching object failed, event ID: ", c5633t.f39146L, ", matching object address: ", m26356ak, ", ad info view address: ", c5633t.f39145K);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m25647a(String str, String str2, C5629p c5629p) {
        Logger.printFullVerboseLog(f39014L, Logger.FeatureTag.CI_MATCHING, "set CI started, adUnitId=", str, " matchingInfo=", c5629p);
        if (c5629p == null) {
            Logger.m26788d(f39014L, "set CI - no matching info");
            return false;
        }
        CreativeInfo creativeInfo = c5629p.f40530a;
        if (creativeInfo != null) {
            C5617d c5617d = new C5617d(str, creativeInfo.m26303F(), creativeInfo.m26398n(), creativeInfo.m26318Q(), str2, BrandSafetyUtils.AdType.NATIVE);
            Logger.m26788d(f39014L, "set CI - activity key: ", c5617d);
            C5633t c5633t = this.f39020O.get(c5617d);
            synchronized (this.f39020O) {
                Object[] objArr = new Object[4];
                objArr[0] = "set CI - current activity ad: ";
                objArr[1] = c5633t == null ? "null" : c5633t;
                objArr[2] = ", current activity ad keys: ";
                objArr[3] = this.f39020O.keySet();
                Logger.printFullVerboseLog(f39014L, objArr);
            }
            if (c5633t != null) {
                if (!c5633t.f40543X && StatsReporter.m25226b().m25229a(creativeInfo, c5633t)) {
                    c5633t.f40543X = true;
                }
                CreativeInfo j = c5633t.m25748j();
                if (j != null) {
                    Logger.m26788d(f39014L, "set CI - previous CI id: ", j.m26313L());
                    if (j.m26313L().equals(creativeInfo.m26313L())) {
                        AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(creativeInfo.m26318Q());
                        if (m25939j != null) {
                            m25939j.mo25827d(j);
                        }
                        Logger.printFullVerboseLog(f39014L, "set CI - already matched, same ad ID. current match: ", creativeInfo.m26346aa(), ", previous match: ", j.m26346aa());
                    }
                }
                creativeInfo.m26337a(c5629p.f40531b, c5629p.f40532c, c5629p.f40533d);
                c5633t.m25721a(creativeInfo);
                Logger.m26788d(f39014L, "set CI - CI is set for activity native ", c5617d, ". CI : ", creativeInfo);
                m25702b(c5633t, creativeInfo);
                m25639a(c5633t, false, "setCreativeInfo");
                return true;
            }
            Logger.printFullVerboseLog(f39014L, "set CI - no activity ad, cannot set CI. current activity ads: ", this.f39020O);
        } else {
            Logger.m26788d(f39014L, "set CI - no CI");
        }
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: a */
    public boolean mo25320a(String str, String str2, String str3, boolean z, String str4) {
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: a */
    public void mo25315a(String str, String str2, String str3) {
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: e */
    public void mo25332e(String str) {
    }

    @Override // com.safedk.android.analytics.brandsafety.AbstractC5572b, com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: a */
    public C5573c mo25654a(String str, RedirectDetails redirectDetails, C5627n c5627n, boolean z, boolean z2) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: a */
    public boolean mo25319a(String str, C5639z c5639z) {
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: b */
    public boolean mo25327b(String str, String str2, String str3) {
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: a */
    public boolean mo25321a(String str, String str2, boolean z, String str3) {
        return false;
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5619f
    /* renamed from: b */
    public void mo25326b(C5625l c5625l) {
    }

    /* renamed from: a */
    private boolean m25644a(int i) {
        boolean m25410c = BrandSafetyUtils.m25410c(i);
        Logger.m26788d(f39014L, "should stop sampling, max uniformed pixels count=", Integer.valueOf(i), ", return value=", Boolean.valueOf(m25410c));
        return m25410c;
    }

    @Override // com.safedk.android.internal.InterfaceC5648a
    /* renamed from: g */
    public void mo25222g() {
        if (this.f39020O != null) {
            for (C5633t c5633t : this.f39020O.values()) {
                if (c5633t.f40542W) {
                    c5633t.m25726a(C5626m.f40490z, new C5626m.a[0]);
                    m25639a(c5633t, false, "onBackground");
                }
            }
        }
    }

    @Override // com.safedk.android.internal.InterfaceC5648a
    /* renamed from: h */
    public void mo25223h() {
        if (this.f39020O != null) {
            for (C5633t c5633t : this.f39020O.values()) {
                if (c5633t.f40542W) {
                    c5633t.m25726a(C5626m.f40431A, new C5626m.a[0]);
                    m25639a(c5633t, false, "onForeground");
                }
            }
        }
    }

    /* renamed from: com.safedk.android.analytics.brandsafety.NativeFinder$a */
    protected class RunnableC5570a implements Runnable {

        /* renamed from: a */
        C5633t f39034a;

        /* renamed from: b */
        C5617d f39035b;

        /* renamed from: d */
        int f39037d;

        /* renamed from: c */
        int f39036c = 0;

        /* renamed from: e */
        boolean f39038e = false;

        public RunnableC5570a(C5633t c5633t, C5617d c5617d, int i) {
            this.f39035b = c5617d;
            this.f39034a = c5633t;
            this.f39037d = i;
        }

        /* renamed from: a */
        private void m25659a(View view) {
            if (view == null) {
                return;
            }
            Logger.m26788d(NativeFinder.f39014L, "handle native ad reflection - root= ", view, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
            AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(this.f39035b.f40313d);
            if (m25939j != null && (view instanceof ViewGroup)) {
                ArrayList arrayList = new ArrayList();
                m25939j.mo25783a((ViewGroup) view, (List<WeakReference<View>>) arrayList);
                for (WeakReference<View> weakReference : arrayList) {
                    if (weakReference.get() != null) {
                        List<CreativeInfo> mo25781a = m25939j.mo25781a(weakReference, this.f39034a.f39147M, BrandSafetyUtils.AdType.NATIVE);
                        Logger.m26788d(NativeFinder.f39014L, "handle native ad reflection - native view: ", weakReference.get(), ", state: ", Integer.valueOf(weakReference.get().getVisibility()), ", CIs: ", mo25781a);
                        if (mo25781a != null) {
                            for (CreativeInfo creativeInfo : mo25781a) {
                                creativeInfo.m26335a((Object) view);
                                creativeInfo.m26330a(NativeFinder.this.f39108c);
                                creativeInfo.m26387h(this.f39035b.f40312c);
                                creativeInfo.m26391j(this.f39035b.f40311b);
                                Logger.m26788d(NativeFinder.f39014L, "handle native ad reflection - setting ci: ", creativeInfo.m26346aa());
                                NativeFinder.this.m25647a(this.f39035b.f40310a, this.f39035b.f40314e, new C5629p(creativeInfo, CreativeInfo.f40196y));
                            }
                            return;
                        }
                    }
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            WeakReference weakReference;
            try {
                this.f39036c++;
                if (this.f39034a != null) {
                    synchronized (NativeFinder.class) {
                        weakReference = (WeakReference) NativeFinder.f39016Q.get(this.f39035b.f40312c);
                    }
                    if (weakReference != null && weakReference.get() != null) {
                        ViewGroup viewGroup = (ViewGroup) weakReference.get();
                        if (CreativeInfoManager.m25904a(this.f39035b.f40313d, AdNetworkConfiguration.SHOULD_SCAN_OBJECT_USING_REFLECTION, false) && !this.f39038e) {
                            m25659a(viewGroup);
                            this.f39038e = true;
                        }
                        if (viewGroup.getWidth() > 0 && viewGroup.getHeight() > 0) {
                            this.f39034a.f40552ag = viewGroup.getWidth() / viewGroup.getHeight();
                            Logger.m26788d(NativeFinder.f39014L, "native impression task - view size: ", Integer.valueOf(viewGroup.getWidth()), "x", Integer.valueOf(viewGroup.getHeight()), ", proportion: ", Float.valueOf(this.f39034a.f40552ag));
                        }
                        if (this.f39036c < this.f39037d && !this.f39034a.f40544Y) {
                            if (this.f39034a.f40547ab != null && this.f39034a.f40547ab.get() != null) {
                                m25660a(this.f39034a, (View) weakReference.get());
                                return;
                            }
                            return;
                        }
                        Logger.m26788d(NativeFinder.f39014L, "Going to report native ad, eventId=", this.f39034a.f39146L, ", stop timer? ", Boolean.valueOf(this.f39034a.f40544Y), ", image counter=", Integer.valueOf(this.f39036c), ", max attempts=", Integer.valueOf(this.f39037d), ", isImpressionReported=", Boolean.valueOf(this.f39034a.f39139E), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                        if (!this.f39034a.f39139E) {
                            NativeFinder.this.m25639a(this.f39034a, false, "NativeImpressionTask");
                        }
                        this.f39034a.f40546aa.cancel(false);
                    }
                }
            } catch (Throwable th) {
                Logger.m26790e(NativeFinder.f39014L, "Error in NativeImpressionTask: ", th);
            }
        }

        /* renamed from: a */
        private void m25660a(final C5633t c5633t, final View view) {
            if (c5633t != null && view != null) {
                try {
                    if (!C5663e.m26854a((C5573c) c5633t)) {
                        Logger.m26787d(NativeFinder.f39014L, Logger.FeatureTag.AD_CAPTURE, "Taking screenshot, view=", view, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                        c5633t.f40547ab.get().runOnUiThread(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.NativeFinder.a.1
                            @Override // java.lang.Runnable
                            public void run() {
                                Logger.m26788d(NativeFinder.f39014L, "Taking screenshot - using old method");
                                final Bitmap m25962a = ScreenshotHelper.m25962a(view, SafeDK.getInstance().m25121aa(), c5633t);
                                NativeFinder.this.f39103E.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.NativeFinder.a.1.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        NativeFinder.this.m25637a(c5633t, m25962a, RunnableC5570a.this.f39036c);
                                    }
                                });
                            }
                        });
                        return;
                    }
                } catch (Throwable th) {
                    Logger.m26790e(NativeFinder.f39014L, "Error while taking screenshot", th);
                    return;
                }
            }
            Logger.m26787d(NativeFinder.f39014L, Logger.FeatureTag.MEMORY_LOAD, "don't take screenshot, ad info: ", c5633t, ", low memory");
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.AbstractC5572b, com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: a */
    public void mo25306a(final Bitmap bitmap, final C5573c c5573c) {
        this.f39103E.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.NativeFinder.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C5633t c5633t = (C5633t) c5573c;
                    NativeFinder.this.m25637a(c5633t, bitmap, c5633t.f40548ac.f39036c);
                } catch (Throwable th) {
                    Logger.m26788d(NativeFinder.f39014L, "handleScreenshotCompleted exception : ", th.getMessage(), th);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m25637a(C5633t c5633t, Bitmap bitmap, int i) {
        String str;
        int i2;
        if (bitmap != null) {
            Logger.m26788d(f39014L, "process screenshot - currentActivityAd  = ", c5633t);
            String c = c5633t.m25735c();
            BrandSafetyUtils.C5542a m25395b = BrandSafetyUtils.m25395b(c, bitmap);
            int m25442a = m25395b.m25442a();
            BrandSafetyUtils.ScreenshotValidity m25406c = BrandSafetyUtils.m25406c(c, m25395b);
            if (m25406c == BrandSafetyUtils.ScreenshotValidity.VALID) {
                Logger.m26788d(f39014L, "process screenshot - VALID ");
                String m25361a = BrandSafetyUtils.m25361a(bitmap);
                BrandSafetyUtils.ScreenShotOrientation m25393b = BrandSafetyUtils.m25393b(bitmap);
                C5625l i3 = c5633t.m25747i();
                String m25362a = BrandSafetyUtils.m25362a(bitmap, this.f39108c, m25361a, c, i3.f40407a, m25393b);
                Logger.m26787d(f39014L, Logger.FeatureTag.AD_CAPTURE, "process screenshot - screenshot file created, filename = ", m25362a, ", hash = ", m25361a);
                long m25404c = BrandSafetyUtils.m25404c(m25362a);
                Logger.m26788d(f39014L, "process screenshot - hash ", m25361a, ", stored file size is ", Long.valueOf(m25404c), " bytes, counter is ", Integer.valueOf(i), ", uniform pixel count is ", Integer.valueOf(m25442a), " (", Float.valueOf((m25442a / 500.0f) * 100.0f), "%)");
                int size = this.f39101C.size();
                if (!m25705d(m25361a, i3.f40407a)) {
                    if (size <= SafeDK.getInstance().m25098J()) {
                        if (i3.f40408c != null && i3.f40408c.f40395a != null && !i3.f40408c.f40395a.equals(m25361a)) {
                            Logger.m26788d(f39014L, "process screenshot - removing ad file ", i3.f40408c.f40396b);
                            BrandSafetyUtils.m25414d(i3.f40408c.f40396b);
                        }
                        i3.m26514b(C5626m.f40484t, new C5626m.a("typ", C5626m.f40454X));
                        Logger.m26788d(f39014L, "process screenshot - setting data hash = ", m25361a, ", file name = ", m25362a, ", file size = ", Long.valueOf(m25404c));
                        str = m25361a;
                        i3.f40408c = new C5624k(str, m25362a, m25404c, m25442a, i, m25393b, false);
                        m25639a(c5633t, false, "processScreenshot");
                        i2 = m25442a;
                    } else {
                        str = m25361a;
                        i2 = m25442a;
                        if (!m25703c(str, i3.f40407a)) {
                            Logger.m26788d(f39014L, "process screenshot - No open slot for ", str, "_", i3.f40407a, ", # : ", Integer.valueOf(this.f39101C.size()));
                            BrandSafetyUtils.m25414d(m25362a);
                        } else {
                            Logger.m26788d(f39014L, "process screenshot - Image ", str, "_", i3.f40407a, " is already scheduled for upload");
                        }
                    }
                } else {
                    str = m25361a;
                    i2 = m25442a;
                    Logger.m26788d(f39014L, "process screenshot - not saving file for ", str, "_", i3.f40407a);
                    BrandSafetyUtils.m25414d(m25362a);
                }
                if (m25644a(i2)) {
                    if (!TextUtils.isEmpty(str)) {
                        c5633t.m25742e(true);
                        c5633t.f40544Y = true;
                    }
                    i3.m26509a(C5626m.f40484t, new C5626m.a("typ", C5626m.f40455Y));
                    m25639a(c5633t, false, "processScreenshot");
                    return;
                }
                return;
            }
            Logger.m26787d(f39014L, Logger.FeatureTag.AD_CAPTURE, "process screenshot - screenshot is not valid: ", m25406c.name(), ", pixel count: ", Integer.valueOf(m25442a), ", counter = ", Integer.valueOf(i), ", try again...");
        }
    }

    /* renamed from: m */
    public static String m25653m(String str) {
        String str2;
        synchronized (NativeFinder.class) {
            str2 = f39018S.get(str);
        }
        return str2;
    }

    @Override // com.safedk.android.analytics.brandsafety.AbstractC5572b, com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: b */
    public void mo25324b() {
        for (C5633t c5633t : this.f39020O.values()) {
            if (c5633t.f40542W) {
                c5633t.m25726a(C5626m.f40434D, new C5626m.a[0]);
            }
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.AbstractC5572b, com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: c */
    public void mo25329c() {
        for (C5633t c5633t : this.f39020O.values()) {
            if (c5633t.f40542W) {
                c5633t.m25726a(C5626m.f40435E, new C5626m.a[0]);
            }
        }
    }

    /* renamed from: f */
    public int m25657f() {
        Iterator<C5633t> it = this.f39020O.values().iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next().f40542W) {
                i++;
            }
        }
        return i;
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: f */
    public boolean mo25333f(String str) {
        synchronized (this.f39020O) {
            for (C5633t c5633t : this.f39020O.values()) {
                if (c5633t != null && c5633t.f40542W && c5633t.m25735c() != null && c5633t.m25735c().equals(str)) {
                    return true;
                }
            }
            return false;
        }
    }
}
