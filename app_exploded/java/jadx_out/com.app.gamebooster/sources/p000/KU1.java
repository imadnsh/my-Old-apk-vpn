package p000;

import com.ironsource.C5126m4;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class KU1 extends AbstractC11967lk2 implements MU1, InterfaceC10487cg2 {
    @Override // p000.AbstractC11967lk2
    /* renamed from: A0, reason: merged with bridge method [inline-methods] */
    public abstract KU1 mo1476y0(C10651dg2 c10651dg2);

    public String toString() {
        StringBuilder sb = new StringBuilder();
        Iterator it = getAnnotations().iterator();
        while (it.hasNext()) {
            String[] strArr = {C5126m4.j.f36037d, C0095BR.f1060e.m598x((InterfaceC0569Id) it.next(), null), "] "};
            for (int i = 0; i < 3; i++) {
                sb.append(strArr[i]);
            }
        }
        sb.append(mo362r0());
        if (!mo360l0().isEmpty()) {
            AbstractC8207tz.m34801W0(mo360l0(), sb, ", ", "<", ">", null, 112);
        }
        if (mo363t0()) {
            sb.append("?");
        }
        return sb.toString();
    }

    @Override // p000.AbstractC11967lk2
    /* renamed from: z0, reason: merged with bridge method [inline-methods] */
    public abstract KU1 mo365w0(boolean z);
}
