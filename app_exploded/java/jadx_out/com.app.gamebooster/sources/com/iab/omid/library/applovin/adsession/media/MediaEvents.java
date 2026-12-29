package com.iab.omid.library.applovin.adsession.media;

import com.iab.omid.library.applovin.adsession.AdSession;
import com.iab.omid.library.applovin.adsession.C3152a;
import com.iab.omid.library.applovin.internal.C3179i;
import com.iab.omid.library.applovin.utils.C3193c;
import com.iab.omid.library.applovin.utils.C3197g;
import com.ironsource.C5126m4;
import com.unity3d.services.UnityAdsConstants;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class MediaEvents {
    private final C3152a adSession;

    private MediaEvents(C3152a c3152a) {
        this.adSession = c3152a;
    }

    private void confirmValidDuration(float f) {
        if (f <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            throw new IllegalArgumentException("Invalid Media duration");
        }
    }

    private void confirmValidVolume(float f) {
        if (f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || f > 1.0f) {
            throw new IllegalArgumentException("Invalid Media volume");
        }
    }

    public static MediaEvents createMediaEvents(AdSession adSession) {
        C3152a c3152a = (C3152a) adSession;
        C3197g.m17078a(adSession, "AdSession is null");
        C3197g.m17085f(c3152a);
        C3197g.m17082c(c3152a);
        C3197g.m17081b(c3152a);
        C3197g.m17087h(c3152a);
        MediaEvents mediaEvents = new MediaEvents(c3152a);
        c3152a.m16851d().m17007a(mediaEvents);
        return mediaEvents;
    }

    public void adUserInteraction(InteractionType interactionType) {
        C3197g.m17078a(interactionType, "InteractionType is null");
        C3197g.m17077a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C3193c.m17050a(jSONObject, "interactionType", interactionType);
        this.adSession.m16851d().m17010a("adUserInteraction", jSONObject);
    }

    public void bufferFinish() {
        C3197g.m17077a(this.adSession);
        this.adSession.m16851d().m17008a("bufferFinish");
    }

    public void bufferStart() {
        C3197g.m17077a(this.adSession);
        this.adSession.m16851d().m17008a("bufferStart");
    }

    public void complete() {
        C3197g.m17077a(this.adSession);
        this.adSession.m16851d().m17008a("complete");
    }

    public void firstQuartile() {
        C3197g.m17077a(this.adSession);
        this.adSession.m16851d().m17008a("firstQuartile");
    }

    public void midpoint() {
        C3197g.m17077a(this.adSession);
        this.adSession.m16851d().m17008a("midpoint");
    }

    public void pause() {
        C3197g.m17077a(this.adSession);
        this.adSession.m16851d().m17008a("pause");
    }

    public void playerStateChange(PlayerState playerState) {
        C3197g.m17078a(playerState, "PlayerState is null");
        C3197g.m17077a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C3193c.m17050a(jSONObject, "state", playerState);
        this.adSession.m16851d().m17010a("playerStateChange", jSONObject);
    }

    public void resume() {
        C3197g.m17077a(this.adSession);
        this.adSession.m16851d().m17008a("resume");
    }

    public void skipped() {
        C3197g.m17077a(this.adSession);
        this.adSession.m16851d().m17008a("skipped");
    }

    public void start(float f, float f2) {
        confirmValidDuration(f);
        confirmValidVolume(f2);
        C3197g.m17077a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C3193c.m17050a(jSONObject, "duration", Float.valueOf(f));
        C3193c.m17050a(jSONObject, "mediaPlayerVolume", Float.valueOf(f2));
        C3193c.m17050a(jSONObject, C5126m4.j.f36021P, Float.valueOf(C3179i.m16969c().m16971b()));
        this.adSession.m16851d().m17010a("start", jSONObject);
    }

    public void thirdQuartile() {
        C3197g.m17077a(this.adSession);
        this.adSession.m16851d().m17008a("thirdQuartile");
    }

    public void volumeChange(float f) {
        confirmValidVolume(f);
        C3197g.m17077a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C3193c.m17050a(jSONObject, "mediaPlayerVolume", Float.valueOf(f));
        C3193c.m17050a(jSONObject, C5126m4.j.f36021P, Float.valueOf(C3179i.m16969c().m16971b()));
        this.adSession.m16851d().m17010a("volumeChange", jSONObject);
    }
}
