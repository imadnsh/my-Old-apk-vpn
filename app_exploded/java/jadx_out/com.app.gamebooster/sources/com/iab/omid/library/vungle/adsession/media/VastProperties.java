package com.iab.omid.library.vungle.adsession.media;

import com.iab.omid.library.vungle.utils.C3264d;
import com.iab.omid.library.vungle.utils.C3267g;
import com.ironsource.C5126m4;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class VastProperties {

    /* renamed from: a */
    private final boolean f27779a;

    /* renamed from: b */
    private final Float f27780b;

    /* renamed from: c */
    private final boolean f27781c;

    /* renamed from: d */
    private final Position f27782d;

    private VastProperties(boolean z, Float f, boolean z2, Position position) {
        this.f27779a = z;
        this.f27780b = f;
        this.f27781c = z2;
        this.f27782d = position;
    }

    public static VastProperties createVastPropertiesForNonSkippableMedia(boolean z, Position position) {
        C3267g.m17403a(position, "Position is null");
        return new VastProperties(false, null, z, position);
    }

    public static VastProperties createVastPropertiesForSkippableMedia(float f, boolean z, Position position) {
        C3267g.m17403a(position, "Position is null");
        return new VastProperties(true, Float.valueOf(f), z, position);
    }

    /* renamed from: a */
    public JSONObject m17174a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("skippable", this.f27779a);
            if (this.f27779a) {
                jSONObject.put("skipOffset", this.f27780b);
            }
            jSONObject.put("autoPlay", this.f27781c);
            jSONObject.put(C5126m4.i.f35940O, this.f27782d);
            return jSONObject;
        } catch (JSONException e) {
            C3264d.m17391a("VastProperties: JSON error", e);
            return jSONObject;
        }
    }

    public Position getPosition() {
        return this.f27782d;
    }

    public Float getSkipOffset() {
        return this.f27780b;
    }

    public boolean isAutoPlay() {
        return this.f27781c;
    }

    public boolean isSkippable() {
        return this.f27779a;
    }
}
