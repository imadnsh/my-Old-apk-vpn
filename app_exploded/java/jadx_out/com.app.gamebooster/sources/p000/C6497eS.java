package p000;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: eS */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6497eS implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f44094a;

    /* renamed from: b */
    public final C6629gS f44095b;

    public /* synthetic */ C6497eS(C6629gS c6629gS, int i) {
        this.f44094a = i;
        this.f44095b = c6629gS;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        BL0 m515a;
        C12352o41 c12352o41 = (C12352o41) obj;
        switch (this.f44094a) {
            case 0:
                AbstractC10379bz0.m10865q(c12352o41, "it");
                C6629gS c6629gS = this.f44095b;
                LinkedHashMap linkedHashMap = c6629gS.f45601a;
                C13196tD0 c13196tD0 = C11833ku1.f51206z;
                AbstractC10379bz0.m10864p(c13196tD0, "PARSER");
                AbstractC6695hS abstractC6695hS = c6629gS.f45609i;
                byte[] bArr = (byte[]) linkedHashMap.get(c12352o41);
                Collection<C11833ku1> m34901r0 = bArr != null ? AbstractC13386uQ1.m34901r0(AbstractC13386uQ1.m34895l0(new C7650m2(c13196tD0, new ByteArrayInputStream(bArr), abstractC6695hS, 1))) : C12994s00.f56619a;
                ArrayList arrayList = new ArrayList(m34901r0.size());
                for (C11833ku1 c11833ku1 : m34901r0) {
                    VY0 vy0 = (VY0) abstractC6695hS.f46297b.f995i;
                    AbstractC10379bz0.m10862n(c11833ku1);
                    C7535kS m7669e = vy0.m7669e(c11833ku1);
                    if (!abstractC6695hS.mo7312r(m7669e)) {
                        m7669e = null;
                    }
                    if (m7669e != null) {
                        arrayList.add(m7669e);
                    }
                }
                abstractC6695hS.mo7306j(c12352o41, arrayList);
                return AbstractC10369bv2.m10792n(arrayList);
            case 1:
                AbstractC10379bz0.m10865q(c12352o41, "it");
                C6629gS c6629gS2 = this.f44095b;
                LinkedHashMap linkedHashMap2 = c6629gS2.f45602b;
                C13196tD0 c13196tD02 = C13140su1.f57332D;
                AbstractC10379bz0.m10864p(c13196tD02, "PARSER");
                AbstractC6695hS abstractC6695hS2 = c6629gS2.f45609i;
                byte[] bArr2 = (byte[]) linkedHashMap2.get(c12352o41);
                Collection<C13140su1> m34901r02 = bArr2 != null ? AbstractC13386uQ1.m34901r0(AbstractC13386uQ1.m34895l0(new C7650m2(c13196tD02, new ByteArrayInputStream(bArr2), abstractC6695hS2, 1))) : C12994s00.f56619a;
                ArrayList arrayList2 = new ArrayList(m34901r02.size());
                for (C13140su1 c13140su1 : m34901r02) {
                    VY0 vy02 = (VY0) abstractC6695hS2.f46297b.f995i;
                    AbstractC10379bz0.m10862n(c13140su1);
                    arrayList2.add(vy02.m7670f(c13140su1, false));
                }
                abstractC6695hS2.mo7307k(c12352o41, arrayList2);
                return AbstractC10369bv2.m10792n(arrayList2);
            default:
                AbstractC10379bz0.m10865q(c12352o41, "it");
                C6629gS c6629gS3 = this.f44095b;
                BL0 bl0 = c6629gS3.f45609i.f46297b;
                byte[] bArr3 = (byte[]) c6629gS3.f45603c.get(c12352o41);
                if (bArr3 != null) {
                    C8911Eu1 c8911Eu1 = (C8911Eu1) C8911Eu1.f3797q.m34610b(new ByteArrayInputStream(bArr3), (X40) ((C0834MR) bl0.f987a).f9349p);
                    if (c8911Eu1 != null) {
                        VY0 vy03 = (VY0) bl0.f995i;
                        BL0 bl02 = vy03.f16319a;
                        InterfaceC12681q41 interfaceC12681q41 = (InterfaceC12681q41) bl02.f988b;
                        QU1 qu1 = (QU1) bl02.f990d;
                        List list = c8911Eu1.f3807k;
                        AbstractC10379bz0.m10864p(list, "getAnnotationList(...)");
                        List<C9611Rt1> list2 = list;
                        ArrayList arrayList3 = new ArrayList(AbstractC8272uz.m35021t0(list2, 10));
                        for (C9611Rt1 c9611Rt1 : list2) {
                            C9076Hw0 c9076Hw0 = vy03.f16320b;
                            AbstractC10379bz0.m10862n(c9611Rt1);
                            arrayList3.add(c9076Hw0.m3355f(c9611Rt1, interfaceC12681q41));
                        }
                        C7609lS c7609lS = new C7609lS((C14038yR0) ((C0834MR) bl02.f987a).f9334a, (InterfaceC7602lM) bl02.f989c, arrayList3.isEmpty() ? W81.f16751c : new C1501Wd(arrayList3, 0), AbstractC10369bv2.m10801w(interfaceC12681q41, c8911Eu1.f3801e), AbstractC11621je0.m31693v((EnumC9559Qu1) T80.f14468d.mo5911d(c8911Eu1.f3800d)), c8911Eu1, (InterfaceC12681q41) bl02.f988b, qu1, (Bm2) bl02.f991e, (InterfaceC1685ZR) bl02.f993g);
                        List list3 = c8911Eu1.f3802f;
                        AbstractC10379bz0.m10864p(list3, "getTypeParameterList(...)");
                        m515a = bl02.m515a(c7609lS, list3, (InterfaceC12681q41) bl02.f988b, (QU1) bl02.f990d, (Bm2) bl02.f991e, (AbstractC1188Rn) bl02.f992f);
                        C12936rg2 c12936rg2 = (C12936rg2) m515a.f994h;
                        c7609lS.m32217K0(c12936rg2.m33889b(), c12936rg2.m33891d(AbstractC12602pe0.m33354b0(c8911Eu1, qu1), false), c12936rg2.m33891d(AbstractC12602pe0.m33384w(c8911Eu1, qu1), false));
                        return c7609lS;
                    }
                }
                return null;
        }
    }
}
