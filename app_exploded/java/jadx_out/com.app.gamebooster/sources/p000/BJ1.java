package p000;

import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class BJ1 extends AbstractC13045sJ0 {

    /* renamed from: c */
    public static final BJ1 f972c = new BJ1("Undefined intrinsics block and it is required", 0);

    /* renamed from: b */
    public final /* synthetic */ int f973b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BJ1(String str, int i) {
        super(str);
        this.f973b = i;
    }

    @Override // p000.InterfaceC12255nX0
    /* renamed from: measure-3p2s80s, reason: not valid java name */
    public final InterfaceC12420oX0 mo36418measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, List list, long j) {
        switch (this.f973b) {
            case 0:
                int size = list.size();
                C13157t00 c13157t00 = C13157t00.f57499a;
                if (size == 0) {
                    return interfaceC12584pX0.mo3059R(C7945qE.m33515j(j), C7945qE.m33514i(j), c13157t00, C9267Lj1.f8858v);
                }
                if (size == 1) {
                    AbstractC10837eo1 mo936P = ((InterfaceC11440iX0) list.get(0)).mo936P(j);
                    return interfaceC12584pX0.mo3059R(AbstractC8158tE.m34617g(mo936P.f44409a, j), AbstractC8158tE.m34616f(mo936P.f44410b, j), c13157t00, new C7515k8(mo936P, 6));
                }
                ArrayList arrayList = new ArrayList(list.size());
                int size2 = list.size();
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < size2; i3++) {
                    AbstractC10837eo1 mo936P2 = ((InterfaceC11440iX0) list.get(i3)).mo936P(j);
                    i = Math.max(mo936P2.f44409a, i);
                    i2 = Math.max(mo936P2.f44410b, i2);
                    arrayList.add(mo936P2);
                }
                return interfaceC12584pX0.mo3059R(AbstractC8158tE.m34617g(i, j), AbstractC8158tE.m34616f(i2, j), c13157t00, new C6675h9(3, arrayList));
            default:
                throw new IllegalStateException("Undefined measure and it is required");
        }
    }
}
