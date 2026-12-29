package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: yI0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C14020yI0 {

    /* renamed from: a */
    public static final C14020yI0 f61004a = new C14020yI0();

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static KU1 m36053b(KU1 ku1) {
        AbstractC13206tI0 mo3231b;
        InterfaceC11466ig2 mo362r0 = ku1.mo362r0();
        if (mo362r0 instanceof C0257Du) {
            C0257Du c0257Du = (C0257Du) mo362r0;
            Ig2 ig2 = c0257Du.f2983a;
            if (ig2.mo3230a() != Rl2.f13334d) {
                ig2 = null;
            }
            AbstractC11967lk2 mo6344v0 = (ig2 == null || (mo3231b = ig2.mo3231b()) == null) ? null : mo3231b.mo6344v0();
            if (c0257Du.f2984b == null) {
                Ig2 ig22 = c0257Du.f2983a;
                Collection mo1042b = c0257Du.mo1042b();
                ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(mo1042b, 10));
                Iterator it = mo1042b.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AbstractC13206tI0) it.next()).mo6344v0());
                }
                AbstractC10379bz0.m10865q(ig22, "projection");
                c0257Du.f2984b = new C81(ig22, new C1164RR(1, arrayList), (Eg2) null, 8);
            }
            EnumC8599zu enumC8599zu = EnumC8599zu.f62099a;
            C81 c81 = c0257Du.f2984b;
            AbstractC10379bz0.m10862n(c81);
            return new B81(enumC8599zu, c81, mo6344v0, ku1.mo361o0(), ku1.mo363t0(), 32);
        }
        if (!(mo362r0 instanceof C9080Hy0) || !ku1.mo363t0()) {
            return ku1;
        }
        C9080Hy0 c9080Hy0 = (C9080Hy0) mo362r0;
        LinkedHashSet linkedHashSet = c9080Hy0.f6115b;
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(linkedHashSet, 10));
        Iterator it2 = linkedHashSet.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            arrayList2.add(Uv2.m7486U((AbstractC13206tI0) it2.next()));
            z = true;
        }
        if (z) {
            AbstractC13206tI0 abstractC13206tI0 = c9080Hy0.f6114a;
            r3 = abstractC13206tI0 != null ? Uv2.m7486U(abstractC13206tI0) : null;
            arrayList2.isEmpty();
            LinkedHashSet linkedHashSet2 = new LinkedHashSet(arrayList2);
            linkedHashSet2.hashCode();
            C9080Hy0 c9080Hy02 = new C9080Hy0(linkedHashSet2);
            c9080Hy02.f6114a = r3;
            r3 = c9080Hy02;
        }
        if (r3 != null) {
            c9080Hy0 = r3;
        }
        return c9080Hy0.m3389f();
    }

    /* renamed from: a */
    public final AbstractC11967lk2 m36054a(InterfaceC13858xI0 interfaceC13858xI0) {
        AbstractC11967lk2 m31696y;
        AbstractC10379bz0.m10865q(interfaceC13858xI0, "type");
        if (!(interfaceC13858xI0 instanceof AbstractC13206tI0)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        AbstractC11967lk2 mo6344v0 = ((AbstractC13206tI0) interfaceC13858xI0).mo6344v0();
        if (mo6344v0 instanceof KU1) {
            m31696y = m36053b((KU1) mo6344v0);
        } else {
            if (!(mo6344v0 instanceof W80)) {
                throw new NoWhenBranchMatchedException();
            }
            W80 w80 = (W80) mo6344v0;
            KU1 ku1 = w80.f16749c;
            KU1 ku12 = w80.f16748b;
            KU1 m36053b = m36053b(ku12);
            KU1 m36053b2 = m36053b(ku1);
            m31696y = (m36053b == ku12 && m36053b2 == ku1) ? mo6344v0 : AbstractC11621je0.m31696y(m36053b, m36053b2);
        }
        C1391V c1391v = new C1391V(1, this, C14020yI0.class, "prepareType", "prepareType(Lorg/jetbrains/kotlin/types/model/KotlinTypeMarker;)Lorg/jetbrains/kotlin/types/UnwrappedType;", 0, 8);
        AbstractC13206tI0 m29920x = AbstractC11188gw2.m29920x(mo6344v0);
        return AbstractC11188gw2.m29907i0(m31696y, m29920x != null ? (AbstractC13206tI0) c1391v.invoke(m29920x) : null);
    }
}
