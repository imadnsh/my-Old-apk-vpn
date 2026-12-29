package p000;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import org.apache.commons.p027io.FilenameUtils;

/* renamed from: hO0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC11259hO0 {

    /* renamed from: a */
    public static final HashMap f46245a = new HashMap();

    /* renamed from: b */
    public static final HashMap f46246b = new HashMap();

    /* renamed from: a */
    public static void m30051a(Constructor constructor, WN0 wn0) {
        try {
            AbstractC10379bz0.m10862n(constructor.newInstance(wn0));
            throw new ClassCastException();
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }

    /* renamed from: b */
    public static int m30052b(Class cls) {
        Constructor<?> constructor;
        boolean z;
        HashMap hashMap = f46245a;
        Integer num = (Integer) hashMap.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int i = 1;
        if (cls.getCanonicalName() != null) {
            ArrayList arrayList = null;
            try {
                Package r3 = cls.getPackage();
                String canonicalName = cls.getCanonicalName();
                String name = r3 != null ? r3.getName() : "";
                AbstractC10379bz0.m10862n(name);
                if (name.length() != 0) {
                    AbstractC10379bz0.m10862n(canonicalName);
                    canonicalName = canonicalName.substring(name.length() + 1);
                    AbstractC10379bz0.m10864p(canonicalName, "substring(...)");
                }
                AbstractC10379bz0.m10862n(canonicalName);
                String concat = E12.m1732s0(canonicalName, ".", "_").concat("_LifecycleAdapter");
                if (name.length() != 0) {
                    concat = name + FilenameUtils.EXTENSION_SEPARATOR + concat;
                }
                constructor = Class.forName(concat).getDeclaredConstructor(cls);
                if (!constructor.isAccessible()) {
                    constructor.setAccessible(true);
                }
            } catch (ClassNotFoundException unused) {
                constructor = null;
            } catch (NoSuchMethodException e) {
                throw new RuntimeException(e);
            }
            HashMap hashMap2 = f46246b;
            if (constructor != null) {
                hashMap2.put(cls, Uv2.m7483R(constructor));
            } else {
                C8400wx c8400wx = C8400wx.f60028c;
                HashMap hashMap3 = c8400wx.f60030b;
                Boolean bool = (Boolean) hashMap3.get(cls);
                if (bool != null) {
                    z = bool.booleanValue();
                } else {
                    try {
                        Method[] declaredMethods = cls.getDeclaredMethods();
                        int length = declaredMethods.length;
                        int i2 = 0;
                        while (true) {
                            if (i2 >= length) {
                                hashMap3.put(cls, Boolean.FALSE);
                                z = false;
                                break;
                            }
                            if (((InterfaceC10807ee1) declaredMethods[i2].getAnnotation(InterfaceC10807ee1.class)) != null) {
                                c8400wx.m35546a(cls, declaredMethods);
                                z = true;
                                break;
                            }
                            i2++;
                        }
                    } catch (NoClassDefFoundError e2) {
                        throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e2);
                    }
                }
                if (!z) {
                    Class superclass = cls.getSuperclass();
                    if (superclass != null && WN0.class.isAssignableFrom(superclass)) {
                        AbstractC10379bz0.m10862n(superclass);
                        if (m30052b(superclass) != 1) {
                            Object obj = hashMap2.get(superclass);
                            AbstractC10379bz0.m10862n(obj);
                            arrayList = new ArrayList((Collection) obj);
                        }
                    }
                    C6732i1 m33297y = AbstractC12586pY0.m33297y(cls.getInterfaces());
                    while (true) {
                        if (m33297y.hasNext()) {
                            Class cls2 = (Class) m33297y.next();
                            if (cls2 != null && WN0.class.isAssignableFrom(cls2)) {
                                AbstractC10379bz0.m10862n(cls2);
                                if (m30052b(cls2) == 1) {
                                    break;
                                }
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                Object obj2 = hashMap2.get(cls2);
                                AbstractC10379bz0.m10862n(obj2);
                                arrayList.addAll((Collection) obj2);
                            }
                        } else if (arrayList != null) {
                            hashMap2.put(cls, arrayList);
                        }
                    }
                }
            }
            i = 2;
        }
        hashMap.put(cls, Integer.valueOf(i));
        return i;
    }
}
