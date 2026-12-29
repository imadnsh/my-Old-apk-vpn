package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class WK0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f16850a;

    /* renamed from: b */
    public final YK0 f16851b;

    public /* synthetic */ WK0(YK0 yk0, int i) {
        this.f16850a = i;
        this.f16851b = yk0;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f16850a) {
            case 0:
                Class<?>[] declaredClasses = this.f16851b.f18486o.f53079a.getDeclaredClasses();
                AbstractC10379bz0.m10864p(declaredClasses, "getDeclaredClasses(...)");
                return AbstractC8207tz.m34829y1(AbstractC13386uQ1.m34901r0(AbstractC13386uQ1.m34899p0(new U70(AbstractC7626li.m32283b0(declaredClasses), false, C10.f1510D), C10.f1511E)));
            case 1:
                Collection m32658b = this.f16851b.f18486o.m32658b();
                ArrayList arrayList = new ArrayList();
                for (Object obj : m32658b) {
                    if (((C13201tF1) obj).f57630a.isEnumConstant()) {
                        arrayList.add(obj);
                    }
                }
                int m29786e0 = AbstractC11112gW0.m29786e0(AbstractC8272uz.m35021t0(arrayList, 10));
                if (m29786e0 < 16) {
                    m29786e0 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(m29786e0);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    linkedHashMap.put(((C13201tF1) next).m35104c(), next);
                }
                return linkedHashMap;
            default:
                YK0 yk0 = this.f16851b;
                return AbstractC11920lS1.m32220t0(yk0.mo386a(), yk0.mo390g());
        }
    }
}
