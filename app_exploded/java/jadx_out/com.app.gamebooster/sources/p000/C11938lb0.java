package p000;

import android.view.View;

/* renamed from: lb0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11938lb0 extends AbstractC11039g11 implements InterfaceC9948Ya0 {
    @Override // p000.InterfaceC9948Ya0
    /* renamed from: o */
    public final void mo4448o(InterfaceC9840Wa0 interfaceC9840Wa0) {
        View m33915i = AbstractC12937rh0.m33915i(this);
        interfaceC9840Wa0.mo7967b(getNode().isAttached() && AbstractC12937rh0.m33915i(this).hasFocusable());
        View findFocus = m33915i.findFocus();
        if (findFocus != null) {
            interfaceC9840Wa0.mo7968c(AbstractC9462Pa0.m5651a(findFocus, m33915i));
        }
    }
}
