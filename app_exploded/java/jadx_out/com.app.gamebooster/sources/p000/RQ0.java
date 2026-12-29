package p000;

import android.text.TextUtils;
import java.util.List;
import java.util.Locale;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class RQ0 {

    /* renamed from: a */
    public static final List f13106a = Uv2.m7484S("US", "LR", "MM");

    /* renamed from: b */
    public static final List f13107b = Uv2.m7484S("AG", "BZ", "VG", "FM", "MH", "MS", "KN", "BS", "CY", "TC", "US", "LR", "PW", "KY");

    /* renamed from: a */
    public static final String m6380a(Locale locale) {
        Object obj;
        try {
            String country = locale.getCountry();
            boolean isEmpty = TextUtils.isEmpty(country);
            obj = country;
            if (isEmpty) {
                obj = null;
            }
        } catch (Throwable th) {
            obj = AbstractC13426uh0.m34972o(th);
        }
        return (String) (obj instanceof C11411iI1 ? null : obj);
    }

    /* renamed from: b */
    public static final String m6381b(Locale locale) {
        Object m34972o;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            Object invoke = cls.getMethod("get", String.class).invoke(cls, "ro.miui.region");
            AbstractC10379bz0.m10863o(invoke, "null cannot be cast to non-null type kotlin.String");
            m34972o = (String) invoke;
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (m34972o instanceof C11411iI1) {
            m34972o = null;
        }
        String str = (String) m34972o;
        if (str == null) {
            str = "";
        }
        return str.length() == 0 ? m6380a(locale) : str;
    }
}
