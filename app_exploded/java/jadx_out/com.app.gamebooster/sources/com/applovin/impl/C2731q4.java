package com.applovin.impl;

import android.text.TextUtils;
import android.webkit.WebView;
import com.applovin.impl.C2731q4;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.StringUtils;
import com.iab.omid.library.applovin.adsession.AdSession;
import com.iab.omid.library.applovin.adsession.AdSessionConfiguration;
import com.iab.omid.library.applovin.adsession.AdSessionContext;
import com.iab.omid.library.applovin.adsession.CreativeType;
import com.iab.omid.library.applovin.adsession.ImpressionType;
import com.iab.omid.library.applovin.adsession.Owner;
import com.iab.omid.library.applovin.adsession.VerificationScriptResource;
import com.iab.omid.library.applovin.adsession.media.InteractionType;
import com.iab.omid.library.applovin.adsession.media.MediaEvents;
import com.iab.omid.library.applovin.adsession.media.Position;
import com.iab.omid.library.applovin.adsession.media.VastProperties;
import com.unity3d.services.UnityAdsConstants;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.HA2;
import p000.RunnableC7710n;

/* renamed from: com.applovin.impl.q4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2731q4 extends AbstractC2627k4 {

    /* renamed from: p */
    static final /* synthetic */ boolean f25304p = true;

    /* renamed from: h */
    private final C2827u7 f25305h;

    /* renamed from: i */
    private final AtomicBoolean f25306i;

    /* renamed from: j */
    private MediaEvents f25307j;

    /* renamed from: k */
    private final VastProperties f25308k;

    /* renamed from: l */
    private final AtomicBoolean f25309l;

    /* renamed from: m */
    private final AtomicBoolean f25310m;

    /* renamed from: n */
    private final AtomicBoolean f25311n;

    /* renamed from: o */
    private final AtomicBoolean f25312o;

    public C2731q4(C2827u7 c2827u7) {
        super(c2827u7);
        this.f25306i = new AtomicBoolean();
        this.f25309l = new AtomicBoolean();
        this.f25310m = new AtomicBoolean();
        this.f25311n = new AtomicBoolean();
        this.f25312o = new AtomicBoolean();
        this.f25305h = c2827u7;
        float m15316m1 = c2827u7.m15316m1();
        if (c2827u7.m15316m1() == -1) {
            this.f25308k = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
        } else {
            this.f25308k = VastProperties.createVastPropertiesForSkippableMedia(m15316m1, true, Position.STANDALONE);
        }
    }

    /* renamed from: A */
    public void m13822A() {
        m12817b("track resumed", new HA2(this, 4));
    }

    /* renamed from: B */
    public void m13823B() {
        m12817b("track skipped", new HA2(this, 6));
    }

    /* renamed from: C */
    public void m13824C() {
        if (this.f25312o.compareAndSet(false, true)) {
            m12817b("track third quartile", new HA2(this, 5));
        }
    }

    @Override // com.applovin.impl.AbstractC2627k4
    /* renamed from: a */
    public AdSessionContext mo12812a(WebView webView) {
        if (!f25304p && this.f25305h.m15310e1() == null) {
            throw new AssertionError();
        }
        ArrayList arrayList = new ArrayList();
        for (C2837v7 c2837v7 : this.f25305h.m15310e1().m15512b()) {
            List<C2541b8> m15471c = c2837v7.m15471c();
            if (m15471c.isEmpty()) {
                AbstractC2591g8.m12451a(c2837v7.m15470b(), EnumC2873z7.FAILED_TO_LOAD_RESOURCE, this.f24622b);
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (C2541b8 c2541b8 : m15471c) {
                    if ("omid".equalsIgnoreCase(c2541b8.m11860b())) {
                        arrayList2.add(c2541b8);
                    }
                }
                if (arrayList2.isEmpty()) {
                    AbstractC2591g8.m12451a(c2837v7.m15470b(), EnumC2873z7.API_FRAMEWORK_OR_LANGUAGE_TYPE_NOT_SUPPORTED, this.f24622b);
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        try {
                            arrayList3.add(new URL(((C2541b8) it.next()).m11861c()));
                        } catch (Throwable th) {
                            if (C2803p.m15039a()) {
                                this.f24623c.m15051a(this.f24624d, "Failed to parse JavaScript resource url", th);
                            }
                        }
                    }
                    if (arrayList3.isEmpty()) {
                        AbstractC2591g8.m12451a(c2837v7.m15470b(), EnumC2873z7.FAILED_TO_LOAD_RESOURCE, this.f24622b);
                    } else {
                        String m15473e = c2837v7.m15473e();
                        String m15472d = c2837v7.m15472d();
                        if (!StringUtils.isValidString(m15473e) || StringUtils.isValidString(m15472d)) {
                            Iterator it2 = arrayList3.iterator();
                            while (it2.hasNext()) {
                                URL url = (URL) it2.next();
                                arrayList.add(StringUtils.isValidString(m15473e) ? VerificationScriptResource.createVerificationScriptResourceWithParameters(m15472d, url, m15473e) : VerificationScriptResource.createVerificationScriptResourceWithoutParameters(url));
                            }
                        } else {
                            AbstractC2591g8.m12451a(c2837v7.m15470b(), EnumC2873z7.FAILED_TO_LOAD_RESOURCE, this.f24622b);
                        }
                    }
                }
            }
        }
        String m13601a = this.f24622b.m14684g0().m13601a();
        if (TextUtils.isEmpty(m13601a)) {
            if (C2803p.m15039a()) {
                this.f24623c.m15053b(this.f24624d, "JavaScript SDK content not loaded successfully");
            }
            return null;
        }
        try {
            return AdSessionContext.createNativeAdSessionContext(this.f24622b.m14684g0().m13603b(), m13601a, arrayList, this.f25305h.getOpenMeasurementContentUrl(), this.f25305h.getOpenMeasurementCustomReferenceData());
        } catch (Throwable th2) {
            if (!C2803p.m15039a()) {
                return null;
            }
            this.f24623c.m15051a(this.f24624d, "Failed to create ad session context", th2);
            return null;
        }
    }

    /* renamed from: b */
    public void m13825b(final float f, final boolean z) {
        if (this.f25309l.compareAndSet(false, true)) {
            m12817b("track started", new Runnable() { // from class: IA2
                @Override // java.lang.Runnable
                public final void run() {
                    C2731q4.this.m13796a(f, z);
                }
            });
        }
    }

    @Override // com.applovin.impl.AbstractC2627k4
    /* renamed from: h */
    public void mo12822h() {
        m12817b("track loaded", new HA2(this, 1));
    }

    /* renamed from: v */
    public void m13829v() {
        m12817b("track clicked", new HA2(this, 3));
    }

    /* renamed from: w */
    public void m13830w() {
        m12817b("track completed", new HA2(this, 8));
    }

    /* renamed from: x */
    public void m13831x() {
        if (this.f25310m.compareAndSet(false, true)) {
            m12817b("track first quartile", new HA2(this, 7));
        }
    }

    /* renamed from: y */
    public void m13832y() {
        if (this.f25311n.compareAndSet(false, true)) {
            m12817b("track midpoint", new HA2(this, 10));
        }
    }

    /* renamed from: z */
    public void m13833z() {
        m12817b("track paused", new HA2(this, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public /* synthetic */ void m13800k() {
        this.f25307j.bufferFinish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public /* synthetic */ void m13802l() {
        this.f25307j.bufferStart();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public /* synthetic */ void m13804m() {
        this.f25307j.adUserInteraction(InteractionType.CLICK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public /* synthetic */ void m13806n() {
        this.f25307j.complete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public /* synthetic */ void m13808o() {
        this.f25307j.firstQuartile();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public /* synthetic */ void m13810p() {
        this.f24627g.loaded(this.f25308k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public /* synthetic */ void m13812q() {
        this.f25307j.midpoint();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public /* synthetic */ void m13814r() {
        this.f25307j.pause();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public /* synthetic */ void m13816s() {
        this.f25307j.resume();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public /* synthetic */ void m13818t() {
        this.f25307j.skipped();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public /* synthetic */ void m13820u() {
        this.f25307j.thirdQuartile();
    }

    /* renamed from: i */
    public void m13827i() {
        if (this.f25306i.compareAndSet(true, false)) {
            m12817b("buffer finished", new HA2(this, 2));
        }
    }

    /* renamed from: j */
    public void m13828j() {
        if (this.f25306i.compareAndSet(false, true)) {
            m12817b("buffer started", new HA2(this, 9));
        }
    }

    /* renamed from: b */
    public void m13826b(boolean z) {
        m12817b("track volume changed", new RunnableC7710n(this, z, 12));
    }

    @Override // com.applovin.impl.AbstractC2627k4
    /* renamed from: a */
    public AdSessionConfiguration mo12811a() {
        try {
            CreativeType creativeType = CreativeType.VIDEO;
            ImpressionType impressionType = ImpressionType.BEGIN_TO_RENDER;
            Owner owner = Owner.NATIVE;
            return AdSessionConfiguration.createAdSessionConfiguration(creativeType, impressionType, owner, owner, false);
        } catch (Throwable th) {
            if (!C2803p.m15039a()) {
                return null;
            }
            this.f24623c.m15051a(this.f24624d, "Failed to create ad session configuration", th);
            return null;
        }
    }

    @Override // com.applovin.impl.AbstractC2627k4
    /* renamed from: a */
    public void mo12814a(AdSession adSession) {
        try {
            this.f25307j = MediaEvents.createMediaEvents(adSession);
        } catch (Throwable th) {
            if (C2803p.m15039a()) {
                this.f24623c.m15051a(this.f24624d, "Failed to create media events", th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13796a(float f, boolean z) {
        this.f25307j.start(f, z ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13797a(boolean z) {
        this.f25307j.volumeChange(z ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : 1.0f);
    }
}
