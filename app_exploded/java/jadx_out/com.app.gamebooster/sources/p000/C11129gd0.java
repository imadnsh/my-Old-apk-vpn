package p000;

import androidx.fragment.app.AbstractC1831x;
import androidx.fragment.app.Fragment$InstantiationException;

/* renamed from: gd0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11129gd0 {

    /* renamed from: b */
    public static final C10456cU1 f45705b = new C10456cU1(0);

    /* renamed from: a */
    public final /* synthetic */ AbstractC1831x f45706a;

    public C11129gd0(AbstractC1831x abstractC1831x) {
        this.f45706a = abstractC1831x;
    }

    /* renamed from: a */
    public static Class m29800a(String str, ClassLoader classLoader) {
        C10456cU1 c10456cU1 = f45705b;
        C10456cU1 c10456cU12 = (C10456cU1) c10456cU1.get(classLoader);
        if (c10456cU12 == null) {
            c10456cU12 = new C10456cU1(0);
            c10456cU1.put(classLoader, c10456cU12);
        }
        Class cls = (Class) c10456cU12.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        c10456cU12.put(str, cls2);
        return cls2;
    }

    /* renamed from: b */
    public static Class m29801b(String str, ClassLoader classLoader) {
        try {
            return m29800a(str, classLoader);
        } catch (ClassCastException e) {
            throw new Fragment$InstantiationException(AbstractC8323vk.m35203n("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new Fragment$InstantiationException(AbstractC8323vk.m35203n("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }
}
