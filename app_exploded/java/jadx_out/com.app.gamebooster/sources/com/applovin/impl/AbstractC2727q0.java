package com.applovin.impl;

import android.content.Context;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import org.apache.commons.p027io.IOUtils;

/* renamed from: com.applovin.impl.q0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC2727q0 {

    /* renamed from: a */
    private static final a f25279a = new a("Age Restricted User", C2568e5.f24024r);

    /* renamed from: b */
    private static final a f25280b = new a("Has User Consent", C2568e5.f24023q);

    /* renamed from: c */
    private static final a f25281c = new a("\"Do Not Sell\"", C2568e5.f24025s);

    /* renamed from: com.applovin.impl.q0$a */
    public static class a {

        /* renamed from: a */
        private final String f25282a;

        /* renamed from: b */
        private final C2568e5 f25283b;

        public a(String str, C2568e5 c2568e5) {
            this.f25282a = str;
            this.f25283b = c2568e5;
        }

        /* renamed from: b */
        public Boolean m13775b(Context context) {
            if (context != null) {
                return (Boolean) C2578f5.m12269a(this.f25283b, (Object) null, context);
            }
            C2803p.m15046h("AppLovinSdk", "Failed to get value for key: " + this.f25283b);
            return null;
        }

        /* renamed from: a */
        public String m13773a() {
            return this.f25282a;
        }

        /* renamed from: a */
        public String m13774a(Context context) {
            Boolean m13775b = m13775b(context);
            return m13775b != null ? m13775b.toString() : "No value set";
        }
    }

    /* renamed from: a */
    public static a m13764a() {
        return f25281c;
    }

    /* renamed from: b */
    public static a m13769b() {
        return f25280b;
    }

    /* renamed from: c */
    public static a m13771c() {
        return f25279a;
    }

    /* renamed from: a */
    public static boolean m13768a(boolean z, Context context) {
        return m13767a(C2568e5.f24025s, Boolean.valueOf(z), context);
    }

    /* renamed from: b */
    public static boolean m13770b(boolean z, Context context) {
        return m13767a(C2568e5.f24023q, Boolean.valueOf(z), context);
    }

    /* renamed from: a */
    public static String m13765a(Context context) {
        return m13766a(f25280b, context) + m13766a(f25281c, context);
    }

    /* renamed from: a */
    private static boolean m13767a(C2568e5 c2568e5, Boolean bool, Context context) {
        if (context == null) {
            C2803p.m15046h("AppLovinSdk", "Failed to update compliance value for key: " + c2568e5);
            return false;
        }
        try {
            Boolean bool2 = (Boolean) C2578f5.m12269a(c2568e5, (Object) null, context);
            C2578f5.m12275b(c2568e5, bool, context);
            return bool2 == null || bool2 != bool;
        } catch (Throwable th) {
            C2803p.m15043c("ComplianceManager", "Unable to update compliance", th);
            C2782l c2782l = C2782l.f25691E0;
            if (c2782l != null) {
                c2782l.m14617E().m14049a("ComplianceManager", "updateCompliance", th);
            }
            return false;
        }
    }

    /* renamed from: a */
    private static String m13766a(a aVar, Context context) {
        return IOUtils.LINE_SEPARATOR_UNIX + aVar.f25282a + " - " + aVar.m13774a(context);
    }
}
