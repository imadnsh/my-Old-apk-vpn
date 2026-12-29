package com.adjust.sdk.sig;

import java.io.Serializable;

/* renamed from: com.adjust.sdk.sig.a2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C2367a2 implements Serializable {

    /* renamed from: a */
    public final Object f22956a;

    /* renamed from: b */
    public final Integer f22957b;

    public C2367a2(Class cls, Integer num) {
        this.f22956a = cls;
        this.f22957b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2367a2)) {
            return false;
        }
        C2367a2 c2367a2 = (C2367a2) obj;
        return AbstractC2396g1.m11406a(this.f22956a, c2367a2.f22956a) && this.f22957b.equals(c2367a2.f22957b);
    }

    public final int hashCode() {
        Object obj = this.f22956a;
        return this.f22957b.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "(" + this.f22956a + ", " + this.f22957b + ')';
    }
}
