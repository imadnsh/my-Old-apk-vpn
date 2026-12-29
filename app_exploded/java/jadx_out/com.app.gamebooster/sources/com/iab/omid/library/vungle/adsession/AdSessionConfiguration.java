package com.iab.omid.library.vungle.adsession;

import com.iab.omid.library.vungle.utils.C3263c;
import com.iab.omid.library.vungle.utils.C3267g;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class AdSessionConfiguration {
    private final CreativeType creativeType;
    private final Owner impressionOwner;
    private final ImpressionType impressionType;
    private final boolean isolateVerificationScripts;
    private final Owner mediaEventsOwner;

    private AdSessionConfiguration(CreativeType creativeType, ImpressionType impressionType, Owner owner, Owner owner2, boolean z) {
        this.creativeType = creativeType;
        this.impressionType = impressionType;
        this.impressionOwner = owner;
        if (owner2 == null) {
            this.mediaEventsOwner = Owner.NONE;
        } else {
            this.mediaEventsOwner = owner2;
        }
        this.isolateVerificationScripts = z;
    }

    public static AdSessionConfiguration createAdSessionConfiguration(CreativeType creativeType, ImpressionType impressionType, Owner owner, Owner owner2, boolean z) {
        C3267g.m17403a(creativeType, "CreativeType is null");
        C3267g.m17403a(impressionType, "ImpressionType is null");
        C3267g.m17403a(owner, "Impression owner is null");
        C3267g.m17401a(owner, creativeType, impressionType);
        return new AdSessionConfiguration(creativeType, impressionType, owner, owner2, z);
    }

    public boolean isNativeImpressionOwner() {
        return Owner.NATIVE == this.impressionOwner;
    }

    public boolean isNativeMediaEventsOwner() {
        return Owner.NATIVE == this.mediaEventsOwner;
    }

    public JSONObject toJsonObject() {
        JSONObject jSONObject = new JSONObject();
        C3263c.m17371a(jSONObject, "impressionOwner", this.impressionOwner);
        C3263c.m17371a(jSONObject, "mediaEventsOwner", this.mediaEventsOwner);
        C3263c.m17371a(jSONObject, "creativeType", this.creativeType);
        C3263c.m17371a(jSONObject, "impressionType", this.impressionType);
        C3263c.m17371a(jSONObject, "isolateVerificationScripts", Boolean.valueOf(this.isolateVerificationScripts));
        return jSONObject;
    }
}
