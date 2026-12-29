package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* renamed from: uQ1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC13386uQ1 extends AbstractC13549vQ1 {
    /* renamed from: f0 */
    public static InterfaceC12571pQ1 m34889f0(Iterator it) {
        AbstractC10379bz0.m10865q(it, "<this>");
        return new C1082QD(new C7826oi(it, 4));
    }

    /* renamed from: g0 */
    public static int m34890g0(InterfaceC12571pQ1 interfaceC12571pQ1) {
        Iterator it = interfaceC12571pQ1.iterator();
        int i = 0;
        while (it.hasNext()) {
            it.next();
            i++;
            if (i < 0) {
                Uv2.m7521o0();
                throw null;
            }
        }
        return i;
    }

    /* renamed from: h0 */
    public static InterfaceC12571pQ1 m34891h0(InterfaceC12571pQ1 interfaceC12571pQ1, int i) {
        if (i >= 0) {
            return i == 0 ? interfaceC12571pQ1 : interfaceC12571pQ1 instanceof InterfaceC0773LX ? ((InterfaceC0773LX) interfaceC12571pQ1).mo2654a(i) : new C0434GX(interfaceC12571pQ1, i, 0);
        }
        throw new IllegalArgumentException(GD0.m2526h(i, "Requested element count ", " is less than zero.").toString());
    }

    /* renamed from: i0 */
    public static U70 m34892i0(InterfaceC12571pQ1 interfaceC12571pQ1, Function1 function1) {
        AbstractC10379bz0.m10865q(function1, "predicate");
        return new U70(interfaceC12571pQ1, true, function1);
    }

    /* renamed from: j0 */
    public static Object m34893j0(InterfaceC12571pQ1 interfaceC12571pQ1) {
        Iterator it = interfaceC12571pQ1.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    /* renamed from: k0 */
    public static final U80 m34894k0(InterfaceC12571pQ1 interfaceC12571pQ1) {
        NL1 nl1 = new NL1(17);
        if (!(interfaceC12571pQ1 instanceof Pd2)) {
            return new U80(interfaceC12571pQ1, new C13855xG1(2), nl1);
        }
        Pd2 pd2 = (Pd2) interfaceC12571pQ1;
        return new U80(pd2.f11726a, pd2.f11727b, nl1);
    }

    /* renamed from: l0 */
    public static InterfaceC12571pQ1 m34895l0(InterfaceC13254te0 interfaceC13254te0) {
        return new C1082QD(new B70(interfaceC13254te0, new C1689ZV(interfaceC13254te0, 4)));
    }

    /* renamed from: m0 */
    public static InterfaceC12571pQ1 m34896m0(Object obj, Function1 function1) {
        AbstractC10379bz0.m10865q(function1, "nextFunction");
        return obj == null ? C13809x00.f60063a : new B70(new KN1(obj, 1), function1);
    }

    /* renamed from: n0 */
    public static String m34897n0(InterfaceC12571pQ1 interfaceC12571pQ1, String str, C0301Eb c0301Eb, int i) {
        if ((i & 32) != 0) {
            c0301Eb = null;
        }
        AbstractC10379bz0.m10865q(interfaceC12571pQ1, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i2 = 0;
        for (Object obj : interfaceC12571pQ1) {
            i2++;
            if (i2 > 1) {
                sb.append((CharSequence) str);
            }
            AbstractC13032sC2.m34184h(sb, obj, c0301Eb);
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    /* renamed from: o0 */
    public static Pd2 m34898o0(InterfaceC12571pQ1 interfaceC12571pQ1, Function1 function1) {
        AbstractC10379bz0.m10865q(interfaceC12571pQ1, "<this>");
        AbstractC10379bz0.m10865q(function1, "transform");
        return new Pd2(interfaceC12571pQ1, function1);
    }

    /* renamed from: p0 */
    public static U70 m34899p0(InterfaceC12571pQ1 interfaceC12571pQ1, Function1 function1) {
        return new U70(new Pd2(interfaceC12571pQ1, function1), false, new NL1(18));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: q0 */
    public static InterfaceC12571pQ1 m34900q0(C7826oi c7826oi, int i) {
        if (i >= 0) {
            return i == 0 ? C13809x00.f60063a : c7826oi instanceof InterfaceC0773LX ? ((InterfaceC0773LX) c7826oi).mo2655b(i) : new C0434GX(c7826oi, i, 1);
        }
        throw new IllegalArgumentException(GD0.m2526h(i, "Requested element count ", " is less than zero.").toString());
    }

    /* renamed from: r0 */
    public static List m34901r0(InterfaceC12571pQ1 interfaceC12571pQ1) {
        Iterator it = interfaceC12571pQ1.iterator();
        if (!it.hasNext()) {
            return C12994s00.f56619a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return Uv2.m7483R(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    /* renamed from: s0 */
    public static Set m34902s0(InterfaceC12571pQ1 interfaceC12571pQ1) {
        Iterator it = interfaceC12571pQ1.iterator();
        if (!it.hasNext()) {
            return C13972y00.f60869a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return AbstractC13019s81.m34095f0(next);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(next);
        while (it.hasNext()) {
            linkedHashSet.add(it.next());
        }
        return linkedHashSet;
    }
}
