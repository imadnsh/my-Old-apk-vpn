package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᔅ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4425 {

    /* renamed from: ﾇ */
    public final String f32821;

    /* renamed from: ﾒ */
    public final String f32822;

    public C4425(String str, String str2) {
        if (str == null || str.trim().isEmpty()) {
            throw new IllegalArgumentException(StringFog.decrypt("Ijzrscm3O2oYF86x0qc6bVEWz+WfsCw5ExTB/9Q=\n", "cXigkb/SSRk=\n"));
        }
        if (str2 == null || str2.trim().isEmpty()) {
            throw new IllegalArgumentException(StringFog.decrypt("AIN5nC+WTyoggGGcC6ccNmGdZshGsApiI59o0g0=\n", "QfMJvGbSb0I=\n"));
        }
        this.f32822 = str;
        this.f32821 = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4425)) {
            return false;
        }
        C4425 c4425 = (C4425) obj;
        c4425.getClass();
        return this.f32822.equals(c4425.f32822) && this.f32821.equals(c4425.f32821);
    }

    public final int hashCode() {
        Long l = 300000L;
        return l.hashCode() + ((((((this.f32821.hashCode() + (this.f32822.hashCode() * 31)) * 31) + 2) * 31) + 2) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(StringFog.decrypt("3IbQCRck03H2hsE/Ci/5eeiYwBgOF/pi/IrcElhm\n", "j+OzfGVBnxA=\n"));
        sb.append(this.f32822);
        sb.append('\'');
        sb.append(StringFog.decrypt("yYs5W0wFACmE2DAWGw==\n", "5atYKzxMZGE=\n"));
        sb.append(this.f32821);
        sb.append('\'');
        sb.append(StringFog.decrypt("nfSXkN9SjKbDudo=\n", "sdTn/L4m6sk=\n"));
        sb.append(2);
        sb.append(StringFog.decrypt("xPOIaTPHh3iboIJpMOOMbY3u\n", "6NPrBl639R0=\n"));
        sb.append(2);
        return AbstractC4070.m20645("34m2wRceowmW2q/BAjqZD5beltNS\n", "86nboG9KymQ=\n", sb, "300000}");
    }
}
