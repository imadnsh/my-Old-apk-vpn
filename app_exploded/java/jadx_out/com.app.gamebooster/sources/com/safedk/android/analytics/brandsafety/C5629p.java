package com.safedk.android.analytics.brandsafety;

import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;

/* renamed from: com.safedk.android.analytics.brandsafety.p */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C5629p {

    /* renamed from: a */
    CreativeInfo f40530a;

    /* renamed from: b */
    String f40531b;

    /* renamed from: c */
    String f40532c;

    /* renamed from: d */
    String f40533d;

    public C5629p(CreativeInfo creativeInfo, String str) {
        this(creativeInfo, str, null, null);
    }

    public C5629p(CreativeInfo creativeInfo, String str, String str2) {
        this(creativeInfo, str, str2, null);
    }

    public C5629p(CreativeInfo creativeInfo, String str, String str2, String str3) {
        this.f40530a = creativeInfo;
        this.f40531b = str;
        this.f40532c = str2 == null ? creativeInfo.m26326Y() : str2;
        this.f40533d = str3;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(" how ? : ");
        sb.append(this.f40531b);
        if (this.f40532c != null) {
            str = "_" + this.f40532c;
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(", debugInfo : ");
        sb.append(this.f40533d);
        sb.append(", creative info : ");
        sb.append(this.f40530a.m26346aa());
        sb.append(", ci matching object address : ");
        sb.append(this.f40530a.m26356ak());
        return sb.toString();
    }
}
