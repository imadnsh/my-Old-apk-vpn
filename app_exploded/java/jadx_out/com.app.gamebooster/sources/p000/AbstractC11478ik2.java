package p000;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Pair;

/* renamed from: ik2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC11478ik2 {

    /* renamed from: a */
    public static final Set f47292a;

    /* renamed from: b */
    public static final HashMap f47293b;

    /* renamed from: c */
    public static final HashMap f47294c;

    /* renamed from: d */
    public static final LinkedHashSet f47295d;

    static {
        EnumC11315hk2[] values = EnumC11315hk2.values();
        ArrayList arrayList = new ArrayList(values.length);
        for (EnumC11315hk2 enumC11315hk2 : values) {
            arrayList.add(enumC11315hk2.f46557b);
        }
        f47292a = AbstractC8207tz.m34829y1(arrayList);
        EnumC11152gk2[] values2 = EnumC11152gk2.values();
        ArrayList arrayList2 = new ArrayList(values2.length);
        for (EnumC11152gk2 enumC11152gk2 : values2) {
            arrayList2.add(enumC11152gk2.f45801a);
        }
        AbstractC8207tz.m34829y1(arrayList2);
        f47293b = new HashMap();
        f47294c = new HashMap();
        AbstractC10949fW0.m29436i0(new Pair(EnumC11152gk2.f45796b, C12352o41.m32908e("ubyteArrayOf")), new Pair(EnumC11152gk2.f45797c, C12352o41.m32908e("ushortArrayOf")), new Pair(EnumC11152gk2.f45798d, C12352o41.m32908e("uintArrayOf")), new Pair(EnumC11152gk2.f45799e, C12352o41.m32908e("ulongArrayOf")));
        EnumC11315hk2[] values3 = EnumC11315hk2.values();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (EnumC11315hk2 enumC11315hk22 : values3) {
            linkedHashSet.add(enumC11315hk22.f46558c.m32099f());
        }
        f47295d = linkedHashSet;
        for (EnumC11315hk2 enumC11315hk23 : EnumC11315hk2.values()) {
            HashMap hashMap = f47293b;
            C7576kx c7576kx = enumC11315hk23.f46558c;
            C7576kx c7576kx2 = enumC11315hk23.f46556a;
            hashMap.put(c7576kx, c7576kx2);
            f47294c.put(c7576kx2, enumC11315hk23.f46558c);
        }
    }

    /* renamed from: a */
    public static final boolean m30371a(AbstractC13206tI0 abstractC13206tI0) {
        InterfaceC8602zx mo1043c;
        if (Ug2.m7399l(abstractC13206tI0) || (mo1043c = abstractC13206tI0.mo362r0().mo1043c()) == null) {
            return false;
        }
        InterfaceC7602lM mo521f = mo1043c.mo521f();
        return (mo521f instanceof InterfaceC9753Uj1) && AbstractC10379bz0.m10859k(((AbstractC9807Vj1) ((InterfaceC9753Uj1) mo521f)).f16453f, GZ1.f5082l) && f47292a.contains(mo1043c.getName());
    }
}
