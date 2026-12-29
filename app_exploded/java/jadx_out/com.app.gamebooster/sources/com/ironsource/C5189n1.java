package com.ironsource;

import com.ironsource.environment.StringUtils;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC11112gW0;

/* renamed from: com.ironsource.n1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C5189n1 {

    /* renamed from: a */
    public static final a f36669a = new a(null);

    /* renamed from: com.ironsource.n1$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final Map<String, Map<String, String>> m23090a() {
            return m23091a(C3476K9.f28844a.m18854a());
        }

        private a() {
        }

        /* renamed from: a */
        public final Map<String, Map<String, String>> m23091a(List<String> list) {
            AbstractC10379bz0.m10865q(list, "adapterNames");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (String str : list) {
                String m23089a = m23089a(str);
                if (m23089a != null && m23089a.length() != 0) {
                    linkedHashMap.put(str, AbstractC11112gW0.m29787f0(new Pair(C4933c7.f34663U1, m23089a)));
                }
            }
            return linkedHashMap;
        }

        /* renamed from: a */
        private final String m23089a(String str) {
            try {
                Object invoke = Class.forName(AbstractC0804Lz.m4594k("com.ironsource.adapters.", StringUtils.toLowerCase(str), ".", str, "Adapter")).getMethod("networkAdapterVersion", null).invoke(null, null);
                if (invoke instanceof String) {
                    return (String) invoke;
                }
            } catch (ReflectiveOperationException unused) {
            } catch (Throwable th) {
                C3327C4.m17884d().m17887a(th);
                IronLog.INTERNAL.error("AdapterVersionScanner: failed to get version for " + str + ": " + th);
            }
            return null;
        }
    }

    /* renamed from: a */
    public static final Map<String, Map<String, String>> m23087a() {
        return f36669a.m23090a();
    }

    /* renamed from: a */
    public static final Map<String, Map<String, String>> m23088a(List<String> list) {
        return f36669a.m23091a(list);
    }
}
