package p000;

import java.util.ArrayList;

/* renamed from: zL0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C14188zL0 extends AbstractC11039g11 implements InterfaceC0499HW {

    /* renamed from: a */
    public BL0 f61789a;

    @Override // p000.InterfaceC0499HW
    public final void draw(InterfaceC0683KE interfaceC0683KE) {
        ArrayList arrayList = (ArrayList) this.f61789a.f994h;
        if (arrayList.size() <= 0) {
            ((C13697wJ0) interfaceC0683KE).m35344a();
        } else {
            GD0.m2537s(arrayList.get(0));
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C14188zL0) && AbstractC10379bz0.m10859k(this.f61789a, ((C14188zL0) obj).f61789a);
    }

    public final int hashCode() {
        return this.f61789a.hashCode();
    }

    @Override // p000.AbstractC11039g11
    public final void onAttach() {
        this.f61789a.getClass();
    }

    @Override // p000.AbstractC11039g11
    public final void onDetach() {
        BL0 bl0 = this.f61789a;
        bl0.m519f();
        bl0.f988b = null;
    }

    public final String toString() {
        return "DisplayingDisappearingItemsNode(animator=" + this.f61789a + ')';
    }
}
