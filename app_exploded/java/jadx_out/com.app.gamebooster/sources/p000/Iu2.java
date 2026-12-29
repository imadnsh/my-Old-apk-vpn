package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Iu2 extends P32 implements Function2 {

    /* renamed from: f */
    public int f6686f;

    /* renamed from: g */
    public final /* synthetic */ C12835r11 f6687g;

    /* renamed from: h */
    public final /* synthetic */ C12655pv2 f6688h;

    /* renamed from: i */
    public final /* synthetic */ InterfaceC9957Yd1 f6689i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Iu2(C12835r11 c12835r11, C12655pv2 c12655pv2, InterfaceC9957Yd1 interfaceC9957Yd1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f6687g = c12835r11;
        this.f6688h = c12655pv2;
        this.f6689i = interfaceC9957Yd1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new Iu2(this.f6687g, this.f6688h, this.f6689i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Iu2) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        C12655pv2 c12655pv2;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f6686f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C12835r11 c12835r11 = this.f6687g;
            c12835r11.getClass();
            List list = c12835r11.f55907a;
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                c12655pv2 = this.f6688h;
                if (!hasNext) {
                    break;
                }
                Object next = it.next();
                if (((AbstractC1405VD) next).mo7600b(c12655pv2)) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                AbstractC1405VD abstractC1405VD = (AbstractC1405VD) it2.next();
                abstractC1405VD.getClass();
                arrayList2.add(new C8130st(new C1342UD(abstractC1405VD, null), C12505p00.f54523a, -2, EnumC6392cr.f42842a));
            }
            InterfaceC13999y90 m1108u = C90.m1108u(new C6556fK((InterfaceC13999y90[]) AbstractC8207tz.m34825u1(arrayList2).toArray(new InterfaceC13999y90[0]), 3));
            Q90 q90 = new Q90(12, this.f6689i, c12655pv2);
            this.f6686f = 1;
            if (m1108u.collect(q90, this) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        return Ti2.f14964a;
    }
}
