package p000;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: sP0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class C13057sP0 implements Function2 {

    /* renamed from: a */
    public final /* synthetic */ int f56977a;

    /* renamed from: b */
    public final /* synthetic */ Function2 f56978b;

    public /* synthetic */ C13057sP0(Function2 function2, int i) {
        this.f56977a = i;
        this.f56978b = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC13213tL1 interfaceC13213tL1;
        switch (this.f56977a) {
            case 0:
                LL1 ll1 = (LL1) obj;
                List list = (List) this.f56978b.invoke(ll1, obj2);
                List list2 = list;
                int size = list2.size();
                for (int i = 0; i < size; i++) {
                    Object obj3 = list.get(i);
                    if (obj3 != null && (interfaceC13213tL1 = ((C12561pL1) ll1).f54739b) != null && !interfaceC13213tL1.mo1166c(obj3)) {
                        throw new IllegalArgumentException(("item at index " + i + " can't be saved: " + obj3).toString());
                    }
                }
                if (list2.isEmpty()) {
                    return null;
                }
                return new ArrayList(list2);
            case 1:
                C9765Up1 c9765Up1 = (C9765Up1) obj;
                C13089sd1 c13089sd1 = (C13089sd1) obj2;
                AbstractC10379bz0.m10865q(c9765Up1, "change");
                c9765Up1.m7423a();
                this.f56978b.invoke(Float.valueOf(Float.intBitsToFloat((int) (c13089sd1.f57104a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (c13089sd1.f57104a & 4294967295L))));
                break;
            default:
                C9765Up1 c9765Up12 = (C9765Up1) obj;
                C13089sd1 c13089sd12 = (C13089sd1) obj2;
                AbstractC10379bz0.m10865q(c9765Up12, "change");
                c9765Up12.m7423a();
                this.f56978b.invoke(Float.valueOf(Float.intBitsToFloat((int) (c13089sd12.f57104a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (c13089sd12.f57104a & 4294967295L))));
                break;
        }
        return Ti2.f14964a;
    }
}
