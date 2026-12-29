package p000;

import com.app.gamebooster.turbomodule.vpn.NativeVpnModule;
import com.unity3d.services.core.network.domain.CleanupDirectory;
import java.io.File;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;

/* renamed from: Eg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C0307Eg implements Function2 {

    /* renamed from: a */
    public final /* synthetic */ int f3559a;

    public /* synthetic */ C0307Eg(int i) {
        this.f3559a = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Pair invoke$lambda$3;
        C8219uA c8219uA;
        switch (this.f3559a) {
            case 0:
                C13052sM1 c13052sM1 = (C13052sM1) obj;
                AbstractC10379bz0.m10865q(c13052sM1, "$this$factory");
                AbstractC10379bz0.m10865q((C13765wl1) obj2, "it");
                return new P61((InterfaceC12348o30) c13052sM1.m34219a(IF1.f6249a.mo3768b(InterfaceC12348o30.class), null, null));
            case 1:
                C13052sM1 c13052sM12 = (C13052sM1) obj;
                C13765wl1 c13765wl1 = (C13765wl1) obj2;
                AbstractC10379bz0.m10865q(c13052sM12, "$this$factory");
                AbstractC10379bz0.m10865q(c13765wl1, "<destruct>");
                JF1 jf1 = IF1.f6249a;
                return new Nq2((InterfaceC12311nq2) c13765wl1.m35501a(jf1.mo3768b(InterfaceC12311nq2.class)), (P61) c13052sM12.m34219a(jf1.mo3768b(P61.class), null, null), (C11985lq2) c13052sM12.m34219a(jf1.mo3768b(C11985lq2.class), null, null), (InterfaceC0560IU) c13052sM12.m34219a(jf1.mo3768b(InterfaceC0560IU.class), null, null));
            case 2:
                C13765wl1 c13765wl12 = (C13765wl1) obj2;
                AbstractC10379bz0.m10865q((C13052sM1) obj, "$this$factory");
                AbstractC10379bz0.m10865q(c13765wl12, "<destruct>");
                Runnable runnable = (Runnable) c13765wl12.m35501a(IF1.f6249a.mo3768b(Runnable.class));
                X81 x81 = new X81(29);
                Q61 q61 = NativeVpnModule.Companion;
                return new C11007fq2(x81, new C1391V(1, q61, Q61.class, "emitAnalysisProgress", "emitAnalysisProgress(Lcom/app/gamebooster/turbomodule/vpn/VpnAnalysisProgressSnapshot;)V", 0, 1), new C0443Gg(2, q61, Q61.class, "emitAnalysisOutcome", "emitAnalysisOutcome(Ljava/lang/String;Lcom/app/gamebooster/turbomodule/vpn/RateLimitResult;)V", 0, 0), new C7870p8(0, runnable, Runnable.class, "run", "run()V", 0, 2));
            case 3:
                C13052sM1 c13052sM13 = (C13052sM1) obj;
                C13765wl1 c13765wl13 = (C13765wl1) obj2;
                AbstractC10379bz0.m10865q(c13052sM13, "$this$factory");
                AbstractC10379bz0.m10865q(c13765wl13, "<destruct>");
                JF1 jf12 = IF1.f6249a;
                return new C9869Wn1((C11637jj1) c13765wl13.m35501a(jf12.mo3768b(C11637jj1.class)), (C11659jq2) c13052sM13.m34219a(jf12.mo3768b(C11659jq2.class), null, null), (InterfaceC0560IU) c13052sM13.m34219a(jf12.mo3768b(InterfaceC0560IU.class), null, null));
            case 4:
                AbstractC10379bz0.m10865q((C13052sM1) obj, "$this$single");
                AbstractC10379bz0.m10865q((C13765wl1) obj2, "it");
                return new G01();
            case 5:
                AbstractC10379bz0.m10865q((C13052sM1) obj, "$this$single");
                AbstractC10379bz0.m10865q((C13765wl1) obj2, "it");
                return new C9548Qp0();
            case 6:
                AbstractC10379bz0.m10865q((C13052sM1) obj, "$this$single");
                AbstractC10379bz0.m10865q((C13765wl1) obj2, "it");
                return new C11659jq2();
            case 7:
                AbstractC10379bz0.m10865q((C13052sM1) obj, "$this$single");
                AbstractC10379bz0.m10865q((C13765wl1) obj2, "it");
                return new Oq2();
            case 8:
                C13052sM1 c13052sM14 = (C13052sM1) obj;
                AbstractC10379bz0.m10865q(c13052sM14, "$this$single");
                AbstractC10379bz0.m10865q((C13765wl1) obj2, "it");
                return new X70((InterfaceC12348o30) c13052sM14.m34219a(IF1.f6249a.mo3768b(InterfaceC12348o30.class), null, null));
            case 9:
                C13052sM1 c13052sM15 = (C13052sM1) obj;
                AbstractC10379bz0.m10865q(c13052sM15, "$this$single");
                AbstractC10379bz0.m10865q((C13765wl1) obj2, "it");
                JF1 jf13 = IF1.f6249a;
                return new C6452dk((InterfaceC0560IU) c13052sM15.m34219a(jf13.mo3768b(InterfaceC0560IU.class), null, null), new C7870p8(0, (G01) c13052sM15.m34219a(jf13.mo3768b(G01.class), null, null), G01.class, "isMobile", "isMobile()Z", 0, 1));
            case 10:
                AbstractC10379bz0.m10865q((C13052sM1) obj, "$this$single");
                AbstractC10379bz0.m10865q((C13765wl1) obj2, "it");
                return C1225SN.f13847a;
            case 11:
                AbstractC10379bz0.m10865q((C13052sM1) obj, "$this$single");
                AbstractC10379bz0.m10865q((C13765wl1) obj2, "it");
                return C12514p30.f54542a;
            case 12:
                AbstractC10379bz0.m10865q((C13052sM1) obj, "$this$single");
                AbstractC10379bz0.m10865q((C13765wl1) obj2, "it");
                return T42.f14376a;
            case 13:
                AbstractC10379bz0.m10865q((C13052sM1) obj, "$this$single");
                AbstractC10379bz0.m10865q((C13765wl1) obj2, "it");
                return AbstractC1676ZI.m8923b(AbstractC13032sC2.m34158L(AbstractC1609YI.m8520b(), new C0952OG("native-core-init")));
            case 14:
                C13052sM1 c13052sM16 = (C13052sM1) obj;
                AbstractC10379bz0.m10865q(c13052sM16, "$this$single");
                AbstractC10379bz0.m10865q((C13765wl1) obj2, "it");
                C13325u12 c13325u12 = AbstractC0509Hg.f5929a;
                JF1 jf14 = IF1.f6249a;
                return new C12407oQ1((InterfaceC1218SG) c13052sM16.m34219a(jf14.mo3768b(InterfaceC1218SG.class), null, c13325u12), (InterfaceC0560IU) c13052sM16.m34219a(jf14.mo3768b(InterfaceC0560IU.class), null, null));
            case 15:
                C13052sM1 c13052sM17 = (C13052sM1) obj;
                AbstractC10379bz0.m10865q(c13052sM17, "$this$single");
                AbstractC10379bz0.m10865q((C13765wl1) obj2, "it");
                JF1 jf15 = IF1.f6249a;
                return new F51((InterfaceC12348o30) c13052sM17.m34219a(jf15.mo3768b(InterfaceC12348o30.class), null, null), (T42) c13052sM17.m34219a(jf15.mo3768b(T42.class), null, null), new C13336u51(), (InterfaceC1218SG) c13052sM17.m34219a(jf15.mo3768b(InterfaceC1218SG.class), null, AbstractC0509Hg.f5929a), (InterfaceC0560IU) c13052sM17.m34219a(jf15.mo3768b(InterfaceC0560IU.class), null, null), new C0372Fg(c13052sM17, 0), (C12407oQ1) c13052sM17.m34219a(jf15.mo3768b(C12407oQ1.class), null, null));
            case 16:
                AbstractC10379bz0.m10865q((C13052sM1) obj, "$this$single");
                AbstractC10379bz0.m10865q((C13765wl1) obj2, "it");
                return new C11985lq2();
            case 17:
                return Integer.valueOf(Math.round((1 + (((EnumC10270bJ0) obj2) != EnumC10270bJ0.f21742a ? (-1.0f) * (-1) : -1.0f)) * (((Integer) obj).intValue() / 2.0f)));
            case 18:
                invoke$lambda$3 = CleanupDirectory.invoke$lambda$3((Pair) obj, (File) obj2);
                return invoke$lambda$3;
            case 19:
                String str = (String) obj;
                InterfaceC0344FG interfaceC0344FG = (InterfaceC0344FG) obj2;
                AbstractC10379bz0.m10865q(str, "acc");
                AbstractC10379bz0.m10865q(interfaceC0344FG, "element");
                if (str.length() == 0) {
                    return interfaceC0344FG.toString();
                }
                return str + ", " + interfaceC0344FG;
            case 20:
                InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
                int intValue = ((Integer) obj2).intValue();
                C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                if (!c6548fC.m29327O(intValue & 1, (intValue & 3) != 2)) {
                    c6548fC.m29330R();
                }
                return Ti2.f14964a;
            case 21:
                InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj;
                int intValue2 = ((Integer) obj2).intValue();
                C6548fC c6548fC2 = (C6548fC) interfaceC1537XB2;
                if (!c6548fC2.m29327O(intValue2 & 1, (intValue2 & 3) != 2)) {
                    c6548fC2.m29330R();
                }
                return Ti2.f14964a;
            case 22:
                InterfaceC1537XB interfaceC1537XB3 = (InterfaceC1537XB) obj;
                int intValue3 = ((Integer) obj2).intValue();
                C6548fC c6548fC3 = (C6548fC) interfaceC1537XB3;
                if (c6548fC3.m29327O(intValue3 & 1, (intValue3 & 3) != 2)) {
                    Rs2.m6481a(null, AbstractC14007yB2.m36001E(15), 32, c6548fC3, 432, 1);
                } else {
                    c6548fC3.m29330R();
                }
                return Ti2.f14964a;
            case 23:
                InterfaceC1537XB interfaceC1537XB4 = (InterfaceC1537XB) obj;
                int intValue4 = ((Integer) obj2).intValue();
                C6548fC c6548fC4 = (C6548fC) interfaceC1537XB4;
                if (!c6548fC4.m29327O(intValue4 & 1, (intValue4 & 3) != 2)) {
                    c6548fC4.m29330R();
                }
                return Ti2.f14964a;
            case 24:
                InterfaceC1537XB interfaceC1537XB5 = (InterfaceC1537XB) obj;
                int intValue5 = ((Integer) obj2).intValue();
                C6548fC c6548fC5 = (C6548fC) interfaceC1537XB5;
                if (c6548fC5.m29327O(intValue5 & 1, (intValue5 & 3) != 2)) {
                    Rs2.m6481a(null, AbstractC14007yB2.m36001E(15), 32, c6548fC5, 432, 1);
                } else {
                    c6548fC5.m29330R();
                }
                return Ti2.f14964a;
            case 25:
                InterfaceC1537XB interfaceC1537XB6 = (InterfaceC1537XB) obj;
                int intValue6 = ((Integer) obj2).intValue();
                C6548fC c6548fC6 = (C6548fC) interfaceC1537XB6;
                if (c6548fC6.m29327O(intValue6 & 1, (intValue6 & 3) != 2)) {
                    AbstractC0492HP.m3122d(new C0171Ca(2131231073), AbstractC13032sC2.m34167U(20), 0, new C0196Cz(new C9845Wb2(LD1.f8526c)), c6548fC6, 32816, 8);
                } else {
                    c6548fC6.m29330R();
                }
                return Ti2.f14964a;
            case 26:
                InterfaceC1537XB interfaceC1537XB7 = (InterfaceC1537XB) obj;
                int intValue7 = ((Integer) obj2).intValue();
                C6548fC c6548fC7 = (C6548fC) interfaceC1537XB7;
                if (c6548fC7.m29327O(intValue7 & 1, (intValue7 & 3) != 2)) {
                    AbstractC0492HP.m3122d(new C0171Ca(2131231156), AbstractC13032sC2.m34167U(64), 0, null, c6548fC7, 48, 24);
                } else {
                    c6548fC7.m29330R();
                }
                return Ti2.f14964a;
            case 27:
                InterfaceC1537XB interfaceC1537XB8 = (InterfaceC1537XB) obj;
                int intValue8 = ((Integer) obj2).intValue();
                C6548fC c6548fC8 = (C6548fC) interfaceC1537XB8;
                if (c6548fC8.m29327O(intValue8 & 1, (intValue8 & 3) != 2)) {
                    AbstractC0492HP.m3122d(new C0171Ca(2131231156), AbstractC13032sC2.m34167U(64), 0, null, c6548fC8, 48, 24);
                } else {
                    c6548fC8.m29330R();
                }
                return Ti2.f14964a;
            case 28:
                InterfaceC0481HG interfaceC0481HG = (InterfaceC0481HG) obj;
                InterfaceC0344FG interfaceC0344FG2 = (InterfaceC0344FG) obj2;
                AbstractC10379bz0.m10865q(interfaceC0481HG, "acc");
                AbstractC10379bz0.m10865q(interfaceC0344FG2, "element");
                InterfaceC0481HG minusKey = interfaceC0481HG.minusKey(interfaceC0344FG2.getKey());
                C12505p00 c12505p00 = C12505p00.f54523a;
                if (minusKey == c12505p00) {
                    return interfaceC0344FG2;
                }
                V81 v81 = V81.f16064e;
                InterfaceC0083BF interfaceC0083BF = (InterfaceC0083BF) minusKey.get(v81);
                if (interfaceC0083BF == null) {
                    c8219uA = new C8219uA(interfaceC0344FG2, minusKey);
                } else {
                    InterfaceC0481HG minusKey2 = minusKey.minusKey(v81);
                    if (minusKey2 == c12505p00) {
                        return new C8219uA(interfaceC0083BF, interfaceC0344FG2);
                    }
                    c8219uA = new C8219uA(interfaceC0083BF, new C8219uA(interfaceC0344FG2, minusKey2));
                }
                return c8219uA;
            default:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
        }
    }
}
