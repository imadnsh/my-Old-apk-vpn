package p000;

import java.util.Map;

/* renamed from: kJ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C7526kJ implements InterfaceC9040He0 {

    /* renamed from: a */
    public final /* synthetic */ int f50747a;

    /* renamed from: b */
    public final /* synthetic */ C8668Ah0 f50748b;

    public /* synthetic */ C7526kJ(C8668Ah0 c8668Ah0, int i) {
        this.f50747a = i;
        this.f50748b = c8668Ah0;
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        C1998cA c1998cA = (C1998cA) obj;
        switch (this.f50747a) {
            case 0:
                InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj2;
                ((Integer) obj3).getClass();
                AbstractC10379bz0.m10865q(c1998cA, "$this$Column");
                AbstractC0492HP.m3122d(new C0171Ca(2131231154), AbstractC13032sC2.m34167U(44), 0, null, interfaceC1537XB, 48, 24);
                AbstractC10379bz0.m10850d(AbstractC13032sC2.m34167U(12), interfaceC1537XB, 0);
                String str = (String) this.f50748b.f452a.get("dailyGGLocked");
                if (str == null) {
                    str = "Optimize any game or app during 5 minutes to unlock.";
                }
                AbstractC8978Ga2.m2692e(str, null, Hs2.m3330c(AbstractC8016rJ.f56051b, 3), 0, interfaceC1537XB, 0, 10);
                break;
            case 1:
                InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj2;
                ((Integer) obj3).getClass();
                AbstractC10379bz0.m10865q(c1998cA, "$this$Column");
                AbstractC0492HP.m3119a(AbstractC10369bv2.m10794p(H02.m2936h(AbstractC13032sC2.m34167U(64), new C0171Ca(2131231381)), 32), C7785o7.f53756f, AbstractC10369bv2.f22151b, interfaceC1537XB2, 384, 0);
                AbstractC10379bz0.m10850d(AbstractC13032sC2.m34167U(14), interfaceC1537XB2, 0);
                String str2 = (String) this.f50748b.f452a.get("gamesEmpty");
                if (str2 == null) {
                    str2 = "Optimize a game with app to appear here!";
                }
                AbstractC8978Ga2.m2692e(str2, null, Hs2.m3330c(LD1.f8525b, 3), 0, interfaceC1537XB2, 0, 10);
                break;
            default:
                InterfaceC1537XB interfaceC1537XB3 = (InterfaceC1537XB) obj2;
                ((Integer) obj3).getClass();
                AbstractC10379bz0.m10865q(c1998cA, "$this$Column");
                AbstractC0492HP.m3119a(AbstractC13032sC2.m34167U(64), C7785o7.f53756f, Uv2.f15870b, interfaceC1537XB3, 384, 0);
                AbstractC10379bz0.m10850d(AbstractC13032sC2.m34167U(10), interfaceC1537XB3, 0);
                Map map = this.f50748b.f452a;
                String str3 = (String) map.get("unavailable");
                if (str3 == null) {
                    str3 = "Widget unavailable";
                }
                AbstractC8978Ga2.m2692e(str3, null, new E92(new C13344u80(AbstractC11370i30.f46824g), new M92(AbstractC14007yB2.m36001E(14)), new C12267nc0(700), new I62(3), 104), 0, interfaceC1537XB3, 0, 10);
                AbstractC10379bz0.m10850d(AbstractC13032sC2.m34167U(4), interfaceC1537XB3, 0);
                String str4 = (String) map.get("unavailableSubtitle");
                if (str4 == null) {
                    str4 = "Keep playing directly in the app";
                }
                AbstractC8978Ga2.m2692e(str4, null, Hs2.m3330c(new C13344u80(AbstractC11370i30.f46822e), 3), 0, interfaceC1537XB3, 0, 10);
                break;
        }
        return Ti2.f14964a;
    }
}
