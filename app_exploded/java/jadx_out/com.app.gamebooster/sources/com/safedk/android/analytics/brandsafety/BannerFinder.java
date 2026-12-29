package com.safedk.android.analytics.brandsafety;

import android.app.Activity;
import android.graphics.Bitmap;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.media3.common.C1848C;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.mediation.ads.MaxAdView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.AppLovinBridge;
import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.StatsReporter;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.C5601b;
import com.safedk.android.analytics.brandsafety.creatives.C5614g;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.ScreenshotHelper;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.analytics.reporters.CrashReporter;
import com.safedk.android.internal.C5649b;
import com.safedk.android.internal.C5651d;
import com.safedk.android.internal.SafeDKWebAppInterface;
import com.safedk.android.utils.C5663e;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.C5669k;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.LinkedHashSetWithItemLimit;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.PersistentConcurrentHashMap;
import com.safedk.android.utils.SdksMapping;
import com.unity3d.services.UnityAdsConstants;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class BannerFinder extends AbstractC5572b {

    /* renamed from: I */
    protected static final int f38697I = 5;

    /* renamed from: J */
    protected static final long f38698J = 1000;

    /* renamed from: K */
    protected static final long f38699K = 500;

    /* renamed from: N */
    protected static final long f38702N = 10;

    /* renamed from: O */
    protected final LinkedHashSetWithItemLimit<String> f38707O;

    /* renamed from: T */
    private final HashSet<C5617d> f38708T;

    /* renamed from: U */
    private final Set<String> f38709U;

    /* renamed from: L */
    protected static final Map<C5617d, C5618e> f38700L = new ConcurrentHashMap();

    /* renamed from: M */
    protected static final Map<String, List<C5629p>> f38701M = new ConcurrentHashMap();

    /* renamed from: P */
    private static C5621h f38703P = null;

    /* renamed from: Q */
    private static final Map<String, List<WeakReference<MaxAdView>>> f38704Q = new ConcurrentHashMap();

    /* renamed from: R */
    private static final Map<String, BrandSafetyUtils.AdType> f38705R = new ConcurrentHashMap();

    /* renamed from: S */
    private static final Map<String, C5617d> f38706S = new ConcurrentHashMap();

    /* renamed from: f */
    public static Map<String, BrandSafetyUtils.AdType> m25296f() {
        return f38705R;
    }

    /* renamed from: i */
    public Set<String> m25336i() {
        return this.f38709U;
    }

    public BannerFinder(int maxAttemptsToCaptureImage) {
        super(BrandSafetyUtils.AdType.BANNER, Arrays.asList("BANNER", BrandSafetyUtils.f38780n), "BannerFinder", maxAttemptsToCaptureImage);
        this.f38708T = new HashSet<>();
        this.f38709U = new HashSet();
        this.f38707O = new LinkedHashSetWithItemLimit<>(10L);
        m25299l();
    }

    protected BannerFinder(BrandSafetyUtils.AdType adType, List<String> supportedAdFormats, String logTag, int maxAttemptsToCaptureImage) {
        super(adType, supportedAdFormats, logTag, maxAttemptsToCaptureImage);
        this.f38708T = new HashSet<>();
        this.f38709U = new HashSet();
        this.f38707O = new LinkedHashSetWithItemLimit<>(10L);
        m25299l();
    }

    /* renamed from: l */
    private void m25299l() {
        C5618e c5618e;
        this.f39105H = new PersistentConcurrentHashMap("SafeDKRedirects." + C5672n.m26951a(SafeDK.getInstance().m25140m()));
        Logger.m26788d("BannerFinder", "handle saved redirects from previous session, found ", Integer.valueOf(this.f39105H.size()), " redirects", ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        ArrayList arrayList = new ArrayList();
        for (String str : this.f39105H.keySet()) {
            RedirectData redirectData = this.f39105H.get(str);
            if (redirectData != null && (redirectData.f39053i || redirectData.f39054j)) {
                redirectData.m25662a("UnmatchedRedirectWebview=" + str);
                if (redirectData.f39064t == BrandSafetyEvent.AdFormatType.MREC) {
                    c5618e = new C5632s(redirectData.f39062r, redirectData.f39063s);
                } else {
                    if (redirectData.f39064t == null) {
                        redirectData.f39064t = BrandSafetyEvent.AdFormatType.BANNER;
                        redirectData.m25662a("UnmatchedRedirectFallback=BANNER");
                    }
                    c5618e = new C5618e(redirectData.f39062r, redirectData.f39063s);
                }
                C5618e c5618e2 = c5618e;
                c5618e2.m25723a(f39079F.get(str));
                BrandSafetyEvent m25236a = m25236a(c5618e2, new C5625l(redirectData), true, false, Long.MAX_VALUE, (String) null);
                m25236a.m26635c(true);
                m25236a.m26631a(SafeDK.getInstance().m25133e());
                arrayList.add(m25236a);
            }
        }
        if (StatsCollector.m25206c() != null) {
            StatsCollector.m25206c().m25216a(arrayList);
            this.f39105H.clear();
        } else {
            Logger.m26796w("BannerFinder", "handle saved redirects from previous session, cannot report brand safety event");
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.AbstractC5572b
    /* renamed from: a */
    protected C5573c mo25302a(String str, String str2, String str3, BrandSafetyUtils.ScreenShotOrientation screenShotOrientation, String str4, String str5) {
        return new C5618e(str, str2, str3, screenShotOrientation, str4, str5);
    }

    /* renamed from: a */
    protected C5618e mo25303a(Activity activity, String str, int i, String str2, Bundle bundle, String str3) {
        C5618e c5618e = new C5618e(m25680a(C5649b.getInstance().getForegroundActivity()), str, i, str2, bundle, str3);
        c5618e.f40334ag = new WeakReference<>(activity);
        return c5618e;
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage message) {
        String string;
        String str;
        String str2;
        Bundle bundle;
        if (SafeDK.getInstance() == null || !SafeDK.getInstance().m25143p() || SafeDK.getInstance() == null || !SafeDK.getInstance().m25144q()) {
            return;
        }
        Bundle messageData = message.getMessageData();
        if (messageData.containsKey("revenue_event") && messageData.containsKey("ad_format") && this.f39107b.contains(messageData.getString("ad_format"))) {
            Logger.m26788d(this.f39106a, "Revenue event detected : ", messageData);
            string = "revenue_event";
        } else {
            string = messageData.getString("type");
        }
        String string2 = messageData.getString("ad_format");
        String string3 = messageData.getString(BrandSafetyEvent.f40643k);
        String string4 = messageData.getString(BrandSafetyEvent.f40644l);
        String string5 = messageData.getString("id", null);
        if (string5 == null) {
            Logger.m26788d(this.f39106a, "No eventId in data bundle, cannot match");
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
            Logger.m26788d(this.f39106a, "Max message received, package: ", m25917c, ", ts (seconds): ", Long.valueOf(m26980b), ", message received: ", message.getMessageData(), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
            String str3 = str;
            String str4 = m25917c;
            C5617d c5617d = new C5617d(string4, string3, string5, m25917c, string6, BrandSafetyUtils.m25392b(string2));
            if ("WILL_DISPLAY".equals(string)) {
                if (str4 != null && mo25334f(string6, str4)) {
                    Logger.m26788d(this.f39106a, "WILL_DISPLAY event for package=", str4, " banner key=", c5617d, ", slot count=", Integer.valueOf(this.f39109d));
                    str2 = str3;
                    CreativeInfoManager.m25893a(str4, string3, str2, string5, string2);
                    bundle = messageData;
                    m25678a(string5, C5626m.f40470f, new C5626m.a(C5626m.f40442L, BrandSafetyUtils.m25436o(bundle.getString("ad_view"))));
                } else {
                    str2 = str3;
                    bundle = messageData;
                }
                m25271a(string6, str4, str2, c5617d, bundle, currentTimeMillis);
                return;
            }
            if ("revenue_event".equals(string)) {
                if (str4 != null && mo25334f(string6, str4)) {
                    Logger.m26788d(this.f39106a, "REVENUE_EVENT event for package=", str4, " banner key=", c5617d, ", slot count=", Integer.valueOf(this.f39109d));
                    m25678a(string5, C5626m.f40475k, new C5626m.a("typ", messageData.getString("revenue_event")));
                }
                m25316a(string6, str4, str3, c5617d, messageData);
                return;
            }
            if ("DID_CLICKED".equals(string)) {
                if (mo25334f(string6, str4)) {
                    C5618e c5618e = f38700L.get(c5617d);
                    Logger.m26788d(this.f39106a, "DID_CLICKED event currentActivityBanner = ", c5618e);
                    m25678a(string5, C5626m.f40472h, new C5626m.a[0]);
                    if (c5618e != null) {
                        String str5 = this.f39106a;
                        Object[] objArr = new Object[4];
                        objArr[0] = "DID_CLICKED event for package=";
                        if (str4 == null) {
                            str4 = string6;
                        }
                        objArr[1] = str4;
                        objArr[2] = ", slot count=";
                        objArr[3] = Integer.valueOf(this.f39109d);
                        Logger.m26788d(str5, objArr);
                        m25295d(c5617d);
                        return;
                    }
                    Logger.m26788d(this.f39106a, "DID_CLICKED event cannot find banner key ", c5617d);
                    return;
                }
                return;
            }
            if ("WILL_LOAD".equals(string)) {
                if (str4 != null && mo25334f(string6, str4)) {
                    Logger.m26788d(this.f39106a, "WILL_LOAD event for package=", str4, " banner key=", c5617d, ", slot count=", Integer.valueOf(this.f39109d));
                    m25678a(string5, C5626m.f40468d, new C5626m.a(C5626m.f40444N, string6));
                    return;
                }
                return;
            }
            if ("DID_HIDE".equals(string)) {
                if (str4 != null && mo25334f(string6, str4)) {
                    Logger.m26788d(this.f39106a, "DID_HIDE event for package=", str4, " banner key=", c5617d, ", slot count=", Integer.valueOf(this.f39109d));
                    m25678a(string5, C5626m.f40473i, new C5626m.a[0]);
                    m25290c(c5617d);
                    return;
                }
                return;
            }
            if ("DID_LOAD".equals(string)) {
                if (str4 != null && mo25334f(string6, str4)) {
                    Logger.m26788d(this.f39106a, "DID_LOAD event for package=", str4, " banner key=", c5617d, ", slot count=", Integer.valueOf(this.f39109d));
                    m25678a(string5, C5626m.f40469e, new C5626m.a(C5626m.f40444N, string6));
                    return;
                }
                return;
            }
            if ("DID_DISPLAY".equals(string)) {
                if (str4 != null && mo25334f(string6, str4)) {
                    Logger.m26788d(this.f39106a, "DID_DISPLAY event for package=", str4, " banner key=", c5617d, ", slot count=", Integer.valueOf(this.f39109d));
                    m25678a(string5, C5626m.f40471g, new C5626m.a[0]);
                    m25268a(str4, c5617d, str3, messageData, currentTimeMillis);
                    return;
                }
                return;
            }
            if ("DID_FAIL_DISPLAY".equals(string) && str4 != null && mo25334f(string6, str4)) {
                Logger.m26788d(this.f39106a, "DID_FAIL_DISPLAY event for package=", str4, " banner key=", c5617d, ", slot count=", Integer.valueOf(this.f39109d));
                m25678a(string5, C5626m.f40474j, new C5626m.a[0]);
                m25255a(c5617d);
            }
        }
    }

    /* renamed from: a */
    private void m25255a(C5617d c5617d) {
        C5618e c5618e = f38700L.get(c5617d);
        if (c5618e != null) {
            c5618e.f39148N = true;
        }
    }

    /* renamed from: m */
    public boolean m25339m(String str) {
        Set<C5617d> keySet;
        if (str != null) {
            synchronized (f38700L) {
                keySet = f38700L.keySet();
            }
            if (!keySet.isEmpty()) {
                Iterator<C5617d> it = keySet.iterator();
                while (it.hasNext()) {
                    C5618e c5618e = f38700L.get(it.next());
                    Logger.m26788d(this.f39106a, "is banner web view address: banner view: ", c5618e.f39145K, " given address: ", str, " view hierarchy: ", c5618e.f39158m);
                    if ((c5618e.f39145K != null && str.equals(c5618e.f39145K)) || (c5618e.f39158m != null && c5618e.f39158m.contains(str))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: com.safedk.android.analytics.brandsafety.BannerFinder$b */
    private class RunnableC5529b implements Runnable {

        /* renamed from: a */
        String f38745a;

        /* renamed from: b */
        String f38746b;

        /* renamed from: c */
        String f38747c;

        /* renamed from: d */
        C5617d f38748d;

        /* renamed from: e */
        Bundle f38749e;

        /* renamed from: f */
        int f38750f = 0;

        /* renamed from: g */
        int f38751g = 0;

        /* renamed from: h */
        ScheduledFuture<?> f38752h;

        public RunnableC5529b(String str, String str2, C5617d c5617d, Bundle bundle) {
            this.f38745a = c5617d.f40314e;
            this.f38746b = str;
            this.f38747c = str2;
            this.f38748d = c5617d;
            this.f38749e = bundle;
            Logger.m26788d(BannerFinder.this.f39106a, "web view scanner created, networkName = ", this.f38745a, ", packageName = ", str, ", maxCreativeId = ", str2, ", adInfoKey = ", c5617d, ", applovinData = ", bundle, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        }

        /* JADX WARN: Removed duplicated region for block: B:106:0x0322 A[Catch: Exception -> 0x04cb, TryCatch #1 {Exception -> 0x04cb, blocks: (B:18:0x0059, B:20:0x0061, B:22:0x008f, B:24:0x00c1, B:25:0x00c7, B:27:0x00cd, B:31:0x00db, B:32:0x00f3, B:34:0x00fc, B:36:0x0100, B:39:0x0394, B:40:0x03c6, B:42:0x03d4, B:44:0x03e8, B:46:0x03ef, B:48:0x03f5, B:51:0x044f, B:53:0x0455, B:54:0x03fb, B:57:0x041d, B:59:0x0423, B:61:0x0427, B:62:0x0412, B:66:0x043c, B:67:0x03b7, B:68:0x0125, B:70:0x012b, B:72:0x0161, B:73:0x016b, B:75:0x01a6, B:77:0x0232, B:81:0x0244, B:82:0x0247, B:84:0x0256, B:87:0x0262, B:89:0x0268, B:90:0x0270, B:92:0x0276, B:94:0x0287, B:96:0x0290, B:99:0x02ca, B:101:0x02ce, B:103:0x02d6, B:104:0x0304, B:106:0x0322, B:108:0x033d, B:110:0x0343, B:113:0x0365, B:115:0x0369, B:116:0x01ac, B:118:0x01b2, B:120:0x01d2, B:124:0x01ef, B:126:0x01f7, B:128:0x020f, B:130:0x0213, B:132:0x0223, B:134:0x022f, B:137:0x0463, B:139:0x0468, B:141:0x046e, B:144:0x0478, B:147:0x04c4, B:149:0x047e, B:151:0x0482), top: B:17:0x0059 }] */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0394 A[Catch: Exception -> 0x04cb, TryCatch #1 {Exception -> 0x04cb, blocks: (B:18:0x0059, B:20:0x0061, B:22:0x008f, B:24:0x00c1, B:25:0x00c7, B:27:0x00cd, B:31:0x00db, B:32:0x00f3, B:34:0x00fc, B:36:0x0100, B:39:0x0394, B:40:0x03c6, B:42:0x03d4, B:44:0x03e8, B:46:0x03ef, B:48:0x03f5, B:51:0x044f, B:53:0x0455, B:54:0x03fb, B:57:0x041d, B:59:0x0423, B:61:0x0427, B:62:0x0412, B:66:0x043c, B:67:0x03b7, B:68:0x0125, B:70:0x012b, B:72:0x0161, B:73:0x016b, B:75:0x01a6, B:77:0x0232, B:81:0x0244, B:82:0x0247, B:84:0x0256, B:87:0x0262, B:89:0x0268, B:90:0x0270, B:92:0x0276, B:94:0x0287, B:96:0x0290, B:99:0x02ca, B:101:0x02ce, B:103:0x02d6, B:104:0x0304, B:106:0x0322, B:108:0x033d, B:110:0x0343, B:113:0x0365, B:115:0x0369, B:116:0x01ac, B:118:0x01b2, B:120:0x01d2, B:124:0x01ef, B:126:0x01f7, B:128:0x020f, B:130:0x0213, B:132:0x0223, B:134:0x022f, B:137:0x0463, B:139:0x0468, B:141:0x046e, B:144:0x0478, B:147:0x04c4, B:149:0x047e, B:151:0x0482), top: B:17:0x0059 }] */
        /* JADX WARN: Removed duplicated region for block: B:42:0x03d4 A[Catch: Exception -> 0x04cb, TryCatch #1 {Exception -> 0x04cb, blocks: (B:18:0x0059, B:20:0x0061, B:22:0x008f, B:24:0x00c1, B:25:0x00c7, B:27:0x00cd, B:31:0x00db, B:32:0x00f3, B:34:0x00fc, B:36:0x0100, B:39:0x0394, B:40:0x03c6, B:42:0x03d4, B:44:0x03e8, B:46:0x03ef, B:48:0x03f5, B:51:0x044f, B:53:0x0455, B:54:0x03fb, B:57:0x041d, B:59:0x0423, B:61:0x0427, B:62:0x0412, B:66:0x043c, B:67:0x03b7, B:68:0x0125, B:70:0x012b, B:72:0x0161, B:73:0x016b, B:75:0x01a6, B:77:0x0232, B:81:0x0244, B:82:0x0247, B:84:0x0256, B:87:0x0262, B:89:0x0268, B:90:0x0270, B:92:0x0276, B:94:0x0287, B:96:0x0290, B:99:0x02ca, B:101:0x02ce, B:103:0x02d6, B:104:0x0304, B:106:0x0322, B:108:0x033d, B:110:0x0343, B:113:0x0365, B:115:0x0369, B:116:0x01ac, B:118:0x01b2, B:120:0x01d2, B:124:0x01ef, B:126:0x01f7, B:128:0x020f, B:130:0x0213, B:132:0x0223, B:134:0x022f, B:137:0x0463, B:139:0x0468, B:141:0x046e, B:144:0x0478, B:147:0x04c4, B:149:0x047e, B:151:0x0482), top: B:17:0x0059 }] */
        /* JADX WARN: Removed duplicated region for block: B:51:0x044f A[Catch: Exception -> 0x04cb, TryCatch #1 {Exception -> 0x04cb, blocks: (B:18:0x0059, B:20:0x0061, B:22:0x008f, B:24:0x00c1, B:25:0x00c7, B:27:0x00cd, B:31:0x00db, B:32:0x00f3, B:34:0x00fc, B:36:0x0100, B:39:0x0394, B:40:0x03c6, B:42:0x03d4, B:44:0x03e8, B:46:0x03ef, B:48:0x03f5, B:51:0x044f, B:53:0x0455, B:54:0x03fb, B:57:0x041d, B:59:0x0423, B:61:0x0427, B:62:0x0412, B:66:0x043c, B:67:0x03b7, B:68:0x0125, B:70:0x012b, B:72:0x0161, B:73:0x016b, B:75:0x01a6, B:77:0x0232, B:81:0x0244, B:82:0x0247, B:84:0x0256, B:87:0x0262, B:89:0x0268, B:90:0x0270, B:92:0x0276, B:94:0x0287, B:96:0x0290, B:99:0x02ca, B:101:0x02ce, B:103:0x02d6, B:104:0x0304, B:106:0x0322, B:108:0x033d, B:110:0x0343, B:113:0x0365, B:115:0x0369, B:116:0x01ac, B:118:0x01b2, B:120:0x01d2, B:124:0x01ef, B:126:0x01f7, B:128:0x020f, B:130:0x0213, B:132:0x0223, B:134:0x022f, B:137:0x0463, B:139:0x0468, B:141:0x046e, B:144:0x0478, B:147:0x04c4, B:149:0x047e, B:151:0x0482), top: B:17:0x0059 }] */
        /* JADX WARN: Removed duplicated region for block: B:66:0x043c A[Catch: Exception -> 0x04cb, TryCatch #1 {Exception -> 0x04cb, blocks: (B:18:0x0059, B:20:0x0061, B:22:0x008f, B:24:0x00c1, B:25:0x00c7, B:27:0x00cd, B:31:0x00db, B:32:0x00f3, B:34:0x00fc, B:36:0x0100, B:39:0x0394, B:40:0x03c6, B:42:0x03d4, B:44:0x03e8, B:46:0x03ef, B:48:0x03f5, B:51:0x044f, B:53:0x0455, B:54:0x03fb, B:57:0x041d, B:59:0x0423, B:61:0x0427, B:62:0x0412, B:66:0x043c, B:67:0x03b7, B:68:0x0125, B:70:0x012b, B:72:0x0161, B:73:0x016b, B:75:0x01a6, B:77:0x0232, B:81:0x0244, B:82:0x0247, B:84:0x0256, B:87:0x0262, B:89:0x0268, B:90:0x0270, B:92:0x0276, B:94:0x0287, B:96:0x0290, B:99:0x02ca, B:101:0x02ce, B:103:0x02d6, B:104:0x0304, B:106:0x0322, B:108:0x033d, B:110:0x0343, B:113:0x0365, B:115:0x0369, B:116:0x01ac, B:118:0x01b2, B:120:0x01d2, B:124:0x01ef, B:126:0x01f7, B:128:0x020f, B:130:0x0213, B:132:0x0223, B:134:0x022f, B:137:0x0463, B:139:0x0468, B:141:0x046e, B:144:0x0478, B:147:0x04c4, B:149:0x047e, B:151:0x0482), top: B:17:0x0059 }] */
        /* JADX WARN: Removed duplicated region for block: B:67:0x03b7 A[Catch: Exception -> 0x04cb, TryCatch #1 {Exception -> 0x04cb, blocks: (B:18:0x0059, B:20:0x0061, B:22:0x008f, B:24:0x00c1, B:25:0x00c7, B:27:0x00cd, B:31:0x00db, B:32:0x00f3, B:34:0x00fc, B:36:0x0100, B:39:0x0394, B:40:0x03c6, B:42:0x03d4, B:44:0x03e8, B:46:0x03ef, B:48:0x03f5, B:51:0x044f, B:53:0x0455, B:54:0x03fb, B:57:0x041d, B:59:0x0423, B:61:0x0427, B:62:0x0412, B:66:0x043c, B:67:0x03b7, B:68:0x0125, B:70:0x012b, B:72:0x0161, B:73:0x016b, B:75:0x01a6, B:77:0x0232, B:81:0x0244, B:82:0x0247, B:84:0x0256, B:87:0x0262, B:89:0x0268, B:90:0x0270, B:92:0x0276, B:94:0x0287, B:96:0x0290, B:99:0x02ca, B:101:0x02ce, B:103:0x02d6, B:104:0x0304, B:106:0x0322, B:108:0x033d, B:110:0x0343, B:113:0x0365, B:115:0x0369, B:116:0x01ac, B:118:0x01b2, B:120:0x01d2, B:124:0x01ef, B:126:0x01f7, B:128:0x020f, B:130:0x0213, B:132:0x0223, B:134:0x022f, B:137:0x0463, B:139:0x0468, B:141:0x046e, B:144:0x0478, B:147:0x04c4, B:149:0x047e, B:151:0x0482), top: B:17:0x0059 }] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 1279
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.BannerFinder.RunnableC5529b.run():void");
        }

        /* renamed from: a */
        private boolean m25346a() {
            List<Integer> m26682C = C5651d.m26682C();
            return m26682C == null || m26682C.isEmpty() || this.f38751g >= m26682C.get(m26682C.size() - 1).intValue();
        }

        /* renamed from: b */
        private boolean m25347b() {
            List<Integer> m26684E = C5651d.m26684E();
            return m26684E == null || m26684E.isEmpty() || this.f38751g >= m26684E.get(m26684E.size() - 1).intValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m25262a(C5618e c5618e, WeakReference<WebView> weakReference, int i) {
        boolean contains = C5651d.m26682C().contains(Integer.valueOf(i));
        boolean contains2 = C5651d.m26684E().contains(Integer.valueOf(i));
        if (contains || contains2) {
            Logger.m26788d(this.f39106a, "inject periodic script, cycle: ", Integer.valueOf(i));
            String str = c5618e.f39167v;
            if (CreativeInfoManager.m25939j(str) != null && C5672n.m26976a((Reference<?>) weakReference)) {
                C5601b m25940k = CreativeInfoManager.m25940k(str);
                String m25366a = BrandSafetyUtils.m25366a((Object) weakReference.get());
                if (!(weakReference.get().getVisibility() == 0)) {
                    String str2 = this.f39106a;
                    Object[] objArr = new Object[3];
                    objArr[0] = "webView: ";
                    objArr[1] = weakReference != null ? weakReference.get() : "null";
                    objArr[2] = " is not visible - will not collect resources in this cycle";
                    Logger.m26788d(str2, objArr);
                    return;
                }
                if (contains && m25940k != null && m25940k.m25998b(AdNetworkConfiguration.SHOULD_USE_RESOURCES_COLLECTION_SCRIPT_BANNERS)) {
                    List<String> x = c5618e.m25762x();
                    if (m25366a != null && x != null && !x.contains(m25366a)) {
                        x.add(m25366a);
                        c5618e.m25727a(x);
                    }
                    SafeDKWebAppInterface.m26663a(str, weakReference.get(), SafeDKWebAppInterface.m26667b(str, m25366a, c5618e.m25761w()));
                }
                if (contains2 && m25940k != null && m25940k.m25998b(AdNetworkConfiguration.SHOULD_VIDEO_OBSERVER_TRAVERSE_IFRAMES)) {
                    String str3 = "javascript:" + SafeDKWebAppInterface.m26672c(str, m25366a);
                    if (str3 != null) {
                        SafeDKWebAppInterface.m26663a(str, weakReference.get(), str3);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m25311a(CreativeInfo creativeInfo) {
        Set<C5617d> keySet;
        synchronized (f38700L) {
            keySet = f38700L.keySet();
        }
        if (!keySet.isEmpty()) {
            for (C5617d c5617d : keySet) {
                C5618e c5618e = f38700L.get(new C5617d(c5617d.f40310a, creativeInfo.m26303F(), creativeInfo.m26398n(), creativeInfo.m26318Q(), c5617d.f40314e, creativeInfo.m26312K()));
                if (c5618e != null) {
                    if (c5618e.m25751m() != null && c5618e.m25751m().f40396b != null) {
                        BrandSafetyUtils.m25414d(c5618e.m25751m().f40396b);
                        c5618e.m25747i().m26525l();
                    }
                    if (c5618e.f39138D == null) {
                        c5618e.f39138D = UUID.randomUUID().toString();
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m25261a(C5618e c5618e, WeakReference<View> weakReference) {
        String m25366a = BrandSafetyUtils.m25366a(weakReference.get());
        RedirectData redirectData = this.f39105H.get(m25366a);
        Logger.m26788d(this.f39106a, "web view scanner - check for pending redirect: ", redirectData, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        if (redirectData != null) {
            redirectData.m25662a("LateMatchedRedirectWebview=" + m25366a);
            if (redirectData.f39064t == null) {
                redirectData.f39064t = BrandSafetyUtils.m25360a(this.f39108c);
            }
            if (redirectData.f39054j) {
                c5618e.f39155V = true;
            }
            C5625l i = c5618e.m25747i();
            if (i != null) {
                i.m26506a(redirectData);
                this.f39105H.remove(m25366a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m25260a(C5618e c5618e, String str) {
        Logger.m26788d(this.f39106a, "handle web view change - web view change detected from: ", c5618e.f39145K, ", to: ", str, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        C5625l i = c5618e.m25747i();
        if (i != null && i.m26523j() != null && !i.m26523j().m26359an()) {
            i.m26523j().m26360ao();
            String m26386h = i.m26523j().m26386h();
            if (m26386h != null) {
                i.m26523j().m26378e(m26386h + CreativeInfo.f40153aI);
            }
        }
        c5618e.f39145K = str;
        c5618e.m25745g().add(new C5625l(UUID.randomUUID().toString(), str));
        if (c5618e.f39138D == null) {
            c5618e.f39138D = UUID.randomUUID().toString();
        }
        c5618e.f40331ad = false;
    }

    /* renamed from: a */
    private void m25269a(String str, String str2, C5617d c5617d, Bundle bundle) {
        if (this.f38708T.contains(c5617d)) {
            Logger.m26788d(this.f39106a, "webview scanner already created for: ", c5617d.f40312c);
            return;
        }
        Logger.m26788d(this.f39106a, "creating webview scanner task for: ", c5617d);
        synchronized (this.f38708T) {
            this.f38708T.add(c5617d);
        }
        RunnableC5529b runnableC5529b = new RunnableC5529b(str, str2, c5617d, bundle);
        runnableC5529b.f38752h = this.f39103E.scheduleWithFixedDelay(runnableC5529b, 0L, 1000L, TimeUnit.MILLISECONDS);
        Logger.m26788d(this.f39106a, "wvscanner - create task, eventId:", c5617d.f40312c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m25257a(C5617d c5617d, ScheduledFuture<?> scheduledFuture) {
        synchronized (this.f38708T) {
            this.f38708T.remove(c5617d);
        }
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        Logger.m26788d(this.f39106a, "wvscanner - cancel task, eventId:", c5617d.f40312c, ", taskFuture: ", scheduledFuture);
    }

    /* renamed from: a */
    private void m25271a(String str, String str2, String str3, C5617d c5617d, Bundle bundle, long j) {
        f38706S.put(c5617d.f40310a, c5617d);
        this.f38709U.add(c5617d.f40312c);
        Logger.m26788d(this.f39106a, "handle WILL_DISPLAY - eventIds added ", c5617d.f40312c);
        if (this.f38707O.contains(c5617d.f40312c)) {
            Logger.m26788d(this.f39106a, "handle WILL_DISPLAY - impression with id ", c5617d.f40312c, " has already been reported, ignoring. ");
            return;
        }
        Activity a = m25667a(bundle);
        Logger.m26788d(this.f39106a, "handle WILL_DISPLAY - adActivity = ", a);
        Logger.m26788d(this.f39106a, "handle WILL_DISPLAY - image count for ", this.f39108c.name(), " is ", Integer.valueOf(BrandSafetyUtils.m25391b(this.f39108c)), ", # impressions to report: ", Integer.valueOf(this.f39101C.keySet().size()));
        if (mo25334f(str, str2)) {
            C5618e c5618e = f38700L.get(c5617d);
            if (c5618e == null) {
                c5618e = m25235a(a, str2, c5617d.f40312c, bundle);
                synchronized (f38700L) {
                    f38700L.put(c5617d, c5618e);
                }
                Logger.m26788d(this.f39106a, "handle WILL_DISPLAY New activity banner created for ", str2, ", banner key is ", c5617d, ", current activity banners size is ", Integer.valueOf(f38700L.size()));
            } else {
                if (c5618e.f39135A == null) {
                    c5618e.f39135A = bundle;
                }
                if (c5618e.f39136B == null || c5618e.f39137C == null) {
                    c5618e.m25729a(m25680a(a));
                }
            }
            c5618e.f40329ab = true;
            c5618e.f40335ah = true;
            c5618e.f40337aj = j;
            m25263a(c5618e, false, "handleWillDisplay");
        } else {
            this.f39109d++;
        }
        m25269a(str2, str3, c5617d, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m25256a(C5617d c5617d, List<WeakReference<View>> list) {
        Logger.m26788d(this.f39106a, "save screenshot view for ", c5617d.f40313d);
        AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(c5617d.f40313d);
        if (m25939j != null) {
            m25939j.mo25787a(c5617d, list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public WeakReference<View> m25293d(List<WeakReference<View>> list) {
        WeakReference<View> weakReference = null;
        for (WeakReference<View> weakReference2 : list) {
            Logger.m26788d(this.f39106a, "select monitor view: iterating view is ", weakReference2.get());
            if (weakReference == null) {
                Logger.m26788d(this.f39106a, "select monitor view: setting view ", weakReference2.get());
            } else if (weakReference2.get() instanceof WebView) {
                Logger.m26788d(this.f39106a, "select monitor view: re-setting view ", weakReference2.get());
                weakReference.clear();
            } else {
                Logger.m26788d(this.f39106a, "select monitor view: clearing view ", weakReference2.get());
                weakReference2.clear();
            }
            weakReference = weakReference2;
        }
        return weakReference;
    }

    /* renamed from: a */
    private void m25268a(String str, C5617d c5617d, String str2, Bundle bundle, long j) {
        C5618e c5618e;
        this.f38709U.add(c5617d.f40312c);
        Logger.m26788d(this.f39106a, "handle DID_DISPLAY - eventIds added ", c5617d.f40312c);
        if (this.f38707O.contains(c5617d.f40312c)) {
            Logger.m26788d(this.f39106a, "handle DID_DISPLAY - impression with id ", c5617d.f40312c, " has already been reported, ignoring. ");
            return;
        }
        Logger.m26788d(this.f39106a, "handle DID_DISPLAY package=", str, " banner key=", c5617d);
        Activity a = m25667a(bundle);
        synchronized (f38700L) {
            c5618e = f38700L.get(c5617d);
            if (c5618e != null) {
                Logger.m26788d(this.f39106a, "Banner info already exists, package=", str, " activity banner=", c5618e);
                c5618e.f39171z = this.f39109d;
                if (c5618e.f39136B == null || c5618e.f39137C == null) {
                    c5618e.m25729a(m25680a(a));
                }
            } else {
                m25289b(c5617d);
                c5618e = m25235a(a, str, c5617d.f40312c, bundle);
                f38700L.put(c5617d, c5618e);
                Logger.m26788d(this.f39106a, "New activity banner created for ", str, ", banner key is ", c5617d, ", current activity banners size is ", Integer.valueOf(f38700L.size()));
            }
        }
        c5618e.f39147M = str2;
        c5618e.f40338ak = j;
        m25263a(c5618e, false, "handleDidDisplay");
        m25269a(str, str2, c5617d, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m25270a(String str, String str2, C5617d c5617d, WeakReference<View> weakReference) {
        Logger.m26788d(this.f39106a, "monitor impression started for ", str, ", adInfoKey = ", c5617d, ", creativeId = ", str2, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        if (C5672n.m26976a((Reference<?>) weakReference)) {
            C5618e c5618e = f38700L.get(c5617d);
            if (c5618e != null) {
                m25267a(str, c5617d);
                c5618e.f39147M = str2;
                c5618e.f40336ai = true;
                c5618e.f40339al = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                if (weakReference.get().getWidth() > 0 && weakReference.get().getHeight() > 0) {
                    c5618e.f40339al = weakReference.get().getWidth() / weakReference.get().getHeight();
                }
                m25274a(weakReference, c5618e, c5617d);
                return;
            }
            Logger.m26788d(this.f39106a, "monitor impression, banner info is null for ", str, ", adInfoKey = ", c5617d);
            return;
        }
        Logger.m26788d(this.f39106a, "monitor impression, view is null for ", str, ", adInfoKey = ", c5617d);
    }

    /* renamed from: a */
    private void m25274a(WeakReference<View> weakReference, C5618e c5618e, C5617d c5617d) {
        if (c5618e.f40341an != null) {
            Logger.m26788d(this.f39106a, "set impression handler task if needed - already exist for event id: ", c5617d.f40312c, ", exiting");
            return;
        }
        c5618e.f40341an = new RunnableC5528a(c5618e, weakReference, this.f39110e, c5617d);
        c5618e.f40344av = c5617d;
        C5625l i = c5618e.m25747i();
        if (i != null && i.f40417l && mo25340n(c5618e.m25735c())) {
            Logger.m26787d(this.f39106a, Logger.FeatureTag.AD_CAPTURE, "set impression handler task if needed : task set but not started since the ad is a video ad and the video hasn't finished yet. ", c5618e, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
            return;
        }
        int m25113Z = SafeDK.getInstance().m25113Z() * 1000;
        Logger.m26788d(this.f39106a, "start taking screenshots for view: ", weakReference.get().toString(), ", sampling interval = ", Integer.valueOf(m25113Z), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        c5618e.f40341an.f38734d = this.f39103E.scheduleWithFixedDelay(c5618e.f40341an, 500L, m25113Z, TimeUnit.MILLISECONDS);
        Logger.m26788d(this.f39106a, "set impression handler task if needed : task created and started : ", c5618e);
    }

    /* renamed from: n */
    protected boolean mo25340n(String str) {
        return false;
    }

    /* renamed from: t */
    private boolean m25301t(String str) {
        Set<C5617d> keySet;
        synchronized (f38700L) {
            keySet = f38700L.keySet();
        }
        if (!keySet.isEmpty()) {
            Iterator<C5617d> it = keySet.iterator();
            while (it.hasNext()) {
                C5618e c5618e = f38700L.get(it.next());
                if (c5618e != null && c5618e.f39158m != null && c5618e.f39158m.contains(str) && c5618e.m25748j() != null) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    /* renamed from: o */
    public void m25341o(String str) {
        Set<C5617d> keySet;
        synchronized (f38700L) {
            keySet = f38700L.keySet();
        }
        if (!keySet.isEmpty()) {
            Iterator<C5617d> it = keySet.iterator();
            while (it.hasNext()) {
                C5618e c5618e = f38700L.get(it.next());
                if (c5618e != null && c5618e.f39145K != null && c5618e.f39145K.equals(str) && c5618e.m25748j() == null) {
                    Logger.m26788d(this.f39106a, "handle multiple impressions - reset webview data in: ", c5618e);
                    c5618e.f39145K = null;
                    c5618e.f40336ai = false;
                }
            }
        }
    }

    /* renamed from: b */
    private void m25289b(C5617d c5617d) {
        synchronized (f38700L) {
            Iterator<Map.Entry<C5617d, C5618e>> it = f38700L.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<C5617d, C5618e> next = it.next();
                C5617d key = next.getKey();
                C5618e value = next.getValue();
                if (key.f40310a.equals(c5617d.f40310a) && key.f40311b.equals(c5617d.f40311b) && !key.f40312c.equals(c5617d.f40312c) && !value.f40335ah) {
                    Logger.m26788d(this.f39106a, "report undetected banner started for AdInfoKey=", key);
                    m25263a(value, true, "reportUndetectedBannerIfNeeded");
                    it.remove();
                    m25258a(value);
                }
            }
        }
    }

    /* renamed from: f */
    protected boolean mo25334f(String str, String str2) {
        boolean m25904a = CreativeInfoManager.m25904a(str2, AdNetworkConfiguration.SUPPORTS_BANNER_IMPRESSION_TRACKING, false);
        String m25870a = CreativeInfoManager.m25870a(str2, AdNetworkConfiguration.AD_NETWORK_TO_IGNORE, (String) null);
        Logger.m26788d(this.f39106a, "sdk ", str2, ": config item SUPPORTS_BANNER_IMPRESSION_TRACKING is ", Boolean.valueOf(m25904a), ", config item AD_NETWORK_TO_IGNORE is ", m25870a);
        if (m25904a && !str.equals(m25870a)) {
            return true;
        }
        Logger.m26788d(this.f39106a, "Banners tracking is not supported for this ad network (", str, ")");
        return false;
    }

    /* renamed from: a */
    private C5618e m25235a(Activity activity, String str, String str2, Bundle bundle) {
        String lowerCase = BrandSafetyUtils.m25405c().name().toLowerCase();
        this.f39109d++;
        Logger.m26788d(this.f39106a, "slot number incremented to ", Integer.valueOf(this.f39109d), ", eventId is ", str2, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        return mo25303a(activity, str, this.f39109d, lowerCase, bundle, str2);
    }

    /* renamed from: a */
    private void m25267a(String str, C5617d c5617d) {
        ArrayList<C5629p> arrayList;
        Logger.m26788d(this.f39106a, "pending ci check started, sdkPackageName = ", str, ", adInfoKey = ", c5617d, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        if (c5617d == null) {
            Logger.m26788d(this.f39106a, "pending ci check - no activity key");
            return;
        }
        C5618e c5618e = f38700L.get(c5617d);
        if (c5618e == null) {
            Logger.m26788d(this.f39106a, "pending ci check - no banner info");
            return;
        }
        CreativeInfo j = c5618e.m25748j();
        if (j != null && !j.m26359an()) {
            Logger.m26788d(this.f39106a, "pending ci check - CI already exist");
            return;
        }
        AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(str);
        if (m25939j == null) {
            Logger.m26788d(this.f39106a, "pending ci check - no ad discovery found, exit. activity key : ", c5617d);
            return;
        }
        if (c5617d.f40312c != null) {
            Logger.m26788d(this.f39106a, "pending ci check - activity key : ", c5617d);
            if (!CreativeInfoManager.m25904a(str, AdNetworkConfiguration.SHOULD_EXTRACT_AD_ID_FROM_BANNER_WEB_VIEW, false)) {
                CreativeInfo mo25769a = m25939j.mo25769a((Object) (c5617d.f40311b + "_" + c5617d.f40312c + "_" + str));
                if (mo25769a != null) {
                    Logger.m26788d(this.f39106a, "pending ci check - discovery class returned a ci: ", mo25769a.m26346aa());
                    if (mo25769a.m26309I() == null) {
                        BrandSafetyEvent.AdFormatType m25359a = BrandSafetyUtils.m25359a(c5618e.f39135A);
                        Logger.m26788d(this.f39106a, "pending ci check - set ad format: ", m25359a);
                        mo25769a.m26332a(m25359a);
                    }
                    if (mo25769a.m26398n() == null) {
                        mo25769a.m26387h(c5617d.f40312c);
                    }
                    Logger.m26788d(this.f39106a, "pending ci check - CI event ID set");
                }
            }
        }
        List<C5629p> list = f38701M.get(str);
        if (list != null) {
            Logger.m26788d(this.f39106a, "pending ci check - sdk: ", str, ", no. of pending candidates: ", Integer.valueOf(list.size()));
            synchronized (list) {
                arrayList = new ArrayList(list);
            }
            for (C5629p c5629p : arrayList) {
                Logger.m26788d(this.f39106a, "pending ci check - pending candidate: ", c5629p);
                CreativeInfo creativeInfo = c5629p.f40530a;
                if (m25281a(creativeInfo, c5618e)) {
                    Logger.m26787d(this.f39106a, Logger.FeatureTag.CI_MATCHING, "pending ci check - creative info found by WebView/eventID, CI: ", creativeInfo);
                    List<CreativeInfo> mo25855v = m25939j.mo25855v(creativeInfo.m26313L());
                    String str2 = this.f39106a;
                    Object[] objArr = new Object[2];
                    objArr[0] = "pending ci check - number of multi ad creative infos: ";
                    objArr[1] = Integer.valueOf(mo25855v != null ? mo25855v.size() : 0);
                    Logger.m26788d(str2, objArr);
                    if (mo25855v == null) {
                        mo25855v = new ArrayList<>();
                        mo25855v.add(creativeInfo);
                    }
                    boolean z = false;
                    for (CreativeInfo creativeInfo2 : mo25855v) {
                        m25288b(creativeInfo2, c5618e);
                        if (creativeInfo2.m26398n() == null) {
                            creativeInfo2.m26387h(c5617d.f40312c);
                            creativeInfo2.m26382f(true);
                        }
                        z = m25285a(c5617d.f40310a, c5617d.f40314e, new C5629p(creativeInfo2, c5629p.f40531b, c5629p.f40532c, c5629p.f40533d));
                        if (!z) {
                            break;
                        }
                    }
                    if (z) {
                        synchronized (list) {
                            list.remove(c5629p);
                        }
                        c5618e.m25738d("pcim|ts=" + System.currentTimeMillis() + "|ls=" + list.size() + ";" + c5629p.f40531b + "|o=" + c5629p.f40530a.m26355aj() + ";" + c5629p.f40530a.m26356ak());
                        return;
                    }
                    if (creativeInfo.m26297B()) {
                        Logger.m26788d(this.f39106a, "pending ci check - unreal match and event id set happened, setting ci event id back to null");
                        creativeInfo.m26387h((String) null);
                        creativeInfo.m26382f(false);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        Logger.m26788d(this.f39106a, "pending ci check - there are no pending candidates");
    }

    /* renamed from: c */
    private void m25290c(C5617d c5617d) {
        C5618e c5618e = f38700L.get(c5617d);
        if (c5618e != null) {
            Logger.m26788d(this.f39106a, "handle DID_HIDE, placementId=", c5617d.f40311b);
            c5618e.f40331ad = true;
        }
    }

    /* renamed from: d */
    private void m25295d(C5617d c5617d) {
        C5618e c5618e = f38700L.get(c5617d);
        if (c5618e == null) {
            Logger.m26788d(this.f39106a, "handle DID_CLICKED current activity banner is null");
            return;
        }
        if (c5618e.f39138D != null && CreativeInfoManager.m25904a(c5618e.m25735c(), AdNetworkConfiguration.SHOULD_IGNORE_BANNER_MULTI_AD_DID_CLICK_EVENT, false)) {
            Logger.m26788d(this.f39106a, "handle DID_CLICKED current activity banner multi ad");
            return;
        }
        c5618e.m25728a(true);
        if (c5618e.m25741e() != null) {
            Logger.m26788d(this.f39106a, "handle DID_CLICKED current activity banner already have click url");
        } else if (f38703P == null) {
            Logger.m26788d(this.f39106a, "handle DID_CLICKED current click url candidate is null");
        } else if (f38703P.f40353a == 0) {
            Logger.m26788d(this.f39106a, "handle DID_CLICKED current click url candidate has zero timestamp");
        } else if (!m25280a(c5618e, f38703P.f40354b, f38703P.f40355c)) {
            Logger.m26788d(this.f39106a, "handle DID_CLICKED ad click url is not valid");
        } else if (System.currentTimeMillis() - f38703P.f40353a >= C1848C.DEFAULT_SEEK_BACK_INCREMENT_MS) {
            Logger.m26788d(this.f39106a, "handle DID_CLICKED click url candidate's timestamp is not within the time range");
        } else {
            Logger.m26788d(this.f39106a, "handle DID_CLICKED setting click URL to ", f38703P.f40354b);
            c5618e.mo25737c(f38703P.f40354b);
            f38703P = null;
        }
        m25263a(c5618e, false, "handleDidClicked");
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return AppLovinBridge.f38617a;
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: a */
    public void mo25314a(String str) {
        synchronized (f38700L) {
            Iterator<C5618e> it = f38700L.values().iterator();
            while (it.hasNext()) {
                it.next().f40331ad = true;
            }
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: a */
    public boolean mo25319a(String str, C5639z c5639z) {
        C5573c b = m25698b(str, c5639z);
        if (!(b instanceof C5618e)) {
            return false;
        }
        m25263a((C5618e) b, false, "handleWebsiteOpened");
        return true;
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: a */
    public List<CreativeInfo> mo25305a(String str, String str2) {
        List<CreativeInfo> list;
        Logger.m26788d(this.f39106a, "getCreativeInfoByWebViewAddress started webViewAddress: ", str2, ", sdkPackageName: ", str);
        synchronized (f38700L) {
            for (C5618e c5618e : f38700L.values()) {
                if (c5618e.f39158m != null && c5618e.f39158m.contains(str2) && c5618e.f40329ab && !c5618e.f39154U) {
                    List<CreativeInfo> list2 = null;
                    if (c5618e.f39167v != null && c5618e.f39167v.equals(str)) {
                        list = c5618e.m25750l();
                    } else {
                        Logger.m26788d(this.f39106a, "getCreativeInfoByWebViewAddress checking scar-admob, #cis : ", Integer.valueOf(c5618e.m25749k().size()));
                        for (CreativeInfo creativeInfo : c5618e.m25749k()) {
                            Logger.m26788d(this.f39106a, "getCreativeInfoByWebViewAddress found cis by actual sdk. sdkPackageName : ", str, ", webViewAddress : ", str2, ", creativeInfo = ", creativeInfo);
                            if (creativeInfo.m26319R() != null && creativeInfo.m26319R().equals(str)) {
                                list2 = c5618e.m25750l();
                                Logger.m26788d(this.f39106a, "getCreativeInfoByWebViewAddress found cis by actual sdk. webViewAddress : ", str2, ", found ", Integer.valueOf(list2.size()));
                            }
                        }
                        list = list2;
                    }
                    return list;
                }
            }
            List<C5629p> list3 = f38701M.get(str);
            ArrayList arrayList = new ArrayList();
            if (list3 != null) {
                synchronized (list3) {
                    for (C5629p c5629p : list3) {
                        if (c5629p.f40530a != null && c5629p.f40530a.m26356ak() != null && c5629p.f40530a.m26356ak().equals(str2)) {
                            arrayList.add(c5629p.f40530a);
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                Logger.m26788d(this.f39106a, "get current CIs for webview address: ", str2, ", found ", Integer.valueOf(arrayList.size()), " pending CIs");
            }
            return arrayList;
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: b */
    public List<CreativeInfo> mo25322b(String str) {
        List<CreativeInfo> list;
        Logger.m26788d(this.f39106a, "getCreativeInfoByWebViewAddress started, sdkPackageName: ", str);
        synchronized (f38700L) {
            list = null;
            for (C5618e c5618e : f38700L.values()) {
                if (c5618e.f39158m != null && c5618e.f39167v != null && c5618e.m25735c().equals(str) && c5618e.f40329ab && !c5618e.f39154U) {
                    list = c5618e.m25750l();
                    if (!list.isEmpty()) {
                        Logger.m26788d(this.f39106a, "get CreativeInfo By Sdk Package Name returned ", list);
                    } else {
                        Logger.m26788d(this.f39106a, "get CreativeInfo By Sdk Package Name no ci found ");
                    }
                }
            }
        }
        return list;
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: b */
    public List<CreativeInfo> mo25323b(String str, String str2) {
        List<CreativeInfo> k;
        synchronized (f38700L) {
            for (C5618e c5618e : f38700L.values()) {
                if (c5618e != null && (k = c5618e.m25749k()) != null && !k.isEmpty() && k.get(0) != null && k.get(0).m26313L().equals(str2)) {
                    return k;
                }
            }
            List<C5629p> list = f38701M.get(str);
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                synchronized (list) {
                    for (C5629p c5629p : list) {
                        if (c5629p.f40530a != null && c5629p.f40530a.m26313L().equals(str2)) {
                            arrayList.add(c5629p.f40530a);
                        }
                    }
                }
                return arrayList;
            }
            return new ArrayList();
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.AbstractC5572b
    /* renamed from: l */
    public C5573c mo25338l(String str) {
        Set<C5617d> keySet;
        synchronized (f38700L) {
            keySet = f38700L.keySet();
        }
        if (!keySet.isEmpty()) {
            Iterator<C5617d> it = keySet.iterator();
            while (it.hasNext()) {
                C5618e c5618e = f38700L.get(it.next());
                if (c5618e != null && c5618e.f39146L != null && c5618e.f39146L.equals(str)) {
                    return c5618e;
                }
            }
            return null;
        }
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.AbstractC5572b, com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: c */
    public C5573c mo25328c(String str) {
        synchronized (f38700L) {
            for (C5618e c5618e : f38700L.values()) {
                if (c5618e.f39158m != null && c5618e.f39158m.contains(str) && c5618e.f40329ab && !c5618e.f39154U) {
                    return c5618e;
                }
            }
            return null;
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.AbstractC5572b, com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: d */
    public C5573c mo25331d(String str) {
        synchronized (f38700L) {
            for (C5618e c5618e : f38700L.values()) {
                if (c5618e.f40342ao != null && c5618e.f40342ao.equals(str) && c5618e.f40329ab && !c5618e.f39154U) {
                    return c5618e;
                }
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m25258a(C5618e c5618e) {
        try {
            Logger.m26788d(this.f39106a, "clean started, currentActivityBanners size is ", Integer.valueOf(f38700L.size()), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
            if (c5618e != null) {
                Logger.m26788d(this.f39106a, "clean, adding to reported impressions map. id =  ", c5618e.f39146L);
                synchronized (this.f38707O) {
                    this.f38707O.add(c5618e.f39146L);
                }
                c5618e.f40331ad = true;
                if (c5618e.f40333af != null) {
                    Logger.m26788d(this.f39106a, "clean, cancel WebView scanner task. id =  ", c5618e.f39146L);
                    if (c5618e.f40333af != null) {
                        c5618e.f40333af.cancel(false);
                    }
                }
                for (C5625l c5625l : c5618e.m25745g()) {
                    if (c5625l.f40408c != null && c5625l.f40408c.f40396b != null) {
                        c5625l.f40409d = c5625l.f40408c.f40396b;
                        Logger.m26788d(this.f39106a, "clean, set last impression screenshot filename to ", c5625l.f40408c.f40396b);
                    }
                    String m26512b = c5625l.m26512b();
                    C5614g.m26229a(c5618e.f39167v, m26512b, c5625l);
                    SafeDKWebAppInterface.m26662a(m26512b);
                }
                if (c5618e.m25749k().isEmpty()) {
                    C5614g.m26240b(c5618e.f39159n);
                    SafeDKWebAppInterface.m26662a(c5618e.f39145K);
                } else {
                    for (CreativeInfo creativeInfo : c5618e.m25749k()) {
                        if (creativeInfo != null) {
                            C5614g.m26240b(c5618e.f39159n);
                            AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(creativeInfo.m26318Q());
                            if (m25939j != null) {
                                m25939j.mo25849p(creativeInfo.m26313L());
                            }
                            if (creativeInfo.m26325X() != null) {
                                Logger.m26788d(this.f39106a, "clean and report - resetting CI matching method for ci ", creativeInfo);
                                creativeInfo.m26322U();
                            }
                        }
                    }
                }
                m25683b(c5618e);
            }
        } catch (Throwable th) {
            Logger.m26790e(this.f39106a, "Error in clean ", th.getMessage(), th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* renamed from: a */
    public void m25263a(C5618e c5618e, boolean z, String str) {
        long j;
        ArrayList arrayList;
        String str2;
        int i;
        char c = 0;
        int i2 = 1;
        if (c5618e == null) {
            Logger.m26788d(this.f39106a, "reporting event - info is null, cannot report brand safety event");
            return;
        }
        boolean z2 = !c5618e.f39139E;
        Logger.m26788d(this.f39106a, "reporting event started, root=", str, ", info.isClickReported=", Boolean.valueOf(c5618e.f39140F), ", info.isClicked()=", Boolean.valueOf(c5618e.m25740d()), ", shouldReportImpression=", Boolean.valueOf(z2), ", eventId=", c5618e.f39146L, ", isMature=", Boolean.valueOf(z), ", isOnUiThread=", Boolean.valueOf(C5672n.m26997c()));
        boolean z3 = !c5618e.f39140F && c5618e.m25740d();
        if (c5618e.f40337aj > 0 && c5618e.f40338ak > 0) {
            j = c5618e.f40337aj - c5618e.f40338ak;
        } else {
            j = Long.MAX_VALUE;
        }
        ArrayList arrayList2 = new ArrayList();
        if (c5618e != null && c5618e.m25749k().isEmpty() && c5618e.m25747i() != null) {
            Logger.m26788d(this.f39106a, "reporting event, root=", str, ", isMature=", Boolean.valueOf(z), ", info=", c5618e);
            arrayList2.add(m25236a(c5618e, c5618e.m25747i(), z, c5618e.f39140F || z3, j, (String) null));
            arrayList = arrayList2;
        } else {
            Iterator<C5625l> it = c5618e.m25745g().iterator();
            while (it.hasNext()) {
                C5625l next = it.next();
                if (next.m26523j() != null && !next.m26523j().m26359an() && next.m26523j().m26325X() == null) {
                    String str3 = this.f39106a;
                    Object[] objArr = new Object[i2];
                    objArr[c] = "reporting event - don't report CI as it was matched only by eventId and not by webview resources";
                    Logger.m26788d(str3, objArr);
                    next.m26507a((CreativeInfo) null);
                }
                if (!z || next.f40408c == null || next.f40408c.f40395a == null) {
                    str2 = null;
                } else {
                    String str4 = next.f40408c.f40395a + "_" + next.f40407a;
                    String m25364a = BrandSafetyUtils.m25364a(c5618e.f39161p, next.f40408c.f40395a, c5618e.m25735c(), next.f40407a, next.f40408c.f40400f);
                    String str5 = this.f39106a;
                    Object[] objArr2 = new Object[2];
                    objArr2[c] = "reporting event - imageFileIsValid filename = ";
                    objArr2[1] = m25364a;
                    Logger.m26788d(str5, objArr2);
                    str2 = str4;
                }
                float m26504a = next.f40408c != null ? next.f40408c.m26504a(500) : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                String str6 = this.f39106a;
                Object[] objArr3 = new Object[8];
                objArr3[c] = "reporting event, root=";
                objArr3[1] = str;
                objArr3[2] = ", isMature=";
                objArr3[3] = Boolean.valueOf(z);
                objArr3[4] = ", info=";
                objArr3[5] = c5618e;
                objArr3[6] = ", uniformity=";
                objArr3[7] = Float.valueOf(m26504a);
                Logger.m26788d(str6, objArr3);
                if (z) {
                    C5614g.m26229a(c5618e.f39167v, c5618e.m25748j().m26356ak(), c5618e.m25747i());
                }
                Iterator<C5625l> it2 = it;
                ArrayList arrayList3 = arrayList2;
                arrayList3.add(m25236a(c5618e, next, z, c5618e.f39140F || z3, j, str2));
                if (z && next.m26523j() != null && next.f40408c != null) {
                    if (this.f39101C.size() <= SafeDK.getInstance().m25098J()) {
                        Logger.m26788d(this.f39106a, "reporting event waiting to report file ", next.f40408c.f40396b);
                        m25694a(c5618e, next);
                    } else {
                        Logger.m26788d(this.f39106a, "reporting event no open slot for ", this.f39108c, ", ", next.f40408c.f40395a);
                        BrandSafetyUtils.m25414d(next.f40408c.f40396b);
                    }
                    next.m26522i();
                }
                arrayList2 = arrayList3;
                it = it2;
                c = 0;
                i2 = 1;
            }
            arrayList = arrayList2;
        }
        if (StatsCollector.m25206c() != null) {
            StatsCollector.m25206c().m25216a(arrayList);
            i = 1;
        } else {
            i = 1;
            Logger.m26788d(this.f39106a, "reporting event - stats collector instance is null, cannot report brand safety event");
        }
        if (z2) {
            c5618e.m25736c((boolean) i);
        }
        if (z3) {
            c5618e.m25739d((boolean) i);
            String str7 = this.f39106a;
            Object[] objArr4 = new Object[i];
            objArr4[0] = "reporting event - setIsClickReported set to true";
            Logger.m26788d(str7, objArr4);
        }
    }

    /* renamed from: a */
    private static BrandSafetyEvent m25236a(C5618e c5618e, C5625l c5625l, boolean z, boolean z2, long j, String str) {
        return new BrandSafetyEvent(c5618e.m25735c(), c5618e.m25755q(), str, z2, c5618e.m25740d() ? c5618e.m25741e() : null, c5625l.m26523j(), c5618e.m25720a(), c5618e.m25754p(), c5625l.f40407a != null ? c5625l.f40407a : "", c5618e.f39138D, z, c5618e.m25756r(), c5625l.f40408c != null ? c5625l.f40408c.f40400f : null, c5625l.f40408c != null ? c5625l.f40408c.f40397c : 0L, c5625l.f40408c != null ? c5625l.f40408c.m26504a(500) : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, c5625l.f40408c != null ? c5625l.f40408c.f40399e : 0, c5618e.f40335ah, c5618e.f40336ai, j, c5618e.f40339al, c5618e.f40340am, c5618e.f39153T, SafeDK.getInstance().m25133e(), c5618e.m25761w(), c5618e.f39147M, c5618e.f39148N, c5618e.f39150P, c5618e.f39151Q, m25681b(c5618e, c5625l).toString(), c5625l.f40410e, c5625l.f40411f, c5625l.f40412g, c5625l.f40418m, c5625l.f40419n, c5625l.f40420o, c5625l.f40421p, c5625l.f40422q, c5625l.f40429x, c5625l.f40423r);
    }

    /* renamed from: a */
    protected void m25312a(CreativeInfo creativeInfo, C5629p c5629p) {
        String m26318Q = creativeInfo.m26318Q();
        Logger.m26787d(this.f39106a, Logger.FeatureTag.CI_MATCHING, "set CI details - adding as pending, sdk: ", m26318Q, " matching info: ", c5629p, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        List<C5629p> list = f38701M.get(m26318Q);
        if (list == null) {
            list = new ArrayList<>();
            synchronized (f38701M) {
                f38701M.put(m26318Q, list);
            }
        }
        if (!CreativeInfoManager.m25904a(m26318Q, AdNetworkConfiguration.DO_NOT_ADD_CI_TO_FINDER_PENDING_CI_LIST, false)) {
            for (C5629p c5629p2 : list) {
                if (c5629p2.f40530a != null && c5629p2.f40530a.equals(creativeInfo)) {
                    Logger.m26788d(this.f39106a, "set CI details - CI already exists in pending list, sdk: ", m26318Q, " matching info: ", c5629p);
                    return;
                }
            }
            synchronized (list) {
                list.add(c5629p);
            }
            creativeInfo.m26413u("apci|ts=" + System.currentTimeMillis() + ";" + c5629p.f40531b + "|o=" + c5629p.f40530a.m26355aj() + ";" + c5629p.f40530a.m26356ak());
            return;
        }
        Logger.m26788d(this.f39106a, "set CI details - NOT adding as pending (config based), sdk: ", m26318Q, " matching info: ", c5629p);
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: a */
    public boolean mo25318a(C5629p c5629p) {
        Set<C5617d> keySet;
        try {
            Logger.printFullVerboseLog(this.f39106a, "set CI details started. matchingInfo = ", c5629p.toString(), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
            CreativeInfo creativeInfo = c5629p.f40530a;
            if (creativeInfo != null) {
                Logger.m26788d(this.f39106a, "set CI details - CI exists in matchingInfo, sdk = ", creativeInfo.m26318Q());
                creativeInfo.m26384g(BrandSafetyUtils.ScreenShotOrientation.PORTRAIT.equals(BrandSafetyUtils.m25405c()));
                synchronized (f38700L) {
                    keySet = f38700L.keySet();
                    Logger.m26788d(this.f39106a, "set CI details - starting to iterate over current activity banners: ", f38700L.keySet());
                }
                if (!keySet.isEmpty()) {
                    for (C5617d c5617d : keySet) {
                        C5618e c5618e = f38700L.get(c5617d);
                        if (m25281a(creativeInfo, c5618e)) {
                            Logger.m26788d(this.f39106a, "set CI details - matched by webView/eventID, CI: ", creativeInfo);
                            if (creativeInfo.m26398n() == null) {
                                Logger.m26788d(this.f39106a, "set CI details - updated creative info eventId to ", c5617d.f40312c, ", banner key = ", c5617d);
                                creativeInfo.m26387h(c5617d.f40312c);
                                creativeInfo.m26382f(true);
                            }
                            if (creativeInfo.m26309I() == null) {
                                BrandSafetyEvent.AdFormatType m25359a = BrandSafetyUtils.m25359a(c5618e.f39135A);
                                Logger.m26788d(this.f39106a, "set CI details - set ad format: ", m25359a);
                                creativeInfo.m26332a(m25359a);
                            }
                            if (CreativeInfoManager.m25904a(creativeInfo.m26318Q(), AdNetworkConfiguration.SDK_USES_PLACEMENT_ID_ARRAY, false)) {
                                Logger.m26788d(this.f39106a, "set CI details - SDK_USES_PLACEMENT_ID_ARRAY config item is true");
                                if (!creativeInfo.m26303F().equals(c5617d.f40311b)) {
                                    Logger.m26788d(this.f39106a, "set CI details - updated creative info placementId to ", c5617d.f40311b, ", banner key = ", c5617d);
                                    creativeInfo.m26391j(c5617d.f40311b);
                                }
                            }
                            if (m25285a(c5617d.f40310a, c5617d.f40314e, c5629p)) {
                                return true;
                            }
                            if (creativeInfo.m26297B()) {
                                Logger.m26788d(this.f39106a, "set CI details - unreal match and event id set happened, setting ci event id back to null");
                                creativeInfo.m26382f(false);
                                creativeInfo.m26387h((String) null);
                            }
                        }
                    }
                }
                m25312a(creativeInfo, c5629p);
                return true;
            }
        } catch (Throwable th) {
            Logger.m26790e(this.f39106a, "set CI details exception: ", th.getMessage(), th);
        }
        return false;
    }

    /* renamed from: a */
    public void m25313a(C5629p c5629p, C5617d c5617d) {
        try {
            Logger.printFullVerboseLog(this.f39106a, "set CI details started. matchingInfo = ", c5629p.toString(), ", bannerKey = ", c5617d, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
            CreativeInfo creativeInfo = c5629p.f40530a;
            if (creativeInfo != null) {
                Logger.m26788d(this.f39106a, "set CI details - CI exists in matchingInfo, sdk = ", creativeInfo.m26318Q());
                creativeInfo.m26384g(BrandSafetyUtils.ScreenShotOrientation.PORTRAIT.equals(BrandSafetyUtils.m25405c()));
                C5618e c5618e = f38700L.get(c5617d);
                if (m25281a(creativeInfo, c5618e)) {
                    Logger.m26788d(this.f39106a, "set CI details - matched by webView/eventID, CI: ", creativeInfo);
                    if (creativeInfo.m26398n() == null) {
                        Logger.m26788d(this.f39106a, "set CI details - updated creative info eventId to ", c5617d.f40312c, ", banner key = ", c5617d);
                        creativeInfo.m26387h(c5617d.f40312c);
                        creativeInfo.m26382f(true);
                    }
                    if (creativeInfo.m26309I() == null) {
                        BrandSafetyEvent.AdFormatType m25359a = BrandSafetyUtils.m25359a(c5618e.f39135A);
                        Logger.m26788d(this.f39106a, "set CI details - set ad format: ", m25359a);
                        creativeInfo.m26332a(m25359a);
                    }
                    if (CreativeInfoManager.m25904a(creativeInfo.m26318Q(), AdNetworkConfiguration.SDK_USES_PLACEMENT_ID_ARRAY, false)) {
                        Logger.m26788d(this.f39106a, "set CI details - SDK_USES_PLACEMENT_ID_ARRAY config item is true");
                        if (!creativeInfo.m26303F().equals(c5617d.f40311b)) {
                            Logger.m26788d(this.f39106a, "set CI details - updated creative info placementId to ", c5617d.f40311b, ", banner key = ", c5617d);
                            creativeInfo.m26391j(c5617d.f40311b);
                        }
                    }
                    if (m25285a(c5617d.f40310a, c5617d.f40314e, c5629p)) {
                        return;
                    }
                    if (creativeInfo.m26297B()) {
                        Logger.m26788d(this.f39106a, "set CI details - unreal match and event id set happened, setting ci event id back to null");
                        creativeInfo.m26382f(false);
                        creativeInfo.m26387h((String) null);
                    }
                }
                m25312a(creativeInfo, c5629p);
            }
        } catch (Throwable th) {
            Logger.m26790e(this.f39106a, "set CI details exception: ", th.getMessage(), th);
        }
    }

    /* renamed from: a */
    private boolean m25281a(CreativeInfo creativeInfo, C5618e c5618e) {
        if (c5618e == null) {
            Logger.m26788d(this.f39106a, "verify matching - banner info is null");
            return false;
        }
        if (c5618e.f39167v == null) {
            Logger.m26788d(this.f39106a, "verify matching - banner info maxSdk is null");
            return false;
        }
        if (creativeInfo == null) {
            Logger.m26788d(this.f39106a, "verify matching - creative info is null");
            return false;
        }
        String m26318Q = creativeInfo.m26318Q();
        if (!c5618e.f39167v.equals(m26318Q)) {
            Logger.m26788d(this.f39106a, "verify matching  - sdks does not match, ci sdk is: ", m26318Q, " and banner sdk is: ", c5618e.f39167v);
            return false;
        }
        Logger.m26788d(this.f39106a, "verify matching - ci sdk is: ", m26318Q, ", banner info: ", c5618e);
        if (c5618e.f39146L != null && creativeInfo.m26398n() != null && !c5618e.f39146L.equals(creativeInfo.m26398n())) {
            Logger.m26788d(this.f39106a, "verify matching - incompatible event ID, ci: ", creativeInfo.m26398n(), ", info: ", c5618e.f39146L);
            if (!CreativeInfoManager.m25904a(c5618e.f39167v, AdNetworkConfiguration.SHOULD_ALLOW_CI_MATCHING_WITH_INCOMPATIBLE_EVENT_IDS, false)) {
                return false;
            }
            creativeInfo.m26413u("CiMatchingWithIncompatibleEventId=true");
        }
        return m25284a(creativeInfo.m26355aj(), creativeInfo.m26356ak(), c5618e);
    }

    /* renamed from: a */
    private boolean m25284a(String str, String str2, C5618e c5618e) {
        if (str2 == null || MediaPlayer.class.getCanonicalName().equals(str)) {
            Logger.m26787d(this.f39106a, Logger.FeatureTag.CI_MATCHING, "verify matching object skipped, event ID: ", c5618e.f39146L, ", object address: ", str2, ", object type: ", str);
            return true;
        }
        if (c5618e.m25762x() != null && c5618e.m25762x().contains(str2)) {
            Logger.m26787d(this.f39106a, Logger.FeatureTag.CI_MATCHING, "verify matching object done, event ID: ", c5618e.f39146L, ", object address: ", str2, ", views hierarchy: ", c5618e.m25762x());
            return true;
        }
        AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(c5618e.f39167v);
        if (m25939j != null && m25939j.mo25802a(str2, c5618e)) {
            Logger.m26787d(this.f39106a, Logger.FeatureTag.CI_MATCHING, "verify matching object done, multiple webviews detected for banner. event ID: ", c5618e.f39146L, ", object address: ", str2, ", views hierarchy: ", c5618e.m25762x());
            return true;
        }
        Logger.m26787d(this.f39106a, Logger.FeatureTag.CI_MATCHING, "verify matching object failed, event ID: ", c5618e.f39146L, ", object address: ", str2, ", views hierarchy: ", c5618e.m25762x());
        return false;
    }

    /* renamed from: a */
    private boolean m25285a(String str, String str2, C5629p c5629p) {
        C5618e c5618e;
        Logger.printFullVerboseLog(this.f39106a, Logger.FeatureTag.CI_MATCHING, "set CI started, adUnitId=", str, " matchingInfo=", c5629p, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        if (c5629p == null) {
            Logger.m26788d(this.f39106a, "set CI - no matching info");
            return false;
        }
        CreativeInfo creativeInfo = c5629p.f40530a;
        if (creativeInfo != null) {
            C5617d c5617d = new C5617d(creativeInfo.m26390j() != null ? creativeInfo.m26390j() : str, creativeInfo.m26303F(), creativeInfo.m26398n(), creativeInfo.m26318Q(), str2, creativeInfo.m26312K());
            Logger.m26788d(this.f39106a, "set CI - activity key: ", c5617d);
            synchronized (f38700L) {
                Iterator<C5617d> it = f38700L.keySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        C5617d next = it.next();
                        if (c5617d.m26475a(next, creativeInfo)) {
                            c5618e = f38700L.get(next);
                            break;
                        }
                    } else {
                        c5618e = null;
                        break;
                    }
                }
                Logger.printFullVerboseLog(this.f39106a, "set CI - current activity banner: ", c5618e);
            }
            AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(creativeInfo.m26318Q());
            if (m25939j == null) {
                Logger.m26788d(this.f39106a, "set CI - no ad network discovery for sdk: ", creativeInfo.m26318Q());
                return false;
            }
            if (c5618e != null) {
                if (!c5618e.f40332ae && StatsReporter.m25226b().m25229a(creativeInfo, c5618e)) {
                    c5618e.f40332ae = true;
                }
                CreativeInfo j = c5618e.m25748j();
                if (j != null) {
                    Logger.m26788d(this.f39106a, "set CI - previous CI id: ", j.m26313L());
                    if (j.m26313L() != null && j.m26313L().equals(creativeInfo.m26313L())) {
                        m25939j.mo25827d(j);
                        Logger.printFullVerboseLog(this.f39106a, "set CI - already matched, same ad ID. current match: ", creativeInfo.m26346aa(), ", previous match: ", j.m26346aa());
                    }
                }
                boolean z = creativeInfo.m26325X() != null;
                creativeInfo.m26337a(c5629p.f40531b, c5629p.f40532c, c5629p.f40533d);
                Logger.m26788d(this.f39106a, "set CI - current banner webview address: ", c5618e.f39145K, " is CI set earlier: ", Boolean.valueOf(z));
                Logger.m26788d(this.f39106a, "set CI - current banner: ", c5618e);
                Logger.m26788d(this.f39106a, "set CI - current debug info: ", creativeInfo.m26324W());
                c5618e.m25721a(creativeInfo);
                m25939j.mo25852s(creativeInfo.m26313L());
                C5625l i = c5618e.m25747i();
                if (!z) {
                    m25695a(i);
                    i.m26525l();
                }
                Logger.m26788d(this.f39106a, "set CI - CI is set for activity banner ", c5617d, ". CI : ", creativeInfo);
                if (mo25340n(c5618e.m25735c()) && i.f40417l && c5618e.f40341an != null && !i.f40416k && c5618e.f40341an.f38734d != null) {
                    c5618e.f40341an.f38734d.cancel(false);
                    c5618e.f40341an = null;
                    Logger.m26787d(this.f39106a, Logger.FeatureTag.AD_CAPTURE, "set CI - canceling running impression handler task (ad is a video ad) ", c5618e);
                }
                m25341o(creativeInfo.m26356ak());
                if (c5618e.f39145K != null && (c5618e.f39144J == AdNetworkDiscovery.WebViewResourceMatchingMethod.WEBVIEW_LOOKUP || c5618e.f39144J == AdNetworkDiscovery.WebViewResourceMatchingMethod.DIRECT_CREATIVE_INFO)) {
                    Logger.printFullVerboseLog(this.f39106a, "set CI - attach resources to CI, webview address: ", c5618e.f39145K, " , ci: ", creativeInfo);
                    C5614g.m26229a(c5618e.f39167v, c5618e.f39145K, i);
                }
                m25702b(c5618e, creativeInfo);
                m25263a(c5618e, false, "setCreativeInfo");
                return true;
            }
            m25939j.mo25827d(creativeInfo);
        } else {
            Logger.m26788d(this.f39106a, "set CI - no CI");
        }
        return false;
    }

    /* renamed from: a */
    private boolean m25280a(C5573c c5573c, String str, String str2) {
        if (c5573c != null) {
            String m26921d = C5669k.m26921d(str, "clcode");
            Logger.m26788d(this.f39106a, "check ad click URL validity - clcode: ", m26921d, ", view address: ", str2, ", views hierarchy: ", c5573c.m25762x());
            CreativeInfo m25748j = c5573c.m25748j();
            if ((m26921d != null && m25748j != null && !m25748j.m26313L().equals(m26921d)) || c5573c.m25762x() == null || str2 == null || !c5573c.m25762x().contains(str2)) {
                Logger.m26788d(this.f39106a, "check ad click URL validity - ad ID or view address does not match. clcode: ", m26921d, ", view address: ", str2, ", views hierarchy: ", c5573c.m25762x());
                return false;
            }
        }
        return true;
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: a */
    public boolean mo25320a(String str, String str2, String str3, boolean z, String str4) {
        boolean z2;
        Set<C5617d> keySet;
        Logger.printFullVerboseLog(this.f39106a, "set ad click URL started, sdkPackageName: ", str2, ", url: ", str, ", view address: ", str3, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        List<CreativeInfo> mo25305a = mo25305a(str2, str3);
        if (mo25305a != null) {
            z2 = false;
            for (CreativeInfo creativeInfo : mo25305a) {
                Logger.printFullVerboseLog(this.f39106a, "set ad click URL , ci : ", creativeInfo);
                if (!creativeInfo.m26359an() && (z || TextUtils.isEmpty(creativeInfo.m26314M()) || creativeInfo.m26361ap())) {
                    Logger.m26788d(this.f39106a, "set ad click URL check ad click URL validity - view address: ", str3, ", updating click_url in pending CIs list. url = ", str, ", adId = ", creativeInfo.m26313L());
                    creativeInfo.m26339a(str, false);
                    z2 = true;
                }
            }
        } else {
            z2 = false;
        }
        if (str != null) {
            synchronized (f38700L) {
                keySet = f38700L.keySet();
            }
            if (!keySet.isEmpty()) {
                Iterator<C5617d> it = keySet.iterator();
                while (it.hasNext()) {
                    C5618e c5618e = f38700L.get(it.next());
                    if (c5618e != null && c5618e.m25735c() != null && SdksMapping.isSameSdkByPackages(c5618e.m25735c(), str2) && m25280a(c5618e, str, str3)) {
                        if (!c5618e.m25740d() && (z || f38703P == null)) {
                            Logger.m26788d(this.f39106a, "set ad click URL - current activity banner is not marked as clicked, setting candidate: ", str);
                            m25297h(str, str3);
                        } else if (c5618e.m25741e() == null) {
                            Logger.printFullVerboseLog(this.f39106a, "set ad click URL - no click URL yet, setting click URL: ", str, ", CI: ", c5618e.m25748j());
                            if (c5618e.mo25737c(str)) {
                                m25263a(c5618e, false, "setCurrentAdClickURL");
                            }
                        } else {
                            Logger.printFullVerboseLog(this.f39106a, "set ad click URL - click URL already set: ", c5618e.m25741e(), ", CI: ", c5618e.m25748j());
                            z2 = true;
                        }
                        z2 = true;
                    }
                }
            }
        }
        return z2;
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: a */
    public void mo25315a(String str, String str2, String str3) {
    }

    /* renamed from: p */
    public void m25342p(String str) {
        Set<C5617d> keySet;
        Logger.m26788d(this.f39106a, "stop taking screenshots started, address = ", str, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        synchronized (f38700L) {
            keySet = f38700L.keySet();
        }
        if (!keySet.isEmpty()) {
            Iterator<C5617d> it = keySet.iterator();
            while (it.hasNext()) {
                C5618e c5618e = f38700L.get(it.next());
                Logger.m26788d(this.f39106a, "stop taking screenshots - checking banner info address = ", c5618e.f39145K);
                if (c5618e.f39145K != null && c5618e.f39145K.equals(str)) {
                    Logger.m26787d(this.f39106a, Logger.FeatureTag.AD_CAPTURE, "stop taking screenshots - address found. setting requestNoSamplingReceived. banner info address = ", c5618e.f39145K);
                    c5618e.f39149O = true;
                    for (C5625l c5625l : c5618e.m25745g()) {
                        if (c5625l.m26523j() != null && str != null && str.equals(c5625l.m26523j().m26356ak())) {
                            m25291c(c5625l);
                        }
                    }
                    m25263a(c5618e, false, "stopTakingScreenshotsForImpression");
                }
            }
        }
    }

    /* renamed from: c */
    private void m25291c(C5625l c5625l) {
        Logger.m26788d(this.f39106a, "stop taking screenshots impl started , impression = ", c5625l);
        m25695a(c5625l);
        if (c5625l.f40408c != null && c5625l.f40408c.f40396b != null) {
            Logger.m26788d(this.f39106a, "stop taking screenshots impl - removing hash and file ", c5625l.f40408c.f40396b);
            BrandSafetyUtils.m25414d(c5625l.f40408c.f40396b);
            c5625l.f40408c.f40395a = null;
        }
    }

    /* renamed from: q */
    public void m25343q(String str) {
        Set<C5617d> keySet;
        Logger.m26788d(this.f39106a, "stop taking screenshots started, sdkPackageName = ", str);
        synchronized (f38700L) {
            keySet = f38700L.keySet();
        }
        if (!keySet.isEmpty()) {
            Iterator<C5617d> it = keySet.iterator();
            while (it.hasNext()) {
                C5618e c5618e = f38700L.get(it.next());
                Logger.m26788d(this.f39106a, "stop taking screenshots - checking banner info address = ", c5618e.f39145K);
                if (c5618e.m25735c() != null && c5618e.m25735c().equals(str)) {
                    Logger.m26787d(this.f39106a, Logger.FeatureTag.AD_CAPTURE, "stop taking screenshots - address found. setting requestNoSamplingReceived. banner info address = ", c5618e.f39145K);
                    c5618e.f39149O = true;
                    Iterator<C5625l> it2 = c5618e.m25745g().iterator();
                    while (it2.hasNext()) {
                        m25291c(it2.next());
                    }
                    m25263a(c5618e, false, "stopTakingScreenshotsForImpression");
                }
            }
        }
    }

    /* renamed from: a */
    private boolean m25276a(int i) {
        boolean m25403b = BrandSafetyUtils.m25403b(i);
        Logger.m26788d(this.f39106a, "should stop sampling, max uniformed pixels count=", Integer.valueOf(i), ", return value=", Boolean.valueOf(m25403b));
        return m25403b;
    }

    @Override // com.safedk.android.internal.InterfaceC5648a
    /* renamed from: g */
    public void mo25222g() {
        Set<C5617d> keySet;
        Logger.m26788d(this.f39106a, "on background started");
        synchronized (f38700L) {
            keySet = f38700L.keySet();
        }
        Iterator<C5617d> it = keySet.iterator();
        while (it.hasNext()) {
            C5618e c5618e = f38700L.get(it.next());
            if (c5618e != null && c5618e.f40329ab && c5618e.f39161p == this.f39108c) {
                c5618e.m25726a(C5626m.f40490z, new C5626m.a[0]);
                m25263a(c5618e, false, "onBackground");
            }
        }
    }

    @Override // com.safedk.android.internal.InterfaceC5648a
    /* renamed from: h */
    public void mo25223h() {
        Set<C5617d> keySet;
        Logger.m26788d(this.f39106a, "on foreground started");
        synchronized (f38700L) {
            keySet = f38700L.keySet();
        }
        Iterator<C5617d> it = keySet.iterator();
        while (it.hasNext()) {
            C5618e c5618e = f38700L.get(it.next());
            if (c5618e != null && c5618e.f40329ab && c5618e.f39161p == this.f39108c) {
                c5618e.m25726a(C5626m.f40431A, new C5626m.a[0]);
                m25263a(c5618e, false, "onForeground");
            }
        }
    }

    /* renamed from: h */
    private void m25297h(String str, String str2) {
        f38703P = new C5621h(System.currentTimeMillis(), str, str2, null);
    }

    /* renamed from: a */
    public static void m25266a(String str, MaxAdView maxAdView, BrandSafetyUtils.AdType adType) {
        if (str != null && maxAdView != null) {
            String m25366a = BrandSafetyUtils.m25366a(maxAdView);
            synchronized (f38705R) {
                f38705R.put(m25366a, adType);
            }
            List<WeakReference<MaxAdView>> list = f38704Q.get(str);
            if (list == null) {
                list = new ArrayList<>();
                synchronized (f38704Q) {
                    f38704Q.put(str, list);
                }
                Logger.m26788d("BannerFinder", "add Max ad view: added adUnitId: ", str, " to maxAdViews map", ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
            } else if (list.get(0).get() == maxAdView) {
                return;
            }
            list.add(0, new WeakReference<>(maxAdView));
            Logger.m26788d("BannerFinder", "add Max ad view: ", maxAdView, ", address: ", BrandSafetyUtils.m25366a(maxAdView), ", list size: ", Integer.valueOf(list.size()));
        }
    }

    /* renamed from: a */
    public static void m25242a(MaxAdView maxAdView) {
        String m25366a = BrandSafetyUtils.m25366a(maxAdView);
        synchronized (f38705R) {
            f38705R.remove(m25366a);
        }
        synchronized (f38704Q) {
            Iterator<String> it = f38704Q.keySet().iterator();
            while (it.hasNext()) {
                if (m25283a(it.next(), maxAdView)) {
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    public static boolean m25283a(String str, MaxAdView maxAdView) {
        List<WeakReference<MaxAdView>> list = f38704Q.get(str);
        if (maxAdView != null && list != null) {
            for (WeakReference<MaxAdView> weakReference : list) {
                if (weakReference != null && maxAdView == weakReference.get()) {
                    weakReference.clear();
                    list.remove(weakReference);
                    Logger.m26788d("BannerFinder", "remove Max ad view: ", maxAdView, ", address: ", BrandSafetyUtils.m25366a(maxAdView), ", list size: ", Integer.valueOf(list.size()), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                    if (list.isEmpty()) {
                        synchronized (f38704Q) {
                            f38704Q.remove(str);
                        }
                        Logger.m26788d("BannerFinder", "remove Max ad view: removing adUnitId: ", str, " from maxAdViews");
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5619f
    /* renamed from: b */
    public void mo25326b(C5625l c5625l) {
        m25695a(c5625l);
    }

    /* renamed from: com.safedk.android.analytics.brandsafety.BannerFinder$a */
    public class RunnableC5528a implements Runnable {

        /* renamed from: a */
        C5618e f38731a;

        /* renamed from: b */
        WeakReference<View> f38732b;

        /* renamed from: d */
        ScheduledFuture<?> f38734d;

        /* renamed from: e */
        int f38735e;

        /* renamed from: f */
        int f38736f;

        /* renamed from: c */
        int f38733c = 0;

        /* renamed from: g */
        int f38737g = 0;

        /* renamed from: h */
        boolean f38738h = false;

        public RunnableC5528a(C5618e c5618e, WeakReference<View> weakReference, int i, C5617d c5617d) {
            WeakReference<View> mo25775a;
            this.f38736f = 0;
            this.f38736f = 0;
            this.f38732b = weakReference;
            this.f38731a = c5618e;
            this.f38735e = i;
            String m25366a = BrandSafetyUtils.m25366a(weakReference.get());
            if (c5618e == null) {
                Logger.m26788d(BannerFinder.this.f39106a, "impression handler task, currentActivityBanner is null with webview address: ", m25366a);
            } else {
                c5618e.f40344av = c5617d;
                c5618e.f39145K = m25366a;
                C5625l i2 = c5618e.m25747i();
                String str = BannerFinder.this.f39106a;
                Object[] objArr = new Object[8];
                objArr[0] = "impression handler task, webviewAddress: ";
                objArr[1] = m25366a;
                objArr[2] = ", impression is: ";
                objArr[3] = i2;
                objArr[4] = " CI is: ";
                objArr[5] = i2 != null ? i2.m26523j() : null;
                objArr[6] = ", isOnUiThread = ";
                objArr[7] = Boolean.valueOf(C5672n.m26997c());
                Logger.m26788d(str, objArr);
                if (i2 != null && i2.m26523j() != null) {
                    C5614g.m26229a(c5618e.f39167v, m25366a, i2);
                }
            }
            AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(c5618e.m25735c());
            if (m25939j != null && (mo25775a = m25939j.mo25775a(c5617d)) != null && mo25775a.get() != null) {
                this.f38732b = mo25775a;
                Logger.m26788d(BannerFinder.this.f39106a, "Impression handler task, view to take screenshot updated to: ", this.f38732b.get());
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f38736f++;
                Logger.m26788d(BannerFinder.this.f39106a, "impression handler task start, timerIterationCounter: ", Integer.valueOf(this.f38736f), ", impression is: ", this.f38731a);
                if (this.f38731a != null) {
                    this.f38733c++;
                    if (C5672n.m26976a((Reference<?>) this.f38731a.f40334ag)) {
                        if (this.f38733c <= this.f38735e && !this.f38731a.f40331ad) {
                            int E = this.f38731a.m25717E();
                            if (E > 0 && (this.f38732b.get() instanceof ViewGroup)) {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(this.f38732b);
                                AbstractC5572b.m25686c((ViewGroup) this.f38732b.get(), arrayList);
                                Logger.m26788d(BannerFinder.this.f39106a, "take screenshot (for screenshots) - views hierarchy : ", arrayList);
                                if (E < arrayList.size()) {
                                    this.f38732b = (WeakReference) arrayList.get(E);
                                    Logger.m26788d(BannerFinder.this.f39106a, "take screenshot - get screenshot view, index: ", Integer.valueOf(E), ", view: ", this.f38732b.get());
                                } else {
                                    this.f38731a.m25719G();
                                    Logger.m26788d(BannerFinder.this.f39106a, "take screenshot - reset screenshot view: ", this.f38732b.get());
                                }
                            }
                            if (this.f38731a.f39149O) {
                                Logger.m26788d(BannerFinder.this.f39106a, "no creative info yet or request no sampling received, current activity banner = ", this.f38731a);
                            } else if (BannerFinder.this.mo25317a(this.f38731a, this.f38736f)) {
                                if (C5672n.m26976a((Reference<?>) this.f38732b)) {
                                    m25345a(this.f38731a, this.f38732b.get());
                                    if ((this.f38732b.get() instanceof ViewGroup) && CreativeInfoManager.m25904a(this.f38731a.m25735c(), AdNetworkConfiguration.SHOULD_EXTRACT_TEXT_FROM_NATIVE_BANNERS, false)) {
                                        BannerFinder.this.m25308a((ViewGroup) this.f38732b.get(), this.f38731a);
                                    }
                                } else {
                                    Logger.m26788d(BannerFinder.this.f39106a, "Impression handler task - view is not alive, can't taking screenshot");
                                }
                            }
                            return;
                        }
                        Logger.m26788d(BannerFinder.this.f39106a, "Impression handler task - Going to report banner, eventId=", this.f38731a.f39146L, ", stopTimerAndReport=", Boolean.valueOf(this.f38731a.f40331ad), ", image counter=", Integer.valueOf(this.f38733c), ", max attempts=", Integer.valueOf(this.f38735e), ", isImpressionReported=", Boolean.valueOf(this.f38731a.f39139E));
                        if (!this.f38731a.f39139E) {
                            BannerFinder.this.m25263a(this.f38731a, false, "ImpressionHandlerTask");
                        }
                        BannerFinder.this.m25257a(this.f38731a.f40344av, this.f38734d);
                        return;
                    }
                    String str = BannerFinder.this.f39106a;
                    Object[] objArr = new Object[4];
                    objArr[0] = "Impression handler task - timer task cannot be started: banner activity=";
                    objArr[1] = !C5672n.m26976a((Reference<?>) this.f38731a.f40334ag) ? "" : this.f38731a.f40334ag.get().getClass().getName();
                    objArr[2] = ", current activity banner=";
                    objArr[3] = this.f38731a;
                    Logger.m26788d(str, objArr);
                }
            } catch (Throwable th) {
                Logger.m26790e(BannerFinder.this.f39106a, "Impression handler task - exception: ", th);
            }
        }

        /* renamed from: a */
        private void m25345a(final C5618e c5618e, final View view) {
            try {
                if (c5618e == null || view == null) {
                    Logger.m26788d(BannerFinder.this.f39106a, "taking screenshot, view=", view, ", currentActivityBanner=", c5618e, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                    return;
                }
                Logger.m26788d(BannerFinder.this.f39106a, "taking screenshot, view=", view, ", event id=", c5618e.f39146L, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                c5618e.m25735c();
                WeakReference<Activity> weakReference = c5618e.f40334ag;
                if (C5672n.m26976a((Reference<?>) weakReference)) {
                    weakReference.get().runOnUiThread(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.BannerFinder.a.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Logger.m26788d(BannerFinder.this.f39106a, "taking screenshot, using old method");
                            final Bitmap m25962a = ScreenshotHelper.m25962a(view, SafeDK.getInstance().m25121aa(), c5618e);
                            if (m25962a == null) {
                                c5618e.m25718F();
                                Logger.m26788d(BannerFinder.this.f39106a, "taking screenshot, black screenshot detected index = ", Integer.valueOf(c5618e.m25717E()));
                            }
                            BannerFinder.this.f39103E.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.BannerFinder.a.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    BannerFinder.this.m25259a(c5618e, m25962a, RunnableC5528a.this.f38733c);
                                }
                            });
                        }
                    });
                }
            } catch (Throwable th) {
                Logger.m26790e(BannerFinder.this.f39106a, "error while taking screenshot", th);
                Logger.printStackTrace();
                new CrashReporter().caughtException(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* renamed from: a */
    public void m25259a(C5618e c5618e, Bitmap bitmap, int i) {
        String str;
        int i2;
        char c;
        int i3;
        if (bitmap == null) {
            return;
        }
        String c2 = c5618e.m25735c();
        BrandSafetyUtils.C5542a m25395b = BrandSafetyUtils.m25395b(c2, bitmap);
        int m25442a = m25395b.m25442a();
        BrandSafetyUtils.ScreenshotValidity m25394b = BrandSafetyUtils.m25394b(c2, m25395b);
        if (m25394b != BrandSafetyUtils.ScreenshotValidity.VALID) {
            if (m25394b == BrandSafetyUtils.ScreenshotValidity.UNIFORMITY_BLACK || m25394b == BrandSafetyUtils.ScreenshotValidity.UNIFORMITY_VERY_HIGH) {
                c5618e.m25718F();
                Logger.m26787d(this.f39106a, Logger.FeatureTag.AD_CAPTURE, "process screenshot, black/uniform screenshot detected, index = ", Integer.valueOf(c5618e.m25717E()));
                return;
            } else {
                Logger.m26787d(this.f39106a, Logger.FeatureTag.AD_CAPTURE, "process screenshot - screenshot is not valid: ", m25394b.name(), ", pixel count: ", Integer.valueOf(m25442a), ", counter = ", Integer.valueOf(i), ", try again...");
                return;
            }
        }
        String m25361a = BrandSafetyUtils.m25361a(bitmap);
        BrandSafetyUtils.ScreenShotOrientation m25393b = BrandSafetyUtils.m25393b(bitmap);
        C5625l i4 = c5618e.m25747i();
        String m25362a = BrandSafetyUtils.m25362a(bitmap, this.f39108c, m25361a, c2, i4.f40407a, m25393b);
        if (!m25706d(m25362a, c2, m25361a)) {
            Logger.m26787d(this.f39106a, Logger.FeatureTag.AD_CAPTURE, "process screenshot - image is not valid : ", m25362a);
        }
        Logger.m26787d(this.f39106a, Logger.FeatureTag.AD_CAPTURE, "process screenshot - screenshot file created, counter = ", Integer.valueOf(i), " filename = ", m25362a, ", hash = ", m25361a);
        long m25404c = BrandSafetyUtils.m25404c(m25362a);
        Logger.m26787d(this.f39106a, Logger.FeatureTag.AD_CAPTURE, "process screenshot - hash ", m25361a, ", stored file size is ", Long.valueOf(m25404c), " bytes, counter is ", Integer.valueOf(i), ", uniform pixel count is ", Integer.valueOf(m25442a), " (", Float.valueOf((m25442a / 500.0f) * 100.0f), "%)");
        int size = this.f39101C.size();
        if (!m25705d(m25361a, i4.f40407a)) {
            if (size <= SafeDK.getInstance().m25098J()) {
                if (i4.f40408c != null && i4.f40408c.f40395a != null && !i4.f40408c.f40395a.equals(m25361a)) {
                    Logger.m26787d(this.f39106a, Logger.FeatureTag.AD_CAPTURE, "process screenshot - removing ad file ", i4.f40408c.f40396b);
                    BrandSafetyUtils.m25414d(i4.f40408c.f40396b);
                }
                i4.m26514b(C5626m.f40484t, new C5626m.a("typ", C5626m.f40454X));
                Logger.m26787d(this.f39106a, Logger.FeatureTag.AD_CAPTURE, "process screenshot - setting data hash = ", m25361a, ", file name = ", m25362a, ", file size = ", Long.valueOf(m25404c), ", max uniformed pixel count = ", Integer.valueOf(m25442a), ", image counter = ", Integer.valueOf(i));
                str = m25361a;
                i3 = 1;
                i2 = m25442a;
                i4.f40408c = new C5624k(str, m25362a, m25404c, m25442a, i, m25393b, false);
                m25263a(c5618e, false, "processScreenshot");
                c = 0;
            } else {
                str = m25361a;
                i2 = m25442a;
                c = 0;
                i3 = 1;
                i3 = 1;
                if (!m25703c(str, i4.f40407a)) {
                    Logger.m26787d(this.f39106a, Logger.FeatureTag.AD_CAPTURE, "process screenshot - No open slot for ", str, "_", i4.f40407a);
                    BrandSafetyUtils.m25414d(m25362a);
                } else {
                    Logger.m26787d(this.f39106a, Logger.FeatureTag.AD_CAPTURE, "process screenshot - Image ", str, "_", i4.f40407a, " is already scheduled for upload");
                }
            }
        } else {
            str = m25361a;
            i2 = m25442a;
            c = 0;
            i3 = 1;
            Logger.m26787d(this.f39106a, Logger.FeatureTag.AD_CAPTURE, "process screenshot - Not saving file for ", str, "_", i4.f40407a);
            BrandSafetyUtils.m25414d(m25362a);
        }
        if (m25276a(i2)) {
            if (!TextUtils.isEmpty(str)) {
                c5618e.m25742e(i3);
                c5618e.f40331ad = i3;
            }
            C5626m.a[] aVarArr = new C5626m.a[i3];
            aVarArr[c] = new C5626m.a("typ", C5626m.f40455Y);
            i4.m26509a(C5626m.f40484t, aVarArr);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.AbstractC5572b, com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: a */
    public void mo25306a(final Bitmap bitmap, final C5573c c5573c) {
        this.f39103E.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.BannerFinder.1
            @Override // java.lang.Runnable
            public void run() {
                C5618e c5618e = (C5618e) c5573c;
                BannerFinder.this.m25259a(c5618e, bitmap, c5618e.f40341an.f38733c);
            }
        });
    }

    /* renamed from: a */
    protected boolean mo25317a(C5618e c5618e, long j) {
        if (c5618e == null || C5663e.m26854a((C5573c) c5618e)) {
            Logger.m26787d(this.f39106a, Logger.FeatureTag.MEMORY_LOAD, "don't take screenshot, ad info: ", c5618e, ", low memory");
            return false;
        }
        if (!SafeDK.getInstance().m25097I()) {
            CreativeInfo j2 = c5618e.m25748j();
            if (j2 == null) {
                Logger.m26787d(this.f39106a, Logger.FeatureTag.AD_CAPTURE, "don't take screenshot, no creative info yet");
            } else {
                boolean m25904a = CreativeInfoManager.m25904a(c5618e.f39167v, AdNetworkConfiguration.DETECT_MULTIPLE_ADS_BY_WEB_VIEW_CHANGE, false);
                if (j2.m26359an() && !m25904a) {
                    Logger.m26787d(this.f39106a, Logger.FeatureTag.AD_CAPTURE, "don't take screenshot, multi ad, sdk: ", c5618e.f39167v);
                } else {
                    Logger.m26787d(this.f39106a, Logger.FeatureTag.AD_CAPTURE, "take screenshot, banner ad");
                    return true;
                }
            }
            return false;
        }
        Logger.m26787d(this.f39106a, Logger.FeatureTag.AD_CAPTURE, "take screenshot, SafeDK Config item 'AlwaysTakeScreenshot' is true");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m25282a(C5617d c5617d, Bundle bundle, String str) {
        C5618e c5618e = f38700L.get(c5617d);
        if (c5618e == null || c5617d.f40316g == null) {
            return false;
        }
        C5617d c5617d2 = f38706S.get(c5617d.f40310a);
        if (c5617d2 != null && !c5617d2.equals(c5617d)) {
            Logger.m26788d(this.f39106a, "clear CI from banner info - a new banner has loaded instead, not deleting it");
            return false;
        }
        Logger.m26788d(this.f39106a, "clear CI from banner info started with maxCreativeId: ", str, " and webview address: ", c5617d.f40316g, " and adInfoKey: ", c5617d, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        Logger.m26788d(this.f39106a, "clear CI from banner info started with impressions size: ", Integer.valueOf(c5618e.m25745g().size()), " banner info: ", c5618e);
        List<C5625l> g = c5618e.m25745g();
        for (C5625l c5625l : g) {
            m25695a(c5625l);
            if (StatsCollector.m25206c() != null) {
                StatsCollector.m25206c().m25215a(c5625l.f40407a);
            }
        }
        g.clear();
        long j = c5618e.f40337aj;
        long j2 = c5618e.f40338ak;
        C5618e m25235a = m25235a(c5618e.f40334ag.get(), c5618e.f39167v, c5617d.f40312c, bundle);
        m25235a.f40329ab = true;
        m25235a.f40335ah = true;
        m25235a.f40337aj = j;
        m25235a.f40338ak = j2;
        m25235a.f40336ai = true;
        synchronized (f38700L) {
            f38700L.put(c5617d, m25235a);
        }
        Logger.m26788d(this.f39106a, "handle WILL_DISPLAY New activity banner created for ", m25235a.f39167v, ", banner key is ", c5617d, ", current activity banners size is ", Integer.valueOf(f38700L.size()));
        c5617d.f40317h = null;
        return true;
    }

    /* renamed from: a */
    private boolean m25286a(String str, WeakReference<MaxAdView> weakReference, C5617d c5617d) {
        if (!CreativeInfoManager.m25904a(str, AdNetworkConfiguration.WEBVIEW_REPLACE_ON_AD_DISPLAY_FAIL, false) || c5617d.f40316g == null) {
            return false;
        }
        List<WeakReference<View>> a = m25670a((ViewGroup) weakReference.get());
        List<String> c = m25685c(a);
        List<WeakReference<WebView>> b = m25699b(a);
        Logger.m26788d(this.f39106a, "find banner impression - webview is: ", c5617d.f40316g, " there are ", Integer.valueOf(b.size()), " webViews and the views addresses list is: ", c, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        if (c.contains(c5617d.f40316g) || b.size() <= 0) {
            return false;
        }
        Logger.m26788d(this.f39106a, "find banner impression - did not find webview address ", c5617d.f40316g, " inside the views list, first webview address is: ", BrandSafetyUtils.m25366a((Object) b.get(0).get()));
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r24v0, types: [com.safedk.android.analytics.brandsafety.BannerFinder] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.lang.ref.WeakReference] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* renamed from: a */
    protected Boolean m25304a(String str, String str2, C5617d c5617d, String str3, List<WeakReference<View>> list, List<String> list2, List<WeakReference<WebView>> list3) {
        ?? r8;
        boolean z;
        boolean z2;
        List<WeakReference<MaxAdView>> list4;
        Object[] objArr;
        Object[] objArr2;
        Throwable th;
        boolean z3;
        boolean z4;
        String str4;
        Object[] objArr3;
        int i;
        List<String> list5 = list2;
        char c = 2;
        char c2 = 0;
        int i2 = 1;
        try {
            List<WeakReference<MaxAdView>> list6 = f38704Q.get(c5617d.f40310a);
            if (list6 != null) {
                synchronized (list6) {
                    try {
                        Iterator<WeakReference<MaxAdView>> it = list6.iterator();
                        while (it.hasNext()) {
                            ?? r9 = (WeakReference) it.next();
                            if (r9.get() != null) {
                                String str5 = this.f39106a;
                                objArr2 = new Object[10];
                                objArr2[c2] = "find banner impression - sdk: ";
                                objArr2[i2] = str;
                                objArr2[c] = ", ad unit id: ";
                                objArr2[3] = c5617d.f40310a;
                                objArr2[4] = ", max ad view: ";
                                objArr2[5] = ((MaxAdView) r9.get()).toString();
                                objArr2[6] = ", address: ";
                                objArr2[7] = BrandSafetyUtils.m25366a(r9.get());
                                objArr2[8] = ", isOnUiThread = ";
                                objArr2[9] = Boolean.valueOf(C5672n.m26997c());
                                Logger.m26788d(str5, objArr2);
                                if (list6.size() > i2) {
                                    try {
                                        if (!((MaxAdView) r9.get()).isShown() || ((MaxAdView) r9.get()).getWindowVisibility() != 0) {
                                            String str6 = this.f39106a;
                                            Object[] objArr4 = new Object[i2];
                                            objArr4[c2] = "find banner impression - window is not visible, continue to next max ad view";
                                            Logger.m26788d(str6, objArr4);
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        list4 = list6;
                                        z4 = false;
                                        z3 = true;
                                        i2 = 2;
                                        r8 = z4;
                                        z = z3;
                                        try {
                                            throw th;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            Throwable th4 = th;
                                            String str7 = this.f39106a;
                                            Object[] objArr5 = new Object[i2];
                                            objArr5[r8] = "Failed while scanning the screen for banners";
                                            objArr5[z ? 1 : 0] = th4;
                                            Logger.m26790e(str7, objArr5);
                                            new CrashReporter().caughtException(th4);
                                            z2 = z;
                                            return Boolean.valueOf(z2);
                                        }
                                    }
                                }
                                m25701b((ViewGroup) r9.get(), list3);
                                ArrayList arrayList = new ArrayList();
                                ArrayList arrayList2 = new ArrayList();
                                list5.add(BrandSafetyUtils.m25366a(r9.get()));
                                arrayList2.add("h1c1:" + ((MaxAdView) r9.get()).toString());
                                String m25436o = BrandSafetyUtils.m25436o(str3);
                                c5617d.f40318i = m25286a(str, r9, c5617d);
                                list4 = list6;
                                try {
                                    m25309a((ViewGroup) r9.get(), str, m25436o, str2, c5617d, list, arrayList, list5, arrayList2, 1, false, false);
                                    str4 = this.f39106a;
                                    objArr3 = new Object[2];
                                    objArr = null;
                                    z4 = false;
                                    objArr2 = null;
                                } catch (Throwable th5) {
                                    th = th5;
                                    objArr = null;
                                    r9 = 1;
                                    objArr2 = objArr;
                                    i2 = 2;
                                    th = th;
                                    r8 = objArr2;
                                    z = r9;
                                    throw th;
                                }
                                try {
                                    objArr3[0] = "find banner impression - views hierarchy: ";
                                    r9 = 1;
                                    z3 = true;
                                    try {
                                        objArr3[1] = arrayList2;
                                        Logger.printFullVerboseLog(str4, objArr3);
                                        if (!list.isEmpty()) {
                                            try {
                                                Logger.m26788d(this.f39106a, "find banner impression - found views: ", arrayList);
                                                return true;
                                            } catch (Throwable th6) {
                                                th = th6;
                                                i2 = 2;
                                                r8 = z4;
                                                z = z3;
                                                throw th;
                                            }
                                        }
                                        if (TextUtils.isEmpty(m25436o)) {
                                            i = 2;
                                        } else {
                                            i = 2;
                                            if (!list2.contains(m25436o)) {
                                                list2.clear();
                                                list.clear();
                                                return false;
                                            }
                                        }
                                        String str8 = this.f39106a;
                                        Object[] objArr6 = new Object[i];
                                        objArr6[0] = "find banner impression - no new views found for top view: ";
                                        objArr6[1] = ((MaxAdView) r9.get()).toString();
                                        Logger.m26788d(str8, objArr6);
                                        return true;
                                    } catch (Throwable th7) {
                                        th = th7;
                                        i2 = 2;
                                        th = th;
                                        r8 = objArr2;
                                        z = r9;
                                        throw th;
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                    r9 = 1;
                                    objArr2 = objArr;
                                    i2 = 2;
                                    th = th;
                                    r8 = objArr2;
                                    z = r9;
                                    throw th;
                                }
                            }
                            try {
                                list4 = list6;
                                objArr2 = null;
                                Logger.m26788d(this.f39106a, "find banner impression - sdk: ", str, ", ad unit id: ", c5617d.f40310a, ", max ad view not valid");
                                list5 = list5;
                                list6 = list4;
                                i2 = 1;
                                c2 = 0;
                            } catch (Throwable th9) {
                                th = th9;
                                th = th;
                                r8 = objArr2;
                                z = r9;
                                throw th;
                            }
                            c = 2;
                        }
                        z2 = true;
                    } catch (Throwable th10) {
                        th = th10;
                        list4 = list6;
                    }
                }
            } else {
                z2 = true;
            }
        } catch (Throwable th11) {
            th = th11;
            r8 = 0;
            z = true;
            i2 = 2;
        }
        return Boolean.valueOf(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m25275a(List<WeakReference<View>> list, final List<WeakReference<WebView>> list2, C5617d c5617d, long j) {
        boolean z;
        char c = 0;
        Logger.m26788d(this.f39106a, "report completed banners started, views = ", list, ", adInfoKey = ", c5617d, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        final ArrayList arrayList = new ArrayList();
        synchronized (BannerFinder.class) {
            for (Map.Entry<C5617d, C5618e> entry : f38700L.entrySet()) {
                C5617d key = entry.getKey();
                if (key.equals(c5617d)) {
                    String str = this.f39106a;
                    Object[] objArr = new Object[2];
                    objArr[c] = "report completed banners, skipping banner info of new impression, key=";
                    objArr[1] = key;
                    Logger.m26788d(str, objArr);
                } else if (!key.f40310a.equals(c5617d.f40310a)) {
                    String str2 = this.f39106a;
                    Object[] objArr2 = new Object[2];
                    objArr2[c] = "report completed banners, skipping banner info of another adUnitId, key=";
                    objArr2[1] = key;
                    Logger.m26788d(str2, objArr2);
                } else if (j <= entry.getValue().f40337aj) {
                    String str3 = this.f39106a;
                    Object[] objArr3 = new Object[2];
                    objArr3[c] = "report completed banners, skipping banner info of later impression, key=";
                    objArr3[1] = key;
                    Logger.m26788d(str3, objArr3);
                } else if (!entry.getValue().f40335ah) {
                    String str4 = this.f39106a;
                    Object[] objArr4 = new Object[2];
                    objArr4[c] = "report completed banners, skipping banner info still not displayed impression, key=";
                    objArr4[1] = key;
                    Logger.m26788d(str4, objArr4);
                } else {
                    String str5 = this.f39106a;
                    Object[] objArr5 = new Object[2];
                    objArr5[c] = "report completed banners, check to report banner info, adInfoKey=";
                    objArr5[1] = key;
                    Logger.m26788d(str5, objArr5);
                    C5618e value = entry.getValue();
                    if (value.f39145K != null) {
                        String str6 = this.f39106a;
                        Object[] objArr6 = new Object[2];
                        objArr6[c] = "report completed banners, looking for completed banners to report, WebView=";
                        objArr6[1] = value.f39145K;
                        Logger.m26788d(str6, objArr6);
                        if (list != null) {
                            Iterator<WeakReference<View>> it = list.iterator();
                            while (it.hasNext()) {
                                String m25366a = BrandSafetyUtils.m25366a(it.next().get());
                                if (value.f39145K.equals(m25366a)) {
                                    Logger.m26788d(this.f39106a, "report completed banners, WebView address still active, WebView=", m25366a);
                                    z = true;
                                    break;
                                }
                            }
                        }
                    }
                    z = false;
                    if (!z && value.f40329ab) {
                        Logger.m26788d(this.f39106a, "report completed banners, executing postponed banner reporting for eventId ", value.f39146L);
                        value.m25726a(C5626m.f40433C, new C5626m.a[0]);
                        m25263a(entry.getValue(), false, "reportCompletedBanners");
                        value.f40329ab = false;
                        value.f39154U = true;
                        arrayList.add(entry);
                        c = 0;
                    }
                }
                c = 0;
            }
        }
        if (!arrayList.isEmpty()) {
            this.f39103E.schedule(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.BannerFinder.2
                @Override // java.lang.Runnable
                public void run() {
                    for (Map.Entry entry2 : arrayList) {
                        Logger.m26788d(BannerFinder.this.f39106a, "report completed banners starting reporting for eventId ", ((C5618e) entry2.getValue()).f39146L);
                        if (!BannerFinder.this.f38707O.contains(((C5617d) entry2.getKey()).f40312c)) {
                            BannerFinder.this.m25263a((C5618e) entry2.getValue(), true, "reportCompletedBannersTask");
                            synchronized (BannerFinder.class) {
                                BannerFinder.f38700L.remove(entry2.getKey());
                            }
                            BannerFinder.this.m25258a((C5618e) entry2.getValue());
                            C5614g.m26233a((List<WeakReference<WebView>>) list2);
                        }
                    }
                }
            }, 3L, TimeUnit.SECONDS);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x013c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x018b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void m25309a(android.view.ViewGroup r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, com.safedk.android.analytics.brandsafety.C5617d r27, java.util.List<java.lang.ref.WeakReference<android.view.View>> r28, java.util.List<com.safedk.android.analytics.brandsafety.C5638y> r29, java.util.List<java.lang.String> r30, java.util.List<java.lang.String> r31, int r32, boolean r33, boolean r34) {
        /*
            Method dump skipped, instructions count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.BannerFinder.m25309a(android.view.ViewGroup, java.lang.String, java.lang.String, java.lang.String, com.safedk.android.analytics.brandsafety.d, java.util.List, java.util.List, java.util.List, java.util.List, int, boolean, boolean):void");
    }

    /* renamed from: b */
    protected void m25325b(ViewGroup viewGroup, List<C5638y> list, List<String> list2, int i) {
        if (viewGroup == null) {
            return;
        }
        int i2 = i + 1;
        int i3 = 0;
        while (i3 < viewGroup.getChildCount()) {
            View childAt = viewGroup.getChildAt(i3);
            StringBuilder sb = new StringBuilder();
            sb.append("h");
            sb.append(i2);
            sb.append("c");
            i3++;
            sb.append(i3);
            sb.append(":");
            sb.append(childAt);
            list2.add(sb.toString());
            if (childAt instanceof WebView) {
                list.add(new C5638y(BrandSafetyUtils.m25366a(childAt), childAt.getClass().getName(), childAt.getWidth(), childAt.getHeight()));
                Logger.m26788d(this.f39106a, "found expanded view: ", childAt, ": width: ", Integer.valueOf(childAt.getWidth()), " height: ", Integer.valueOf(childAt.getHeight()), " sdk: ", childAt.getClass().getName());
            } else if (childAt instanceof ViewGroup) {
                m25325b((ViewGroup) childAt, list, list2, i2);
            }
        }
    }

    /* renamed from: a */
    protected void m25308a(ViewGroup viewGroup, C5618e c5618e) {
        Logger.m26788d(this.f39106a, "collect banner text started. view : ", viewGroup, ", bannerInfo : ", c5618e, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        if (viewGroup == null) {
            return;
        }
        if (c5618e.m26476H()) {
            Logger.m26788d(this.f39106a, "collect banner text - ad is a native ad: ", viewGroup, ", child count is: ", Integer.valueOf(viewGroup.getChildCount()));
            return;
        }
        Logger.m26788d(this.f39106a, "collect banner text - view is: ", viewGroup, ", child count is: ", Integer.valueOf(viewGroup.getChildCount()));
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            Logger.m26788d(this.f39106a, "collect banner text - child view ", Integer.valueOf(i), " is: ", childAt);
            if (childAt instanceof TextView) {
                Logger.m26788d(this.f39106a, "collect banner text - text box found. view ", childAt);
                if (c5618e != null && c5618e.m25748j() != null) {
                    TextView textView = (TextView) childAt;
                    c5618e.m25747i().m26513b("text:" + textView.getText().toString());
                    Logger.m26788d(this.f39106a, "collect banner text - added text ", textView.getText().toString());
                }
            } else if (childAt instanceof ViewGroup) {
                m25308a((ViewGroup) childAt, c5618e);
            }
        }
    }

    /* renamed from: a */
    protected void m25307a(View view, String str, List<WeakReference<View>> list, List<C5638y> list2, C5617d c5617d) {
        String m25366a = BrandSafetyUtils.m25366a(view);
        Logger.m26788d(this.f39106a, "handle ad view - view is an instance of ", view.getClass().getName(), " : ", m25366a, ", class : ", view.getClass().getCanonicalName(), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        String sdkPackageByClass = SdksMapping.getSdkPackageByClass(view.getClass().getName());
        C5618e c5618e = f38700L.get(c5617d);
        Logger.m26788d(this.f39106a, "handle ad view - sdk of view: ", sdkPackageByClass, ", sdk: ", str, " and event id: ", c5617d.f40312c);
        boolean z = c5618e != null && c5618e.f39153T;
        if ((m25292c(view) || z || sdkPackageByClass == null || sdkPackageByClass.equals(str)) && !m25301t(m25366a)) {
            list2.add(new C5638y(m25366a, view.getClass().getName(), view.getWidth(), view.getHeight()));
            list.add(new WeakReference<>(view));
            Logger.m26788d(this.f39106a, "found view: ", view, ": width: ", Integer.valueOf(view.getWidth()), " height: ", Integer.valueOf(view.getHeight()), " sdk: ", view.getClass().getName());
        }
        Logger.m26788d(this.f39106a, "view is not a valid instance of web view, or web view already matched, view: ", view);
    }

    /* renamed from: c */
    public static boolean m25292c(View view) {
        return view != null && view.getClass().getName().equals(AbstractC5606d.f39675r);
    }

    /* renamed from: a */
    private boolean m25277a(View view, String str, String str2, C5617d c5617d) {
        C5618e c5618e;
        String mo25771a;
        AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(str);
        if (m25939j != null && (c5618e = f38700L.get(c5617d)) != null && c5618e.m25748j() == null && c5618e.f39158m != null && (mo25771a = m25939j.mo25771a(view, c5617d.f40315f)) != null) {
            char c = 4;
            if (CreativeInfoManager.m25904a(str, AdNetworkConfiguration.AD_ID_EXTRACTED_FROM_BANNER_WEB_VIEW_IS_MAX_CREATIVE_ID, false) && str2 != null && !str2.equals(mo25771a)) {
                Logger.m26788d(this.f39106a, "extract ad ID from view - value extracted (", mo25771a, ") from widget is not equal to creative ID (", str2, ")");
                return true;
            }
            Logger.m26788d(this.f39106a, "extract ad ID from view - attempting to locate ci by ad ID value ", mo25771a, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
            CreativeInfo mo25769a = m25939j.mo25769a((Object) mo25771a);
            if (mo25769a != null) {
                List<CreativeInfo> mo25853t = m25939j.mo25853t(mo25769a.m26313L());
                Logger.m26787d(this.f39106a, Logger.FeatureTag.CI_MATCHING, "extract ad ID from view - found CI for adId ", mo25771a, ", size : ", Integer.valueOf(mo25853t.size()), " : ", mo25853t);
                for (CreativeInfo creativeInfo : mo25853t) {
                    creativeInfo.m26335a((Object) view);
                    creativeInfo.m26387h(c5617d.f40312c);
                    creativeInfo.m26391j(c5617d.f40311b);
                    m25288b(creativeInfo, c5618e);
                    String str3 = this.f39106a;
                    Object[] objArr = new Object[6];
                    objArr[0] = "extract ad ID from view - ci placementId set to ";
                    objArr[1] = c5617d.f40311b;
                    objArr[2] = ", event ID : ";
                    objArr[3] = c5617d.f40312c;
                    objArr[c] = " , ad type  = ";
                    objArr[5] = mo25769a.m26312K();
                    Logger.m26788d(str3, objArr);
                    mo25318a(new C5629p(creativeInfo, CreativeInfo.f40185n, mo25769a.m26326Y(), BrandSafetyUtils.m25366a(view)));
                    c = 4;
                }
            } else {
                Logger.m26788d(this.f39106a, "extract ad ID from view - CI not found, adId = ", mo25771a);
            }
        }
        return false;
    }

    /* renamed from: b */
    private void m25287b(final View view, final String str, final String str2, final C5617d c5617d) {
        final C5618e c5618e = f38700L.get(c5617d);
        final boolean m25904a = CreativeInfoManager.m25904a(str, AdNetworkConfiguration.WEBVIEW_REPLACE_ON_AD_DISPLAY_FAIL, false);
        final String m25366a = BrandSafetyUtils.m25366a(view);
        C5617d c5617d2 = f38706S.get(c5617d.f40310a);
        final boolean z = c5617d.f40318i && !c5617d.f40316g.equals(m25366a) && (c5617d2 == null || c5617d2.equals(c5617d));
        Logger.m26788d(this.f39106a, "try to match using reflection, sdk:", str, ", view: ", view, ", isWebviewChange: ", Boolean.valueOf(z), ", info: ", c5618e);
        if (c5618e != null) {
            if (c5618e.m25749k().isEmpty() || z) {
                this.f39103E.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.BannerFinder.3
                    /* JADX WARN: Code restructure failed: missing block: B:40:0x01a2, code lost:
                    
                        if (r8.f40317h.contains("##" + r7) == false) goto L41;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:43:0x01bf, code lost:
                    
                        if (r8.f40317h.contains("**" + r8) == false) goto L44;
                     */
                    /* JADX WARN: Removed duplicated region for block: B:50:0x01f8 A[Catch: Throwable -> 0x02d3, TryCatch #0 {Throwable -> 0x02d3, blocks: (B:3:0x0004, B:5:0x0008, B:7:0x0014, B:9:0x0018, B:11:0x001e, B:14:0x002c, B:16:0x0034, B:18:0x0048, B:21:0x0050, B:22:0x00c3, B:24:0x00c9, B:26:0x00f3, B:27:0x00fa, B:29:0x013c, B:30:0x0146, B:32:0x015b, B:34:0x0162, B:36:0x0168, B:39:0x0189, B:42:0x01a6, B:44:0x01c1, B:46:0x01d3, B:48:0x01d9, B:50:0x01f8, B:52:0x0213, B:55:0x022e, B:60:0x0242, B:62:0x026e, B:65:0x029c, B:66:0x0278, B:69:0x029a, B:71:0x0281, B:75:0x02ac), top: B:2:0x0004 }] */
                    /* JADX WARN: Removed duplicated region for block: B:58:0x022e A[SYNTHETIC] */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public void run() {
                        /*
                            Method dump skipped, instructions count: 746
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.BannerFinder.RunnableC55253.run():void");
                    }
                });
            }
        }
    }

    /* renamed from: a */
    private void m25241a(final View view, final String str, final C5617d c5617d) {
        C5618e c5618e = f38700L.get(c5617d);
        if (c5618e != null && c5618e.m25749k().isEmpty() && m25697a(str, view) && c5618e.m26476H()) {
            Logger.printFullVerboseLog(this.f39106a, "extract ad ID from view - info :", c5618e, ", ci : ", c5618e.m25749k());
            Logger.m26788d(this.f39106a, "extract ad ID from view - attempting to find CI by adInfoKey ", c5617d);
            this.f39103E.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.BannerFinder.4
                @Override // java.lang.Runnable
                public void run() {
                    AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(str);
                    if (m25939j != null) {
                        CreativeInfo mo25769a = m25939j.mo25769a((Object) (c5617d.f40311b + "_" + c5617d.f40312c + "_" + c5617d.f40313d));
                        if (mo25769a == null) {
                            Logger.m26788d(BannerFinder.this.f39106a, "extract ad ID from view - reflect CI not found");
                            return;
                        }
                        Logger.m26787d(BannerFinder.this.f39106a, Logger.FeatureTag.CI_MATCHING, "extract ad ID from view - find CI by key found, adInfoKey : ", c5617d, ", creativeInfo : ", mo25769a, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                        mo25769a.m26335a((Object) view);
                        mo25769a.m26330a(BannerFinder.this.f39108c);
                        mo25769a.m26387h(c5617d.f40312c);
                        mo25769a.m26391j(c5617d.f40311b);
                        if (mo25769a.m26313L() == null) {
                            mo25769a.m26407r(mo25769a.m26315N());
                        }
                        Logger.m26788d(BannerFinder.this.f39106a, "extract ad ID from view - reflect ci placement ID set to ", c5617d.f40311b, ", event ID : ", c5617d.f40312c);
                        BannerFinder.this.mo25318a(new C5629p(mo25769a, CreativeInfo.f40185n));
                    }
                }
            });
        }
    }

    /* renamed from: b */
    private void m25288b(CreativeInfo creativeInfo, C5618e c5618e) {
        BrandSafetyEvent.AdFormatType adFormatType;
        Logger.m26788d(this.f39106a, "update ad format : started, sdk = ", creativeInfo.m26318Q(), ", initial ad type = ", creativeInfo.m26309I(), " , bannerInfo = ", c5618e, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        if (CreativeInfoManager.m25904a(creativeInfo.m26318Q(), AdNetworkConfiguration.SET_AD_FORMAT_FROM_APPLOVIN_BUNDLE, false)) {
            if (c5618e.m26477I()) {
                adFormatType = BrandSafetyEvent.AdFormatType.MREC;
            } else {
                adFormatType = BrandSafetyEvent.AdFormatType.BANNER;
            }
            creativeInfo.m26332a(adFormatType);
            Logger.m26788d(this.f39106a, "update ad type. ad type set to ", adFormatType);
        }
    }

    /* renamed from: a */
    private boolean m25278a(ViewGroup viewGroup, String str, C5617d c5617d) {
        C5618e c5618e;
        String m25365a = BrandSafetyUtils.m25365a((Class) viewGroup.getClass());
        if (!TextUtils.isEmpty(m25365a) && !m25365a.equals(str) && m25365a.equals(C5666h.f41169h) && (c5618e = f38700L.get(c5617d)) != null) {
            c5618e.f39153T = true;
            return true;
        }
        return false;
    }

    /* renamed from: a */
    private String m25239a(View view, String str) {
        String m25365a = BrandSafetyUtils.m25365a((Class) view.getClass());
        if (TextUtils.isEmpty(m25365a)) {
            return TextUtils.isEmpty(str) ? view.getClass().getName() : str;
        }
        return m25365a;
    }

    /* renamed from: c */
    public void m25330c(final Activity activity) {
        if (C5672n.m26997c()) {
            this.f39103E.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.BannerFinder.5
                @Override // java.lang.Runnable
                public void run() {
                    BannerFinder.this.m25294d(activity);
                }
            });
        } else {
            m25294d(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m25294d(Activity activity) {
        C5618e c5618e;
        Logger.m26787d(this.f39106a, Logger.FeatureTag.REDIRECTS, "start monitoring of redirect/expand, activity: ", activity, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        C5573c m25357a = BrandSafetyUtils.m25357a(activity);
        if ((m25357a instanceof C5618e) && (c5618e = (C5618e) m25357a) != null) {
            c5618e.f40343ap = activity.toString();
            C5625l i = c5618e.m25747i();
            if (i != null && i.f40410e != null) {
                i.f40410e.m25662a("redirectActivityName=" + c5618e.f40343ap);
            }
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: e */
    public void mo25332e(String str) {
        synchronized (f38700L) {
            for (C5618e c5618e : f38700L.values()) {
                if (c5618e.f39155V && c5618e.f40343ap != null && c5618e.f40343ap.equals(str)) {
                    m25263a(c5618e, false, "onActivityDestroyed");
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    public void m25316a(String str, String str2, String str3, C5617d c5617d, Bundle bundle) {
        C5618e c5618e;
        Activity a = m25667a(bundle);
        if (this.f38707O.contains(c5617d.f40312c)) {
            Logger.m26788d(this.f39106a, "handle REVENUE_EVENT - impression with id ", c5617d.f40312c, " has already been reported, ignoring. ");
            return;
        }
        if (mo25334f(str, str2)) {
            synchronized (f38700L) {
                c5618e = f38700L.get(c5617d);
                if (c5618e == null) {
                    c5618e = m25235a(a, str2, c5617d.f40312c, bundle);
                    f38700L.put(c5617d, c5618e);
                    Logger.m26788d(this.f39106a, "New activity banner created for ", str2, ", banner key is ", c5617d, ", current activity banners size is ", Integer.valueOf(f38700L.size()), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                } else {
                    if (c5618e.f39135A == null) {
                        c5618e.f39135A = bundle;
                    }
                    if (c5618e.f39136B == null || c5618e.f39137C == null) {
                        c5618e.m25729a(m25680a(a));
                    }
                }
            }
            if (c5618e != null) {
                if (bundle.getString("revenue_event") != null) {
                    c5618e.f39150P = bundle.getString("revenue_event");
                } else {
                    c5618e.f39150P = "unknown";
                }
                c5618e.f39147M = str3;
                m25263a(c5618e, false, "handleRevenueEvent");
                Logger.m26788d(this.f39106a, "Revenue event set to ", bundle.getString("revenue_event"), " for eventId ", c5617d.f40312c);
                c5618e.f40329ab = true;
            }
        } else {
            this.f39109d++;
        }
        m25269a(str2, str3, c5617d, bundle);
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: b */
    public boolean mo25327b(String str, String str2, String str3) {
        Set<C5617d> keySet;
        C5625l i;
        String m25413d = BrandSafetyUtils.m25413d();
        synchronized (f38700L) {
            keySet = f38700L.keySet();
        }
        Iterator<C5617d> it = keySet.iterator();
        while (it.hasNext()) {
            C5618e c5618e = f38700L.get(it.next());
            if (c5618e != null && str2 != null && str2.equals(c5618e.f39145K) && (i = c5618e.m25747i()) != null && i.f40410e != null && str3 != null && (str3.equals(i.f40410e.f39057m) || str3.equals(m25413d))) {
                Logger.m26788d(this.f39106a, "redirect url was loaded to the ad web view: ", str2, " url: ", str3, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                i.m26523j().m26344a(true);
                return true;
            }
        }
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: a */
    public boolean mo25321a(String str, String str2, boolean z, String str3) {
        return false;
    }

    /* renamed from: r */
    public static String m25300r(String str) {
        synchronized (f38700L) {
            for (C5618e c5618e : f38700L.values()) {
                if (c5618e.f39158m != null && c5618e.f39158m.contains(str)) {
                    return c5618e.f39167v;
                }
            }
            return null;
        }
    }

    /* renamed from: g */
    public void m25335g(String str, String str2) {
        Set<C5617d> keySet;
        CreativeInfo j;
        RunnableC5528a runnableC5528a;
        AdNetworkDiscovery m25939j;
        WeakReference<View> mo25775a;
        Logger.m26788d(this.f39106a, "set on video completed event has been triggered - started for sdk= ", str, ",   adId= ", str2);
        synchronized (f38700L) {
            keySet = f38700L.keySet();
        }
        for (C5617d c5617d : keySet) {
            C5618e c5618e = f38700L.get(c5617d);
            if (c5618e != null && (j = c5618e.m25748j()) != null && !TextUtils.isEmpty(j.m26313L()) && j.m26313L().equals(str2)) {
                Logger.m26788d(this.f39106a, "set on video completed event has been triggered - found ci= ", j.m26346aa());
                c5618e.m25747i().f40416k = true;
                c5618e.m25713A();
                RunnableC5528a runnableC5528a2 = c5618e.f40341an;
                if (runnableC5528a2 != null || (m25939j = CreativeInfoManager.m25939j(str)) == null || (mo25775a = m25939j.mo25775a(c5617d)) == null || mo25775a.get() == null) {
                    runnableC5528a = runnableC5528a2;
                } else {
                    RunnableC5528a runnableC5528a3 = new RunnableC5528a(c5618e, mo25775a, this.f39110e, c5617d);
                    c5618e.f40341an = runnableC5528a3;
                    Logger.m26788d(this.f39106a, "set on video completed event has been triggered - new task created= ", runnableC5528a3);
                    runnableC5528a = runnableC5528a3;
                }
                if (runnableC5528a != null) {
                    if (c5618e.f40341an.f38734d != null) {
                        Logger.m26787d(this.f39106a, Logger.FeatureTag.AD_CAPTURE, "on video completed - cancelling existing taskFuture ", c5618e.f40341an.f38734d);
                        c5618e.f40341an.f38734d.cancel(false);
                        c5618e.f40341an.f38734d = null;
                    }
                    c5618e.f40341an.f38734d = this.f39103E.scheduleWithFixedDelay(runnableC5528a, 500L, SafeDK.getInstance().m25113Z() * 1000, TimeUnit.MILLISECONDS);
                } else {
                    Logger.m26788d(this.f39106a, "set on video completed event has been triggered - impression handler is null, could not start future task.");
                }
            }
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.AbstractC5572b, com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: b */
    public void mo25324b() {
        synchronized (f38700L) {
            for (C5618e c5618e : f38700L.values()) {
                if (c5618e.f40329ab) {
                    Logger.m26788d(this.f39106a, "report fullscreen ad detected, stop taking screenshots, event ID: ", c5618e.m25761w(), ", type: ", c5618e.f39161p.name());
                    c5618e.f39149O = true;
                    c5618e.m25726a(C5626m.f40434D, new C5626m.a[0]);
                }
            }
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.AbstractC5572b, com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: c */
    public void mo25329c() {
        synchronized (f38700L) {
            for (C5618e c5618e : f38700L.values()) {
                if (c5618e.f40329ab) {
                    c5618e.m25726a(C5626m.f40435E, new C5626m.a[0]);
                }
            }
        }
    }

    /* renamed from: j */
    public int m25337j() {
        int i;
        synchronized (f38700L) {
            Iterator<C5618e> it = f38700L.values().iterator();
            i = 0;
            while (it.hasNext()) {
                if (it.next().f40329ab) {
                    i++;
                }
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public Boolean m25238a(C5618e c5618e, List<String> list, C5617d c5617d) {
        boolean z;
        boolean z2;
        String m26355aj;
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    if (c5618e.f39145K == null || list.contains(c5618e.f39145K)) {
                        z = true;
                    } else {
                        Logger.m26788d(this.f39106a, "web view scanner - ad info view address not found in views hierarchy: ", c5618e.f39145K, " adUnitId: ", c5617d.f40310a, " no res propagation");
                        z = false;
                    }
                    String str = null;
                    CreativeInfo j = c5618e.m25748j();
                    if (j == null || (m26355aj = j.m26355aj()) == null || !WebView.class.isAssignableFrom(Class.forName(m26355aj)) || (str = j.m26356ak()) == null || list.contains(str)) {
                        z2 = true;
                    } else {
                        Logger.m26788d(this.f39106a, "web view scanner - matching object address not found in views hierarchy: ", str, " adUnitId: ", c5617d.f40310a, " no res propagation");
                        z2 = false;
                    }
                    if (z && z2) {
                        Logger.m26788d(this.f39106a, "web view scanner - found adInfo view in hierarchy. adUnitId: ", c5617d.f40310a, " viewAddress: ", c5618e.f39145K, " matchingObjectAddress: ", str);
                        return true;
                    }
                    Logger.m26788d(this.f39106a, "web view scanner - not all ad views are found in hierarchy - no propagation, adUnitId: ", c5617d.f40310a, "viewAddress: ", c5618e.f39145K, " matchingObjectAddress: ", str);
                    return false;
                }
            } catch (Exception e) {
                Logger.m26790e(this.f39106a, "caught exception", e.getMessage());
                return false;
            }
        }
        Logger.m26788d(this.f39106a, "web view scanner - no views in hierarchy for info view: ", c5618e.f39145K, " adUnitId: ", c5617d.f40310a, " no res propagation");
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: f */
    public boolean mo25333f(String str) {
        synchronized (f38700L) {
            for (C5618e c5618e : f38700L.values()) {
                if (c5618e != null && c5618e.f40329ab && c5618e.m25735c() != null && c5618e.m25735c().equals(str)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* renamed from: s */
    public boolean m25344s(String str) {
        Set<C5617d> keySet;
        C5618e c5618e;
        if (str == null) {
            return false;
        }
        Logger.m26788d(this.f39106a, "bannerInfoExists started, creativeId = ", str);
        synchronized (f38700L) {
            keySet = f38700L.keySet();
        }
        if (!keySet.isEmpty()) {
            for (C5617d c5617d : keySet) {
                if (c5617d != null && (c5618e = f38700L.get(c5617d)) != null && c5618e.m25764z() != null && c5618e.m25764z().equals(str)) {
                    Logger.m26788d(this.f39106a, "bannerInfoExists banner info exists : ", c5618e);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.AbstractC5572b, com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: a */
    public void mo25310a(C5573c c5573c, String str, boolean z) {
        if (c5573c instanceof C5618e) {
            m25263a((C5618e) c5573c, z, str);
        }
    }

    /* renamed from: a */
    public static void m25264a(C5627n c5627n) {
        try {
            if (SafeDK.getInstance().m25105Q()) {
                synchronized (f38700L) {
                    for (C5618e c5618e : f38700L.values()) {
                        if (c5618e != null && c5618e.f40329ab && c5618e.m25735c() != null && c5618e.m25735c().equals(C5666h.f41176o)) {
                            c5618e.m25738d("MUR:" + System.currentTimeMillis() + C5626m.f40461ad + c5627n);
                        }
                    }
                }
            }
        } catch (Exception e) {
            Logger.m26788d("BannerFinder", "handleMintegralIntentReport exception", e);
        }
    }

    /* renamed from: a */
    public static void m25254a(RedirectDetails redirectDetails) {
        try {
            if (SafeDK.getInstance().m25105Q()) {
                synchronized (f38700L) {
                    for (C5618e c5618e : f38700L.values()) {
                        if (c5618e != null && c5618e.f40329ab && c5618e.f39158m != null && c5618e.f39158m.contains(redirectDetails.f39070f)) {
                            c5618e.m25738d("MUR:" + System.currentTimeMillis() + C5626m.f40461ad + redirectDetails);
                        }
                    }
                }
            }
        } catch (Exception e) {
            Logger.m26788d("BannerFinder", "handleMintegralRedirectReport exception", e);
        }
    }

    /* renamed from: a */
    public static void m25265a(C5636w c5636w) {
        try {
            if (SafeDK.getInstance().m25105Q()) {
                synchronized (f38700L) {
                    for (C5618e c5618e : f38700L.values()) {
                        if (c5618e != null && c5618e.f40329ab && c5618e.f39158m != null && c5618e.f39158m.contains(c5636w.f40560c)) {
                            c5618e.m25738d("MUR:" + System.currentTimeMillis() + C5626m.f40461ad + c5636w);
                        }
                    }
                }
            }
        } catch (Exception e) {
            Logger.m26788d("BannerFinder", "handleMintegralTouchReport exception", e);
        }
    }

    /* renamed from: a */
    public static void m25273a(String str, StackTraceElement[] stackTraceElementArr) {
        try {
            if (SafeDK.getInstance().m25105Q()) {
                synchronized (f38700L) {
                    for (C5618e c5618e : f38700L.values()) {
                        if (c5618e != null && c5618e.f40329ab && c5618e.f39158m != null && c5618e.f39158m.contains(str)) {
                            c5618e.m25738d("MUR:" + System.currentTimeMillis() + C5626m.f40461ad + Arrays.asList(stackTraceElementArr));
                        }
                    }
                }
            }
        } catch (Exception e) {
            Logger.m26788d("BannerFinder", "handleMintegralCallStackTrace exception", e);
        }
    }

    /* renamed from: a */
    public static void m25272a(String str, List<String> list) {
        try {
            if (SafeDK.getInstance().m25105Q()) {
                synchronized (f38700L) {
                    for (C5618e c5618e : f38700L.values()) {
                        if (c5618e != null && c5618e.f40329ab && c5618e.f39158m != null && c5618e.f39158m.contains(str)) {
                            c5618e.m25738d("MUR:byAddr:" + System.currentTimeMillis() + C5626m.f40461ad + list);
                            return;
                        }
                    }
                    for (C5618e c5618e2 : f38700L.values()) {
                        if (c5618e2 != null && c5618e2.f40329ab && c5618e2.m25735c() != null && c5618e2.m25735c().equals(C5666h.f41176o)) {
                            c5618e2.m25738d("MUR:bySdk:" + System.currentTimeMillis() + C5626m.f40461ad + list);
                        }
                    }
                }
            }
        } catch (Exception e) {
            Logger.m26788d("BannerFinder", "handleMintegralReflectionCall exception", e);
        }
    }
}
