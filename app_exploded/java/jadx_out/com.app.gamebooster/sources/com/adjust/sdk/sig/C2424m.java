package com.adjust.sdk.sig;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: com.adjust.sdk.sig.m */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C2424m {

    /* renamed from: a */
    public final Class f23017a;

    static {
        List asList = Arrays.asList(InterfaceC2395g0.class, InterfaceC2450r0.class, InterfaceC2466v0.class, InterfaceC2470w0.class, InterfaceC2474x0.class, InterfaceC2478y0.class, InterfaceC2482z0.class, InterfaceC2366a1.class, InterfaceC2371b1.class, InterfaceC2376c1.class, InterfaceC2400h0.class, InterfaceC2405i0.class, InterfaceC2410j0.class, InterfaceC2415k0.class, InterfaceC2420l0.class, InterfaceC2425m0.class, InterfaceC2430n0.class, InterfaceC2435o0.class, InterfaceC2440p0.class, InterfaceC2445q0.class, InterfaceC2454s0.class, InterfaceC2458t0.class, InterfaceC2462u0.class);
        ArrayList arrayList = new ArrayList(asList.size());
        int i = 0;
        int i2 = 0;
        for (Object obj : asList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            arrayList.add(new C2367a2((Class) obj, Integer.valueOf(i2)));
            i2 = i3;
        }
        int size = arrayList.size();
        if (size != 0) {
            if (size == 1) {
                C2367a2 c2367a2 = (C2367a2) arrayList.get(0);
                Collections.singletonMap(c2367a2.f22956a, c2367a2.f22957b);
                return;
            }
            int size2 = arrayList.size();
            if (size2 >= 0) {
                size2 = size2 < 3 ? size2 + 1 : size2 < 1073741824 ? (int) ((size2 / 0.75f) + 1.0f) : Integer.MAX_VALUE;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(size2);
            int size3 = arrayList.size();
            while (i < size3) {
                Object obj2 = arrayList.get(i);
                i++;
                C2367a2 c2367a22 = (C2367a2) obj2;
                linkedHashMap.put(c2367a22.f22956a, c2367a22.f22957b);
            }
        }
    }

    public C2424m(Class cls) {
        this.f23017a = cls;
    }

    /* renamed from: a */
    public final String m11410a() {
        String m11408a;
        Class cls = this.f23017a;
        String str = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            if (!cls.isArray()) {
                String m11408a2 = AbstractC2419l.m11408a(cls.getName());
                return m11408a2 == null ? cls.getSimpleName() : m11408a2;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (m11408a = AbstractC2419l.m11408a(componentType.getName())) != null) {
                str = m11408a.concat("Array");
            }
            return str == null ? "Array" : str;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            String str2 = enclosingMethod.getName() + '$';
            int indexOf = simpleName.indexOf(str2, 0);
            if (indexOf != -1) {
                return simpleName.substring(str2.length() + indexOf, simpleName.length());
            }
        } else {
            Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
            if (enclosingConstructor != null) {
                String str3 = enclosingConstructor.getName() + '$';
                int indexOf2 = simpleName.indexOf(str3, 0);
                if (indexOf2 != -1) {
                    return simpleName.substring(str3.length() + indexOf2, simpleName.length());
                }
            } else {
                int indexOf3 = simpleName.indexOf(36, 0);
                if (indexOf3 != -1) {
                    return simpleName.substring(indexOf3 + 1, simpleName.length());
                }
            }
        }
        return simpleName;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C2424m) && AbstractC2441p1.m11418a(this).equals(AbstractC2441p1.m11418a((C2424m) obj));
    }

    public final int hashCode() {
        return AbstractC2441p1.m11418a(this).hashCode();
    }

    public final String toString() {
        return this.f23017a + " (Kotlin reflection is not available)";
    }
}
