package p000;

import kotlin.NoWhenBranchMatchedException;

/* renamed from: vL0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13538vL0 extends AbstractC11039g11 implements InterfaceC12227nJ0, InterfaceC0620JQ {

    /* renamed from: d */
    public static final C13212tL0 f58991d = new C13212tL0();

    /* renamed from: a */
    public InterfaceC13701wL0 f58992a;

    /* renamed from: b */
    public C13893xZ1 f58993b;

    /* renamed from: c */
    public EnumC8937Fg1 f58994c;

    @Override // p000.InterfaceC12227nJ0
    /* renamed from: measure-3p2s80s */
    public final InterfaceC12420oX0 mo36419measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, InterfaceC11440iX0 interfaceC11440iX0, long j) {
        AbstractC10837eo1 mo936P = interfaceC11440iX0.mo936P(j);
        return interfaceC12584pX0.mo3059R(mo936P.f44409a, mo936P.f44410b, C13157t00.f57499a, new C8254ui(mo936P, 3));
    }

    /* renamed from: r0 */
    public final boolean m35118r0(C12886rL0 c12886rL0, int i) {
        if (i == 5 || i == 6) {
            if (this.f58994c == EnumC8937Fg1.f4455b) {
                return false;
            }
        } else if (i == 3 || i == 4) {
            if (this.f58994c == EnumC8937Fg1.f4454a) {
                return false;
            }
        } else if (i != 1 && i != 2) {
            throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction");
        }
        if (m35119s0(i)) {
            if (c12886rL0.f56079b >= this.f58992a.mo30045a() - 1) {
                return false;
            }
        } else if (c12886rL0.f56078a <= 0) {
            return false;
        }
        return true;
    }

    /* renamed from: s0 */
    public final boolean m35119s0(int i) {
        if (i == 1) {
            return false;
        }
        if (i == 2) {
            return true;
        }
        if (i == 5) {
            return false;
        }
        if (i == 6) {
            return true;
        }
        if (i == 3) {
            int ordinal = IK1.m3494s0(this).f20645A.ordinal();
            if (ordinal == 0) {
                return false;
            }
            if (ordinal == 1) {
                return true;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (i != 4) {
            throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction");
        }
        int ordinal2 = IK1.m3494s0(this).f20645A.ordinal();
        if (ordinal2 == 0) {
            return true;
        }
        if (ordinal2 == 1) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }
}
