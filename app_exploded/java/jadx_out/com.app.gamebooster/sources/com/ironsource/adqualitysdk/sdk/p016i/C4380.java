package com.ironsource.adqualitysdk.sdk.p016i;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᒷ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4380 {

    /* renamed from: ﺙ */
    public static final String f32667;

    /* renamed from: ﻏ */
    public static final String f32668;

    /* renamed from: ﻐ */
    public static final String f32669;

    /* renamed from: ﻛ */
    public static final String f32670 = StringFog.decrypt("bUUFKrkrE3hcbgI3vSoLcm1FBSK1Lw==\n", "LiprRNxIZxc=\n");

    /* renamed from: ｋ */
    public final String f32671;

    /* renamed from: ﾇ */
    public final List f32672;

    /* renamed from: ﾒ */
    public final EnumC4383 f32673;

    static {
        StringFog.decrypt("WsMu0Q==\n", "LrpetIR4sJg=\n");
        StringFog.decrypt("+oY=\n", "jOjGDaVogBE=\n");
        StringFog.decrypt("kxHQfOR9\n", "4XSxD4sTb0U=\n");
        f32669 = StringFog.decrypt("BRIn7Dk=\n", "ZHBImlzBHeQ=\n");
        f32668 = StringFog.decrypt("8xLWhx0=\n", "kXe66GoWozw=\n");
        f32667 = StringFog.decrypt("Q7xkn8o=\n", "JsQF/L4gXOg=\n");
    }

    public C4380(JSONObject jSONObject) {
        char c;
        String optString = jSONObject.optString(StringFog.decrypt("/WVVuA==\n", "iRwl3cwkw/8=\n"));
        int hashCode = optString.hashCode();
        if (hashCode == 92611485) {
            if (optString.equals(f32669)) {
                c = 1;
            }
            c = 65535;
        } else if (hashCode != 93621297) {
            if (hashCode == 96946943 && optString.equals(f32667)) {
                c = 0;
            }
            c = 65535;
        } else {
            if (optString.equals(f32668)) {
                c = 2;
            }
            c = 65535;
        }
        this.f32673 = c != 0 ? c != 1 ? c != 2 ? EnumC4383.f32683 : EnumC4383.f32681 : EnumC4383.f32682 : EnumC4383.f32680;
        String optString2 = jSONObject.optString(StringFog.decrypt("hw8=\n", "8WEZMus3gdc=\n"));
        this.f32672 = TextUtils.isEmpty(optString2) ? new ArrayList() : Arrays.asList(optString2.split(StringFog.decrypt("Ng==\n", "GtQimnm0ePU=\n")));
        String optString3 = jSONObject.optString(StringFog.decrypt("0FNmfzNl\n", "ojYHDFwLkTw=\n"));
        this.f32671 = (TextUtils.isEmpty(optString3) || optString3.equals(StringFog.decrypt("Bm1idQ==\n", "aBgOGcNjwzo=\n"))) ? null : optString3;
    }

    /* renamed from: ﾒ */
    public final boolean m20756(String str) {
        int ordinal;
        try {
            ordinal = this.f32673.ordinal();
        } catch (Exception e) {
            AbstractC4831.m21035(f32670, StringFog.decrypt("7YRf2rAJTXyIhUXat0VAVsGFTNeuTA==\n", "qPYttcIpJBI=\n"), (Throwable) e, false);
        }
        if (ordinal == 0) {
            return true;
        }
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    return false;
                }
                return this.f32672.contains(str);
            }
            if (this.f32672.size() > 0) {
                return AbstractC4334.m20739(str, (String) this.f32672.get(0)) < 0;
            }
        }
        return this.f32672.size() > 0 && AbstractC4334.m20739(str, (String) this.f32672.get(0)) >= 0;
    }
}
