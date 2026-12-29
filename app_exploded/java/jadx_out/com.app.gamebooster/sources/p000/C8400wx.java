package p000;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* renamed from: wx */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8400wx {

    /* renamed from: c */
    public static final C8400wx f60028c = new C8400wx();

    /* renamed from: a */
    public final HashMap f60029a = new HashMap();

    /* renamed from: b */
    public final HashMap f60030b = new HashMap();

    /* renamed from: b */
    public static void m35545b(HashMap hashMap, C8337vx c8337vx, EN0 en0, Class cls) {
        EN0 en02 = (EN0) hashMap.get(c8337vx);
        if (en02 == null || en0 == en02) {
            if (en02 == null) {
                hashMap.put(c8337vx, en0);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + c8337vx.f59413b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + en02 + ", new value " + en0);
    }

    /* renamed from: a */
    public final C8270ux m35546a(Class cls, Method[] methodArr) {
        int i;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.f60029a;
        if (superclass != null) {
            C8270ux c8270ux = (C8270ux) hashMap2.get(superclass);
            if (c8270ux == null) {
                c8270ux = m35546a(superclass, null);
            }
            hashMap.putAll(c8270ux.f58730b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            C8270ux c8270ux2 = (C8270ux) hashMap2.get(cls2);
            if (c8270ux2 == null) {
                c8270ux2 = m35546a(cls2, null);
            }
            for (Map.Entry entry : c8270ux2.f58730b.entrySet()) {
                m35545b(hashMap, (C8337vx) entry.getKey(), (EN0) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            InterfaceC10807ee1 interfaceC10807ee1 = (InterfaceC10807ee1) method.getAnnotation(InterfaceC10807ee1.class);
            if (interfaceC10807ee1 != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!XN0.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i = 1;
                }
                EN0 value = interfaceC10807ee1.value();
                if (parameterTypes.length > 1) {
                    if (!EN0.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (value != EN0.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                m35545b(hashMap, new C8337vx(method, i), value, cls);
                z = true;
            }
        }
        C8270ux c8270ux3 = new C8270ux(hashMap);
        hashMap2.put(cls, c8270ux3);
        this.f60030b.put(cls, Boolean.valueOf(z));
        return c8270ux3;
    }
}
