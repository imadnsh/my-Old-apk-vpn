package com.safedk.android.analytics.brandsafety.creatives;

/* renamed from: com.safedk.android.analytics.brandsafety.creatives.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C5616i {

    /* renamed from: b */
    private static final String f40129b = "VastAdTagUri";

    /* renamed from: a */
    protected final String f40130a;

    public C5616i(String str) {
        this.f40130a = str;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C5613f) {
            return obj.equals(this.f40130a);
        }
        return (this.f40130a == null || obj == null || !this.f40130a.equals(obj.toString())) ? false : true;
    }

    public int hashCode() {
        int indexOf;
        if (this.f40130a != null && (indexOf = this.f40130a.indexOf("//")) >= 0) {
            int i = indexOf + 2;
            int indexOf2 = this.f40130a.indexOf("/", i);
            if (indexOf2 < 0) {
                indexOf2 = this.f40130a.length();
            }
            return this.f40130a.substring(i, indexOf2).hashCode();
        }
        return 0;
    }

    public String toString() {
        return this.f40130a;
    }
}
