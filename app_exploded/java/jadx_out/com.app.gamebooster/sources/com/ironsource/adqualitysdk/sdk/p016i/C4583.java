package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ḯ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4583 implements InvocationHandler {

    /* renamed from: ｋ */
    public static final String f33472 = StringFog.decrypt("6ENFUFnpbi/uUlRwf+ttMe1HUn8=\n", "jyYxFDyKAV0=\n");

    /* renamed from: ﾇ */
    public final C3999 f33473;

    /* renamed from: ﾒ */
    public final Object f33474;

    public C4583(Object obj, C3999 c3999) {
        this.f33474 = obj;
        this.f33473 = c3999;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        String name = method.getName();
        if (name.hashCode() == 1622498214) {
            String str = f33472;
            if (name.equals(str)) {
                try {
                    String name2 = method.getName();
                    if (name2.hashCode() == 1622498214 && name2.equals(str)) {
                        return this.f33474;
                    }
                    return null;
                } catch (Throwable th) {
                    AbstractC4831.m21035(StringFog.decrypt("wlbjZhfu1Xn+Vw==\n", "kiSMHm67oRA=\n"), StringFog.decrypt("WDtlG8+nJC5rJnwRneYpEWgoex3J/m0teD1/G9mn\n", "HUkXdL2HTUA=\n") + method.getName(), th, true);
                    return null;
                }
            }
        }
        try {
            this.f33473.m20609(obj, method, objArr);
        } catch (Throwable th2) {
            String decrypt = StringFog.decrypt("LL4Bjn32Lq4Qvw==\n", "fMxu9gSjWsc=\n");
            StringBuilder sb = new StringBuilder();
            sb.append(StringFog.decrypt("J+OlgE6AT0cU/ryKHMxPWhb0uYpOmgY=\n", "YpHX7zygJik=\n"));
            Object obj2 = this.f33474;
            sb.append(obj2 != null ? obj2.toString() : StringFog.decrypt("rVc6cg==\n", "wyJWHtSY1vA=\n"));
            sb.append(StringFog.decrypt("fZmoXrrum8g=\n", "XfTNKtKB//I=\n"));
            sb.append(method.getName());
            AbstractC4831.m21035(decrypt, sb.toString(), th2, true);
        }
        Object obj3 = this.f33474;
        if (obj3 != null) {
            return method.invoke(obj3, objArr);
        }
        if (!Object.class.equals(method.getDeclaringClass())) {
            return null;
        }
        if (objArr != null) {
            try {
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : objArr) {
                    if (Proxy.isProxyClass(obj4.getClass())) {
                        arrayList.add(Proxy.getInvocationHandler(obj4));
                    } else {
                        arrayList.add(obj4);
                    }
                }
                objArr = arrayList.toArray();
            } catch (Throwable th3) {
                AbstractC4831.m21035(StringFog.decrypt("dOZ4jGFkV+1I5w==\n", "JJQX9BgxI4Q=\n"), StringFog.decrypt("kLKmSWqLdUChtL1If4t7S6Ovt0dswn1L9aGmQWs=\n", "1cDUJhirEiU=\n"), th3, true);
            }
        }
        return method.invoke(this, objArr);
    }
}
