package p000;

import android.graphics.Bitmap;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: lJ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C7599lJ implements InterfaceC9040He0 {

    /* renamed from: a */
    public final /* synthetic */ int f51459a = 2;

    /* renamed from: b */
    public final /* synthetic */ int f51460b;

    /* renamed from: c */
    public final /* synthetic */ Object f51461c;

    /* renamed from: d */
    public final /* synthetic */ Object f51462d;

    public /* synthetic */ C7599lJ(int i, C8668Ah0 c8668Ah0, Js2 js2) {
        this.f51460b = i;
        this.f51461c = c8668Ah0;
        this.f51462d = js2;
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f51459a) {
            case 0:
                C8668Ah0 c8668Ah0 = (C8668Ah0) this.f51461c;
                Bitmap bitmap = (Bitmap) this.f51462d;
                InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj2;
                ((Integer) obj3).getClass();
                AbstractC10379bz0.m10865q((C1998cA) obj, "$this$Column");
                AbstractC0492HP.m3119a(AbstractC13032sC2.m34167U(80), C7785o7.f53757g, FB1.m2174x0(771567728, new C7667mJ(this.f51460b, bitmap), interfaceC1537XB), interfaceC1537XB, 384, 0);
                String str = (String) c8668Ah0.f452a.get("ggDays");
                if (str == null) {
                    str = "GG Days";
                }
                AbstractC8978Ga2.m2692e(str, null, Hs2.m3330c(AbstractC8016rJ.f56050a, 4), 0, interfaceC1537XB, 0, 10);
                break;
            case 1:
                String str2 = (String) this.f51461c;
                ArrayList arrayList = (ArrayList) this.f51462d;
                InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj2;
                ((Integer) obj3).getClass();
                AbstractC10379bz0.m10865q((C1998cA) obj, "$this$Column");
                int i = this.f51460b;
                EnumC1413VL enumC1413VL = (EnumC1413VL) arrayList.get(i);
                C13344u80 c13344u80 = AbstractC8016rJ.f56050a;
                int ordinal = enumC1413VL.ordinal();
                if (ordinal != 0) {
                    if (ordinal == 1) {
                        c13344u80 = AbstractC8016rJ.f56052c;
                    } else if (ordinal != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                AbstractC8978Ga2.m2692e(str2, null, new E92(c13344u80, new M92(AbstractC14007yB2.m36001E(11)), new C12267nc0(500), null, 120), 0, interfaceC1537XB2, 0, 10);
                AbstractC10379bz0.m10850d(AbstractC13032sC2.m34167U(4), interfaceC1537XB2, 0);
                AbstractC8016rJ.m33791b((EnumC1413VL) arrayList.get(i), interfaceC1537XB2, 0);
                break;
            default:
                C8668Ah0 c8668Ah02 = (C8668Ah0) this.f51461c;
                Js2 js2 = (Js2) this.f51462d;
                C11904lK1 c11904lK1 = (C11904lK1) obj;
                InterfaceC1537XB interfaceC1537XB3 = (InterfaceC1537XB) obj2;
                ((Integer) obj3).getClass();
                AbstractC10379bz0.m10865q(c11904lK1, "$this$Row");
                LV1.m4375c(c11904lK1.m32196a().mo28858b(new C9752Uj0(C0769LT.f8696a)), 0, 0, FB1.m2174x0(48417137, new C7946qF(2, c8668Ah02, js2), interfaceC1537XB3), interfaceC1537XB3, 3072, 6);
                AbstractC0492HP.m3122d(new C0171Ca(this.f51460b), AbstractC13032sC2.m34167U(86), 0, null, interfaceC1537XB3, 48, 24);
                break;
        }
        return Ti2.f14964a;
    }

    public /* synthetic */ C7599lJ(int i, String str, ArrayList arrayList) {
        this.f51461c = str;
        this.f51462d = arrayList;
        this.f51460b = i;
    }

    public /* synthetic */ C7599lJ(C8668Ah0 c8668Ah0, int i, Bitmap bitmap) {
        this.f51461c = c8668Ah0;
        this.f51460b = i;
        this.f51462d = bitmap;
    }
}
