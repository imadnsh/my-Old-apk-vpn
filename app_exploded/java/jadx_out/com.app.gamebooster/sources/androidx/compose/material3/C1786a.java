package androidx.compose.material3;

import p000.AbstractC0544IE;
import p000.AbstractC10379bz0;
import p000.AbstractC11576jJ1;
import p000.C10761eJ1;
import p000.C8604zz;
import p000.InterfaceC0528Hz;

/* renamed from: androidx.compose.material3.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C1786a implements InterfaceC0528Hz {

    /* renamed from: a */
    public final /* synthetic */ DelegatingThemeAwareRippleNode f20613a;

    public C1786a(DelegatingThemeAwareRippleNode delegatingThemeAwareRippleNode) {
        this.f20613a = delegatingThemeAwareRippleNode;
    }

    @Override // p000.InterfaceC0528Hz
    /* renamed from: a */
    public final long mo3392a() {
        InterfaceC0528Hz interfaceC0528Hz;
        DelegatingThemeAwareRippleNode delegatingThemeAwareRippleNode = this.f20613a;
        interfaceC0528Hz = delegatingThemeAwareRippleNode.color;
        long mo3392a = interfaceC0528Hz.mo3392a();
        if (mo3392a != 16) {
            return mo3392a;
        }
        C10761eJ1 c10761eJ1 = (C10761eJ1) AbstractC10379bz0.m10819B(delegatingThemeAwareRippleNode, AbstractC11576jJ1.f49923b);
        if (c10761eJ1 != null) {
            long j = c10761eJ1.f44014a;
            if (j != 16) {
                return j;
            }
        }
        return ((C8604zz) AbstractC10379bz0.m10819B(delegatingThemeAwareRippleNode, AbstractC0544IE.f6244a)).f62156a;
    }
}
