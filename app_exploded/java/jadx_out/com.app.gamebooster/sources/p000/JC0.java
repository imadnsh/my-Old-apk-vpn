package p000;

import com.vungle.ads.internal.protos.Sdk;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class JC0 {

    /* renamed from: a */
    public static final C9576Rc0 f6954a;

    /* renamed from: b */
    public static final C7576kx f6955b;

    static {
        C9576Rc0 c9576Rc0 = new C9576Rc0("kotlin.jvm.JvmField");
        f6954a = c9576Rc0;
        C10987fk0.m29592t0(c9576Rc0);
        C10987fk0.m29592t0(new C9576Rc0("kotlin.reflect.jvm.internal.ReflectionFactoryImpl"));
        f6955b = C10987fk0.m29537J("kotlin/jvm/internal/RepeatableContainer", false);
    }

    /* renamed from: a */
    public static final String m3754a(String str) {
        AbstractC10379bz0.m10865q(str, "propertyName");
        if (m3756c(str)) {
            return str;
        }
        return "get" + AbstractC0492HP.m3127j(str);
    }

    /* renamed from: b */
    public static final String m3755b(String str) {
        String m3127j;
        StringBuilder sb = new StringBuilder("set");
        if (m3756c(str)) {
            m3127j = str.substring(2);
            AbstractC10379bz0.m10864p(m3127j, "substring(...)");
        } else {
            m3127j = AbstractC0492HP.m3127j(str);
        }
        sb.append(m3127j);
        return sb.toString();
    }

    /* renamed from: c */
    public static final boolean m3756c(String str) {
        AbstractC10379bz0.m10865q(str, "name");
        if (E12.m1735v0(str, "is", false) && str.length() != 2) {
            char charAt = str.charAt(2);
            if (AbstractC10379bz0.m10869u(97, charAt) > 0 || AbstractC10379bz0.m10869u(charAt, Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE) > 0) {
                return true;
            }
        }
        return false;
    }
}
