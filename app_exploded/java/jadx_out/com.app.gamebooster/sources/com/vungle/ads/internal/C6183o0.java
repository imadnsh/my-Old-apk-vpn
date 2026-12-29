package com.vungle.ads.internal;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import p000.AbstractC8323vk;

/* renamed from: com.vungle.ads.internal.o0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6183o0 {

    /* renamed from: a */
    public final int f42342a;

    /* renamed from: b */
    public final int f42343b;

    public C6183o0(int i, int i2) {
        this.f42342a = i;
        this.f42343b = i2;
    }

    /* renamed from: a */
    public final int m28163a() {
        return this.f42342a;
    }

    /* renamed from: b */
    public final int m28164b() {
        return this.f42343b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6183o0)) {
            return false;
        }
        C6183o0 c6183o0 = (C6183o0) obj;
        return this.f42342a == c6183o0.f42342a && this.f42343b == c6183o0.f42343b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f42343b) + (Integer.hashCode(this.f42342a) * 31);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("Coordinate(x=");
        m17298a.append(this.f42342a);
        m17298a.append(", y=");
        return AbstractC8323vk.m35204o(m17298a, this.f42343b, ')');
    }
}
