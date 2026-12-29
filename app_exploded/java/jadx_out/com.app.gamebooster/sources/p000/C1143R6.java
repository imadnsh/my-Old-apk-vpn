package p000;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.jvm.functions.Function2;

/* renamed from: R6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1143R6 extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ int f12894i;

    /* renamed from: j */
    public final /* synthetic */ Function2 f12895j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1143R6(Function2 function2, int i) {
        super(2);
        this.f12894i = i;
        this.f12895j = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f12894i) {
            case 0:
                InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                    if (c6548fC.m29314A()) {
                        c6548fC.m29330R();
                        break;
                    }
                }
                InterfaceC11202h11 then = H02.m2908G(C10713e11.f43760a, AbstractC6411d7.f43097f).then(new C9808Vk0(C14046yV0.f61203n));
                InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, C14046yV0.f61191b);
                int m33931y = AbstractC12937rh0.m33931y(interfaceC1537XB);
                C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
                InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
                InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(interfaceC1537XB, then);
                InterfaceC1340UB.f15274S8.getClass();
                C1081QC c1081qc = C1276TB.f14533b;
                c6548fC2.m29344c0();
                if (c6548fC2.f44762S) {
                    c6548fC2.m29359k(c1081qc);
                } else {
                    c6548fC2.m29364m0();
                }
                C90.m1074Z(interfaceC1537XB, m10735d, C1276TB.f14537f);
                C90.m1074Z(interfaceC1537XB, m29361l, C1276TB.f14536e);
                C0039Ab c0039Ab = C1276TB.f14538g;
                if (c6548fC2.f44762S || !AbstractC10379bz0.m10859k(c6548fC2.m29325L(), Integer.valueOf(m33931y))) {
                    AbstractC0804Lz.m4602s(m33931y, c6548fC2, m33931y, c0039Ab);
                }
                C90.m1074Z(interfaceC1537XB, m34941E, C1276TB.f14535d);
                this.f12895j.invoke(interfaceC1537XB, 0);
                c6548fC2.m29367p(true);
                break;
            case 1:
                InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    C6548fC c6548fC3 = (C6548fC) interfaceC1537XB2;
                    if (c6548fC3.m29314A()) {
                        c6548fC3.m29330R();
                        break;
                    }
                }
                if (1.0f <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    AbstractC12819qw0.m33730a("invalid weight; must be greater than zero");
                }
                InterfaceC11202h11 then2 = H02.m2908G(new C10762eK0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, false), AbstractC6411d7.f43098g).then(new C9808Vk0(C14046yV0.f61203n));
                InterfaceC12255nX0 m10735d2 = AbstractC1977bq.m10735d(false, C14046yV0.f61191b);
                int m33931y2 = AbstractC12937rh0.m33931y(interfaceC1537XB2);
                C6548fC c6548fC4 = (C6548fC) interfaceC1537XB2;
                InterfaceC13119sn1 m29361l2 = c6548fC4.m29361l();
                InterfaceC11202h11 m34941E2 = AbstractC13426uh0.m34941E(interfaceC1537XB2, then2);
                InterfaceC1340UB.f15274S8.getClass();
                C1081QC c1081qc2 = C1276TB.f14533b;
                c6548fC4.m29344c0();
                if (c6548fC4.f44762S) {
                    c6548fC4.m29359k(c1081qc2);
                } else {
                    c6548fC4.m29364m0();
                }
                C90.m1074Z(interfaceC1537XB2, m10735d2, C1276TB.f14537f);
                C90.m1074Z(interfaceC1537XB2, m29361l2, C1276TB.f14536e);
                C0039Ab c0039Ab2 = C1276TB.f14538g;
                if (c6548fC4.f44762S || !AbstractC10379bz0.m10859k(c6548fC4.m29325L(), Integer.valueOf(m33931y2))) {
                    AbstractC0804Lz.m4602s(m33931y2, c6548fC4, m33931y2, c0039Ab2);
                }
                C90.m1074Z(interfaceC1537XB2, m34941E2, C1276TB.f14535d);
                this.f12895j.invoke(interfaceC1537XB2, 0);
                c6548fC4.m29367p(true);
                break;
            case 2:
                InterfaceC1537XB interfaceC1537XB3 = (InterfaceC1537XB) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    C6548fC c6548fC5 = (C6548fC) interfaceC1537XB3;
                    if (c6548fC5.m29314A()) {
                        c6548fC5.m29330R();
                        break;
                    }
                }
                if (1.0f <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    AbstractC12819qw0.m33730a("invalid weight; must be greater than zero");
                }
                C10762eK0 c10762eK0 = new C10762eK0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                InterfaceC12255nX0 m10735d3 = AbstractC1977bq.m10735d(false, C14046yV0.f61191b);
                int m33931y3 = AbstractC12937rh0.m33931y(interfaceC1537XB3);
                C6548fC c6548fC6 = (C6548fC) interfaceC1537XB3;
                InterfaceC13119sn1 m29361l3 = c6548fC6.m29361l();
                InterfaceC11202h11 m34941E3 = AbstractC13426uh0.m34941E(interfaceC1537XB3, c10762eK0);
                InterfaceC1340UB.f15274S8.getClass();
                C1081QC c1081qc3 = C1276TB.f14533b;
                c6548fC6.m29344c0();
                if (c6548fC6.f44762S) {
                    c6548fC6.m29359k(c1081qc3);
                } else {
                    c6548fC6.m29364m0();
                }
                C90.m1074Z(interfaceC1537XB3, m10735d3, C1276TB.f14537f);
                C90.m1074Z(interfaceC1537XB3, m29361l3, C1276TB.f14536e);
                C0039Ab c0039Ab3 = C1276TB.f14538g;
                if (c6548fC6.f44762S || !AbstractC10379bz0.m10859k(c6548fC6.m29325L(), Integer.valueOf(m33931y3))) {
                    AbstractC0804Lz.m4602s(m33931y3, c6548fC6, m33931y3, c0039Ab3);
                }
                C90.m1074Z(interfaceC1537XB3, m34941E3, C1276TB.f14535d);
                this.f12895j.invoke(interfaceC1537XB3, 0);
                c6548fC6.m29367p(true);
                break;
            default:
                InterfaceC1537XB interfaceC1537XB4 = (InterfaceC1537XB) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    C6548fC c6548fC7 = (C6548fC) interfaceC1537XB4;
                    if (c6548fC7.m29314A()) {
                        c6548fC7.m29330R();
                        break;
                    }
                }
                InterfaceC12255nX0 m10735d4 = AbstractC1977bq.m10735d(false, C14046yV0.f61197h);
                int m33931y4 = AbstractC12937rh0.m33931y(interfaceC1537XB4);
                C6548fC c6548fC8 = (C6548fC) interfaceC1537XB4;
                InterfaceC13119sn1 m29361l4 = c6548fC8.m29361l();
                InterfaceC11202h11 m34941E4 = AbstractC13426uh0.m34941E(interfaceC1537XB4, C10713e11.f43760a);
                InterfaceC1340UB.f15274S8.getClass();
                C1081QC c1081qc4 = C1276TB.f14533b;
                c6548fC8.m29344c0();
                if (c6548fC8.f44762S) {
                    c6548fC8.m29359k(c1081qc4);
                } else {
                    c6548fC8.m29364m0();
                }
                C90.m1074Z(interfaceC1537XB4, m10735d4, C1276TB.f14537f);
                C90.m1074Z(interfaceC1537XB4, m29361l4, C1276TB.f14536e);
                C0039Ab c0039Ab4 = C1276TB.f14538g;
                if (c6548fC8.f44762S || !AbstractC10379bz0.m10859k(c6548fC8.m29325L(), Integer.valueOf(m33931y4))) {
                    AbstractC0804Lz.m4602s(m33931y4, c6548fC8, m33931y4, c0039Ab4);
                }
                C90.m1074Z(interfaceC1537XB4, m34941E4, C1276TB.f14535d);
                this.f12895j.invoke(interfaceC1537XB4, 0);
                c6548fC8.m29367p(true);
                break;
        }
        return Ti2.f14964a;
    }
}
