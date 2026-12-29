package com.ironsource.adqualitysdk.sdk.p016i;

import androidx.media3.common.PlaybackException;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᖬ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4469 extends AbstractC4486 {

    /* renamed from: ﻏ */
    public static final String f32953 = StringFog.decrypt("kEog\n", "4z5TCl23PSg=\n");

    /* renamed from: ﺙ */
    public static final String f32952 = StringFog.decrypt("vhU=\n", "ymY/iIvYnm8=\n");

    /* renamed from: ﱡ */
    public static final String f32951 = StringFog.decrypt("Dns=\n", "ew9mjptIk7E=\n");

    /* renamed from: ﱟ */
    public static final String f32950 = StringFog.decrypt("g2jejQ==\n", "7gW/+711/go=\n");

    /* renamed from: ｋ */
    public final int f32956 = (int) TimeUnit.SECONDS.toMillis(120);

    /* renamed from: ﻛ */
    public final String f32955 = StringFog.decrypt("y9H4AET/Ag==\n", "u6OXdCuRcaM=\n");

    /* renamed from: ﻐ */
    public final String f32954 = StringFog.decrypt("EcPudM2guQUH\n", "dK+LF7nS1ms=\n");

    public C4469(C4668 c4668) {
        this.f32992 = c4668;
    }

    /* renamed from: ﱟ */
    public final String m20824() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f32993;
        }
        JSONObject optJSONObject = jSONObject.optJSONObject(StringFog.decrypt("E5q7\n", "ZujXCFAdhA4=\n"));
        return optJSONObject != null ? optJSONObject.optString(StringFog.decrypt("aA==\n", "Df2e/16q4Ms=\n"), this.f32954) : this.f32954;
    }

    /* renamed from: ﱡ */
    public final long m20825() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f32993;
        }
        return jSONObject.optLong(f32951, 0L);
    }

    /* renamed from: ﺙ */
    public final long m20826() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f32993;
        }
        return jSONObject.optLong(f32952, 0L);
    }

    /* renamed from: ﻏ */
    public final int m20827() {
        JSONObject jSONObject;
        if (((C4623) AbstractC4622.m20895()).f33569) {
            synchronized (this) {
                jSONObject = this.f32993;
            }
            if (jSONObject.optBoolean(StringFog.decrypt("3LQTxg==\n", "uN1yoVRHbYY=\n"), false)) {
                return m20831();
            }
        }
        return m20835().optInt(StringFog.decrypt("JrI7\n", "S8RI414Id7k=\n"), 9850);
    }

    /* renamed from: ﻐ */
    public final int m20828() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f32993;
        }
        return jSONObject.optInt(StringFog.decrypt("Os82\n", "V6pGdd6yOuM=\n"), 40);
    }

    /* renamed from: ﻛ */
    public final HashMap m20829() {
        JSONObject jSONObject;
        HashMap hashMap = new HashMap();
        synchronized (this) {
            jSONObject = this.f32993;
        }
        JSONObject optJSONObject = jSONObject.optJSONObject(StringFog.decrypt("YwJSaQ==\n", "BXY7HbhjgGE=\n"));
        if (optJSONObject != null) {
            Iterator<String> keys = optJSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                int optInt = optJSONObject.optInt(next, -1);
                if (optInt >= 0) {
                    hashMap.put(next, Integer.valueOf(optInt));
                }
            }
        }
        return hashMap;
    }

    /* renamed from: ｋ */
    public final List m20830() {
        JSONObject jSONObject;
        C4668 c4668 = this.f32992;
        JSONObject jSONObject2 = c4668.f33720;
        String str = c4668.f33721;
        List arrayList = new ArrayList();
        String str2 = AbstractC4666.f33714;
        JSONArray optJSONArray = jSONObject2.optJSONArray(str);
        if (optJSONArray != null) {
            arrayList = AbstractC4666.m20961(optJSONArray);
        }
        synchronized (this) {
            jSONObject = this.f32993;
        }
        String decrypt = StringFog.decrypt("GnIj\n", "fwZbTZSvbGo=\n");
        List arrayList2 = new ArrayList();
        JSONArray optJSONArray2 = jSONObject.optJSONArray(decrypt);
        if (optJSONArray2 != null) {
            arrayList2 = AbstractC4666.m20961(optJSONArray2);
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    /* renamed from: ﾇ */
    public final int m20831() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f32993;
        }
        return jSONObject.optInt(StringFog.decrypt("2hibZ+1ExA==\n", "vnH6AIAyt+E=\n"), PlaybackException.CUSTOM_ERROR_CODE_BASE);
    }
}
