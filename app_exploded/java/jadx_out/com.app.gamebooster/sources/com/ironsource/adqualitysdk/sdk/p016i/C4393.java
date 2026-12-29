package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᓖ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4393 {

    /* renamed from: ףּ */
    public static final String f32697;

    /* renamed from: ﭖ */
    public static final String f32698;

    /* renamed from: ﭴ */
    public static final String f32699;

    /* renamed from: ﭸ */
    public static final String f32700;

    /* renamed from: ﮉ */
    public static final String f32701;

    /* renamed from: ﮌ */
    public LinkedHashMap f32702;

    /* renamed from: ﮐ */
    public C4431 f32703;

    /* renamed from: ﱟ */
    public C3811S0 f32704;

    /* renamed from: ﱡ */
    public String f32705;

    /* renamed from: ﺙ */
    public final String f32706;

    /* renamed from: ﻏ */
    public final String f32707;

    /* renamed from: ﻐ */
    public final String f32708;

    /* renamed from: ﻛ */
    public final String f32709;

    /* renamed from: ｋ */
    public final String f32710;

    /* renamed from: ﾇ */
    public final C4431 f32711;

    /* renamed from: ﾒ */
    public final JSONObject f32712;

    static {
        StringFog.decrypt("8Q9P11szBvfAI07XWDkV\n", "smAhuT5Qcpg=\n");
        StringFog.decrypt("Q8HhBA==\n", "LaCMYaKNJcQ=\n");
        StringFog.decrypt("9WcCXR+yJovwYxQ=\n", "kQ5xLXPTX8U=\n");
        StringFog.decrypt("8GYKcxOPvQ==\n", "hgN4AHrg07E=\n");
        StringFog.decrypt("NwrPtjnu\n", "WmOh5V2Fips=\n");
        StringFog.decrypt("DR9aanux\n", "YH4iOR/aWMk=\n");
        f32701 = StringFog.decrypt("w7Gu5RGZe6veoZPUDKt1od6m\n", "sNXFsX7YHM4=\n");
        f32700 = StringFog.decrypt("qgupFnr4QwGu\n", "3W7LQBOdNEs=\n");
        f32699 = StringFog.decrypt("GI+6P1LD\n", "e+DUTCawx6o=\n");
        StringFog.decrypt("FPUFy/NygAYd6h7a\n", "c5lqqZIew2k=\n");
        f32698 = StringFog.decrypt("SnAEiQCllQ==\n", "JxVp62XX5ik=\n");
        f32697 = StringFog.decrypt("XH0A9VicibJD\n", "MBRzgT3y7MA=\n");
        StringFog.decrypt("6YUcmJlDUlg=\n", "iOFa8fwvNis=\n");
    }

    public C4393(String str, C4431 c4431) {
        this.f32712 = IronSourceNetworkBridge.jsonObjectInit();
        try {
            JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit(str);
            this.f32712 = jsonObjectInit;
            this.f32711 = c4431;
            this.f32710 = jsonObjectInit.optString(StringFog.decrypt("z8ybLA==\n", "oa32SWEZ1iM=\n"));
            this.f32709 = jsonObjectInit.optString(StringFog.decrypt("EB3a+cE5o6UVGcw=\n", "dHSpia1Y2us=\n"));
            this.f32708 = jsonObjectInit.optString(StringFog.decrypt("K/GERWZoyA==\n", "XZT2Ng8HplU=\n"));
            this.f32707 = jsonObjectInit.optString(StringFog.decrypt("9j8NusCt\n", "m1Zj6aTGypw=\n"));
            this.f32706 = jsonObjectInit.optString(StringFog.decrypt("y+u4GdHr\n", "porASrWAT18=\n"));
            if (jsonObjectInit.has(StringFog.decrypt("0bw32ybWrTLYoyzK\n", "ttBYuUe67l0=\n"))) {
                JSONObject optJSONObject = jsonObjectInit.optJSONObject(StringFog.decrypt("neU1+rGlWFKU+i7r\n", "+olamNDJGz0=\n"));
                Iterator<String> keys = optJSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    this.f32711.m20776(next, optJSONObject.opt(next));
                }
            }
        } catch (Throwable th) {
            AbstractC4455.m20810(this.f32710, StringFog.decrypt("Sgweaw1I+UpqHxhtEQ+6W2AQAmEcHPVKLx0DahkB/Q==\n", "D35sBH9omjg=\n"), th, null);
        }
    }

    /* renamed from: ﾇ */
    public final LinkedHashMap m20761() {
        LinkedHashMap linkedHashMap;
        String str = f32697;
        if (this.f32702 == null) {
            JSONObject optJSONObject = this.f32712.optJSONObject(str);
            if (optJSONObject != null) {
                linkedHashMap = new LinkedHashMap();
                Iterator<String> keys = optJSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    linkedHashMap.put(next, new C4315(this.f32710, next, optJSONObject.optJSONObject(next)));
                }
            } else {
                linkedHashMap = null;
            }
            this.f32702 = linkedHashMap;
        }
        return this.f32702;
    }

    /* renamed from: ﾒ */
    public final C4431 m20762() {
        ArrayList arrayList;
        if (this.f32703 == null) {
            C4431 c4431 = new C4431(AbstractC4666.m20960(this.f32712.optJSONObject(f32699), new C4398(this)), this.f32711, true);
            this.f32703 = c4431;
            JSONArray optJSONArray = this.f32712.optJSONArray(f32698);
            if (optJSONArray != null) {
                arrayList = new ArrayList();
                for (int i = 0; i < optJSONArray.length(); i++) {
                    String m20615 = AbstractC4016.m20615(optJSONArray.optString(i));
                    if (m20615 != null) {
                        arrayList.add(m20615);
                    }
                }
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    c4431.f32837.put((String) it.next(), null);
                }
            }
        }
        return this.f32703;
    }
}
