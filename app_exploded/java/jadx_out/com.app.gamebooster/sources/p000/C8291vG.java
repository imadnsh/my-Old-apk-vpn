package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"LvG;", "Ll11;", "LzG;", "foundation"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: vG */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* data */ class C8291vG extends AbstractC11854l11 {

    /* renamed from: a */
    public final Md2 f58937a;

    /* renamed from: b */
    public final B82 f58938b;

    /* renamed from: c */
    public final C10768eN0 f58939c;

    /* renamed from: d */
    public final boolean f58940d;

    /* renamed from: e */
    public final boolean f58941e;

    /* renamed from: f */
    public final InterfaceC13578vd1 f58942f;

    /* renamed from: g */
    public final C12694q82 f58943g;

    /* renamed from: h */
    public final C10038Zr0 f58944h;

    /* renamed from: i */
    public final C10002Za0 f58945i;

    public C8291vG(Md2 md2, B82 b82, C10768eN0 c10768eN0, boolean z, boolean z2, InterfaceC13578vd1 interfaceC13578vd1, C12694q82 c12694q82, C10038Zr0 c10038Zr0, C10002Za0 c10002Za0) {
        this.f58937a = md2;
        this.f58938b = b82;
        this.f58939c = c10768eN0;
        this.f58940d = z;
        this.f58941e = z2;
        this.f58942f = interfaceC13578vd1;
        this.f58943g = c12694q82;
        this.f58944h = c10038Zr0;
        this.f58945i = c10002Za0;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        C8558zG c8558zG = new C8558zG();
        c8558zG.f61725c = this.f58937a;
        c8558zG.f61726d = this.f58938b;
        c8558zG.f61727e = this.f58939c;
        c8558zG.f61728f = this.f58940d;
        c8558zG.f61729g = this.f58941e;
        c8558zG.f61730h = this.f58942f;
        C12694q82 c12694q82 = this.f58943g;
        c8558zG.f61731i = c12694q82;
        c8558zG.f61732j = this.f58944h;
        c8558zG.f61733k = this.f58945i;
        c12694q82.f55341g = new C8357wG(c8558zG, 4);
        return c8558zG;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8291vG)) {
            return false;
        }
        C8291vG c8291vG = (C8291vG) obj;
        return this.f58937a.equals(c8291vG.f58937a) && AbstractC10379bz0.m10859k(this.f58938b, c8291vG.f58938b) && this.f58939c.equals(c8291vG.f58939c) && this.f58940d == c8291vG.f58940d && this.f58941e == c8291vG.f58941e && AbstractC10379bz0.m10859k(this.f58942f, c8291vG.f58942f) && this.f58943g.equals(c8291vG.f58943g) && AbstractC10379bz0.m10859k(this.f58944h, c8291vG.f58944h) && AbstractC10379bz0.m10859k(this.f58945i, c8291vG.f58945i);
    }

    public final int hashCode() {
        return this.f58945i.hashCode() + ((this.f58944h.hashCode() + ((this.f58943g.hashCode() + ((this.f58942f.hashCode() + AbstractC13186t92.m34587e(AbstractC13186t92.m34587e(AbstractC13186t92.m34587e((this.f58939c.hashCode() + ((this.f58938b.hashCode() + (this.f58937a.hashCode() * 31)) * 31)) * 31, 31, false), 31, this.f58940d), 31, this.f58941e)) * 31)) * 31)) * 31);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
    }

    public final String toString() {
        return "CoreTextFieldSemanticsModifier(transformedText=" + this.f58937a + ", value=" + this.f58938b + ", state=" + this.f58939c + ", readOnly=false, enabled=" + this.f58940d + ", isPassword=" + this.f58941e + ", offsetMapping=" + this.f58942f + ", manager=" + this.f58943g + ", imeOptions=" + this.f58944h + ", focusRequester=" + this.f58945i + ')';
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        C8558zG c8558zG = (C8558zG) abstractC11039g11;
        boolean z = c8558zG.f61728f;
        boolean z2 = c8558zG.f61729g;
        C10038Zr0 c10038Zr0 = c8558zG.f61732j;
        C12694q82 c12694q82 = c8558zG.f61731i;
        c8558zG.f61725c = this.f58937a;
        B82 b82 = this.f58938b;
        c8558zG.f61726d = b82;
        c8558zG.f61727e = this.f58939c;
        boolean z3 = this.f58940d;
        c8558zG.f61728f = z3;
        c8558zG.f61730h = this.f58942f;
        C12694q82 c12694q822 = this.f58943g;
        c8558zG.f61731i = c12694q822;
        C10038Zr0 c10038Zr02 = this.f58944h;
        c8558zG.f61732j = c10038Zr02;
        c8558zG.f61733k = this.f58945i;
        if (z3 != z || z3 != z || !AbstractC10379bz0.m10859k(c10038Zr02, c10038Zr0) || this.f58941e != z2 || !C13512v92.m35088c(b82.f883b)) {
            IK1.m3494s0(c8558zG).m9467H();
        }
        if (c12694q822.equals(c12694q82)) {
            return;
        }
        c12694q822.f55341g = new C8357wG(c8558zG, 0);
    }
}
