package p000;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Cv2 extends AbstractC11039g11 implements InterfaceC12227nJ0 {

    /* renamed from: a */
    public EnumC1955bU f2305a;

    /* renamed from: b */
    public boolean f2306b;

    /* renamed from: c */
    public Function2 f2307c;

    @Override // p000.InterfaceC12227nJ0
    /* renamed from: measure-3p2s80s */
    public final InterfaceC12420oX0 mo36419measure3p2s80s(final InterfaceC12584pX0 interfaceC12584pX0, InterfaceC11440iX0 interfaceC11440iX0, long j) {
        EnumC1955bU enumC1955bU = this.f2305a;
        EnumC1955bU enumC1955bU2 = EnumC1955bU.f21808a;
        int m33515j = enumC1955bU != enumC1955bU2 ? 0 : C7945qE.m33515j(j);
        EnumC1955bU enumC1955bU3 = this.f2305a;
        EnumC1955bU enumC1955bU4 = EnumC1955bU.f21809b;
        final AbstractC10837eo1 mo936P = interfaceC11440iX0.mo936P(AbstractC8158tE.m34611a(m33515j, (this.f2305a == enumC1955bU2 || !this.f2306b) ? C7945qE.m33513h(j) : Integer.MAX_VALUE, enumC1955bU3 == enumC1955bU4 ? C7945qE.m33514i(j) : 0, (this.f2305a == enumC1955bU4 || !this.f2306b) ? C7945qE.m33512g(j) : Integer.MAX_VALUE));
        final int m29587r = C10987fk0.m29587r(mo936P.f44409a, C7945qE.m33515j(j), C7945qE.m33513h(j));
        final int m29587r2 = C10987fk0.m29587r(mo936P.f44410b, C7945qE.m33514i(j), C7945qE.m33512g(j));
        return interfaceC12584pX0.mo3059R(m29587r, m29587r2, C13157t00.f57499a, new Function1() { // from class: Bv2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Function2 function2 = Cv2.this.f2307c;
                AbstractC10674do1.m28912o((AbstractC10674do1) obj, mo936P, ((C14125yx0) function2.invoke(new C9024Gx0(((m29587r - r1.f44409a) << 32) | ((m29587r2 - r1.f44410b) & 4294967295L)), interfaceC12584pX0.getLayoutDirection())).f61522a);
                return Ti2.f14964a;
            }
        });
    }
}
