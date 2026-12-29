package com.iab.omid.library.applovin.adsession;

import com.iab.omid.library.applovin.utils.C3197g;
import p000.AbstractC8323vk;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class UniversalAdId {
    private final String idRegistry;
    private final String universalAdIdValue;

    private UniversalAdId(String str, String str2) {
        this.universalAdIdValue = str;
        this.idRegistry = str2;
    }

    public static UniversalAdId createUniversalAdId(String str, String str2) {
        C3197g.m17080a(str, "UniversalADID is null or empty");
        C3197g.m17080a(str2, "UniversalADID registry is null or empty");
        return new UniversalAdId(str, str2);
    }

    public String toString() {
        return AbstractC8323vk.m35212w(this.universalAdIdValue, "; ", this.idRegistry);
    }
}
