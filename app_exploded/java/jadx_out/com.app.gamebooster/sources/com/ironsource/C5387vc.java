package com.ironsource;

import com.ironsource.C3646U0;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.List;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.vc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5387vc extends C3663V {

    /* renamed from: s */
    private final String f38099s;

    /* renamed from: t */
    private final List<NetworkSettings> f38100t;

    /* renamed from: u */
    private final C5112lc f38101u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C5387vc(String str, List<? extends NetworkSettings> list, C5112lc c5112lc) {
        super(IronSource.EnumC5137a.NATIVE_AD, str, list, c5112lc.m22286d(), c5112lc.m22280b(), (int) (c5112lc.m22284c() / 1000), c5112lc.m22279a(), c5112lc.m22288f(), -1, new C3646U0(C3646U0.a.MANUAL, c5112lc.m22286d().m18676j(), c5112lc.m22286d().m18668b(), -1L), new C3575Q0(-1L), c5112lc.m22290h(), c5112lc.m22291i(), c5112lc.m22293k(), c5112lc.m22292j(), false, 32768, null);
        AbstractC10379bz0.m10865q(c5112lc, C5383v8.f38082p);
        this.f38099s = str;
        this.f38100t = list;
        this.f38101u = c5112lc;
    }

    /* renamed from: a */
    public final C5387vc m24530a(String str, List<? extends NetworkSettings> list, C5112lc c5112lc) {
        AbstractC10379bz0.m10865q(c5112lc, C5383v8.f38082p);
        return new C5387vc(str, list, c5112lc);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5387vc)) {
            return false;
        }
        C5387vc c5387vc = (C5387vc) obj;
        return AbstractC10379bz0.m10859k(this.f38099s, c5387vc.f38099s) && AbstractC10379bz0.m10859k(this.f38100t, c5387vc.f38100t) && AbstractC10379bz0.m10859k(this.f38101u, c5387vc.f38101u);
    }

    public int hashCode() {
        String str = this.f38099s;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<NetworkSettings> list = this.f38100t;
        return this.f38101u.hashCode() + ((hashCode + (list != null ? list.hashCode() : 0)) * 31);
    }

    @Override // com.ironsource.C3663V
    /* renamed from: j */
    public List<NetworkSettings> mo19887j() {
        return this.f38100t;
    }

    @Override // com.ironsource.C3663V
    /* renamed from: o */
    public String mo19892o() {
        return this.f38099s;
    }

    /* renamed from: s */
    public final String m24531s() {
        return this.f38099s;
    }

    /* renamed from: t */
    public final List<NetworkSettings> m24532t() {
        return this.f38100t;
    }

    public String toString() {
        return "NativeAdManagerData(userId=" + this.f38099s + ", providerList=" + this.f38100t + ", configs=" + this.f38101u + ")";
    }

    /* renamed from: u */
    public final C5112lc m24533u() {
        return this.f38101u;
    }

    /* renamed from: v */
    public final C5112lc m24534v() {
        return this.f38101u;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ C5387vc m24529a(C5387vc c5387vc, String str, List list, C5112lc c5112lc, int i, Object obj) {
        if ((i & 1) != 0) {
            str = c5387vc.f38099s;
        }
        if ((i & 2) != 0) {
            list = c5387vc.f38100t;
        }
        if ((i & 4) != 0) {
            c5112lc = c5387vc.f38101u;
        }
        return c5387vc.m24530a(str, list, c5112lc);
    }
}
