package androidx.compose.material3;

import p000.AbstractC10379bz0;
import p000.AbstractC11576jJ1;
import p000.AbstractC11739kJ1;
import p000.AbstractC12602pe0;
import p000.C0300Ea;
import p000.C10761eJ1;
import p000.C11952lf2;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.InterfaceC9672Sx0;
import p000.Ti2;

/* renamed from: androidx.compose.material3.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C1787b extends EI0 implements InterfaceC13254te0 {

    /* renamed from: i */
    public final /* synthetic */ int f20614i;

    /* renamed from: j */
    public final /* synthetic */ DelegatingThemeAwareRippleNode f20615j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1787b(DelegatingThemeAwareRippleNode delegatingThemeAwareRippleNode, int i) {
        super(0);
        this.f20614i = i;
        this.f20615j = delegatingThemeAwareRippleNode;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        int i = this.f20614i;
        DelegatingThemeAwareRippleNode delegatingThemeAwareRippleNode = this.f20615j;
        switch (i) {
            case 0:
                return AbstractC12602pe0.f54948e;
            default:
                if (((C10761eJ1) AbstractC10379bz0.m10819B(delegatingThemeAwareRippleNode, AbstractC11576jJ1.f49923b)) == null) {
                    C0300Ea c0300Ea = delegatingThemeAwareRippleNode.f20612f;
                    if (c0300Ea != null) {
                        delegatingThemeAwareRippleNode.m4338s0(c0300Ea);
                    }
                } else if (delegatingThemeAwareRippleNode.f20612f == null) {
                    C1786a c1786a = new C1786a(delegatingThemeAwareRippleNode);
                    C1787b c1787b = new C1787b(delegatingThemeAwareRippleNode, 0);
                    InterfaceC9672Sx0 interfaceC9672Sx0 = delegatingThemeAwareRippleNode.f20609c;
                    boolean z = delegatingThemeAwareRippleNode.f20610d;
                    float f = delegatingThemeAwareRippleNode.f20611e;
                    C11952lf2 c11952lf2 = AbstractC11739kJ1.f50757a;
                    C0300Ea c0300Ea2 = new C0300Ea(interfaceC9672Sx0, z, f, c1786a, c1787b);
                    delegatingThemeAwareRippleNode.m4337r0(c0300Ea2);
                    delegatingThemeAwareRippleNode.f20612f = c0300Ea2;
                }
                return Ti2.f14964a;
        }
    }
}
