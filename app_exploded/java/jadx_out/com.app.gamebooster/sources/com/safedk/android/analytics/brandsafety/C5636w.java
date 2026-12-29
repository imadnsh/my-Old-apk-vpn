package com.safedk.android.analytics.brandsafety;

/* renamed from: com.safedk.android.analytics.brandsafety.w */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C5636w {

    /* renamed from: a */
    public Long f40558a;

    /* renamed from: b */
    public Long f40559b;

    /* renamed from: c */
    public String f40560c;

    /* renamed from: d */
    public String f40561d;

    public C5636w(Long l, Long l2, String str, String str2) {
        this.f40558a = l;
        this.f40559b = l2;
        this.f40560c = str;
        this.f40561d = str2;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("TouchEventDetails{ ");
        sb.append(this.f40558a);
        sb.append(", ");
        sb.append(this.f40559b);
        sb.append(", ");
        sb.append(this.f40560c);
        if (this.f40561d != null) {
            str = ", tag :" + this.f40561d;
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(" }");
        return sb.toString();
    }
}
