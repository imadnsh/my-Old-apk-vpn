package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00030\u0002¨\u0006\u0004"}, m32050d2 = {"Lmc;", "S", "Ll11;", "Lpc;", "animation"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: mc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class C7686mc<S> extends AbstractC11854l11 {

    /* renamed from: a */
    public final Vd2 f52602a;

    /* renamed from: b */
    public final V31 f52603b;

    /* renamed from: c */
    public final C7969qc f52604c;

    public C7686mc(Vd2 vd2, V31 v31, C7969qc c7969qc) {
        this.f52602a = vd2;
        this.f52603b = v31;
        this.f52604c = c7969qc;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        C7901pc c7901pc = new C7901pc(1);
        c7901pc.f54932b = this.f52602a;
        c7901pc.f54933c = this.f52603b;
        c7901pc.f54934d = this.f52604c;
        c7901pc.f54935e = AbstractC6575fc.f45069a;
        return c7901pc;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7686mc)) {
            return false;
        }
        C7686mc c7686mc = (C7686mc) obj;
        return AbstractC10379bz0.m10859k(c7686mc.f52602a, this.f52602a) && c7686mc.f52603b.equals(this.f52603b);
    }

    public final int hashCode() {
        int hashCode = this.f52604c.hashCode() * 31;
        Vd2 vd2 = this.f52602a;
        return this.f52603b.hashCode() + ((hashCode + (vd2 != null ? vd2.hashCode() : 0)) * 31);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "sizeTransform";
        C7826oi c7826oi = c10537cx0.f42951c;
        c7826oi.m33063c(this.f52602a, "sizeAnimation");
        c7826oi.m33063c(this.f52603b, "sizeTransform");
        c7826oi.m33063c(this.f52604c, "scope");
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        C7901pc c7901pc = (C7901pc) abstractC11039g11;
        c7901pc.f54932b = this.f52602a;
        c7901pc.f54933c = this.f52603b;
        c7901pc.f54934d = this.f52604c;
    }
}
