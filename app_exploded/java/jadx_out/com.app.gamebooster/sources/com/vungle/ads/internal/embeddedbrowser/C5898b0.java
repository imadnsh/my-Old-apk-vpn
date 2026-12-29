package com.vungle.ads.internal.embeddedbrowser;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.vungle.ads.internal.bidding.AbstractC5857c;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.embeddedbrowser.b0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5898b0 extends AbstractC5902d0 {

    /* renamed from: a */
    public final String f41720a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5898b0(String str) {
        super(0);
        AbstractC10379bz0.m10865q(str, "reason");
        this.f41720a = str;
    }

    /* renamed from: a */
    public final String m27707a() {
        return this.f41720a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5898b0) && AbstractC10379bz0.m10859k(this.f41720a, ((C5898b0) obj).f41720a);
    }

    public final int hashCode() {
        return this.f41720a.hashCode();
    }

    public final String toString() {
        return AbstractC5857c.m27631a(AbstractC3251l.m17298a("Invalid(reason="), this.f41720a, ')');
    }
}
