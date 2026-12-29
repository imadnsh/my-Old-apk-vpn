package p000;

import android.graphics.Typeface;
import android.text.Spannable;
import androidx.compose.p003ui.input.pointer.PointerInputEventHandler;
import com.google.android.gms.ads.RequestConfiguration;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: qF */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C7946qF implements InterfaceC9040He0 {

    /* renamed from: a */
    public final /* synthetic */ int f55407a;

    /* renamed from: b */
    public final /* synthetic */ Object f55408b;

    /* renamed from: c */
    public final /* synthetic */ Object f55409c;

    public /* synthetic */ C7946qF(int i, Object obj, Object obj2) {
        this.f55407a = i;
        this.f55408b = obj;
        this.f55409c = obj2;
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Typeface typeface;
        switch (this.f55407a) {
            case 0:
                Function1 function1 = (Function1) this.f55408b;
                C7726nF c7726nF = (C7726nF) this.f55409c;
                InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj2;
                int intValue = ((Integer) obj3).intValue();
                C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                if (c6548fC.m29327O(intValue & 1, (intValue & 17) != 16)) {
                    Object m29325L = c6548fC.m29325L();
                    if (m29325L == C1472WB.f16785a) {
                        m29325L = new C7793oF();
                        c6548fC.m29358j0(m29325L);
                    }
                    C7793oF c7793oF = (C7793oF) m29325L;
                    c7793oF.f53875a.clear();
                    function1.invoke(c7793oF);
                    c7793oF.m32957a(c7726nF, c6548fC, 0);
                } else {
                    c6548fC.m29330R();
                }
                return Ti2.f14964a;
            case 1:
                List list = (List) this.f55408b;
                ArrayList arrayList = (ArrayList) this.f55409c;
                C11904lK1 c11904lK1 = (C11904lK1) obj;
                InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj2;
                ((Integer) obj3).getClass();
                AbstractC10379bz0.m10865q(c11904lK1, "$this$Row");
                int i = 0;
                for (Object obj4 : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        Uv2.m7523p0();
                        throw null;
                    }
                    LV1.m4375c(c11904lK1.m32196a(), 0, 1, FB1.m2174x0(-2112506433, new C7599lJ(i, (String) obj4, arrayList), interfaceC1537XB2), interfaceC1537XB2, 3072, 2);
                    i = i2;
                }
                return Ti2.f14964a;
            case 2:
                C8668Ah0 c8668Ah0 = (C8668Ah0) this.f55408b;
                Js2 js2 = (Js2) this.f55409c;
                C1998cA c1998cA = (C1998cA) obj;
                InterfaceC1537XB interfaceC1537XB3 = (InterfaceC1537XB) obj2;
                ((Integer) obj3).getClass();
                AbstractC10379bz0.m10865q(c1998cA, "$this$Column");
                AbstractC13019s81.m34094f(null, 1, FB1.m2174x0(-1172842027, new C8490yG(js2, 1), interfaceC1537XB3), interfaceC1537XB3, 3072, 3);
                Map map = c8668Ah0.f452a;
                String str = (String) map.get("ggDays");
                if (str == null) {
                    str = "GG Days";
                }
                AbstractC8978Ga2.m2692e(str, null, Hs2.m3330c(AbstractC8016rJ.f56050a, 4), 0, interfaceC1537XB3, 0, 10);
                AbstractC10379bz0.m10850d(c1998cA.m11002a(), interfaceC1537XB3, 0);
                int m3919a = js2.m3919a();
                boolean m3920b = js2.m3920b();
                String str2 = (String) map.get("weekLetters");
                if (str2 == null) {
                    str2 = "M,T,W,T,F,S,S";
                }
                List m35612X0 = AbstractC13814x12.m35612X0(str2, new String[]{","}, 6);
                if (m35612X0.size() != 7) {
                    m35612X0 = Uv2.m7484S("M", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "W", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "F", "S", "S");
                }
                AbstractC8016rJ.m33792c(m3919a, m3920b, m35612X0, interfaceC1537XB3, 0);
                break;
            case 3:
                InterfaceC9072Hu0 interfaceC9072Hu0 = (InterfaceC9072Hu0) this.f55408b;
                InterfaceC9672Sx0 interfaceC9672Sx0 = (InterfaceC9672Sx0) this.f55409c;
                ((Integer) obj3).getClass();
                C6548fC c6548fC2 = (C6548fC) ((InterfaceC1537XB) obj2);
                c6548fC2.m29337Y(-353972293);
                InterfaceC9126Iu0 mo2007b = interfaceC9072Hu0.mo2007b(interfaceC9672Sx0, c6548fC2);
                boolean m29349f = c6548fC2.m29349f(mo2007b);
                Object m29325L2 = c6548fC2.m29325L();
                if (m29349f || m29325L2 == C1472WB.f16785a) {
                    m29325L2 = new C9234Ku0(mo2007b);
                    c6548fC2.m29358j0(m29325L2);
                }
                C9234Ku0 c9234Ku0 = (C9234Ku0) m29325L2;
                c6548fC2.m29367p(false);
                return c9234Ku0;
            case 4:
                AbstractC9917Xk1 abstractC9917Xk1 = (AbstractC9917Xk1) this.f55408b;
                EnumC10270bJ0 enumC10270bJ0 = (EnumC10270bJ0) this.f55409c;
                float floatValue = ((Float) obj).floatValue();
                float floatValue2 = ((Float) obj2).floatValue();
                float floatValue3 = ((Float) obj3).floatValue();
                boolean m34153G = AbstractC13032sC2.m34153G(abstractC9917Xk1, floatValue);
                if (abstractC9917Xk1.m8257l().f8162e != EnumC8937Fg1.f4454a && enumC10270bJ0 != EnumC10270bJ0.f21742a) {
                    m34153G = !m34153G;
                }
                int i3 = abstractC9917Xk1.m8257l().f8159b;
                float m34196t = i3 == 0 ? 0.0f : AbstractC13032sC2.m34196t(abstractC9917Xk1) / i3;
                float f = m34196t - ((int) m34196t);
                char c = Math.abs(floatValue) >= abstractC9917Xk1.f17965q.mo1656f0(KW1.f8015a) ? floatValue > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? (char) 1 : (char) 2 : (char) 0;
                if (c != 0) {
                    if (c != 1) {
                        if (c != 2) {
                            floatValue2 = 0.0f;
                        }
                    }
                    floatValue2 = floatValue3;
                } else if (Math.abs(f) <= 0.5f) {
                    floatValue2 = floatValue3;
                    break;
                } else {
                    floatValue2 = floatValue3;
                }
                return Float.valueOf(floatValue2);
            case 5:
                C8352wB c8352wB = (C8352wB) this.f55408b;
                String str3 = (String) this.f55409c;
                InterfaceC1537XB interfaceC1537XB4 = (InterfaceC1537XB) obj2;
                ((Integer) obj3).getClass();
                AbstractC10379bz0.m10865q((C1998cA) obj, "$this$Column");
                c8352wB.invoke(interfaceC1537XB4, 0);
                AbstractC10379bz0.m10850d(AbstractC13032sC2.m34167U(6), interfaceC1537XB4, 0);
                AbstractC8978Ga2.m2692e(str3, null, Hs2.m3330c(LD1.f8524a, 3), 1, interfaceC1537XB4, 3072, 2);
                break;
            case 6:
                InterfaceC13254te0 interfaceC13254te0 = (InterfaceC13254te0) this.f55409c;
                Function1 function12 = (Function1) this.f55408b;
                ((Integer) obj3).getClass();
                C6548fC c6548fC3 = (C6548fC) ((InterfaceC1537XB) obj2);
                c6548fC3.m29337Y(759876635);
                Object m29325L3 = c6548fC3.m29325L();
                Z81 z81 = C1472WB.f16785a;
                if (m29325L3 == z81) {
                    m29325L3 = AbstractC11621je0.m31691t(interfaceC13254te0);
                    c6548fC3.m29358j0(m29325L3);
                }
                InterfaceC10548d02 interfaceC10548d02 = (InterfaceC10548d02) m29325L3;
                Object m29325L4 = c6548fC3.m29325L();
                if (m29325L4 == z81) {
                    m29325L4 = new C0844Mb(new C13089sd1(((C13089sd1) interfaceC10548d02.getValue()).f57104a), GP1.f4963b, new C13089sd1(GP1.f4964c), 8);
                    c6548fC3.m29358j0(m29325L4);
                }
                C0844Mb c0844Mb = (C0844Mb) m29325L4;
                boolean m29353h = c6548fC3.m29353h(c0844Mb);
                Object m29325L5 = c6548fC3.m29325L();
                if (m29353h || m29325L5 == z81) {
                    m29325L5 = new FP1(interfaceC10548d02, c0844Mb, null);
                    c6548fC3.m29358j0(m29325L5);
                }
                AbstractC9028Gz0.m2883h(c6548fC3, Ti2.f14964a, (Function2) m29325L5);
                C7482jd c7482jd = c0844Mb.f9412c;
                boolean m29349f2 = c6548fC3.m29349f(c7482jd);
                Object m29325L6 = c6548fC3.m29325L();
                if (m29349f2 || m29325L6 == z81) {
                    m29325L6 = new DP1(c7482jd, 0);
                    c6548fC3.m29358j0(m29325L6);
                }
                InterfaceC11202h11 interfaceC11202h11 = (InterfaceC11202h11) function12.invoke((InterfaceC13254te0) m29325L6);
                c6548fC3.m29367p(false);
                return interfaceC11202h11;
            case 7:
                Spannable spannable = (Spannable) this.f55408b;
                C6637ga c6637ga = (C6637ga) this.f55409c;
                PX1 px1 = (PX1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                int intValue3 = ((Integer) obj3).intValue();
                AbstractC9087Ib0 abstractC9087Ib0 = px1.f11636f;
                C12432oc0 c12432oc0 = px1.f11633c;
                if (c12432oc0 == null) {
                    c12432oc0 = C12432oc0.f54095e;
                }
                C11289hc0 c11289hc0 = px1.f11634d;
                int i4 = c11289hc0 != null ? c11289hc0.f46402a : 0;
                C11452ic0 c11452ic0 = px1.f11635e;
                int i5 = c11452ic0 != null ? c11452ic0.f47208a : 65535;
                C6703ha c6703ha = c6637ga.f45660a;
                InterfaceC12121mh2 m3835b = ((C9141Jb0) c6703ha.f46369e).m3835b(abstractC9087Ib0, c12432oc0, i4, i5);
                if (m3835b instanceof C11958lh2) {
                    Object obj5 = ((C11958lh2) m3835b).f51739a;
                    AbstractC10379bz0.m10863o(obj5, "null cannot be cast to non-null type android.graphics.Typeface");
                    typeface = (Typeface) obj5;
                } else {
                    C12555pI1 c12555pI1 = new C12555pI1(m3835b, c6703ha.f46374j);
                    c6703ha.f46374j = c12555pI1;
                    Object obj6 = c12555pI1.f54708d;
                    AbstractC10379bz0.m10863o(obj6, "null cannot be cast to non-null type android.graphics.Typeface");
                    typeface = (Typeface) obj6;
                }
                spannable.setSpan(new C9249Lb0(typeface, 1), intValue2, intValue3, 33);
                break;
            default:
                Function1 function13 = (Function1) this.f55408b;
                InterfaceC13004s31 interfaceC13004s31 = (InterfaceC13004s31) this.f55409c;
                ((Integer) obj3).getClass();
                C6548fC c6548fC4 = (C6548fC) ((InterfaceC1537XB) obj2);
                c6548fC4.m29337Y(-102778667);
                Object m29325L7 = c6548fC4.m29325L();
                Z81 z812 = C1472WB.f16785a;
                if (m29325L7 == z812) {
                    m29325L7 = AbstractC9028Gz0.m2850H(c6548fC4);
                    c6548fC4.m29358j0(m29325L7);
                }
                InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) m29325L7;
                Object m29325L8 = c6548fC4.m29325L();
                if (m29325L8 == z812) {
                    m29325L8 = AbstractC11621je0.m31648I(null);
                    c6548fC4.m29358j0(m29325L8);
                }
                V31 v31 = (V31) m29325L8;
                V31 m31653N = AbstractC11621je0.m31653N(function13, c6548fC4);
                boolean m29349f3 = c6548fC4.m29349f(interfaceC13004s31);
                Object m29325L9 = c6548fC4.m29325L();
                if (m29349f3 || m29325L9 == z812) {
                    m29325L9 = new UN1(2, v31, interfaceC13004s31);
                    c6548fC4.m29358j0(m29325L9);
                }
                AbstractC9028Gz0.m2877e(interfaceC13004s31, (Function1) m29325L9, c6548fC4);
                boolean m29353h2 = c6548fC4.m29353h(interfaceC1218SG) | c6548fC4.m29349f(interfaceC13004s31) | c6548fC4.m29349f(m31653N);
                Object m29325L10 = c6548fC4.m29325L();
                if (m29353h2 || m29325L10 == z812) {
                    m29325L10 = new C10082a82(interfaceC1218SG, v31, interfaceC13004s31, m31653N);
                    c6548fC4.m29358j0(m29325L10);
                }
                InterfaceC11202h11 m6632a = S32.m6632a(C10713e11.f43760a, interfaceC13004s31, (PointerInputEventHandler) m29325L10);
                c6548fC4.m29367p(false);
                return m6632a;
        }
        return Ti2.f14964a;
    }

    public /* synthetic */ C7946qF(InterfaceC13254te0 interfaceC13254te0, Function1 function1) {
        this.f55407a = 6;
        this.f55409c = interfaceC13254te0;
        this.f55408b = function1;
    }
}
