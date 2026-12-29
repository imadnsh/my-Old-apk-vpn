package p000;

import java.util.HashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class Yn2 {

    /* renamed from: a */
    public static final HashMap f18820a = new HashMap();

    /* renamed from: b */
    public static final HashMap f18821b = new HashMap();

    /* renamed from: a */
    public static final void m8679a() {
        AbstractC12142mo2.f52755a.clear();
        AbstractC12142mo2.f52756b.clear();
        f18820a.clear();
        f18821b.clear();
    }

    /* renamed from: b */
    public static Object m8680b(Class cls) {
        String name = cls.getName();
        try {
            return Class.forName(name.concat("$$PropsSetter")).newInstance();
        } catch (ClassNotFoundException unused) {
            AbstractC13498v50.m35073s("ViewManagerPropertyUpdater", "Could not find generated setter for " + cls);
            return null;
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Unable to instantiate methods getter for ".concat(name), e);
        } catch (InstantiationException e2) {
            throw new RuntimeException("Unable to instantiate methods getter for ".concat(name), e2);
        }
    }

    /* renamed from: c */
    public static Xn2 m8681c(Class cls) {
        HashMap hashMap = f18820a;
        Xn2 xn2 = (Xn2) hashMap.get(cls);
        if (xn2 == null) {
            xn2 = (Xn2) m8680b(cls);
            if (xn2 == null) {
                xn2 = new Xn2(cls);
            }
            hashMap.put(cls, xn2);
        }
        return xn2;
    }

    /* renamed from: d */
    public static Wn2 m8682d(Class cls) {
        HashMap hashMap = f18821b;
        Wn2 wn2 = (Wn2) hashMap.get(cls);
        if (wn2 == null) {
            wn2 = (Wn2) m8680b(cls);
            if (wn2 == null) {
                wn2 = new Wn2(cls);
            }
            hashMap.put(cls, wn2);
        }
        return wn2;
    }
}
