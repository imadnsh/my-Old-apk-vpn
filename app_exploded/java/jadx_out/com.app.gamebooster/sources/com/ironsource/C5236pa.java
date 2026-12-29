package com.ironsource;

import com.ironsource.C3385F8;
import java.util.UUID;
import org.json.JSONObject;

/* renamed from: com.ironsource.pa */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C5236pa {

    /* renamed from: a */
    static String f37020a = "ManRewInst_";

    /* renamed from: a */
    public static String m23408a(JSONObject jSONObject) {
        if (!jSONObject.optBoolean("rewarded")) {
            return jSONObject.optString("name");
        }
        return f37020a + jSONObject.optString("name");
    }

    /* renamed from: b */
    public static String m23409b() {
        return UUID.randomUUID().toString();
    }

    /* renamed from: a */
    public static String m23406a() {
        return String.valueOf(System.currentTimeMillis());
    }

    /* renamed from: a */
    public static String m23407a(C4955da c4955da) {
        if (c4955da.m21453i()) {
            return C3385F8.e.Banner.toString();
        }
        if (c4955da.m21458n()) {
            return C3385F8.e.RewardedVideo.toString();
        }
        return C3385F8.e.Interstitial.toString();
    }
}
