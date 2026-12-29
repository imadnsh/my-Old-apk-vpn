package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p000.AbstractC0804Lz;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.Ị */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4612 {

    /* renamed from: ﻛ */
    public final String f33542;

    /* renamed from: ｋ */
    public final String f33543;

    /* renamed from: ﾇ */
    public final List f33544;

    /* renamed from: ﾒ */
    public final boolean f33545;

    public C4612(boolean z, List list, String str, String str2) {
        this.f33545 = z;
        this.f33544 = Collections.unmodifiableList(new ArrayList(list));
        this.f33543 = str;
        this.f33542 = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4612.class == obj.getClass()) {
            C4612 c4612 = (C4612) obj;
            if (this.f33545 != c4612.f33545 || !this.f33544.equals(c4612.f33544)) {
                return false;
            }
            String str = this.f33543;
            if (str == null ? c4612.f33543 != null : !str.equals(c4612.f33543)) {
                return false;
            }
            String str2 = this.f33542;
            String str3 = c4612.f33542;
            if (str2 != null) {
                return str2.equals(str3);
            }
            if (str3 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f33544.hashCode() + ((this.f33545 ? 1 : 0) * 31)) * 31;
        String str = this.f33543;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f33542;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(StringFog.decrypt("eUIFasi0l+B7VRlpzaSJ4VxTCXnSo88=\n", "KTBqHKHQ8pI=\n"));
        sb.append(this.f33545);
        sb.append(StringFog.decrypt("1wz8XWnTMtSIEQ==\n", "+yyPNA69U7g=\n"));
        sb.append(this.f33544);
        sb.append(StringFog.decrypt("9uobTmSdg0v9\n", "2spvIQ/47XY=\n"));
        sb.append(this.f33543);
        sb.append('\'');
        sb.append(StringFog.decrypt("bG6+UOwIcWtn\n", "QE7bIp5nA1Y=\n"));
        return AbstractC0804Lz.m4595l(this.f33542, "'}", sb);
    }
}
