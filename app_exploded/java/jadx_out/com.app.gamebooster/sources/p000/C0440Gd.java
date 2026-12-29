package p000;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* renamed from: Gd */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0440Gd implements InvocationHandler {

    /* renamed from: a */
    public final Class f5143a;

    /* renamed from: b */
    public final Map f5144b;

    /* renamed from: c */
    public final C13497v42 f5145c;

    /* renamed from: d */
    public final C13497v42 f5146d;

    /* renamed from: e */
    public final List f5147e;

    public C0440Gd(Class cls, Map map, C13497v42 c13497v42, C13497v42 c13497v422, List list) {
        this.f5143a = cls;
        this.f5144b = map;
        this.f5145c = c13497v42;
        this.f5146d = c13497v422;
        this.f5147e = list;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        boolean m10859k;
        boolean z;
        String name = method.getName();
        Class cls = this.f5143a;
        if (name != null) {
            int hashCode = name.hashCode();
            if (hashCode != -1776922004) {
                if (hashCode != 147696667) {
                    if (hashCode == 1444986633 && name.equals("annotationType")) {
                        return cls;
                    }
                } else if (name.equals("hashCode")) {
                    return Integer.valueOf(((Number) this.f5146d.getValue()).intValue());
                }
            } else if (name.equals("toString")) {
                return (String) this.f5145c.getValue();
            }
        }
        boolean m10859k2 = AbstractC10379bz0.m10859k(name, "equals");
        Map map = this.f5144b;
        boolean z2 = false;
        if (!m10859k2 || objArr == null || objArr.length != 1) {
            if (map.containsKey(name)) {
                return map.get(name);
            }
            StringBuilder sb = new StringBuilder("Method is not supported: ");
            sb.append(method);
            sb.append(" (args: ");
            if (objArr == null) {
                objArr = new Object[0];
            }
            sb.append(AbstractC7626li.m32278P0(objArr));
            sb.append(')');
            throw new C12554pI0(sb.toString());
        }
        Object m32272J0 = AbstractC7626li.m32272J0(objArr);
        Annotation annotation = m32272J0 instanceof Annotation ? (Annotation) m32272J0 : null;
        if (AbstractC10379bz0.m10859k(annotation != null ? AbstractC13019s81.m34065H(AbstractC13019s81.m34059B(annotation)) : null, cls)) {
            List<Method> list = this.f5147e;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (Method method2 : list) {
                    Object obj2 = map.get(method2.getName());
                    Object invoke = method2.invoke(m32272J0, null);
                    if (obj2 instanceof boolean[]) {
                        AbstractC10379bz0.m10863o(invoke, "null cannot be cast to non-null type kotlin.BooleanArray");
                        m10859k = Arrays.equals((boolean[]) obj2, (boolean[]) invoke);
                    } else if (obj2 instanceof char[]) {
                        AbstractC10379bz0.m10863o(invoke, "null cannot be cast to non-null type kotlin.CharArray");
                        m10859k = Arrays.equals((char[]) obj2, (char[]) invoke);
                    } else if (obj2 instanceof byte[]) {
                        AbstractC10379bz0.m10863o(invoke, "null cannot be cast to non-null type kotlin.ByteArray");
                        m10859k = Arrays.equals((byte[]) obj2, (byte[]) invoke);
                    } else if (obj2 instanceof short[]) {
                        AbstractC10379bz0.m10863o(invoke, "null cannot be cast to non-null type kotlin.ShortArray");
                        m10859k = Arrays.equals((short[]) obj2, (short[]) invoke);
                    } else if (obj2 instanceof int[]) {
                        AbstractC10379bz0.m10863o(invoke, "null cannot be cast to non-null type kotlin.IntArray");
                        m10859k = Arrays.equals((int[]) obj2, (int[]) invoke);
                    } else if (obj2 instanceof float[]) {
                        AbstractC10379bz0.m10863o(invoke, "null cannot be cast to non-null type kotlin.FloatArray");
                        m10859k = Arrays.equals((float[]) obj2, (float[]) invoke);
                    } else if (obj2 instanceof long[]) {
                        AbstractC10379bz0.m10863o(invoke, "null cannot be cast to non-null type kotlin.LongArray");
                        m10859k = Arrays.equals((long[]) obj2, (long[]) invoke);
                    } else if (obj2 instanceof double[]) {
                        AbstractC10379bz0.m10863o(invoke, "null cannot be cast to non-null type kotlin.DoubleArray");
                        m10859k = Arrays.equals((double[]) obj2, (double[]) invoke);
                    } else if (obj2 instanceof Object[]) {
                        AbstractC10379bz0.m10863o(invoke, "null cannot be cast to non-null type kotlin.Array<*>");
                        m10859k = Arrays.equals((Object[]) obj2, (Object[]) invoke);
                    } else {
                        m10859k = AbstractC10379bz0.m10859k(obj2, invoke);
                    }
                    if (!m10859k) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            if (z) {
                z2 = true;
            }
        }
        return Boolean.valueOf(z2);
    }
}
