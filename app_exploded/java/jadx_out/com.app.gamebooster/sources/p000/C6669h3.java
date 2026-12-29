package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: h3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6669h3 extends EI0 implements InterfaceC9040He0 {

    /* renamed from: j */
    public static final C6669h3 f45998j;

    /* renamed from: k */
    public static final C6669h3 f45999k;

    /* renamed from: l */
    public static final C6669h3 f46000l;

    /* renamed from: m */
    public static final C6669h3 f46001m;

    /* renamed from: n */
    public static final C6669h3 f46002n;

    /* renamed from: i */
    public final /* synthetic */ int f46003i;

    static {
        int i = 3;
        f45998j = new C6669h3(i, 0);
        f45999k = new C6669h3(i, 1);
        f46000l = new C6669h3(i, 2);
        f46001m = new C6669h3(i, 3);
        f46002n = new C6669h3(i, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6669h3(int i, int i2) {
        super(i);
        this.f46003i = i2;
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f46003i) {
            case 0:
                InterfaceC12584pX0 interfaceC12584pX0 = (InterfaceC12584pX0) obj;
                long j = ((C7945qE) obj3).f55405a;
                int mo1649G = interfaceC12584pX0.mo1649G(AbstractC7445j3.f49725a);
                int i = mo1649G * 2;
                AbstractC10837eo1 mo936P = ((InterfaceC11440iX0) obj2).mo936P(AbstractC8158tE.m34619i(i, 0, j));
                return interfaceC12584pX0.mo3059R(mo936P.f44409a - i, mo936P.f44410b, C13157t00.f57499a, new C6603g3(mo936P, mo1649G, 0));
            case 1:
                InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj2;
                if ((((Number) obj3).intValue() & 17) == 16) {
                    C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                    if (c6548fC.m29314A()) {
                        c6548fC.m29330R();
                        return Ti2.f14964a;
                    }
                }
                V82.m7584b(AbstractC0677K8.m4019N(interfaceC1537XB, 2131951995), null, 0L, 0L, null, 0L, null, null, 0L, 0, false, 0, 0, null, interfaceC1537XB, 0, 0, 131070);
                return Ti2.f14964a;
            case 2:
                InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj2;
                if ((((Number) obj3).intValue() & 17) == 16) {
                    C6548fC c6548fC2 = (C6548fC) interfaceC1537XB2;
                    if (c6548fC2.m29314A()) {
                        c6548fC2.m29330R();
                        return Ti2.f14964a;
                    }
                }
                V82.m7584b(AbstractC0677K8.m4019N(interfaceC1537XB2, 2131952006), null, 0L, 0L, null, 0L, null, null, 0L, 0, false, 0, 0, null, interfaceC1537XB2, 0, 0, 131070);
                return Ti2.f14964a;
            case 3:
                InterfaceC12584pX0 interfaceC12584pX02 = (InterfaceC12584pX0) obj;
                long j2 = ((C7945qE) obj3).f55405a;
                int mo1649G2 = interfaceC12584pX02.mo1649G(AbstractC9393Ns1.f10498a);
                int i2 = mo1649G2 * 2;
                AbstractC10837eo1 mo936P2 = ((InterfaceC11440iX0) obj2).mo936P(AbstractC8158tE.m34619i(0, i2, j2));
                return interfaceC12584pX02.mo3059R(mo936P2.f44409a, mo936P2.f44410b - i2, C13157t00.f57499a, new C6603g3(mo936P2, mo1649G2, 1));
            default:
                Xd2 xd2 = (Xd2) obj;
                ((Number) obj3).intValue();
                C6548fC c6548fC3 = (C6548fC) ((InterfaceC1537XB) obj2);
                c6548fC3.m29337Y(-1154662212);
                EnumC9346Mw0 enumC9346Mw0 = EnumC9346Mw0.f9752a;
                EnumC9346Mw0 enumC9346Mw02 = EnumC9346Mw0.f9753b;
                Object m4002A0 = xd2.m8231b(enumC9346Mw0, enumC9346Mw02) ? AbstractC0677K8.m4002A0(67, 0, AbstractC1037PY.f11648b, 2) : (xd2.m8231b(enumC9346Mw02, enumC9346Mw0) || xd2.m8231b(EnumC9346Mw0.f9754c, enumC9346Mw02)) ? new C11952lf2(83, 67, AbstractC1037PY.f11648b) : AbstractC0677K8.m4049x0(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 7, null);
                c6548fC3.m29367p(false);
                return m4002A0;
        }
    }
}
