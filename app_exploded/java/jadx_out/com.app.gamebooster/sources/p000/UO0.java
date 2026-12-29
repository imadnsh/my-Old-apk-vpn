package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.List;
import java.util.NoSuchElementException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class UO0 implements InterfaceC12255nX0 {

    /* renamed from: a */
    public final /* synthetic */ int f15385a;

    /* renamed from: b */
    public final Object f15386b;

    public /* synthetic */ UO0(Object obj, int i) {
        this.f15385a = i;
        this.f15386b = obj;
    }

    @Override // p000.InterfaceC12255nX0
    /* renamed from: measure-3p2s80s */
    public final InterfaceC12420oX0 mo36418measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, List list, long j) {
        switch (this.f15385a) {
            case 0:
                return interfaceC12584pX0.mo3059R(C7945qE.m33513h(j), C7945qE.m33512g(j), C13157t00.f57499a, new C1201S(19, list, this));
            default:
                C10297bW1 c10297bW1 = (C10297bW1) this.f15386b;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    InterfaceC11440iX0 interfaceC11440iX0 = (InterfaceC11440iX0) list.get(i);
                    if (AbstractC0492HP.m3140x(interfaceC11440iX0) == QV1.f12504a) {
                        AbstractC10837eo1 mo936P = interfaceC11440iX0.mo936P(j);
                        int size2 = list.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            InterfaceC11440iX0 interfaceC11440iX02 = (InterfaceC11440iX0) list.get(i2);
                            if (AbstractC0492HP.m3140x(interfaceC11440iX02) == QV1.f12505b) {
                                AbstractC10837eo1 mo936P2 = interfaceC11440iX02.mo936P(C7945qE.m33506a(AbstractC8158tE.m34620j(-mo936P.f44409a, 0, 2, j), 0, 0, 0, 0, 11));
                                int i3 = mo936P.f44409a + mo936P2.f44409a;
                                int max = Math.max(mo936P2.f44410b, mo936P.f44410b);
                                c10297bW1.f21842h.m4182i(mo936P2.f44410b);
                                c10297bW1.f21840f.m4511i(i3);
                                int i4 = mo936P.f44409a / 2;
                                float f = mo936P2.f44409a;
                                C1986bz c1986bz = c10297bW1.f21836b;
                                float f2 = c1986bz.f22177a;
                                float f3 = c1986bz.f22178b;
                                float m29585q = C10987fk0.m29585q(c10297bW1.f21837c.m4181h(), f2, f3);
                                float f4 = f3 - f2;
                                return interfaceC12584pX0.mo3059R(i3, max, C13157t00.f57499a, new UV1(mo936P2, i4, (max - mo936P2.f44410b) / 2, mo936P, C10987fk0.m29576l0(C10987fk0.m29585q(f4 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 0.0f : (m29585q - f2) / f4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f) * f), (max - mo936P.f44410b) / 2));
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
    }
}
