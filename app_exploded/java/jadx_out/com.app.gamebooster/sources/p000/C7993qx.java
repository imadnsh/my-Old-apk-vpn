package p000;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: qx */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7993qx implements XD0, InterfaceC1387Uw {

    /* renamed from: b */
    public static final Map f55862b;

    /* renamed from: a */
    public final Class f55863a;

    static {
        List m7484S = Uv2.m7484S(InterfaceC13254te0.class, Function1.class, Function2.class, InterfaceC9040He0.class, InterfaceC9094Ie0.class, InterfaceC9148Je0.class, InterfaceC9202Ke0.class, InterfaceC9256Le0.class, InterfaceC9310Me0.class, InterfaceC9364Ne0.class, InterfaceC13417ue0.class, InterfaceC13580ve0.class, InterfaceC11624jf0.class, InterfaceC13743we0.class, InterfaceC13906xe0.class, InterfaceC14068ye0.class, InterfaceC14230ze0.class, InterfaceC8662Ae0.class, InterfaceC8716Be0.class, InterfaceC8770Ce0.class, InterfaceC8878Ee0.class, InterfaceC8932Fe0.class, InterfaceC11624jf0.class);
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m7484S, 10));
        int i = 0;
        for (Object obj : m7484S) {
            int i2 = i + 1;
            if (i < 0) {
                Uv2.m7523p0();
                throw null;
            }
            arrayList.add(new Pair((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        f55862b = AbstractC10949fW0.m29447t0(arrayList);
    }

    public C7993qx(Class cls) {
        AbstractC10379bz0.m10865q(cls, "jClass");
        this.f55863a = cls;
    }

    @Override // p000.InterfaceC1387Uw
    /* renamed from: a */
    public final Class mo6978a() {
        return this.f55863a;
    }

    @Override // p000.XD0
    /* renamed from: b */
    public final List mo8164b() {
        throw new C12717qI0();
    }

    @Override // p000.XD0
    /* renamed from: d */
    public final Collection mo8165d() {
        throw new C12717qI0();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C7993qx) && AbstractC13019s81.m34066I(this).equals(AbstractC13019s81.m34066I((XD0) obj));
    }

    @Override // p000.XD0
    /* renamed from: g */
    public final boolean mo8166g(Object obj) {
        Class cls = this.f55863a;
        AbstractC10379bz0.m10865q(cls, "jClass");
        Map map = f55862b;
        AbstractC10379bz0.m10863o(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            return Cg2.m1312a0(num.intValue(), obj);
        }
        if (cls.isPrimitive()) {
            cls = AbstractC13019s81.m34066I(AbstractC13019s81.m34068K(cls));
        }
        return cls.isInstance(obj);
    }

    @Override // p000.RD0
    public final List getAnnotations() {
        throw new C12717qI0();
    }

    @Override // p000.XD0
    /* renamed from: h */
    public final String mo8167h() {
        String m33282j;
        Class cls = this.f55863a;
        AbstractC10379bz0.m10865q(cls, "jClass");
        String str = null;
        if (cls.isAnonymousClass() || cls.isLocalClass()) {
            return null;
        }
        if (!cls.isArray()) {
            String m33282j2 = AbstractC12586pY0.m33282j(cls.getName());
            return m33282j2 == null ? cls.getCanonicalName() : m33282j2;
        }
        Class<?> componentType = cls.getComponentType();
        if (componentType.isPrimitive() && (m33282j = AbstractC12586pY0.m33282j(componentType.getName())) != null) {
            str = m33282j.concat("Array");
        }
        return str == null ? "kotlin.Array" : str;
    }

    @Override // p000.XD0
    public final int hashCode() {
        return AbstractC13019s81.m34066I(this).hashCode();
    }

    @Override // p000.XD0
    /* renamed from: i */
    public final String mo8168i() {
        String m33266I;
        Class cls = this.f55863a;
        AbstractC10379bz0.m10865q(cls, "jClass");
        String str = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            if (!cls.isArray()) {
                String m33266I2 = AbstractC12586pY0.m33266I(cls.getName());
                return m33266I2 == null ? cls.getSimpleName() : m33266I2;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (m33266I = AbstractC12586pY0.m33266I(componentType.getName())) != null) {
                str = m33266I.concat("Array");
            }
            return str == null ? "Array" : str;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return AbstractC13814x12.m35617c1(simpleName, enclosingMethod.getName() + '$');
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            return AbstractC13814x12.m35616b1('$', simpleName, simpleName);
        }
        return AbstractC13814x12.m35617c1(simpleName, enclosingConstructor.getName() + '$');
    }

    @Override // p000.XD0
    /* renamed from: l */
    public final boolean mo8169l() {
        throw new C12717qI0();
    }

    public final String toString() {
        return this.f55863a + " (Kotlin reflection is not available)";
    }
}
