package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᙆ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC4492 {

    /* renamed from: ﾒ */
    public static final String f33021 = StringFog.decrypt("q9sxZG24qtuW0AJ8Ybet\n", "+b5XCAjb3rI=\n");

    /* renamed from: ﾇ */
    public static final ConcurrentHashMap f33020 = new ConcurrentHashMap();

    /* renamed from: ﾒ */
    public static Method m20864(Object obj, String str, List list) {
        Method m20862;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (obj2 != null) {
                arrayList.add(obj2.getClass());
            } else {
                arrayList.add(Object.class);
            }
        }
        C4500 c4500 = new C4500(obj, str, arrayList);
        ConcurrentHashMap concurrentHashMap = f33020;
        Method method = (Method) concurrentHashMap.get(c4500);
        if (method != null) {
            if (m20866(method.getParameterTypes(), list)) {
                return method;
            }
            AbstractC4455.m20810(f33021, StringFog.decrypt("d0ZhfC73F/pGQHp9O/cT/lFcdnd8uhXrWlt3Mw==\n", "MjQTE1zXcJ8=\n") + c4500, null, null);
        }
        if (obj instanceof Class) {
            m20862 = m20862((Class) obj, str, list, true);
            if (m20862 == null) {
                m20862 = m20862(Class.class.getClass(), str, list, false);
            }
        } else {
            m20862 = m20862(obj.getClass(), str, list, false);
        }
        if (m20862 != null) {
            concurrentHashMap.put(c4500, m20862);
        }
        return m20862;
    }

    /* renamed from: ﾒ */
    public static Method m20862(Class cls, String str, List list, boolean z) {
        for (Method method : cls.getMethods()) {
            if (method.getName().equals(str) && method.getParameterTypes().length == list.size() && Modifier.isStatic(method.getModifiers()) == z && m20866(method.getParameterTypes(), list)) {
                return method;
            }
        }
        return null;
    }

    /* renamed from: ﾒ */
    public static boolean m20866(Class[] clsArr, List list) {
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= clsArr.length) {
                return true;
            }
            Object obj = list.get(i);
            if (obj == null && !Object.class.isAssignableFrom(clsArr[i])) {
                break;
            }
            if (obj != null) {
                Class cls = clsArr[i];
                Class<?> cls2 = obj.getClass();
                if (!cls.isAssignableFrom(Byte.TYPE) || !cls2.isAssignableFrom(Byte.class)) {
                    Class<?> cls3 = Short.TYPE;
                    if ((!cls.isAssignableFrom(cls3) || !cls2.isAssignableFrom(Short.class)) && (!cls.isAssignableFrom(cls3) || !cls2.isAssignableFrom(Byte.class))) {
                        Class<?> cls4 = Integer.TYPE;
                        if ((!cls.isAssignableFrom(cls4) || !cls2.isAssignableFrom(Integer.class)) && ((!cls.isAssignableFrom(cls4) || !cls2.isAssignableFrom(Short.class)) && (!cls.isAssignableFrom(cls4) || !cls2.isAssignableFrom(Byte.class)))) {
                            Class<?> cls5 = Long.TYPE;
                            if ((!cls.isAssignableFrom(cls5) || !cls2.isAssignableFrom(Long.class)) && ((!cls.isAssignableFrom(cls5) || !cls2.isAssignableFrom(Integer.class)) && ((!cls.isAssignableFrom(cls5) || !cls2.isAssignableFrom(Short.class)) && (!cls.isAssignableFrom(cls5) || !cls2.isAssignableFrom(Byte.class))))) {
                                Class<?> cls6 = Float.TYPE;
                                if ((!cls.isAssignableFrom(cls6) || !cls2.isAssignableFrom(Float.class)) && ((!cls.isAssignableFrom(cls6) || !cls2.isAssignableFrom(Long.class)) && ((!cls.isAssignableFrom(cls6) || !cls2.isAssignableFrom(Integer.class)) && ((!cls.isAssignableFrom(cls6) || !cls2.isAssignableFrom(Short.class)) && (!cls.isAssignableFrom(cls6) || !cls2.isAssignableFrom(Byte.class)))))) {
                                    Class<?> cls7 = Double.TYPE;
                                    if ((!cls.isAssignableFrom(cls7) || !cls2.isAssignableFrom(Double.class)) && ((!cls.isAssignableFrom(cls7) || !cls2.isAssignableFrom(Float.class)) && ((!cls.isAssignableFrom(cls7) || !cls2.isAssignableFrom(Long.class)) && ((!cls.isAssignableFrom(cls7) || !cls2.isAssignableFrom(Integer.class)) && ((!cls.isAssignableFrom(cls7) || !cls2.isAssignableFrom(Short.class)) && ((!cls.isAssignableFrom(cls7) || !cls2.isAssignableFrom(Byte.class)) && (!cls.isAssignableFrom(Boolean.TYPE) || !cls2.isAssignableFrom(Boolean.class)))))))) {
                                        z = cls.isAssignableFrom(cls2);
                                    }
                                }
                            }
                        }
                    }
                }
                if (!z) {
                    break;
                }
            }
            i++;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.reflect.Method] */
    /* renamed from: ﾒ */
    public static Method m20863(Object obj, String str, ArrayList arrayList) {
        try {
            Class<?>[] clsArr = new Class[arrayList.size()];
            for (int i = 0; i < arrayList.size(); i++) {
                clsArr[i] = (Class) arrayList.get(i);
            }
            if (obj instanceof Class) {
                try {
                    obj = ((Class) obj).getMethod(str, clsArr);
                    return obj;
                } catch (NoSuchMethodException unused) {
                    return Class.class.getMethod(str, clsArr);
                }
            }
            return obj.getClass().getMethod(str, clsArr);
        } catch (NoSuchMethodException e) {
            String str2 = f33021;
            StringBuilder m20707 = AbstractC4229.m20707("ApEfHA==\n", "TP4/OxWHiuo=\n", new StringBuilder(), str);
            m20707.append(StringFog.decrypt("djiTdZ+UgFtxfpFlhZjPWT5q3g==\n", "URj+EOv87z8=\n"));
            m20707.append(obj);
            AbstractC4455.m20810(str2, m20707.toString(), e, null);
            return null;
        }
    }

    /* renamed from: ﾒ */
    public static boolean m20865(Class cls, List list) {
        if (list == null || list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if ((str.equals("") && (cls.getPackage() == null || cls.getPackage().getName().equals(""))) || (!str.equals("") && cls.getName().startsWith(str))) {
                return true;
            }
        }
        return !AbstractC4492.class.getName().startsWith(StringFog.decrypt("/rMTO3nupqLuswtnc/nnrfmtC3R89b21\n", "ndx+FRCcycw=\n")) && ((AbstractC4492.class.getPackage() == null && cls.getPackage() == null) || (AbstractC4492.class.getPackage() != null && AbstractC4492.class.getPackage().equals(cls.getPackage())));
    }
}
