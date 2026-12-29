package com.iab.omid.library.applovin.adsession.media;

import com.iab.omid.library.applovin.utils.C3194d;
import com.iab.omid.library.applovin.utils.C3197g;
import com.ironsource.C5126m4;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class VastProperties {

    /* renamed from: a */
    private final boolean f27611a;

    /* renamed from: b */
    private final Float f27612b;

    /* renamed from: c */
    private final boolean f27613c;

    /* renamed from: d */
    private final Position f27614d;

    private VastProperties(boolean z, Float f, boolean z2, Position position) {
        this.f27611a = z;
        this.f27612b = f;
        this.f27613c = z2;
        this.f27614d = position;
    }

    public static VastProperties createVastPropertiesForNonSkippableMedia(boolean z, Position position) {
        C3197g.m17078a(position, "Position is null");
        return new VastProperties(false, null, z, position);
    }

    public static VastProperties createVastPropertiesForSkippableMedia(float f, boolean z, Position position) {
        C3197g.m17078a(position, "Position is null");
        return new VastProperties(true, Float.valueOf(f), z, position);
    }

    /* renamed from: a */
    public JSONObject m16862a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("skippable", this.f27611a);
            if (this.f27611a) {
                jSONObject.put("skipOffset", this.f27612b);
            }
            jSONObject.put("autoPlay", this.f27613c);
            jSONObject.put(C5126m4.i.f35940O, this.f27614d);
            return jSONObject;
        } catch (JSONException e) {
            C3194d.m17066a("VastProperties: JSON error", e);
            return jSONObject;
        }
    }

    public Position getPosition() {
        return this.f27614d;
    }

    public Float getSkipOffset() {
        return this.f27612b;
    }

    public boolean isAutoPlay() {
        return this.f27613c;
    }

    public boolean isSkippable() {
        return this.f27611a;
    }
}
