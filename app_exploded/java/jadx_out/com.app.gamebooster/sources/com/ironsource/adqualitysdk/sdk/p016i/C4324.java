package com.ironsource.adqualitysdk.sdk.p016i;

import java.util.List;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᐞ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4324 {

    /* renamed from: ﭴ */
    public C4671 f32506;

    /* renamed from: ﻐ */
    public int f32515;

    /* renamed from: ﻛ */
    public List f32516;

    /* renamed from: ｋ */
    public Class f32517;

    /* renamed from: ﾇ */
    public Class f32518;

    /* renamed from: ﾒ */
    public Class f32519;

    /* renamed from: ﻏ */
    public int f32514 = -1;

    /* renamed from: ﺙ */
    public int f32513 = -1;

    /* renamed from: ﱡ */
    public int f32512 = -1;

    /* renamed from: ﱟ */
    public int f32511 = -1;

    /* renamed from: ﮐ */
    public int f32510 = Integer.MAX_VALUE;

    /* renamed from: ﮌ */
    public int f32509 = Integer.MAX_VALUE;

    /* renamed from: ﮉ */
    public int f32508 = Integer.MAX_VALUE;

    /* renamed from: ﭸ */
    public boolean f32507 = true;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4324.class == obj.getClass()) {
            C4324 c4324 = (C4324) obj;
            if (this.f32515 != c4324.f32515 || this.f32514 != c4324.f32514 || this.f32513 != c4324.f32513 || this.f32512 != c4324.f32512 || this.f32511 != c4324.f32511 || this.f32510 != c4324.f32510 || this.f32509 != c4324.f32509 || this.f32508 != c4324.f32508 || this.f32507 != c4324.f32507) {
                return false;
            }
            Class cls = this.f32519;
            if (cls == null ? c4324.f32519 != null : !cls.equals(c4324.f32519)) {
                return false;
            }
            Class cls2 = this.f32518;
            if (cls2 == null ? c4324.f32518 != null : !cls2.equals(c4324.f32518)) {
                return false;
            }
            Class cls3 = this.f32517;
            if (cls3 == null ? c4324.f32517 != null : !cls3.equals(c4324.f32517)) {
                return false;
            }
            List list = this.f32516;
            if (list == null ? c4324.f32516 != null : !list.equals(c4324.f32516)) {
                return false;
            }
            C4671 c4671 = this.f32506;
            C4671 c46712 = c4324.f32506;
            if (c4671 != null) {
                return c4671.equals(c46712);
            }
            if (c46712 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Class cls = this.f32519;
        int hashCode = (cls != null ? cls.hashCode() : 0) * 31;
        Class cls2 = this.f32518;
        int hashCode2 = (hashCode + (cls2 != null ? cls2.hashCode() : 0)) * 31;
        Class cls3 = this.f32517;
        int hashCode3 = (hashCode2 + (cls3 != null ? cls3.hashCode() : 0)) * 31;
        List list = this.f32516;
        int hashCode4 = (((((((((((((((((((hashCode3 + (list != null ? list.hashCode() : 0)) * 31) + this.f32515) * 31) + this.f32514) * 31) + this.f32513) * 31) + this.f32512) * 31) + this.f32511) * 31) + this.f32510) * 31) + this.f32509) * 31) + this.f32508) * 31) + (this.f32507 ? 1 : 0)) * 31;
        C4671 c4671 = this.f32506;
        return hashCode4 + (c4671 != null ? c4671.hashCode() : 0);
    }
}
