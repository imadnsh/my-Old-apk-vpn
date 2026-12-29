package p000;

import java.lang.reflect.Type;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AF1 implements MA0 {
    @Override // p000.InterfaceC10249bA0
    /* renamed from: a */
    public C10590dF1 mo132a(C9576Rc0 c9576Rc0) {
        Object obj;
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        Iterator it = getAnnotations().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (AbstractC10379bz0.m10859k(AbstractC10426cF1.m11011a(AbstractC13019s81.m34065H(AbstractC13019s81.m34059B(((C10590dF1) obj).f43258a))).m32095a(), c9576Rc0)) {
                break;
            }
        }
        return (C10590dF1) obj;
    }

    /* renamed from: b */
    public abstract Type mo133b();

    public final boolean equals(Object obj) {
        return (obj instanceof AF1) && AbstractC10379bz0.m10859k(mo133b(), ((AF1) obj).mo133b());
    }

    public final int hashCode() {
        return mo133b().hashCode();
    }

    public final String toString() {
        return getClass().getName() + ": " + mo133b();
    }
}
