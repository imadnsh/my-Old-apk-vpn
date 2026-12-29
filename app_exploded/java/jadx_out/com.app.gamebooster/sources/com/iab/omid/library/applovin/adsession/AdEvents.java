package com.iab.omid.library.applovin.adsession;

import com.iab.omid.library.applovin.adsession.media.VastProperties;
import com.iab.omid.library.applovin.utils.C3197g;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class AdEvents {
    private final C3152a adSession;

    private AdEvents(C3152a c3152a) {
        this.adSession = c3152a;
    }

    public static AdEvents createAdEvents(AdSession adSession) {
        C3152a c3152a = (C3152a) adSession;
        C3197g.m17078a(adSession, "AdSession is null");
        C3197g.m17086g(c3152a);
        C3197g.m17081b(c3152a);
        AdEvents adEvents = new AdEvents(c3152a);
        c3152a.m16851d().m17002a(adEvents);
        return adEvents;
    }

    public void impressionOccurred() {
        C3197g.m17081b(this.adSession);
        C3197g.m17084e(this.adSession);
        if (!this.adSession.m16855h()) {
            try {
                this.adSession.start();
            } catch (Exception unused) {
            }
        }
        if (this.adSession.m16855h()) {
            this.adSession.m16860m();
        }
    }

    public void loaded() {
        C3197g.m17077a(this.adSession);
        C3197g.m17084e(this.adSession);
        this.adSession.m16861n();
    }

    public void loaded(VastProperties vastProperties) {
        C3197g.m17078a(vastProperties, "VastProperties is null");
        C3197g.m17077a(this.adSession);
        C3197g.m17084e(this.adSession);
        this.adSession.m16849a(vastProperties.m16862a());
    }
}
