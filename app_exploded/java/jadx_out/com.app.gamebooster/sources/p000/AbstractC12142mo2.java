package p000;

import android.view.View;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewManager;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* renamed from: mo2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC12142mo2 {

    /* renamed from: a */
    public static final HashMap f52755a = new HashMap();

    /* renamed from: b */
    public static final HashMap f52756b = new HashMap();

    /* renamed from: a */
    public static AbstractC11979lo2 m32540a(InterfaceC13680wB1 interfaceC13680wB1, Method method, Class cls) {
        String str = "mixed";
        if (cls == Dynamic.class) {
            return new C11164go2(interfaceC13680wB1, str, method, 4);
        }
        if (cls == Boolean.TYPE) {
            return new C11327ho2(interfaceC13680wB1, method, interfaceC13680wB1.defaultBoolean());
        }
        if (cls == Integer.TYPE) {
            return "Color".equals(interfaceC13680wB1.customType()) ? new C11490io2(interfaceC13680wB1, method, interfaceC13680wB1.defaultInt(), 0) : new C11490io2(interfaceC13680wB1, method, interfaceC13680wB1.defaultInt(), 1);
        }
        if (cls == Float.TYPE) {
            return new C11816ko2(interfaceC13680wB1, method, interfaceC13680wB1.defaultFloat());
        }
        if (cls == Double.TYPE) {
            return new C11653jo2(interfaceC13680wB1, method, interfaceC13680wB1.defaultDouble());
        }
        if (cls == String.class) {
            return new C11164go2(interfaceC13680wB1, "String", method, 6);
        }
        if (cls == Boolean.class) {
            return new C11164go2(interfaceC13680wB1, "boolean", method, 1);
        }
        if (cls == Integer.class) {
            return "Color".equals(interfaceC13680wB1.customType()) ? new C11164go2(interfaceC13680wB1, str, method, 2) : new C11164go2(interfaceC13680wB1, "number", method, 3);
        }
        if (cls == ReadableArray.class) {
            return new C11164go2(interfaceC13680wB1, "Array", method, 0);
        }
        if (cls == ReadableMap.class) {
            return new C11164go2(interfaceC13680wB1, "Map", method, 5);
        }
        throw new RuntimeException("Unrecognized type: " + cls + " for method: " + method.getDeclaringClass().getName() + "#" + method.getName());
    }

    /* renamed from: b */
    public static void m32541b(InterfaceC13843xB1 interfaceC13843xB1, Method method, Class cls, HashMap hashMap) {
        String str;
        String[] names = interfaceC13843xB1.names();
        String str2 = "mixed";
        if (cls == Dynamic.class) {
            for (int i = 0; i < names.length; i++) {
                hashMap.put(names[i], new C11164go2(interfaceC13843xB1, str2, method, i, 4));
            }
            return;
        }
        String str3 = "Color";
        if (cls == Integer.TYPE) {
            for (int i2 = 0; i2 < names.length; i2++) {
                if ("Color".equals(interfaceC13843xB1.customType())) {
                    hashMap.put(names[i2], new C11490io2(interfaceC13843xB1, method, i2, interfaceC13843xB1.defaultInt(), 0));
                } else {
                    hashMap.put(names[i2], new C11490io2(interfaceC13843xB1, method, i2, interfaceC13843xB1.defaultInt(), 1));
                }
            }
            return;
        }
        if (cls == Float.TYPE) {
            for (int i3 = 0; i3 < names.length; i3++) {
                hashMap.put(names[i3], new C11816ko2(interfaceC13843xB1, method, i3, interfaceC13843xB1.defaultFloat()));
            }
            return;
        }
        InterfaceC13843xB1 interfaceC13843xB12 = interfaceC13843xB1;
        Method method2 = method;
        if (cls == Double.TYPE) {
            int i4 = 0;
            while (i4 < names.length) {
                hashMap.put(names[i4], new C11653jo2(interfaceC13843xB12, method2, i4, interfaceC13843xB12.defaultDouble()));
                i4++;
                interfaceC13843xB12 = interfaceC13843xB1;
                method2 = method;
            }
            return;
        }
        if (cls != Integer.class) {
            throw new RuntimeException("Unrecognized type: " + cls + " for method: " + method.getDeclaringClass().getName() + "#" + method.getName());
        }
        int i5 = 0;
        while (i5 < names.length) {
            if (str3.equals(interfaceC13843xB1.customType())) {
                str = str3;
                hashMap.put(names[i5], new C11164go2(interfaceC13843xB1, str2, method, i5, 2));
            } else {
                str = str3;
                hashMap.put(names[i5], new C11164go2(interfaceC13843xB1, "number", method, i5, 3));
            }
            i5++;
            str3 = str;
        }
    }

    /* renamed from: c */
    public static Map m32542c(Class cls) {
        if (cls != null) {
            for (Class<?> cls2 : cls.getInterfaces()) {
                if (cls2 != InterfaceC10746eC1.class) {
                }
            }
            HashMap hashMap = f52755a;
            Map map = (Map) hashMap.get(cls);
            if (map != null) {
                return map;
            }
            HashMap hashMap2 = new HashMap(m32542c(cls.getSuperclass()));
            for (Method method : cls.getDeclaredMethods()) {
                InterfaceC13680wB1 interfaceC13680wB1 = (InterfaceC13680wB1) method.getAnnotation(InterfaceC13680wB1.class);
                if (interfaceC13680wB1 != null) {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    if (parameterTypes.length != 1) {
                        throw new RuntimeException("Wrong number of args for prop setter: " + cls.getName() + "#" + method.getName());
                    }
                    hashMap2.put(interfaceC13680wB1.name(), m32540a(interfaceC13680wB1, method, parameterTypes[0]));
                }
                InterfaceC13843xB1 interfaceC13843xB1 = (InterfaceC13843xB1) method.getAnnotation(InterfaceC13843xB1.class);
                if (interfaceC13843xB1 != null) {
                    Class<?>[] parameterTypes2 = method.getParameterTypes();
                    if (parameterTypes2.length != 2) {
                        throw new RuntimeException("Wrong number of args for group prop setter: " + cls.getName() + "#" + method.getName());
                    }
                    if (parameterTypes2[0] != Integer.TYPE) {
                        throw new RuntimeException("Second argument should be property index: " + cls.getName() + "#" + method.getName());
                    }
                    m32541b(interfaceC13843xB1, method, parameterTypes2[1], hashMap2);
                }
            }
            hashMap.put(cls, hashMap2);
            return hashMap2;
        }
        return f52756b;
    }

    /* renamed from: d */
    public static Map m32543d(Class cls) {
        if (cls == ViewManager.class) {
            return f52756b;
        }
        HashMap hashMap = f52755a;
        Map map = (Map) hashMap.get(cls);
        if (map != null) {
            return map;
        }
        HashMap hashMap2 = new HashMap(m32543d(cls.getSuperclass()));
        for (Method method : cls.getDeclaredMethods()) {
            InterfaceC13680wB1 interfaceC13680wB1 = (InterfaceC13680wB1) method.getAnnotation(InterfaceC13680wB1.class);
            if (interfaceC13680wB1 != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length != 2) {
                    throw new RuntimeException("Wrong number of args for prop setter: " + cls.getName() + "#" + method.getName());
                }
                if (!View.class.isAssignableFrom(parameterTypes[0])) {
                    throw new RuntimeException("First param should be a view subclass to be updated: " + cls.getName() + "#" + method.getName());
                }
                hashMap2.put(interfaceC13680wB1.name(), m32540a(interfaceC13680wB1, method, parameterTypes[1]));
            }
            InterfaceC13843xB1 interfaceC13843xB1 = (InterfaceC13843xB1) method.getAnnotation(InterfaceC13843xB1.class);
            if (interfaceC13843xB1 != null) {
                Class<?>[] parameterTypes2 = method.getParameterTypes();
                if (parameterTypes2.length != 3) {
                    throw new RuntimeException("Wrong number of args for group prop setter: " + cls.getName() + "#" + method.getName());
                }
                if (!View.class.isAssignableFrom(parameterTypes2[0])) {
                    throw new RuntimeException("First param should be a view subclass to be updated: " + cls.getName() + "#" + method.getName());
                }
                if (parameterTypes2[1] != Integer.TYPE) {
                    throw new RuntimeException("Second argument should be property index: " + cls.getName() + "#" + method.getName());
                }
                m32541b(interfaceC13843xB1, method, parameterTypes2[2], hashMap2);
            }
        }
        hashMap.put(cls, hashMap2);
        return hashMap2;
    }
}
