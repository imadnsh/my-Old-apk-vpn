package p000;

import java.util.List;

/* renamed from: Rb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1174Rb implements InterfaceC1429Vb {

    /* renamed from: a */
    public final C0974Ob f13223a;

    /* renamed from: b */
    public final C0974Ob f13224b;

    public C1174Rb(C0974Ob c0974Ob, C0974Ob c0974Ob2) {
        this.f13223a = c0974Ob;
        this.f13224b = c0974Ob2;
    }

    @Override // p000.InterfaceC1429Vb
    /* renamed from: l0 */
    public final AbstractC8458xm mo5012l0() {
        return new EY1(this.f13223a.mo5012l0(), this.f13224b.mo5012l0());
    }

    @Override // p000.InterfaceC1429Vb
    /* renamed from: o0 */
    public final List mo11o0() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // p000.InterfaceC1429Vb
    /* renamed from: r0 */
    public final boolean mo12r0() {
        return this.f13223a.mo12r0() && this.f13224b.mo12r0();
    }
}
