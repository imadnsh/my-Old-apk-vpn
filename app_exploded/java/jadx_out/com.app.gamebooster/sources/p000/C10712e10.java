package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"Le10;", "Ll11;", "Ln10;", "animation"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: e10, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class C10712e10 extends AbstractC11854l11 {

    /* renamed from: a */
    public final C10645de2 f43752a;

    /* renamed from: b */
    public final Vd2 f43753b;

    /* renamed from: c */
    public final Vd2 f43754c;

    /* renamed from: d */
    public final Vd2 f43755d;

    /* renamed from: e */
    public final C12342o10 f43756e;

    /* renamed from: f */
    public final P30 f43757f;

    /* renamed from: g */
    public final InterfaceC13254te0 f43758g;

    /* renamed from: h */
    public final C10875f10 f43759h;

    public C10712e10(C10645de2 c10645de2, Vd2 vd2, Vd2 vd22, Vd2 vd23, C12342o10 c12342o10, P30 p30, InterfaceC13254te0 interfaceC13254te0, C10875f10 c10875f10) {
        this.f43752a = c10645de2;
        this.f43753b = vd2;
        this.f43754c = vd22;
        this.f43755d = vd23;
        this.f43756e = c12342o10;
        this.f43757f = p30;
        this.f43758g = interfaceC13254te0;
        this.f43759h = c10875f10;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        return new C12179n10(this.f43752a, this.f43753b, this.f43754c, this.f43755d, this.f43756e, this.f43757f, this.f43758g, this.f43759h);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C10712e10)) {
            return false;
        }
        C10712e10 c10712e10 = (C10712e10) obj;
        return AbstractC10379bz0.m10859k(c10712e10.f43752a, this.f43752a) && AbstractC10379bz0.m10859k(c10712e10.f43753b, this.f43753b) && AbstractC10379bz0.m10859k(c10712e10.f43754c, this.f43754c) && AbstractC10379bz0.m10859k(c10712e10.f43755d, this.f43755d) && AbstractC10379bz0.m10859k(c10712e10.f43756e, this.f43756e) && AbstractC10379bz0.m10859k(c10712e10.f43757f, this.f43757f) && c10712e10.f43758g == this.f43758g && AbstractC10379bz0.m10859k(c10712e10.f43759h, this.f43759h);
    }

    public final int hashCode() {
        int hashCode = this.f43752a.hashCode() * 31;
        Vd2 vd2 = this.f43753b;
        int hashCode2 = (hashCode + (vd2 != null ? vd2.hashCode() : 0)) * 31;
        Vd2 vd22 = this.f43754c;
        int hashCode3 = (hashCode2 + (vd22 != null ? vd22.hashCode() : 0)) * 31;
        Vd2 vd23 = this.f43755d;
        return this.f43759h.hashCode() + ((this.f43758g.hashCode() + ((this.f43757f.f11322a.hashCode() + ((this.f43756e.f53705a.hashCode() + ((hashCode3 + (vd23 != null ? vd23.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "enterExitTransition";
        C7826oi c7826oi = c10537cx0.f42951c;
        c7826oi.m33063c(this.f43752a, "transition");
        c7826oi.m33063c(this.f43753b, "sizeAnimation");
        c7826oi.m33063c(this.f43754c, "offsetAnimation");
        c7826oi.m33063c(this.f43755d, "slideAnimation");
        c7826oi.m33063c(this.f43756e, "enter");
        c7826oi.m33063c(this.f43757f, "exit");
        c7826oi.m33063c(this.f43759h, "graphicsLayerBlock");
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        C12179n10 c12179n10 = (C12179n10) abstractC11039g11;
        c12179n10.f52863b = this.f43752a;
        c12179n10.f52864c = this.f43753b;
        c12179n10.f52865d = this.f43754c;
        c12179n10.f52866e = this.f43755d;
        c12179n10.f52867f = this.f43756e;
        c12179n10.f52868g = this.f43757f;
        c12179n10.f52869h = this.f43758g;
        c12179n10.f52870i = this.f43759h;
    }
}
