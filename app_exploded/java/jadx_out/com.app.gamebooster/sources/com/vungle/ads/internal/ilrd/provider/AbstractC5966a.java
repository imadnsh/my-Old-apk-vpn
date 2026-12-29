package com.vungle.ads.internal.ilrd.provider;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.AbstractC11723kC0;
import p000.C10255bC0;
import p000.C10908fC0;
import p000.C12493ow0;
import p000.QB0;
import p000.YB0;

/* renamed from: com.vungle.ads.internal.ilrd.provider.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC5966a {
    /* renamed from: a */
    public static String m27823a(Iterable iterable, Set set, Function1 function1) {
        AbstractC10379bz0.m10865q(iterable, "keys");
        AbstractC10379bz0.m10865q(set, "exclude");
        AbstractC10379bz0.m10865q(function1, "value");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!set.contains(str)) {
                Object invoke = function1.invoke(str);
                if (invoke == null) {
                    C10255bC0 c10255bC0 = C10255bC0.INSTANCE;
                    AbstractC10379bz0.m10865q(str, "key");
                    AbstractC10379bz0.m10865q(c10255bC0, "element");
                } else if (invoke instanceof Number) {
                    Number number = (Number) invoke;
                    double doubleValue = number.doubleValue();
                    AbstractC11723kC0 m5934b = (Double.isInfinite(doubleValue) || Double.isNaN(doubleValue)) ? QB0.m5934b(number.toString()) : QB0.m5933a(number);
                    AbstractC10379bz0.m10865q(str, "key");
                    AbstractC10379bz0.m10865q(m5934b, "element");
                } else if (invoke instanceof Boolean) {
                    C12493ow0 c12493ow0 = QB0.f12289a;
                    YB0 yb0 = new YB0((Boolean) invoke, false, null);
                    AbstractC10379bz0.m10865q(str, "key");
                } else if (invoke instanceof String) {
                    AbstractC11723kC0 m5934b2 = QB0.m5934b((String) invoke);
                    AbstractC10379bz0.m10865q(str, "key");
                    AbstractC10379bz0.m10865q(m5934b2, "element");
                }
            }
        }
        return linkedHashMap.isEmpty() ? "" : new C10908fC0(linkedHashMap).toString();
    }
}
