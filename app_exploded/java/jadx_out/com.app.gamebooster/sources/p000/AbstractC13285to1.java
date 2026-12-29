package p000;

import java.lang.reflect.Method;

/* renamed from: to1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC13285to1 {

    /* renamed from: a */
    public static final Method f58008a;

    /* renamed from: b */
    public static final Method f58009b;

    static {
        Method method;
        Method method2;
        Method[] methods = Throwable.class.getMethods();
        AbstractC10379bz0.m10862n(methods);
        int length = methods.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            method = null;
            if (i2 >= length) {
                method2 = null;
                break;
            }
            method2 = methods[i2];
            if (AbstractC10379bz0.m10859k(method2.getName(), "addSuppressed")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                AbstractC10379bz0.m10864p(parameterTypes, "getParameterTypes(...)");
                if (AbstractC10379bz0.m10859k(parameterTypes.length == 1 ? parameterTypes[0] : null, Throwable.class)) {
                    break;
                }
            }
            i2++;
        }
        f58008a = method2;
        int length2 = methods.length;
        while (true) {
            if (i >= length2) {
                break;
            }
            Method method3 = methods[i];
            if (AbstractC10379bz0.m10859k(method3.getName(), "getSuppressed")) {
                method = method3;
                break;
            }
            i++;
        }
        f58009b = method;
    }
}
