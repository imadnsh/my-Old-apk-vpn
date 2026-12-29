package p000;

import java.util.List;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EJ0 extends AbstractC13045sJ0 {

    /* renamed from: b */
    public final /* synthetic */ HJ0 f3284b;

    /* renamed from: c */
    public final /* synthetic */ Function2 f3285c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EJ0(HJ0 hj0, Function2 function2, String str) {
        super(str);
        this.f3284b = hj0;
        this.f3285c = function2;
    }

    @Override // p000.InterfaceC12255nX0
    /* renamed from: measure-3p2s80s */
    public final InterfaceC12420oX0 mo36418measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, List list, long j) {
        HJ0 hj0 = this.f3284b;
        CJ0 cj0 = hj0.f5618h;
        cj0.f1782a = interfaceC12584pX0.getLayoutDirection();
        cj0.f1783b = interfaceC12584pX0.getDensity();
        cj0.f1784c = interfaceC12584pX0.mo498d0();
        boolean mo1144z = interfaceC12584pX0.mo1144z();
        Function2 function2 = this.f3285c;
        if (mo1144z || hj0.f5611a.f20671i == null) {
            hj0.f5614d = 0;
            InterfaceC12420oX0 interfaceC12420oX0 = (InterfaceC12420oX0) function2.invoke(cj0, new C7945qE(j));
            return new DJ0(interfaceC12420oX0, hj0, hj0.f5614d, interfaceC12420oX0, 1);
        }
        hj0.f5615e = 0;
        InterfaceC12420oX0 interfaceC12420oX02 = (InterfaceC12420oX0) function2.invoke(hj0.f5619i, new C7945qE(j));
        return new DJ0(interfaceC12420oX02, hj0, hj0.f5615e, interfaceC12420oX02, 0);
    }
}
