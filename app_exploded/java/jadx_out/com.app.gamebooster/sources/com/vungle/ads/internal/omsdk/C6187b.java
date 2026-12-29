package com.vungle.ads.internal.omsdk;

import android.util.Base64;
import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.iab.omid.library.vungle.adsession.AdEvents;
import com.iab.omid.library.vungle.adsession.AdSession;
import com.iab.omid.library.vungle.adsession.AdSessionConfiguration;
import com.iab.omid.library.vungle.adsession.AdSessionContext;
import com.iab.omid.library.vungle.adsession.CreativeType;
import com.iab.omid.library.vungle.adsession.ImpressionType;
import com.iab.omid.library.vungle.adsession.Owner;
import com.iab.omid.library.vungle.adsession.Partner;
import com.iab.omid.library.vungle.adsession.VerificationScriptResource;
import com.iab.omid.library.vungle.adsession.media.InteractionType;
import com.iab.omid.library.vungle.adsession.media.MediaEvents;
import com.iab.omid.library.vungle.adsession.media.Position;
import com.iab.omid.library.vungle.adsession.media.VastProperties;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.BuildConfig;
import com.vungle.ads.internal.model.C6109t3;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import java.net.URL;
import p000.AbstractC10379bz0;
import p000.AbstractC12586pY0;
import p000.AbstractC13426uh0;
import p000.AbstractC6595fw;
import p000.C11574jI1;
import p000.IF1;
import p000.Ti2;
import p000.Uv2;
import p000.XB0;

/* renamed from: com.vungle.ads.internal.omsdk.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6187b {

    /* renamed from: a */
    public final boolean f42347a;

    /* renamed from: b */
    public AdSession f42348b;

    /* renamed from: c */
    public AdEvents f42349c;

    /* renamed from: d */
    public MediaEvents f42350d;

    public C6187b(String str, String str2, boolean z) {
        Object m34972o;
        AbstractC10379bz0.m10865q(str, "omSdkData");
        AbstractC10379bz0.m10865q(str2, "omSdkJS");
        this.f42347a = z;
        XB0 m33275c = AbstractC12586pY0.m33275c(C6186a.f42346a);
        try {
            AdSessionConfiguration m28165a = z ? m28165a(CreativeType.VIDEO) : m28165a(CreativeType.NATIVE_DISPLAY);
            Partner createPartner = Partner.createPartner(BuildConfig.OMSDK_PARTNER_NAME, BuildConfig.VERSION_NAME);
            byte[] decode = Base64.decode(str, 0);
            C6109t3 c6109t3 = decode != null ? (C6109t3) m33275c.m34608b(AbstractC12586pY0.m33263F(m33275c.f57602b, IF1.m3439d(C6109t3.class)), new String(decode, AbstractC6595fw.f45310a)) : null;
            if ((c6109t3 != null ? c6109t3.m28036c() : null) == null) {
                boolean z2 = AbstractC6364w.f42790a;
                AbstractC6363v.m28588b("NativeAd-OMTracker", "Invalid OMSDK data: missing vendorURL");
            } else {
                VerificationScriptResource createVerificationScriptResourceWithParameters = VerificationScriptResource.createVerificationScriptResourceWithParameters(c6109t3.m28035b(), new URL(c6109t3.m28036c()), c6109t3.m28034a());
                AbstractC10379bz0.m10864p(createVerificationScriptResourceWithParameters, "verificationScriptResource");
                this.f42348b = AdSession.createAdSession(m28165a, AdSessionContext.createNativeAdSessionContext(createPartner, str2, Uv2.m7483R(createVerificationScriptResourceWithParameters), null, null));
            }
            m34972o = Ti2.f14964a;
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a != null) {
            boolean z3 = AbstractC6364w.f42790a;
            AbstractC6363v.m28585a("NativeAd-OMTracker", "error occured when create omsdk adSession:", m31478a);
        }
    }

    /* renamed from: a */
    public final void m28169a(View view) {
        Object m34972o;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("NativeAd-OMTracker", "start OM tracker");
        try {
            AdSession adSession = this.f42348b;
            if (adSession != null) {
                this.f42349c = AdEvents.createAdEvents(adSession);
                if (this.f42347a) {
                    this.f42350d = MediaEvents.createMediaEvents(adSession);
                }
                adSession.registerAdView(view);
                adSession.start();
                if (this.f42347a) {
                    VastProperties createVastPropertiesForNonSkippableMedia = VastProperties.createVastPropertiesForNonSkippableMedia(false, Position.STANDALONE);
                    AdEvents adEvents = this.f42349c;
                    if (adEvents != null) {
                        adEvents.loaded(createVastPropertiesForNonSkippableMedia);
                    }
                } else {
                    AdEvents adEvents2 = this.f42349c;
                    if (adEvents2 != null) {
                        adEvents2.loaded();
                    }
                }
                m34972o = Integer.valueOf(AbstractC6363v.m28583a("NativeAd-OMTracker", "track event: loaded"));
            } else {
                m34972o = null;
            }
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a != null) {
            boolean z2 = AbstractC6364w.f42790a;
            AbstractC6363v.m28585a("NativeAd-OMTracker", "error occured when start omsdk adSession:", m31478a);
        }
    }

    /* renamed from: b */
    public final void m28171b() {
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("NativeAd-OMTracker", "track event: onStateCompleted");
        try {
            MediaEvents mediaEvents = this.f42350d;
            if (mediaEvents != null) {
                mediaEvents.complete();
            }
        } catch (Throwable th) {
            AbstractC13426uh0.m34972o(th);
        }
    }

    /* renamed from: c */
    public final void m28172c() {
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("NativeAd-OMTracker", "track event: onStatePaused");
        try {
            MediaEvents mediaEvents = this.f42350d;
            if (mediaEvents != null) {
                mediaEvents.pause();
            }
        } catch (Throwable th) {
            AbstractC13426uh0.m34972o(th);
        }
    }

    /* renamed from: d */
    public final void m28173d() {
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("NativeAd-OMTracker", "track event: onStatePlay");
        try {
            MediaEvents mediaEvents = this.f42350d;
            if (mediaEvents != null) {
                mediaEvents.resume();
            }
        } catch (Throwable th) {
            AbstractC13426uh0.m34972o(th);
        }
    }

    /* renamed from: e */
    public final void m28174e() {
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("NativeAd-OMTracker", "track event: onUserInteraction");
        try {
            MediaEvents mediaEvents = this.f42350d;
            if (mediaEvents != null) {
                mediaEvents.adUserInteraction(InteractionType.CLICK);
            }
        } catch (Throwable th) {
            AbstractC13426uh0.m34972o(th);
        }
    }

    /* renamed from: a */
    public final void m28167a(float f, float f2) {
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("NativeAd-OMTracker", "track event: onQuartileStart duration=" + f + " volume=" + f2);
        try {
            MediaEvents mediaEvents = this.f42350d;
            if (mediaEvents != null) {
                mediaEvents.start(f, f2);
            }
        } catch (Throwable th) {
            AbstractC13426uh0.m34972o(th);
        }
    }

    /* renamed from: a */
    public final void m28168a(int i) {
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("NativeAd-OMTracker", "track event: onQuartileChanged quartile=" + i);
        if (i == 5) {
            try {
                MediaEvents mediaEvents = this.f42350d;
                if (mediaEvents != null) {
                    mediaEvents.firstQuartile();
                    return;
                }
                return;
            } catch (Throwable th) {
                AbstractC13426uh0.m34972o(th);
                return;
            }
        }
        if (i == 6) {
            try {
                MediaEvents mediaEvents2 = this.f42350d;
                if (mediaEvents2 != null) {
                    mediaEvents2.midpoint();
                    return;
                }
                return;
            } catch (Throwable th2) {
                AbstractC13426uh0.m34972o(th2);
                return;
            }
        }
        if (i != 7) {
            return;
        }
        try {
            MediaEvents mediaEvents3 = this.f42350d;
            if (mediaEvents3 != null) {
                mediaEvents3.thirdQuartile();
            }
        } catch (Throwable th3) {
            AbstractC13426uh0.m34972o(th3);
        }
    }

    /* renamed from: a */
    public final void m28170a(boolean z) {
        boolean z2 = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("NativeAd-OMTracker", "track event: onMuteChanged muted=" + z);
        if (z) {
            try {
                MediaEvents mediaEvents = this.f42350d;
                if (mediaEvents != null) {
                    mediaEvents.volumeChange(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    return;
                }
                return;
            } catch (Throwable th) {
                AbstractC13426uh0.m34972o(th);
                return;
            }
        }
        try {
            MediaEvents mediaEvents2 = this.f42350d;
            if (mediaEvents2 != null) {
                mediaEvents2.volumeChange(1.0f);
            }
        } catch (Throwable th2) {
            AbstractC13426uh0.m34972o(th2);
        }
    }

    /* renamed from: a */
    public final void m28166a() {
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("NativeAd-OMTracker", "track event: impressionOccurred");
        try {
            AdEvents adEvents = this.f42349c;
            if (adEvents != null) {
                adEvents.impressionOccurred();
            }
        } catch (Throwable th) {
            AbstractC13426uh0.m34972o(th);
        }
    }

    /* renamed from: a */
    public static AdSessionConfiguration m28165a(CreativeType creativeType) {
        ImpressionType impressionType = ImpressionType.BEGIN_TO_RENDER;
        Owner owner = Owner.NATIVE;
        AdSessionConfiguration createAdSessionConfiguration = AdSessionConfiguration.createAdSessionConfiguration(creativeType, impressionType, owner, creativeType == CreativeType.NATIVE_DISPLAY ? Owner.NONE : owner, false);
        AbstractC10379bz0.m10864p(createAdSessionConfiguration, "createAdSessionConfigura…          false\n        )");
        return createAdSessionConfiguration;
    }
}
