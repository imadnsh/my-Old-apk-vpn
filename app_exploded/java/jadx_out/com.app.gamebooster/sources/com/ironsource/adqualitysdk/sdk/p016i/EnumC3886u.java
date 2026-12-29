package com.ironsource.adqualitysdk.sdk.p016i;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.u */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public enum EnumC3886u {
    f30917,
    f30916,
    f30915;

    /* renamed from: ﾒ */
    public static EnumC3886u m20572(String str) {
        char c;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int hashCode = str.hashCode();
        if (hashCode == 3642) {
            if (str.equals(StringFog.decrypt("m30=\n", "6RFeweO9g4w=\n"))) {
                c = 2;
            }
            c = 65535;
        } else if (hashCode != 96921) {
            if (hashCode == 109261 && str.equals(StringFog.decrypt("YOqS\n", "DoX8ZPJPewE=\n"))) {
                c = 0;
            }
            c = 65535;
        } else {
            if (str.equals(StringFog.decrypt("1+8F\n", "tptpZTc4kM8=\n"))) {
                c = 1;
            }
            c = 65535;
        }
        if (c == 0) {
            return f30917;
        }
        if (c == 1) {
            return f30916;
        }
        if (c != 2) {
            return null;
        }
        return f30915;
    }
}
