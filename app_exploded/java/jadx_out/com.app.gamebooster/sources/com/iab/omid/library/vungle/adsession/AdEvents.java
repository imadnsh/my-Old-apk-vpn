package com.iab.omid.library.vungle.adsession;

import com.iab.omid.library.vungle.adsession.media.VastProperties;
import com.iab.omid.library.vungle.utils.C3267g;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AdEvents {
    private final C3220a adSession;

    private AdEvents(C3220a c3220a) {
        this.adSession = c3220a;
    }

    public static AdEvents createAdEvents(AdSession adSession) {
        C3220a c3220a = (C3220a) adSession;
        C3267g.m17403a(adSession, "AdSession is null");
        C3267g.m17411g(c3220a);
        C3267g.m17406b(c3220a);
        AdEvents adEvents = new AdEvents(c3220a);
        c3220a.m17163d().m17318a(adEvents);
        return adEvents;
    }

    public void impressionOccurred() {
        C3267g.m17406b(this.adSession);
        C3267g.m17409e(this.adSession);
        if (!this.adSession.m17167h()) {
            try {
                this.adSession.start();
            } catch (Exception unused) {
            }
        }
        if (this.adSession.m17167h()) {
            this.adSession.m17172m();
        }
    }

    public void loaded() {
        C3267g.m17402a(this.adSession);
        C3267g.m17409e(this.adSession);
        this.adSession.m17173n();
    }

    public void loaded(VastProperties vastProperties) {
        C3267g.m17403a(vastProperties, "VastProperties is null");
        C3267g.m17402a(this.adSession);
        C3267g.m17409e(this.adSession);
        this.adSession.m17161a(vastProperties.m17174a());
    }
}
