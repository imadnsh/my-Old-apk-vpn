package com.vungle.ads.internal.model;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import p000.AbstractC10379bz0;
import p000.GD0;

/* renamed from: com.vungle.ads.internal.model.q3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6094q3 {

    /* renamed from: a */
    public final String f42160a;

    /* renamed from: b */
    public final boolean f42161b;

    /* renamed from: c */
    public final boolean f42162c;

    public C6094q3(String str, boolean z, boolean z2) {
        AbstractC10379bz0.m10865q(str, "description");
        this.f42160a = str;
        this.f42161b = z;
        this.f42162c = z2;
    }

    /* renamed from: a */
    public final boolean m28024a() {
        return this.f42161b;
    }

    /* renamed from: b */
    public final boolean m28025b() {
        return this.f42162c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6094q3)) {
            return false;
        }
        C6094q3 c6094q3 = (C6094q3) obj;
        return AbstractC10379bz0.m10859k(this.f42160a, c6094q3.f42160a) && this.f42161b == c6094q3.f42161b && this.f42162c == c6094q3.f42162c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int hashCode = this.f42160a.hashCode() * 31;
        boolean z = this.f42161b;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (hashCode + i) * 31;
        boolean z2 = this.f42162c;
        return i2 + (z2 ? 1 : z2 ? 1 : 0);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("ErrorInfo(description=");
        m17298a.append(this.f42160a);
        m17298a.append(", errorIsTerminal=");
        m17298a.append(this.f42161b);
        m17298a.append(", isRetryCode=");
        return GD0.m2532n(m17298a, this.f42162c, ')');
    }

    public /* synthetic */ C6094q3(String str, boolean z, boolean z2, int i) {
        this(str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2);
    }
}
