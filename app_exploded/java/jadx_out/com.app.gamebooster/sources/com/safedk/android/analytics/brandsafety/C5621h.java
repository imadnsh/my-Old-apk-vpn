package com.safedk.android.analytics.brandsafety;

import com.safedk.android.utils.Logger;

/* renamed from: com.safedk.android.analytics.brandsafety.h */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C5621h {

    /* renamed from: e */
    private static final String f40352e = "ClickUrlCandidate";

    /* renamed from: a */
    public long f40353a;

    /* renamed from: b */
    public String f40354b;

    /* renamed from: c */
    public String f40355c;

    /* renamed from: d */
    public String f40356d;

    public C5621h(long j, String str, String str2, String str3) {
        this.f40353a = 0L;
        this.f40356d = null;
        Logger.m26788d(f40352e, "click url candidate, currentTime=", Long.valueOf(j), ", clickUrl=", str, ", ");
        this.f40353a = j;
        this.f40354b = str;
        this.f40355c = str2;
        this.f40356d = str3;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("ClickUrlCandidate{ ");
        sb.append(this.f40355c);
        sb.append(", ");
        sb.append(this.f40353a);
        sb.append(", ");
        sb.append(this.f40355c);
        if (this.f40356d != null) {
            str = ", tag :" + this.f40356d;
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(" }");
        return sb.toString();
    }
}
