package com.ironsource;

import java.lang.reflect.Method;
import p000.AbstractC10379bz0;
import p000.C90;

/* renamed from: com.ironsource.z4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5453z4 {
    /* renamed from: b */
    private final boolean m24925b() {
        return true;
    }

    /* renamed from: c */
    private final boolean m24926c() {
        try {
            Class.forName("kotlinx.coroutines.test.TestScope");
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: d */
    private final boolean m24927d() {
        try {
            Method[] declaredMethods = C90.class.getDeclaredMethods();
            AbstractC10379bz0.m10864p(declaredMethods, "getDeclaredMethods(...)");
            for (Method method : declaredMethods) {
                if (AbstractC10379bz0.m10859k(method.getName(), "chunked") && method.getParameterCount() == 2) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* renamed from: a */
    public final String m24928a() {
        return m24927d() ? "1.9.0+" : m24926c() ? "1.6.0-1.8.x" : m24925b() ? "1.3.0-1.5.x" : "<1.3.0";
    }
}
