package com.ironsource.adqualitysdk.sdk.p016i;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONObject;
import p000.AbstractC8323vk;
import p000.MA2;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᑋ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC4347 {

    /* renamed from: ﱡ */
    public static final String f32559;

    /* renamed from: ﺙ */
    public static final String f32560 = StringFog.decrypt("pYw9XQ==\n", "wOJLcnGnmnY=\n");

    /* renamed from: ﻛ */
    public String f32563;

    /* renamed from: ｋ */
    public final String f32564;

    /* renamed from: ﾇ */
    public final String f32565;

    /* renamed from: ﾒ */
    public final String f32566;

    /* renamed from: ﻐ */
    public boolean f32562 = true;

    /* renamed from: ﻏ */
    public boolean f32561 = true;

    static {
        StringFog.decrypt("D0pXT+VRe3Y=\n", "ZTk4Ics0FRU=\n");
        StringFog.decrypt("eM1RBFEvu7V30F0=\n", "Er4+an9IwZs=\n");
        f32559 = StringFog.decrypt("61c6\n", "ijlekv2cN1I=\n");
    }

    public AbstractC4347(String str, String str2, String str3, String str4) {
        this.f32566 = str;
        this.f32565 = str2;
        this.f32564 = str3;
        this.f32563 = str4;
    }

    /* renamed from: ﾇ */
    public final String m20745() {
        JSONObject jSONObject;
        String decrypt = StringFog.decrypt("I+uHOOZEt7N+\n", "UY7qV5Ih09E=\n");
        if (this.f32562) {
            C4623 c4623 = (C4623) AbstractC4622.m20895();
            synchronized (c4623) {
                jSONObject = c4623.f32993;
            }
            String optString = jSONObject.optString(c4623.f33608);
            if (!TextUtils.isEmpty(optString)) {
                StringBuilder m35205p = AbstractC8323vk.m35205p(decrypt);
                m35205p.append(f32560);
                m35205p.append(optString);
                return AbstractC4697.m20998("qA==\n", "h8Sv6DJDUPI=\n", m35205p);
            }
        }
        return decrypt;
    }

    /* renamed from: ﾒ */
    public String mo20746() {
        StringBuilder m35205p = AbstractC8323vk.m35205p(m20745());
        MA2.m4668q(this.f32566, "yw==\n", m35205p, "5HU5N7MzsTs=\n");
        MA2.m4668q(this.f32565, "lQ==\n", m35205p, "u6Ueo2OOQDw=\n");
        MA2.m4668q(f32559, "fA==\n", m35205p, "Un/tlfWOrk8=\n");
        MA2.m4668q(this.f32564, "uQ==\n", m35205p, "l0SQLkNUcIA=\n");
        m35205p.append(this.f32563);
        return m35205p.toString();
    }

    /* renamed from: ﾒ */
    public final String m20747(String str) {
        StringBuilder m35205p = AbstractC8323vk.m35205p(m20745());
        MA2.m4668q(this.f32566, "WA==\n", m35205p, "dxZkg2iDCLA=\n");
        String str2 = f32559;
        m35205p.append(str2);
        StringBuilder m20707 = AbstractC4229.m20707("qg==\n", "hVDcYkdPsoc=\n", m35205p, str);
        m20707.append(StringFog.decrypt("yg==\n", "5aTYo+E6vjw=\n"));
        m20707.append(this.f32565);
        StringBuilder m207072 = AbstractC4229.m20707("iA==\n", "puovG0ugk7Q=\n", m20707, str2);
        m207072.append(StringFog.decrypt("Ew==\n", "Pc7fm5XWoNI=\n"));
        MA2.m4668q(this.f32564, "zg==\n", m207072, "4N8zLS4GZ7g=\n");
        m207072.append(this.f32563);
        return m207072.toString();
    }
}
