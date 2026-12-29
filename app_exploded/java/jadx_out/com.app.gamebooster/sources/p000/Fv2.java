package p000;

import android.view.View;
import androidx.compose.p003ui.platform.AndroidComposeView;
import java.util.Set;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Fv2 extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ int f4646i;

    /* renamed from: j */
    public final /* synthetic */ Gv2 f4647j;

    /* renamed from: k */
    public final /* synthetic */ Function2 f4648k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Fv2(Gv2 gv2, Function2 function2, int i) {
        super(2);
        this.f4646i = i;
        this.f4647j = gv2;
        this.f4648k = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f4646i) {
            case 0:
                InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
                int intValue = ((Number) obj2).intValue();
                C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                if (c6548fC.m29327O(intValue & 1, (intValue & 3) != 2)) {
                    AbstractC1010P8.m5542a(this.f4647j.f5359a, this.f4648k, c6548fC, 0);
                } else {
                    c6548fC.m29330R();
                }
                break;
            default:
                InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj;
                int intValue2 = ((Number) obj2).intValue();
                C6548fC c6548fC2 = (C6548fC) interfaceC1537XB2;
                if (c6548fC2.m29327O(intValue2 & 1, (intValue2 & 3) != 2)) {
                    Gv2 gv2 = this.f4647j;
                    AndroidComposeView androidComposeView = gv2.f5359a;
                    Object tag = androidComposeView.getTag(2131362273);
                    Set set = (!(tag instanceof Set) || ((tag instanceof InterfaceC13687wE0) && !(tag instanceof OE0))) ? null : (Set) tag;
                    if (set == null) {
                        Object parent = androidComposeView.getParent();
                        View view = parent instanceof View ? (View) parent : null;
                        Object tag2 = view != null ? view.getTag(2131362273) : null;
                        set = (!(tag2 instanceof Set) || ((tag2 instanceof InterfaceC13687wE0) && !(tag2 instanceof OE0))) ? null : (Set) tag2;
                    }
                    if (set != null) {
                        set.add(c6548fC2.m29374w());
                        c6548fC2.f44781q = true;
                        c6548fC2.f44746C = true;
                        c6548fC2.f44767c.m29790b();
                        c6548fC2.f44751H.m29790b();
                        C11602jW1 c11602jW1 = c6548fC2.f44752I;
                        C11113gW1 c11113gW1 = c11602jW1.f50044a;
                        c11602jW1.f50048e = c11113gW1.f45636j;
                        c11602jW1.f50049f = c11113gW1.f45637k;
                    }
                    boolean m29353h = c6548fC2.m29353h(gv2);
                    Object m29325L = c6548fC2.m29325L();
                    Z81 z81 = C1472WB.f16785a;
                    if (m29353h || m29325L == z81) {
                        m29325L = new Dv2(gv2, null);
                        c6548fC2.m29358j0(m29325L);
                    }
                    AbstractC9028Gz0.m2883h(c6548fC2, androidComposeView, (Function2) m29325L);
                    boolean m29353h2 = c6548fC2.m29353h(gv2);
                    Object m29325L2 = c6548fC2.m29325L();
                    if (m29353h2 || m29325L2 == z81) {
                        m29325L2 = new Ev2(gv2, null);
                        c6548fC2.m29358j0(m29325L2);
                    }
                    AbstractC9028Gz0.m2883h(c6548fC2, androidComposeView, (Function2) m29325L2);
                    AbstractC9028Gz0.m2871b(AbstractC10373bx0.f22174a.mo1432a(set), FB1.m2174x0(-280240369, new Fv2(gv2, this.f4648k, 0), c6548fC2), c6548fC2, 56);
                } else {
                    c6548fC2.m29330R();
                }
                break;
        }
        return Ti2.f14964a;
    }
}
