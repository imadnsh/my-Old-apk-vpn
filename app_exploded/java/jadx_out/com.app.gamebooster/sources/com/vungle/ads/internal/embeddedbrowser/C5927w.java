package com.vungle.ads.internal.embeddedbrowser;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.vungle.ads.internal.bidding.AbstractC5857c;
import p000.AbstractC10379bz0;
import p000.C10428cG1;

/* renamed from: com.vungle.ads.internal.embeddedbrowser.w */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5927w {

    /* renamed from: a */
    public final C10428cG1 f41777a;

    /* renamed from: b */
    public final String f41778b;

    public C5927w(C10428cG1 c10428cG1, String str) {
        this.f41777a = c10428cG1;
        this.f41778b = str;
    }

    /* renamed from: a */
    public final String m27763a() {
        return this.f41778b;
    }

    /* renamed from: b */
    public final C10428cG1 m27764b() {
        return this.f41777a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5927w)) {
            return false;
        }
        C5927w c5927w = (C5927w) obj;
        return AbstractC10379bz0.m10859k(this.f41777a, c5927w.f41777a) && AbstractC10379bz0.m10859k(this.f41778b, c5927w.f41778b);
    }

    public final int hashCode() {
        C10428cG1 c10428cG1 = this.f41777a;
        int hashCode = (c10428cG1 == null ? 0 : c10428cG1.hashCode()) * 31;
        String str = this.f41778b;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("CompiledPattern(regex=");
        m17298a.append(this.f41777a);
        m17298a.append(", invalidReason=");
        return AbstractC5857c.m27631a(m17298a, this.f41778b, ')');
    }
}
