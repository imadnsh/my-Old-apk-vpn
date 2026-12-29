package com.safedk.android.analytics.brandsafety;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import com.adjust.sdk.Constants;
import com.applovin.mediation.ads.MaxAdView;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.ironsource.C5126m4;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.AppLovinBridge;
import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.safedk.android.analytics.brandsafety.FileUploadManager;
import com.safedk.android.analytics.brandsafety.RedirectDetails;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.analytics.events.RedirectEvent;
import com.safedk.android.analytics.events.base.StatsEvent;
import com.safedk.android.internal.C5649b;
import com.safedk.android.utils.C5660b;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.LimitedConcurrentHashMap;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* renamed from: com.safedk.android.analytics.brandsafety.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC5572b implements InterfaceC5571a {

    /* renamed from: A */
    protected static final float f39077A = 80.0f;

    /* renamed from: B */
    protected static final List<String> f39078B = Arrays.asList("com.unity3d.ads");

    /* renamed from: F */
    protected static final Map<String, C5626m> f39079F = new LimitedConcurrentHashMap(90);

    /* renamed from: f */
    public static final String f39080f = "ad_format";

    /* renamed from: g */
    protected static final String f39081g = "type";

    /* renamed from: h */
    protected static final String f39082h = "WILL_DISPLAY";

    /* renamed from: i */
    protected static final String f39083i = "WILL_LOAD";

    /* renamed from: j */
    protected static final String f39084j = "DID_HIDE";

    /* renamed from: k */
    protected static final String f39085k = "DID_CLICKED";

    /* renamed from: l */
    protected static final String f39086l = "DID_LOAD";

    /* renamed from: m */
    protected static final String f39087m = "DID_DISPLAY";

    /* renamed from: n */
    protected static final String f39088n = "DID_FAIL_DISPLAY";

    /* renamed from: o */
    protected static final String f39089o = "id";

    /* renamed from: p */
    protected static final String f39090p = "network_name";

    /* renamed from: q */
    protected static final String f39091q = "third_party_ad_placement_id";

    /* renamed from: r */
    protected static final String f39092r = "creative_id";

    /* renamed from: s */
    protected static final String f39093s = "max_ad_unit_id";

    /* renamed from: t */
    protected static final String f39094t = "ad_view";

    /* renamed from: u */
    protected static final String f39095u = "dsp_name";

    /* renamed from: v */
    public static final int f39096v = 120;

    /* renamed from: w */
    public static final String f39097w = "revenue_event";

    /* renamed from: x */
    public static final String f39098x = "unknown";

    /* renamed from: y */
    public static final String f39099y = "no_CI_report";

    /* renamed from: z */
    protected static final String f39100z = "_BIDDING";

    /* renamed from: a */
    protected String f39106a;

    /* renamed from: b */
    protected List<String> f39107b;

    /* renamed from: c */
    protected BrandSafetyUtils.AdType f39108c;

    /* renamed from: e */
    int f39110e;

    /* renamed from: d */
    protected int f39109d = 0;

    /* renamed from: C */
    protected final Map<String, C5573c> f39101C = new ConcurrentHashMap();

    /* renamed from: D */
    protected final Set<String> f39102D = new HashSet();

    /* renamed from: E */
    protected final ScheduledExecutorService f39103E = Executors.newScheduledThreadPool(1);

    /* renamed from: G */
    protected final List<InterfaceC5635v> f39104G = new ArrayList();

    /* renamed from: H */
    protected Map<String, RedirectData> f39105H = null;

    /* renamed from: a */
    protected abstract C5573c mo25302a(String str, String str2, String str3, BrandSafetyUtils.ScreenShotOrientation screenShotOrientation, String str4, String str5);

    protected AbstractC5572b(BrandSafetyUtils.AdType adType, List<String> list, String str, int i) {
        this.f39110e = 0;
        this.f39106a = str;
        this.f39108c = adType;
        this.f39107b = list;
        this.f39110e = i;
        Logger.m26788d(this.f39106a, "ctor started, type: ", this.f39108c, ", supported formats: ", this.f39107b, ", maxAttemptsToCaptureImage = ", Integer.valueOf(i), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        m25688f();
        C5649b.getInstance().registerBackgroundForegroundListener(this);
        AppLovinBridge.registerToReceiveMaxEvents(this);
        AppLovinBridge.registerToReceiveMaxRevenueEvents(this);
        if (Build.VERSION.SDK_INT >= 21) {
            ((ScheduledThreadPoolExecutor) this.f39103E).setRemoveOnCancelPolicy(true);
            Logger.m26788d(this.f39106a, "ctor thread pool removal policy set");
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: d */
    public C5573c mo25331d(String str) {
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: a */
    public BrandSafetyUtils.AdType mo25666a() {
        return this.f39108c;
    }

    /* renamed from: d */
    public int m25704d() {
        return this.f39101C.size();
    }

    /* renamed from: f */
    private void m25688f() {
        List<BrandSafetyUtils.C5545d> m25407c = BrandSafetyUtils.m25407c(this.f39108c);
        for (int i = 0; i < m25407c.size(); i++) {
            BrandSafetyUtils.C5545d c5545d = m25407c.get(i);
            String str = c5545d.m25452a() + "_" + c5545d.m25454c();
            synchronized (this.f39101C) {
                this.f39101C.put(str, mo25302a(c5545d.m25452a(), c5545d.m25453b(), c5545d.m25454c(), c5545d.m25455d(), c5545d.m25456e(), c5545d.m25457f()));
            }
        }
        Logger.m26788d(this.f39106a, "restore impressions for upload - number of loaded impressions to report ", Integer.valueOf(this.f39101C.size()), " ", this.f39101C.keySet());
        if (this.f39101C.size() > 0 && StatsCollector.m25205b()) {
            m25707e();
        }
    }

    /* renamed from: a */
    protected boolean m25697a(String str, View view) {
        AdNetworkDiscovery m25939j;
        if (str != null && (m25939j = CreativeInfoManager.m25939j(str)) != null) {
            return m25939j.mo25833e(view);
        }
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5619f
    /* renamed from: a */
    public void mo25692a(FileUploadManager.C5552b c5552b, FileUploadManager.C5551a c5551a, String str, String str2) {
        Logger.m26788d(this.f39106a, "handle upload request started, imageToUpload=", str, ", adInfoCollectionForUpload=", this.f39101C);
        if (this.f39101C.get(str) != null) {
            m25675a(str, c5552b, c5551a, str2);
        } else {
            Logger.m26788d(this.f39106a, "handle upload request - adInfoCollectionForUpload doesn't contain imageToUpload ", str);
        }
        Logger.m26788d(this.f39106a, "handle upload request - adInfoCollectionForUpload remove key ", str);
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5619f
    /* renamed from: g */
    public void mo25708g(String str) {
        Logger.m26788d(this.f39106a, "handle discard request started, imageToDiscard=", str, ", adInfoCollectionForUpload=", this.f39101C, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        m25709h(str);
        C5573c c5573c = this.f39101C.get(str);
        if (c5573c != null) {
            for (C5625l c5625l : c5573c.m25745g()) {
                if (str.contains(c5625l.f40407a)) {
                    mo25326b(c5625l);
                }
            }
        }
        Logger.m26788d(this.f39106a, "handle discard request - adInfoCollectionForUpload remove key ", str);
        synchronized (this.f39101C) {
            this.f39101C.remove(str);
            Logger.m26788d(this.f39106a, "handle discard request - number of loaded impressions to report ", Integer.valueOf(this.f39101C.size()), " ", this.f39101C.keySet());
        }
    }

    /* renamed from: h */
    public void m25709h(String str) {
        Logger.m26788d(this.f39106a, "Cleaning stored impressions: ", str);
        BrandSafetyUtils.m25372a(this.f39108c, str);
        m25710i(str);
    }

    /* renamed from: i */
    protected void m25710i(String str) {
        Logger.m26788d(this.f39106a, "removal all impression images started, reportedImage = ", str, ", adInfoCollectionForUpload keys = ", this.f39101C.keySet(), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        if (str.contains("_")) {
            String str2 = str.split("_")[1];
            Logger.m26788d(this.f39106a, "removal all impression images impressionId = ", str2);
            synchronized (this.f39101C) {
                Iterator<Map.Entry<String, C5573c>> it = this.f39101C.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<String, C5573c> next = it.next();
                    if (next.getKey().endsWith(str2)) {
                        Logger.m26788d(this.f39106a, "removal all impression images removing ", next.getKey(), " ");
                        it.remove();
                    }
                }
                Logger.m26788d(this.f39106a, "removal all impression images - number of loaded impressions to report ", Integer.valueOf(this.f39101C.size()), " ", this.f39101C.keySet());
            }
        }
        File file = new File(SafeDK.getInstance().m25122ae() + this.f39108c);
        Logger.m26788d(this.f39106a, "removal all impression images getting files for dir", file.getPath());
        Logger.m26788d(this.f39106a, "removal all impression images files for dir", file.getPath(), " : ", C5660b.m26815a(file.getPath()));
    }

    /* renamed from: j */
    protected String m25711j(String str) {
        String[] split;
        if (str != null && (split = new File(str).getName().replace(BrandSafetyUtils.f38767a, "").split("_")) != null && split.length >= 4) {
            return split[0] + "_" + split[2];
        }
        return null;
    }

    /* renamed from: a */
    private void m25675a(final String str, final FileUploadManager.C5552b c5552b, final FileUploadManager.C5551a c5551a, final String str2) {
        synchronized (this.f39101C) {
            Logger.m26788d(this.f39106a, "Uploading impression ", str, " to server, timeout=", Integer.valueOf(SafeDK.getInstance().m25100L()), "ms", ", adInfoCollectionForUpload = ", this.f39101C, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        }
        this.f39103E.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.b.1
            @Override // java.lang.Runnable
            public void run() {
                AbstractC5572b.this.m25676a(str, c5552b, c5551a, str2, 0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:28:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x027c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0266  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m25676a(final java.lang.String r21, final com.safedk.android.analytics.brandsafety.FileUploadManager.C5552b r22, final com.safedk.android.analytics.brandsafety.FileUploadManager.C5551a r23, final java.lang.String r24, final int r25) {
        /*
            Method dump skipped, instructions count: 718
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.AbstractC5572b.m25676a(java.lang.String, com.safedk.android.analytics.brandsafety.FileUploadManager$b, com.safedk.android.analytics.brandsafety.FileUploadManager$a, java.lang.String, int):void");
    }

    /* renamed from: e */
    public synchronized void m25707e() {
        Logger.m26788d(this.f39106a, "synchronize impressions and events - impression size is: ", Integer.valueOf(this.f39101C.size()), " and keys: ", this.f39101C.keySet(), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        Logger.m26788d(this.f39106a, "synchronize impressions and events - BrandSafetyEvents keys ", StatsCollector.m25206c().m25212a(StatsCollector.EventType.BrandSafety).keySet());
        ConcurrentHashMap<String, StatsEvent> m25212a = StatsCollector.m25206c().m25212a(StatsCollector.EventType.BrandSafety);
        Iterator<Map.Entry<String, C5573c>> it = this.f39101C.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, C5573c> next = it.next();
            C5573c value = next.getValue();
            String key = next.getKey();
            C5625l m25747i = value.m25747i();
            if (m25747i != null) {
                if (m25747i.f40408c != null && m25747i.f40408c.f40396b != null) {
                    Logger.m26788d(this.f39106a, "synchronize impressions and events - deleting file: ", m25747i.f40408c.f40396b);
                    BrandSafetyUtils.m25414d(m25747i.f40408c.f40396b);
                }
                BrandSafetyEvent brandSafetyEvent = (BrandSafetyEvent) m25212a.get(m25747i.f40407a);
                if (brandSafetyEvent != null && key != null && key.equals(brandSafetyEvent.m26609h())) {
                    if (brandSafetyEvent.m26609h() != null) {
                        Logger.m26788d(this.f39106a, "synchronize impressions and events - clearing image hash value: ", brandSafetyEvent.m26609h());
                        brandSafetyEvent.m26605c();
                    }
                }
                String str = this.f39106a;
                Object[] objArr = new Object[6];
                objArr[0] = "synchronize impressions and events - remove impressionId: ";
                objArr[1] = m25747i.f40407a;
                objArr[2] = ", impression hash: ";
                objArr[3] = key;
                objArr[4] = ", event hash: ";
                objArr[5] = brandSafetyEvent != null ? brandSafetyEvent.m26609h() : "null";
                Logger.m26788d(str, objArr);
                it.remove();
            }
        }
        Logger.m26788d(this.f39106a, "synchronize impressions and events - number of loaded impressions to report ", Integer.valueOf(this.f39101C.size()), " ", this.f39101C.keySet());
    }

    /* renamed from: k */
    public static C5573c m25689k(String str) {
        if (str != null) {
            for (AbstractC5572b abstractC5572b : SafeDK.getInstance().m25151y()) {
                synchronized (abstractC5572b.f39101C) {
                    Logger.m26788d("AdFinderBase", "get impression ad info by image ID: ", str, ", type: ", abstractC5572b.mo25666a(), ", keys: ", abstractC5572b.f39101C.keySet(), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                }
                C5573c c5573c = abstractC5572b.f39101C.get(str);
                if (c5573c != null) {
                    return c5573c;
                }
            }
            return null;
        }
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: c */
    public C5573c mo25328c(String str) {
        return null;
    }

    /* renamed from: l */
    public C5573c mo25338l(String str) {
        return null;
    }

    /* renamed from: a */
    public void m25694a(C5573c c5573c, C5625l c5625l) {
        if (c5573c != null && c5625l.f40408c != null && c5625l.f40408c.f40395a != null && c5625l.f40407a != null) {
            Logger.m26788d(this.f39106a, "add info collection for upload ", c5625l.f40408c.f40395a, "_", c5625l.f40407a, ", file = ", c5625l.f40408c.f40396b);
            synchronized (this.f39101C) {
                this.f39101C.put(c5625l.f40408c.f40395a + "_" + c5625l.f40407a, c5573c);
                Logger.m26788d(this.f39106a, "add info collection for upload - number of loaded impressions to report ", Integer.valueOf(this.f39101C.size()), " ", this.f39101C.keySet());
            }
        }
    }

    /* renamed from: c */
    public boolean m25703c(String str, String str2) {
        return this.f39101C.containsKey(str + "_" + str2);
    }

    /* renamed from: d */
    public boolean m25705d(String str, String str2) {
        return this.f39102D.contains(str + "_" + str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003f, code lost:
    
        if (com.safedk.android.analytics.brandsafety.BrandSafetyUtils.m25353a(r11, r5) == com.safedk.android.analytics.brandsafety.BrandSafetyUtils.ScreenshotValidity.VALID) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0041, code lost:
    
        r11 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0054, code lost:
    
        com.safedk.android.utils.Logger.m26788d(r9.f39106a, "Image file validation check hashValue = ", r12, ", dimen h,w: ", java.lang.Integer.valueOf(r4.getHeight()), ",", java.lang.Integer.valueOf(r4.getWidth()), ", bitmapScanResult result = ", r5, ", isValid = ", java.lang.Boolean.valueOf(r11), ", filename = ", r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:?, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00a2, code lost:
    
        r10 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00b5, code lost:
    
        com.safedk.android.utils.Logger.m26788d(r9.f39106a, "Image file validation check exception : ", r10.getMessage(), r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00c8, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0044, code lost:
    
        r11 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0050, code lost:
    
        if (com.safedk.android.analytics.brandsafety.BrandSafetyUtils.m25394b(r11, r5) == com.safedk.android.analytics.brandsafety.BrandSafetyUtils.ScreenshotValidity.VALID) goto L12;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected boolean m25706d(java.lang.String r10, java.lang.String r11, java.lang.String r12) {
        /*
            r9 = this;
            r0 = 3
            r1 = 2
            r2 = 0
            r3 = 1
            java.io.File r4 = new java.io.File     // Catch: java.lang.Throwable -> Lb3
            r4.<init>(r10)     // Catch: java.lang.Throwable -> Lb3
            boolean r4 = r4.exists()     // Catch: java.lang.Throwable -> Lb3
            if (r4 == 0) goto La4
            android.graphics.Bitmap r4 = android.graphics.BitmapFactory.decodeFile(r10)     // Catch: java.lang.Throwable -> Lb3
            int r5 = r4.getWidth()     // Catch: java.lang.Throwable -> Lb3
            float r5 = (float) r5     // Catch: java.lang.Throwable -> Lb3
            int r6 = r4.getHeight()     // Catch: java.lang.Throwable -> Lb3
            float r6 = (float) r6     // Catch: java.lang.Throwable -> Lb3
            boolean r5 = com.safedk.android.utils.C5672n.m26970a(r5, r6)     // Catch: java.lang.Throwable -> Lb3
            if (r5 != 0) goto L46
            int r5 = r4.getWidth()     // Catch: java.lang.Throwable -> Lb3
            float r5 = (float) r5     // Catch: java.lang.Throwable -> Lb3
            int r6 = r4.getHeight()     // Catch: java.lang.Throwable -> Lb3
            float r6 = (float) r6     // Catch: java.lang.Throwable -> Lb3
            boolean r5 = com.safedk.android.utils.C5672n.m26987b(r5, r6)     // Catch: java.lang.Throwable -> Lb3
            if (r5 == 0) goto L35
            goto L46
        L35:
            com.safedk.android.analytics.brandsafety.BrandSafetyUtils$a r5 = com.safedk.android.analytics.brandsafety.BrandSafetyUtils.m25355a(r11, r4)     // Catch: java.lang.Throwable -> Lb3
            com.safedk.android.analytics.brandsafety.BrandSafetyUtils$ScreenshotValidity r11 = com.safedk.android.analytics.brandsafety.BrandSafetyUtils.m25353a(r11, r5)     // Catch: java.lang.Throwable -> Lb3
            com.safedk.android.analytics.brandsafety.BrandSafetyUtils$ScreenshotValidity r6 = com.safedk.android.analytics.brandsafety.BrandSafetyUtils.ScreenshotValidity.VALID     // Catch: java.lang.Throwable -> Lb3
            if (r11 != r6) goto L43
        L41:
            r11 = 1
            goto L54
        L43:
        L44:
            r11 = 0
            goto L54
        L46:
            com.safedk.android.analytics.brandsafety.BrandSafetyUtils$a r5 = com.safedk.android.analytics.brandsafety.BrandSafetyUtils.m25395b(r11, r4)     // Catch: java.lang.Throwable -> Lb3
            com.safedk.android.analytics.brandsafety.BrandSafetyUtils$ScreenshotValidity r11 = com.safedk.android.analytics.brandsafety.BrandSafetyUtils.m25394b(r11, r5)     // Catch: java.lang.Throwable -> Lb3
            com.safedk.android.analytics.brandsafety.BrandSafetyUtils$ScreenshotValidity r6 = com.safedk.android.analytics.brandsafety.BrandSafetyUtils.ScreenshotValidity.VALID     // Catch: java.lang.Throwable -> Lb3
            if (r11 != r6) goto L53
            goto L41
        L53:
            goto L44
        L54:
            java.lang.String r6 = r9.f39106a     // Catch: java.lang.Throwable -> La2
            r7 = 12
            java.lang.Object[] r7 = new java.lang.Object[r7]     // Catch: java.lang.Throwable -> La2
            java.lang.String r8 = "Image file validation check hashValue = "
            r7[r2] = r8     // Catch: java.lang.Throwable -> La2
            r7[r3] = r12     // Catch: java.lang.Throwable -> La2
            java.lang.String r12 = ", dimen h,w: "
            r7[r1] = r12     // Catch: java.lang.Throwable -> La2
            int r12 = r4.getHeight()     // Catch: java.lang.Throwable -> La2
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)     // Catch: java.lang.Throwable -> La2
            r7[r0] = r12     // Catch: java.lang.Throwable -> La2
            r12 = 4
            java.lang.String r8 = ","
            r7[r12] = r8     // Catch: java.lang.Throwable -> La2
            r12 = 5
            int r4 = r4.getWidth()     // Catch: java.lang.Throwable -> La2
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> La2
            r7[r12] = r4     // Catch: java.lang.Throwable -> La2
            r12 = 6
            java.lang.String r4 = ", bitmapScanResult result = "
            r7[r12] = r4     // Catch: java.lang.Throwable -> La2
            r12 = 7
            r7[r12] = r5     // Catch: java.lang.Throwable -> La2
            r12 = 8
            java.lang.String r4 = ", isValid = "
            r7[r12] = r4     // Catch: java.lang.Throwable -> La2
            r12 = 9
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r11)     // Catch: java.lang.Throwable -> La2
            r7[r12] = r4     // Catch: java.lang.Throwable -> La2
            r12 = 10
            java.lang.String r4 = ", filename = "
            r7[r12] = r4     // Catch: java.lang.Throwable -> La2
            r12 = 11
            r7[r12] = r10     // Catch: java.lang.Throwable -> La2
            com.safedk.android.utils.Logger.m26788d(r6, r7)     // Catch: java.lang.Throwable -> La2
            goto Lb2
        La2:
            r10 = move-exception
            goto Lb5
        La4:
            java.lang.String r11 = r9.f39106a     // Catch: java.lang.Throwable -> Lb3
            java.lang.Object[] r12 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> Lb3
            java.lang.String r4 = "Image file validation check file does not exist = "
            r12[r2] = r4     // Catch: java.lang.Throwable -> Lb3
            r12[r3] = r10     // Catch: java.lang.Throwable -> Lb3
            com.safedk.android.utils.Logger.m26788d(r11, r12)     // Catch: java.lang.Throwable -> Lb3
            r11 = 1
        Lb2:
            goto Lc8
        Lb3:
            r10 = move-exception
            r11 = 1
        Lb5:
            java.lang.String r12 = r9.f39106a
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.String r4 = "Image file validation check exception : "
            r0[r2] = r4
            java.lang.String r2 = r10.getMessage()
            r0[r3] = r2
            r0[r1] = r10
            com.safedk.android.utils.Logger.m26788d(r12, r0)
        Lc8:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.AbstractC5572b.m25706d(java.lang.String, java.lang.String, java.lang.String):boolean");
    }

    /* renamed from: a */
    protected String m25691a(List<C5629p> list) {
        if (list == null || list.size() == 0) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder(C5126m4.j.f36037d);
        for (int i = 0; i < list.size() - 1; i++) {
            sb.append(list.get(i).f40530a.m26356ak());
            sb.append(", ");
        }
        sb.append(list.get(list.size() - 1).f40530a.m26356ak());
        sb.append(C5126m4.j.f36039e);
        return sb.toString();
    }

    /* renamed from: a */
    protected static String[] m25680a(Activity activity) {
        String str;
        String str2 = null;
        if (activity != null) {
            String obj = activity.toString();
            str2 = BrandSafetyUtils.m25368a(obj, true);
            str = BrandSafetyUtils.m25368a(obj, false);
        } else {
            str = null;
        }
        return new String[]{str, str2};
    }

    /* renamed from: a */
    protected void m25693a(C5573c c5573c) {
        if (c5573c != null && !c5573c.f39143I) {
            Logger.m26787d(this.f39106a, Logger.FeatureTag.AD_CAPTURE, "clearing any images taken previously");
            C5625l m25747i = c5573c.m25747i();
            if (m25747i != null) {
                m25695a(m25747i);
            }
            c5573c.f39143I = true;
            return;
        }
        Logger.m26788d(this.f39106a, "avoid clearing any images taken previously");
    }

    /* renamed from: a */
    public void m25695a(C5625l c5625l) {
        String str = this.f39106a;
        Object[] objArr = new Object[4];
        objArr[0] = "remove impression screenshots started with impression: ";
        objArr[1] = c5625l;
        objArr[2] = ", report impression size is: ";
        objArr[3] = this.f39102D != null ? Integer.valueOf(this.f39102D.size()) : "null";
        Logger.m26788d(str, objArr);
        if (c5625l != null) {
            String str2 = c5625l.f40409d;
            if (str2 == null && c5625l.f40408c != null) {
                str2 = c5625l.f40408c.f40396b;
            }
            if (str2 != null) {
                Logger.m26788d(this.f39106a, "Calling remove ad files, filename = ", str2);
                BrandSafetyUtils.m25414d(str2);
                c5625l.f40409d = null;
            } else {
                Logger.m26788d(this.f39106a, "lastActivityImpressionScreenshotFilename is null and image is: ", c5625l.f40408c);
            }
        }
        this.f39102D.clear();
    }

    /* renamed from: a */
    public static boolean m25679a(C5573c c5573c, CreativeInfo creativeInfo) {
        String m25870a;
        return CreativeInfoManager.m25904a(creativeInfo.m26319R() == null ? creativeInfo.m26318Q() : creativeInfo.m26319R(), AdNetworkConfiguration.REPLACE_PREFETCH_CREATIVE_ID_WITH_MAX_CREATIVE_ID, false) && (m25870a = CreativeInfoManager.m25870a(creativeInfo.m26318Q(), AdNetworkConfiguration.REPLACE_PREFETCH_CREATIVE_ID_WITH_MAX_CREATIVE_ID_MAX_NETWORK_NAMES, (String) null)) != null && m25870a.contains(c5573c.m25713A()) && c5573c.m25764z() != null;
    }

    /* renamed from: b */
    protected void m25702b(C5573c c5573c, CreativeInfo creativeInfo) {
        Logger.m26788d(this.f39106a, "should replace prefetch creativeId with max value, ad info sdk : ", c5573c.m25735c(), ", ci sdk : ", creativeInfo.m26318Q(), ", actual sdk : ", creativeInfo.m26319R());
        if (m25679a(c5573c, creativeInfo)) {
            Logger.m26788d(this.f39106a, "updating creativeId from ", c5573c.m25748j().m26315N(), " to ", c5573c.m25764z());
            c5573c.m25748j().m26392k(c5573c.m25764z());
        }
    }

    /* renamed from: a */
    static void m25671a(ViewGroup viewGroup, List<WeakReference<View>> list) {
        if (viewGroup == null) {
            return;
        }
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            list.add(new WeakReference<>(childAt));
            if (childAt instanceof ViewGroup) {
                m25671a((ViewGroup) childAt, list);
            }
        }
    }

    /* renamed from: a */
    static List<WeakReference<View>> m25670a(ViewGroup viewGroup) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new WeakReference(viewGroup));
        m25671a(viewGroup, arrayList);
        return arrayList;
    }

    /* renamed from: b */
    protected List<WeakReference<WebView>> m25699b(List<WeakReference<View>> list) {
        ArrayList arrayList = new ArrayList();
        for (WeakReference<View> weakReference : list) {
            if (C5672n.m26976a((Reference<?>) weakReference) && (weakReference.get() instanceof WebView)) {
                WebView webView = (WebView) weakReference.get();
                arrayList.add(new WeakReference(webView));
                Logger.m26788d(this.f39106a, "getWebViews added WebView address ", webView);
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    static List<String> m25685c(List<WeakReference<View>> list) {
        ArrayList arrayList = new ArrayList();
        for (WeakReference<View> weakReference : list) {
            if (C5672n.m26976a((Reference<?>) weakReference)) {
                arrayList.add(BrandSafetyUtils.m25366a(weakReference.get()));
            } else {
                arrayList.add("");
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public Activity m25690a(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
            Logger.m26788d(this.f39106a, "getActivity: now context type is: ", context.getClass().getName());
        }
        return null;
    }

    /* renamed from: a */
    static Activity m25667a(Bundle bundle) {
        Logger.m26788d("AdFinderBase", "getMaxAdViewActivity: started", ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        String m25436o = BrandSafetyUtils.m25436o(bundle.getString(f39094t, null));
        Activity foregroundActivity = C5649b.getInstance().getForegroundActivity();
        try {
            Iterator<WeakReference<Activity>> it = C5649b.getInstance().getAppActivities().iterator();
            while (it.hasNext()) {
                WeakReference<Activity> next = it.next();
                if (next != null && next.get() != null) {
                    Activity activity = next.get();
                    View findViewById = activity.findViewById(R.id.content);
                    if ((findViewById instanceof ViewGroup) && m25685c(m25670a((ViewGroup) findViewById)).contains(m25436o)) {
                        Logger.m26788d("AdFinderBase", "getMaxAdViewActivity: found activity with name ", activity.getClass().getName());
                        return activity;
                    }
                }
            }
        } catch (Exception e) {
            Logger.m26788d("AdFinderBase", "getMaxAdViewActivity: exception occurred ", e.getMessage());
        }
        return foregroundActivity;
    }

    /* renamed from: b */
    void m25700b(Activity activity) {
        String m25368a = BrandSafetyUtils.m25368a(C5649b.getInstance().getForegroundActivity().getClass().getName(), true);
        String m25368a2 = BrandSafetyUtils.m25368a(activity.getClass().getName(), true);
        if (m25368a2 != null && !m25368a2.equals(m25368a)) {
            Logger.m26788d(this.f39106a, "compare ad activity to foreground found ad activity different than foreground, ", "foreground address is: ", m25368a, ", and activity address is: ", m25368a2);
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: c */
    public void mo25596c(String str, String str2, String str3) {
    }

    /* renamed from: e */
    public static boolean m25687e(String str, String str2) {
        C5626m c5626m;
        if (str != null && (c5626m = f39079F.get(str)) != null) {
            return c5626m.m26534a(str2);
        }
        return false;
    }

    /* renamed from: a */
    public static void m25677a(String str, Long l, Long l2, String str2, C5626m.a... aVarArr) {
        if (str != null) {
            synchronized (f39079F) {
                C5626m c5626m = f39079F.get(str);
                if (c5626m == null) {
                    c5626m = new C5626m();
                    f39079F.put(str, c5626m);
                    Logger.m26788d("AdFinderBase", "add impression log event - key: ", str, ", impression log map size: ", Integer.valueOf(f39079F.size()));
                }
                c5626m.m26532a(l, l2, str2, aVarArr);
            }
            return;
        }
        Logger.m26788d("AdFinderBase", "add impression log event - event id is null, not adding impression log event");
    }

    /* renamed from: a */
    public static void m25678a(String str, String str2, C5626m.a... aVarArr) {
        if (str != null) {
            synchronized (f39079F) {
                C5626m c5626m = f39079F.get(str);
                if (c5626m == null) {
                    c5626m = new C5626m();
                    f39079F.put(str, c5626m);
                    Logger.m26788d("AdFinderBase", "add impression log event - key: ", str, ", impression log map size: ", Integer.valueOf(f39079F.size()));
                }
                c5626m.m26533a(str2, aVarArr);
            }
            return;
        }
        Logger.m26788d("AdFinderBase", "add impression log event - event id is null, not adding impression log event");
    }

    /* renamed from: a */
    public static void m25674a(C5573c c5573c, String str, C5626m.a... aVarArr) {
        if (c5573c != null) {
            if (c5573c.f39145K != null) {
                m25678a(c5573c.f39145K, str, aVarArr);
                return;
            } else {
                c5573c.m25726a(str, aVarArr);
                return;
            }
        }
        Logger.m26788d("AdFinderBase", "add impression log event - event id is null, not adding impression log event");
    }

    /* renamed from: b */
    public static void m25684b(String str, String str2, C5626m.a... aVarArr) {
        if (str != null) {
            synchronized (f39079F) {
                C5626m c5626m = f39079F.get(str);
                if (c5626m == null) {
                    c5626m = new C5626m();
                    f39079F.put(str, c5626m);
                    Logger.m26788d("AdFinderBase", "add cumulative impression log event - key: ", str, ", impression log map size: ", Integer.valueOf(f39079F.size()));
                }
                c5626m.m26536b(str2, aVarArr);
            }
            return;
        }
        Logger.m26788d("AdFinderBase", "add cumulative impression log event - event id is null, not adding impression log event");
    }

    /* renamed from: b */
    protected static void m25683b(C5573c c5573c) {
        if (c5573c != null) {
            synchronized (f39079F) {
                if (c5573c.f39146L != null && f39079F.remove(c5573c.f39146L) != null) {
                    Logger.m26788d("AdFinderBase", "clear impression log, eventId: ", c5573c.f39146L, ", impression log map size: ", Integer.valueOf(f39079F.size()));
                }
                if (c5573c.m25762x() != null) {
                    for (String str : c5573c.m25762x()) {
                        if (str != null && f39079F.remove(str) != null) {
                            Logger.m26788d("AdFinderBase", "clear impression log, viewAddress: ", str, ", impression log map size: ", Integer.valueOf(f39079F.size()));
                        }
                    }
                } else if (c5573c.f39145K != null && f39079F.remove(c5573c.f39145K) != null) {
                    Logger.m26788d("AdFinderBase", "clear impression log, viewAddress: ", c5573c.f39145K, ", impression log map size: ", Integer.valueOf(f39079F.size()));
                }
            }
        }
    }

    /* renamed from: b */
    protected static C5626m m25681b(C5573c c5573c, C5625l c5625l) {
        C5626m remove;
        C5626m remove2;
        C5626m remove3;
        if (c5573c != null && c5625l != null) {
            synchronized (f39079F) {
                if (c5573c.f39146L != null && (remove3 = f39079F.remove(c5573c.f39146L)) != null) {
                    c5573c.f39152R.m26531a(remove3);
                    Logger.m26788d("AdFinderBase", "collect impression logs - key: ", c5573c.f39146L, ", events: ", Integer.valueOf(remove3.m26530a()), ", impression log map size: ", Integer.valueOf(f39079F.size()));
                }
                if (!c5573c.f39154U) {
                    if (c5573c.m25762x() != null) {
                        for (String str : c5573c.m25762x()) {
                            if (str != null && (remove2 = f39079F.remove(str)) != null) {
                                c5625l.f40413h.m26531a(remove2);
                                Logger.m26788d("AdFinderBase", "collect impression logs - key: ", str, ", events: ", Integer.valueOf(remove2.m26530a()), ", impression log map size: ", Integer.valueOf(f39079F.size()));
                            }
                        }
                    } else if (c5573c.f39145K != null && (remove = f39079F.remove(c5573c.f39145K)) != null) {
                        c5625l.f40413h.m26531a(remove);
                        Logger.m26788d("AdFinderBase", "collect impression logs - key: ", c5573c.f39145K, ", events: ", Integer.valueOf(remove.m26530a()), ", impression log map size: ", Integer.valueOf(f39079F.size()));
                    }
                }
            }
            C5626m c5626m = new C5626m(c5573c.f39152R);
            c5626m.m26531a(c5625l.f40413h);
            StringBuilder sb = new StringBuilder("collect impression logs, ad info: ");
            sb.append(c5573c.f39152R.m26530a());
            sb.append(", impression: ");
            sb.append(c5625l.f40413h.m26530a());
            if (c5625l.m26523j() != null) {
                C5626m m26301E = c5625l.m26523j().m26301E();
                c5626m.m26531a(m26301E);
                sb.append(", ci: ");
                sb.append(m26301E.m26530a());
            }
            sb.append(", total: ");
            sb.append(c5626m.m26530a());
            Logger.m26788d("AdFinderBase", sb.toString());
            return c5626m;
        }
        return null;
    }

    /* renamed from: a */
    public static List<String> m25669a(View view) {
        if (view == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            arrayList.add(parent.toString());
        }
        return arrayList;
    }

    /* renamed from: b */
    public static List<ViewParent> m25682b(View view) {
        ArrayList arrayList = new ArrayList();
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            arrayList.add(parent);
        }
        return arrayList;
    }

    /* renamed from: a */
    public static void m25672a(ViewGroup viewGroup, List<String> list, List<String> list2, int i) {
        if (viewGroup == null) {
            return;
        }
        int i2 = i + 1;
        int i3 = 0;
        while (i3 < viewGroup.getChildCount()) {
            View childAt = viewGroup.getChildAt(i3);
            list.add(BrandSafetyUtils.m25366a(childAt));
            StringBuilder sb = new StringBuilder();
            sb.append("h");
            sb.append(i2);
            sb.append("c");
            i3++;
            sb.append(i3);
            sb.append(":");
            sb.append(childAt);
            list2.add(sb.toString());
            if (childAt instanceof ViewGroup) {
                m25672a((ViewGroup) childAt, list, list2, i2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.webkit.WebView] */
    /* JADX WARN: Type inference failed for: r11v1, types: [android.view.ViewParent, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v2, types: [android.view.ViewParent] */
    /* renamed from: a */
    public static BrandSafetyUtils.AdType m25668a(String str, WebView webView) {
        if (webView != 0) {
            AdNetworkDiscovery m25939j = CreativeInfoManager.m25939j(str);
            do {
                if (webView instanceof View) {
                    View view = webView;
                    if (C5672n.m26970a(view.getWidth(), view.getHeight())) {
                        Logger.m26788d("AdFinderBase", "extract ad type from view: ", view, ", BANNER ratio", ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                        return BrandSafetyUtils.AdType.BANNER;
                    }
                    if (C5672n.m26987b(view.getWidth(), view.getHeight())) {
                        Logger.m26788d("AdFinderBase", "extract ad type from view: ", view, ", MREC ratio", ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                        return BrandSafetyUtils.AdType.MREC;
                    }
                    if (webView instanceof MaxAdView) {
                        BrandSafetyUtils.AdType adType = BannerFinder.m25296f().get(BrandSafetyUtils.m25366a(webView));
                        if (adType != null) {
                            Logger.m26788d("AdFinderBase", "extract ad type from view: ", view, ", MaxAdView type: ", adType.name(), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                            return adType;
                        }
                    } else {
                        if ((webView instanceof MaxNativeAdView) || webView.getClass().getName().equals("com.applovin.reactnative.AppLovinMAXNativeAdView")) {
                            Logger.m26788d("AdFinderBase", "extract ad type from view: ", view, ", native ad view", ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                            return BrandSafetyUtils.AdType.NATIVE;
                        }
                        if (m25939j != null) {
                            BrandSafetyUtils.AdType mo25834f = m25939j.mo25834f(view);
                            if (mo25834f != null) {
                                Logger.m26788d("AdFinderBase", "extract ad type from view: ", view, ", discovery detected type: ", mo25834f);
                                return mo25834f;
                            }
                        } else if (C5649b.getInstance().isInterstitialActivity(view.getContext()) && SafeDK.getInstance().m25089A().mo25328c(BrandSafetyUtils.m25366a(view)) == null) {
                            Logger.m26788d("AdFinderBase", "extract ad type from view: ", view, ", INTERSTITIAL activity: ", view.getContext(), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                            return BrandSafetyUtils.AdType.INTERSTITIAL;
                        }
                    }
                }
                webView = webView.getParent();
            } while (webView != 0);
            return null;
        }
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: a */
    public void mo25306a(Bitmap bitmap, C5573c c5573c) {
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: b */
    public void mo25324b() {
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: c */
    public void mo25329c() {
    }

    /* renamed from: b */
    protected void m25701b(ViewGroup viewGroup, List<WeakReference<WebView>> list) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            try {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof WebView) {
                    list.add(new WeakReference<>((WebView) childAt));
                    String str = this.f39106a;
                    Object[] objArr = new Object[4];
                    objArr[0] = "find WebViews in view group - found view: ";
                    objArr[1] = childAt;
                    objArr[2] = " , parent: ";
                    objArr[3] = childAt.getParent() != null ? childAt.getParent().toString() : "null";
                    Logger.m26788d(str, objArr);
                } else if (childAt instanceof ViewGroup) {
                    m25701b((ViewGroup) childAt, list);
                }
            } catch (Throwable th) {
                Logger.m26788d(this.f39106a, "caught exception: ", th);
                return;
            }
        }
    }

    /* renamed from: c */
    static void m25686c(ViewGroup viewGroup, List<WeakReference<View>> list) {
        if (viewGroup == null) {
            return;
        }
        View view = list.get(0).get();
        long width = view.getWidth() * view.getHeight();
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            long width2 = childAt.getWidth() * childAt.getHeight();
            if (width > 0 && width2 > 0 && (width2 / width) * 100.0f >= f39077A) {
                list.add(new WeakReference<>(childAt));
            }
            if (childAt instanceof ViewGroup) {
                m25686c((ViewGroup) childAt, list);
            }
        }
    }

    /* renamed from: b */
    public C5573c m25698b(String str, C5639z c5639z) {
        C5636w c5636w;
        long longValue;
        String m26591c = c5639z.m26591c();
        C5573c mo25328c = mo25328c(m26591c);
        if (mo25328c != null && mo25328c.m25735c().equals(str)) {
            char c = 0;
            char c2 = 1;
            Logger.m26788d(this.f39106a, "handle website opened for ", str, " ", mo25328c.f39161p.name(), ", view address: ", c5639z.m26591c(), ", requested URL: ", c5639z.m26586a(), ", target URL: ", c5639z.m26590b());
            RedirectData redirectData = new RedirectData(str, BrandSafetyUtils.m25360a(mo25328c.f39161p));
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int m25136h = SafeDK.getInstance().m25136h();
            int size = mo25328c.m25762x().size() - 1;
            boolean z = false;
            C5636w c5636w2 = null;
            while (true) {
                if (size >= 0) {
                    c5636w = DetectTouchUtils.m25466a(str, mo25328c.m25762x().get(size));
                    if (c5636w != null) {
                        longValue = c5636w.f40558a.longValue();
                    } else {
                        longValue = 0;
                    }
                    String str2 = this.f39106a;
                    Object[] objArr = new Object[8];
                    objArr[c] = "handle website opened, view: ";
                    objArr[c2] = m26591c;
                    objArr[2] = ", last touch event time: ";
                    objArr[3] = Long.valueOf(longValue);
                    objArr[4] = ", diff: ";
                    long j = elapsedRealtime - longValue;
                    objArr[5] = Long.valueOf(j);
                    objArr[6] = ", threshold: ";
                    objArr[7] = Integer.valueOf(m25136h);
                    Logger.m26788d(str2, objArr);
                    z = (m25136h == 0 || longValue == 0 || j > ((long) m25136h)) ? false : true;
                    if (z) {
                        break;
                    }
                    size--;
                    c5636w2 = c5636w;
                    c2 = 1;
                    c = 0;
                } else {
                    c5636w = c5636w2;
                    break;
                }
            }
            c5639z.m26587a(mo25328c);
            c5639z.m26588a(c5636w);
            c5639z.m26593e();
            C5625l m25747i = mo25328c.m25747i();
            if (m25747i != null) {
                redirectData.m25663a(c5639z.m26586a(), c5639z.m26590b());
                redirectData.f39056l = !z;
                String str3 = this.f39106a;
                Object[] objArr2 = new Object[12];
                objArr2[0] = "handle ";
                objArr2[1] = redirectData.f39056l ? "auto " : "";
                objArr2[2] = "website opened for ";
                objArr2[3] = str;
                objArr2[4] = " ";
                objArr2[5] = mo25328c.f39161p.name();
                objArr2[6] = ", view address: ";
                objArr2[7] = m26591c;
                objArr2[8] = ", requested URL: ";
                objArr2[9] = c5639z.m26586a();
                objArr2[10] = ", redirect URL: ";
                objArr2[11] = c5639z.m26590b();
                Logger.m26788d(str3, objArr2);
                m25747i.m26506a(redirectData);
                return mo25328c;
            }
            return null;
        }
        return null;
    }

    /* renamed from: a */
    public void m25696a(InterfaceC5635v interfaceC5635v) {
        this.f39104G.add(interfaceC5635v);
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: a */
    public C5573c mo25654a(String str, RedirectDetails redirectDetails, C5627n c5627n, boolean z, boolean z2) {
        long longValue;
        boolean z3;
        long longValue2;
        long longValue3;
        char c = 0;
        int i = 10;
        Logger.m26787d(this.f39106a, Logger.FeatureTag.REDIRECTS, "handle ", redirectDetails.f39069e.name().toLowerCase(), " for ", str, " ", this.f39108c.name(), ", view address: ", redirectDetails.f39070f, ", requested URL: ", redirectDetails.f39071g, ", redirect URL: ", c5627n.f40499d, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        RedirectData redirectData = new RedirectData(str, BrandSafetyUtils.m25360a(redirectDetails.f39068d));
        if (redirectDetails.f39069e == RedirectDetails.RedirectType.REDIRECT) {
            String str2 = c5627n.f40501f;
            if (TextUtils.isEmpty(str2)) {
                str2 = z ? "external" : RedirectEvent.f40731i;
            }
            redirectData.m25664a(redirectDetails.f39071g, c5627n.f40499d, str2);
        } else if (redirectDetails.f39069e == RedirectDetails.RedirectType.EXPAND) {
            redirectData.m25665b(redirectDetails.f39071g, c5627n.f40499d, c5627n.f40500e);
            redirectData.m25662a("expandedWebviewAddress=" + c5627n.f40500e);
        }
        if (redirectData.f39053i || redirectData.f39054j) {
            if (redirectDetails.f39073i != null) {
                redirectData.m25662a("prev " + redirectDetails.f39073i);
            }
            if (c5627n.f40502g != null) {
                redirectData.m25662a("prev " + c5627n.f40502g);
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int m25134f = SafeDK.getInstance().m25134f();
            C5573c mo25328c = mo25328c(redirectDetails.f39070f);
            if (mo25328c != null && str.equals(mo25328c.f39167v)) {
                int size = mo25328c.f39158m.size() - 1;
                boolean z4 = false;
                String str3 = null;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    String str4 = mo25328c.f39158m.get(size);
                    C5636w m25466a = DetectTouchUtils.m25466a(str, str4);
                    if (m25466a != null) {
                        longValue3 = m25466a.f40558a.longValue();
                    } else {
                        longValue3 = 0;
                    }
                    String str5 = this.f39106a;
                    Logger.FeatureTag featureTag = Logger.FeatureTag.REDIRECTS;
                    Object[] objArr = new Object[i];
                    objArr[c] = "handle ";
                    objArr[1] = redirectDetails.f39069e.name().toLowerCase();
                    objArr[2] = ", view: ";
                    objArr[3] = str4;
                    objArr[4] = ", last touch event time: ";
                    long j = longValue3;
                    objArr[5] = Long.valueOf(j);
                    objArr[6] = ", diff: ";
                    long j2 = elapsedRealtime - j;
                    objArr[7] = Long.valueOf(j2);
                    objArr[8] = ", threshold: ";
                    objArr[9] = Integer.valueOf(m25134f);
                    Logger.m26787d(str5, featureTag, objArr);
                    z4 = (m25134f == 0 || j == 0 || j2 > ((long) m25134f)) ? false : true;
                    if (!z4) {
                        size--;
                        str3 = str4;
                        c = 0;
                        i = 10;
                    } else {
                        str3 = str4;
                        break;
                    }
                }
                if (!z4 && CreativeInfoManager.m25904a(str, AdNetworkConfiguration.SHOULD_CHECK_ACTIVITY_CLICK_FOR_REDIRECTS, false) && !TextUtils.isEmpty(mo25328c.f39136B)) {
                    C5636w m25466a2 = DetectTouchUtils.m25466a(str, mo25328c.f39136B);
                    if (m25466a2 != null) {
                        longValue2 = m25466a2.f40558a.longValue();
                    } else {
                        longValue2 = 0;
                    }
                    long j3 = elapsedRealtime - longValue2;
                    Logger.m26787d(this.f39106a, Logger.FeatureTag.REDIRECTS, "handle ", redirectDetails.f39069e.name().toLowerCase(), ", activity address: ", str3, ", last touch event time: ", Long.valueOf(longValue2), ", diff: ", Long.valueOf(j3), ", threshold: ", Integer.valueOf(m25134f));
                    z4 = (m25134f == 0 || longValue2 == 0 || j3 > ((long) m25134f)) ? false : true;
                }
                redirectData.f39056l = !z4;
                String str6 = this.f39106a;
                Logger.FeatureTag featureTag2 = Logger.FeatureTag.REDIRECTS;
                Object[] objArr2 = new Object[13];
                objArr2[0] = "handle ";
                objArr2[1] = redirectData.f39056l ? "auto " : "";
                objArr2[2] = redirectDetails.f39069e.name().toLowerCase();
                objArr2[3] = " for ";
                objArr2[4] = str;
                objArr2[5] = " ";
                objArr2[6] = this.f39108c.name();
                objArr2[7] = ", view address: ";
                objArr2[8] = redirectDetails.f39070f;
                objArr2[9] = ", requested URL: ";
                objArr2[10] = redirectDetails.f39071g;
                objArr2[11] = ", redirect URL: ";
                objArr2[12] = c5627n.f40499d;
                Logger.m26787d(str6, featureTag2, objArr2);
                if (z2) {
                    if (redirectData.f39054j || (redirectData.f39053i && redirectData.f39056l)) {
                        if (redirectData.f39064t == null) {
                            redirectData.f39064t = BrandSafetyUtils.m25360a(this.f39108c);
                        }
                        if (redirectData.f39054j) {
                            mo25328c.f39155V = true;
                        }
                        C5625l m25747i = mo25328c.m25747i();
                        if (m25747i != null) {
                            if (redirectData.f39054j) {
                                C5626m.a[] aVarArr = new C5626m.a[1];
                                aVarArr[0] = new C5626m.a("typ", redirectData.f39056l ? "auto" : "regular");
                                mo25328c.m25726a(C5626m.f40489y, aVarArr);
                                z3 = false;
                            } else {
                                C5626m.a[] aVarArr2 = new C5626m.a[1];
                                z3 = false;
                                aVarArr2[0] = new C5626m.a(C5626m.f40443M, z ? "external" : RedirectEvent.f40731i);
                                mo25328c.m25726a(C5626m.f40488x, aVarArr2);
                            }
                            m25747i.m26506a(redirectData);
                            mo25310a(mo25328c, "handleRedirect", z3);
                            return mo25328c;
                        }
                        return null;
                    }
                    Logger.m26788d(this.f39106a, "skip reporting ", redirectDetails.f39069e.name().toLowerCase(), " for ", str, " ", this.f39108c.name(), ", view address: ", redirectDetails.f39070f, ", requested URL: ", redirectDetails.f39071g, ", redirect URL: ", c5627n.f40499d);
                    return null;
                }
                Logger.m26788d(this.f39106a, "add redirect intent log events to ad info, ", redirectDetails, ", ", c5627n);
                Long l = c5627n.f40496a;
                Long l2 = c5627n.f40497b;
                C5626m.a[] aVarArr3 = new C5626m.a[2];
                aVarArr3[0] = new C5626m.a("typ", c5627n.f40501f != null ? c5627n.f40501f : Constants.NORMAL);
                aVarArr3[1] = new C5626m.a("url", c5627n.f40499d);
                mo25328c.m25724a(l, l2, C5626m.f40487w, aVarArr3);
                return mo25328c;
            }
            if (z2) {
                C5636w m25466a3 = DetectTouchUtils.m25466a(str, redirectDetails.f39070f);
                if (m25466a3 == null) {
                    Logger.m26788d(this.f39106a, "handle ", redirectDetails.f39069e.name().toLowerCase(), " for ", str, " ", this.f39108c.name(), ", try to get last touch event from by package name only");
                    m25466a3 = DetectTouchUtils.m25465a(str);
                }
                if (m25466a3 != null) {
                    longValue = m25466a3.f40558a.longValue();
                } else {
                    longValue = 0;
                }
                long j4 = elapsedRealtime - longValue;
                Logger.m26787d(this.f39106a, Logger.FeatureTag.REDIRECTS, "handle ", redirectDetails.f39069e.name().toLowerCase(), ", last touch event time: ", Long.valueOf(longValue), ", diff: ", Long.valueOf(j4), ", threshold: ", Integer.valueOf(m25134f));
                redirectData.f39056l = m25134f == 0 || longValue == 0 || j4 > ((long) m25134f);
                if (redirectData.f39054j || (redirectData.f39053i && redirectData.f39056l)) {
                    String str7 = this.f39106a;
                    Logger.FeatureTag featureTag3 = Logger.FeatureTag.REDIRECTS;
                    Object[] objArr3 = new Object[9];
                    objArr3[0] = "handle ";
                    objArr3[1] = redirectData.f39056l ? "auto " : "";
                    objArr3[2] = redirectDetails.f39069e.name().toLowerCase();
                    objArr3[3] = " for ";
                    objArr3[4] = str;
                    objArr3[5] = " ";
                    objArr3[6] = this.f39108c.name();
                    objArr3[7] = ", no banner info found, add to pending, webview: ";
                    objArr3[8] = redirectDetails.f39070f;
                    Logger.m26787d(str7, featureTag3, objArr3);
                    this.f39105H.put(redirectDetails.f39070f, redirectData);
                    return null;
                }
                String str8 = this.f39106a;
                Logger.FeatureTag featureTag4 = Logger.FeatureTag.REDIRECTS;
                Object[] objArr4 = new Object[9];
                objArr4[0] = "handle ";
                objArr4[1] = redirectData.f39056l ? "auto " : "";
                objArr4[2] = redirectDetails.f39069e.name().toLowerCase();
                objArr4[3] = " for ";
                objArr4[4] = str;
                objArr4[5] = " ";
                objArr4[6] = this.f39108c.name();
                objArr4[7] = ", no banner info found, don't add to pending, webview: ";
                objArr4[8] = redirectDetails.f39070f;
                Logger.m26787d(str8, featureTag4, objArr4);
                return null;
            }
            Logger.m26788d(this.f39106a, "add redirect intent log events to view address, ", redirectDetails, ", ", c5627n);
            String str9 = redirectDetails.f39070f;
            Long l3 = c5627n.f40496a;
            Long l4 = c5627n.f40497b;
            C5626m.a[] aVarArr4 = new C5626m.a[2];
            aVarArr4[0] = new C5626m.a("typ", c5627n.f40501f != null ? c5627n.f40501f : Constants.NORMAL);
            aVarArr4[1] = new C5626m.a("url", c5627n.f40499d);
            m25677a(str9, l3, l4, C5626m.f40487w, aVarArr4);
            return null;
        }
        return null;
    }

    @Override // com.safedk.android.analytics.brandsafety.InterfaceC5571a
    /* renamed from: a */
    public void mo25310a(C5573c c5573c, String str, boolean z) {
    }
}
