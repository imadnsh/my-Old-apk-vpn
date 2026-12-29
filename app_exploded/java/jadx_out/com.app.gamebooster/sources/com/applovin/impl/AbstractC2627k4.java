package com.applovin.impl;

import android.view.View;
import android.webkit.WebView;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdkUtils;
import com.iab.omid.library.applovin.adsession.AdEvents;
import com.iab.omid.library.applovin.adsession.AdSession;
import com.iab.omid.library.applovin.adsession.AdSessionConfiguration;
import com.iab.omid.library.applovin.adsession.AdSessionContext;
import com.iab.omid.library.applovin.adsession.ErrorType;
import io.sentry.android.core.RunnableC6909J0;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p000.AbstractC9327Mm1;
import p000.RunnableC11230hA2;
import p000.RunnableC12808qs1;

/* renamed from: com.applovin.impl.k4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC2627k4 {

    /* renamed from: a */
    protected final AppLovinAdBase f24621a;

    /* renamed from: b */
    protected final C2782l f24622b;

    /* renamed from: c */
    protected final C2803p f24623c;

    /* renamed from: d */
    protected final String f24624d;

    /* renamed from: e */
    protected boolean f24625e;

    /* renamed from: f */
    protected AdSession f24626f;

    /* renamed from: g */
    protected AdEvents f24627g;

    public AbstractC2627k4(AppLovinAdBase appLovinAdBase) {
        this.f24621a = appLovinAdBase;
        this.f24622b = appLovinAdBase.getSdk();
        this.f24623c = appLovinAdBase.getSdk().m14635Q();
        String str = "AdEventTracker:" + appLovinAdBase.getAdIdNumber();
        if (StringUtils.isValidString(appLovinAdBase.getDspName())) {
            StringBuilder m4816w = AbstractC9327Mm1.m4816w(str, ":");
            m4816w.append(appLovinAdBase.getDspName());
            str = m4816w.toString();
        }
        this.f24624d = str;
    }

    /* renamed from: a */
    public abstract AdSessionConfiguration mo12811a();

    /* renamed from: a */
    public abstract AdSessionContext mo12812a(WebView webView);

    /* renamed from: h */
    public void mo12822h() {
        m12817b("track loaded", new RunnableC11230hA2(this, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m12802b(WebView webView) {
        AdSessionContext mo12812a;
        if (!this.f24621a.isOpenMeasurementEnabled()) {
            if (C2803p.m15039a()) {
                this.f24623c.m15054d(this.f24624d, "Skip starting session - Open Measurement disabled");
                return;
            }
            return;
        }
        if (this.f24626f != null) {
            if (C2803p.m15039a()) {
                this.f24623c.m15057k(this.f24624d, "Attempting to start session again for ad: " + this.f24621a);
                return;
            }
            return;
        }
        if (C2803p.m15039a()) {
            this.f24623c.m15050a(this.f24624d, "Starting session");
        }
        AdSessionConfiguration mo12811a = mo12811a();
        if (mo12811a == null || (mo12812a = mo12812a(webView)) == null) {
            return;
        }
        try {
            AdSession createAdSession = AdSession.createAdSession(mo12811a, mo12812a);
            this.f24626f = createAdSession;
            try {
                this.f24627g = AdEvents.createAdEvents(createAdSession);
                mo12814a(this.f24626f);
                this.f24626f.start();
                this.f24625e = true;
                if (C2803p.m15039a()) {
                    this.f24623c.m15050a(this.f24624d, "Session started");
                }
            } catch (Throwable th) {
                if (C2803p.m15039a()) {
                    this.f24623c.m15051a(this.f24624d, "Failed to create ad events", th);
                }
            }
        } catch (Throwable th2) {
            if (C2803p.m15039a()) {
                this.f24623c.m15051a(this.f24624d, "Failed to create session", th2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void m12806d() {
        this.f24627g.loaded();
    }

    /* renamed from: a */
    public void mo12814a(AdSession adSession) {
    }

    /* renamed from: c */
    public void m12818c(WebView webView) {
        AppLovinSdkUtils.runOnUiThread(new RunnableC6909J0(16, this, webView));
    }

    /* renamed from: e */
    public void m12819e() {
        m12818c(null);
    }

    /* renamed from: f */
    public void m12820f() {
        m12817b("stop session", new RunnableC11230hA2(this, 2));
    }

    /* renamed from: g */
    public void m12821g() {
        m12817b("track impression event", new RunnableC11230hA2(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m12804c() {
        this.f24627g.impressionOccurred();
    }

    /* renamed from: a */
    public void m12813a(View view) {
        m12815b(view, Collections.EMPTY_LIST);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m12797a(View view, List list) {
        this.f24626f.registerAdView(view);
        this.f24626f.removeAllFriendlyObstructions();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2647m4 c2647m4 = (C2647m4) it.next();
            if (c2647m4.m13012c() != null) {
                try {
                    this.f24626f.addFriendlyObstruction(c2647m4.m13012c(), c2647m4.m13011b(), c2647m4.m13010a());
                } catch (Throwable th) {
                    if (C2803p.m15039a()) {
                        this.f24623c.m15051a(this.f24624d, "Failed to add friendly obstruction (" + c2647m4 + ")", th);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m12799a(String str) {
        this.f24626f.error(ErrorType.VIDEO, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m12800a(String str, Runnable runnable) {
        try {
            if (this.f24625e) {
                if (C2803p.m15039a()) {
                    this.f24623c.m15050a(this.f24624d, "Running operation: " + str);
                }
                runnable.run();
            }
        } catch (Throwable th) {
            if (C2803p.m15039a()) {
                this.f24623c.m15051a(this.f24624d, "Failed to run operation: " + str, th);
            }
        }
    }

    /* renamed from: b */
    public void m12815b(View view, List list) {
        m12817b("update main view: " + view, new RunnableC12808qs1(this, view, list, 28));
    }

    /* renamed from: b */
    public void m12816b(String str) {
        m12817b("track error", new RunnableC6909J0(15, this, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m12801b() {
        this.f24625e = false;
        this.f24626f.finish();
        this.f24626f = null;
        this.f24627g = null;
    }

    /* renamed from: b */
    public void m12817b(String str, Runnable runnable) {
        AppLovinSdkUtils.runOnUiThread(new RunnableC12808qs1(this, str, runnable, 29));
    }
}
