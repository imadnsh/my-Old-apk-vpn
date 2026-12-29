package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import p000.AbstractC8323vk;
import p000.MA2;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﹲ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4783 {

    /* renamed from: ﻐ */
    public final String f34208;

    /* renamed from: ﻛ */
    public final int f34209;

    /* renamed from: ｋ */
    public final String f34210;

    /* renamed from: ﾇ */
    public final String f34211;

    /* renamed from: ﾒ */
    public final String f34212;

    public C4783(String str, String str2, String str3, int i, String str4) {
        this.f34212 = str;
        this.f34211 = str2;
        this.f34210 = str3;
        this.f34209 = i;
        this.f34208 = str4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        MA2.m4668q(this.f34212, "CA==\n", sb, "Jk84NzrLio8=\n");
        MA2.m4668q(this.f34211, "Pg==\n", sb, "FrERU89Mdc4=\n");
        MA2.m4668q(this.f34210, "Cg==\n", sb, "MDpCCUV3yRA=\n");
        sb.append(this.f34209);
        String m20998 = AbstractC4697.m20998("uA==\n", "kXDkQw28LJw=\n", sb);
        if (this.f34208 == null) {
            return m20998;
        }
        StringBuilder m35205p = AbstractC8323vk.m35205p(m20998);
        m35205p.append(StringFog.decrypt("mVI=\n", "uW4pO+8eVqY=\n"));
        m35205p.append(this.f34208);
        return AbstractC4697.m20998("SA==\n", "dlQGsaxR0YU=\n", m35205p);
    }
}
