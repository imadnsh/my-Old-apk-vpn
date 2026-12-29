package com.facebook.yoga;

import com.google.android.gms.ads.AdError;
import p000.AbstractC0804Lz;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class YogaValue {

    /* renamed from: c */
    public static final YogaValue f26900c = new YogaValue(Float.NaN, 1);

    /* renamed from: d */
    public static final YogaValue f26901d = new YogaValue(Float.NaN, 4);

    /* renamed from: a */
    public final float f26902a;

    /* renamed from: b */
    public final int f26903b;

    public YogaValue(float f, int i) {
        this.f26902a = f;
        this.f26903b = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof YogaValue)) {
            return false;
        }
        YogaValue yogaValue = (YogaValue) obj;
        int i = yogaValue.f26903b;
        int i2 = this.f26903b;
        if (i2 == i) {
            return i2 == 1 || i2 == 4 || Float.compare(this.f26902a, yogaValue.f26902a) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC0804Lz.m4582A(this.f26903b) + Float.floatToIntBits(this.f26902a);
    }

    public final String toString() {
        int m4582A = AbstractC0804Lz.m4582A(this.f26903b);
        if (m4582A == 0) {
            return AdError.UNDEFINED_DOMAIN;
        }
        float f = this.f26902a;
        if (m4582A == 1) {
            return Float.toString(f);
        }
        if (m4582A != 2) {
            if (m4582A == 3) {
                return "auto";
            }
            throw new IllegalStateException();
        }
        return f + "%";
    }
}
