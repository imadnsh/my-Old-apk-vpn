package com.vungle.ads.internal.embeddedbrowser;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.embeddedbrowser.a0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C5896a0 extends AbstractC5902d0 {

    /* renamed from: a */
    public final C5928x f41718a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5896a0(C5928x c5928x) {
        super(0);
        AbstractC10379bz0.m10865q(c5928x, "policy");
        this.f41718a = c5928x;
    }

    /* renamed from: a */
    public final C5928x m27706a() {
        return this.f41718a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5896a0) && AbstractC10379bz0.m10859k(this.f41718a, ((C5896a0) obj).f41718a);
    }

    public final int hashCode() {
        return this.f41718a.hashCode();
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("Enabled(policy=");
        m17298a.append(this.f41718a);
        m17298a.append(')');
        return m17298a.toString();
    }
}
