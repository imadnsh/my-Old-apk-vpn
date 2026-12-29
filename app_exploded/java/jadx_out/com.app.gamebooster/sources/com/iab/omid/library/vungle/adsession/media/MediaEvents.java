package com.iab.omid.library.vungle.adsession.media;

import com.iab.omid.library.vungle.adsession.AdSession;
import com.iab.omid.library.vungle.adsession.C3220a;
import com.iab.omid.library.vungle.internal.C3248i;
import com.iab.omid.library.vungle.utils.C3263c;
import com.iab.omid.library.vungle.utils.C3267g;
import com.ironsource.C5126m4;
import com.unity3d.services.UnityAdsConstants;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class MediaEvents {
    private final C3220a adSession;

    private MediaEvents(C3220a c3220a) {
        this.adSession = c3220a;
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
        C3220a c3220a = (C3220a) adSession;
        C3267g.m17403a(adSession, "AdSession is null");
        C3267g.m17410f(c3220a);
        C3267g.m17407c(c3220a);
        C3267g.m17406b(c3220a);
        C3267g.m17412h(c3220a);
        MediaEvents mediaEvents = new MediaEvents(c3220a);
        c3220a.m17163d().m17323a(mediaEvents);
        return mediaEvents;
    }

    public void adUserInteraction(InteractionType interactionType) {
        C3267g.m17403a(interactionType, "InteractionType is null");
        C3267g.m17402a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C3263c.m17371a(jSONObject, "interactionType", interactionType);
        this.adSession.m17163d().m17326a("adUserInteraction", jSONObject);
    }

    public void bufferFinish() {
        C3267g.m17402a(this.adSession);
        this.adSession.m17163d().m17324a("bufferFinish");
    }

    public void bufferStart() {
        C3267g.m17402a(this.adSession);
        this.adSession.m17163d().m17324a("bufferStart");
    }

    public void complete() {
        C3267g.m17402a(this.adSession);
        this.adSession.m17163d().m17324a("complete");
    }

    public void firstQuartile() {
        C3267g.m17402a(this.adSession);
        this.adSession.m17163d().m17324a("firstQuartile");
    }

    public void midpoint() {
        C3267g.m17402a(this.adSession);
        this.adSession.m17163d().m17324a("midpoint");
    }

    public void pause() {
        C3267g.m17402a(this.adSession);
        this.adSession.m17163d().m17324a("pause");
    }

    public void playerStateChange(PlayerState playerState) {
        C3267g.m17403a(playerState, "PlayerState is null");
        C3267g.m17402a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C3263c.m17371a(jSONObject, "state", playerState);
        this.adSession.m17163d().m17326a("playerStateChange", jSONObject);
    }

    public void resume() {
        C3267g.m17402a(this.adSession);
        this.adSession.m17163d().m17324a("resume");
    }

    public void skipped() {
        C3267g.m17402a(this.adSession);
        this.adSession.m17163d().m17324a("skipped");
    }

    public void start(float f, float f2) {
        confirmValidDuration(f);
        confirmValidVolume(f2);
        C3267g.m17402a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C3263c.m17371a(jSONObject, "duration", Float.valueOf(f));
        C3263c.m17371a(jSONObject, "mediaPlayerVolume", Float.valueOf(f2));
        C3263c.m17371a(jSONObject, C5126m4.j.f36021P, Float.valueOf(C3248i.m17283c().m17285b()));
        this.adSession.m17163d().m17326a("start", jSONObject);
    }

    public void thirdQuartile() {
        C3267g.m17402a(this.adSession);
        this.adSession.m17163d().m17324a("thirdQuartile");
    }

    public void volumeChange(float f) {
        confirmValidVolume(f);
        C3267g.m17402a(this.adSession);
        JSONObject jSONObject = new JSONObject();
        C3263c.m17371a(jSONObject, "mediaPlayerVolume", Float.valueOf(f));
        C3263c.m17371a(jSONObject, C5126m4.j.f36021P, Float.valueOf(C3248i.m17283c().m17285b()));
        this.adSession.m17163d().m17326a("volumeChange", jSONObject);
    }
}
