package p000;

import java.util.Arrays;
import java.util.Collections;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class IF1 {

    /* renamed from: a */
    public static final JF1 f6249a;

    static {
        JF1 jf1 = null;
        try {
            jf1 = (JF1) KF1.class.newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (jf1 == null) {
            jf1 = new JF1();
        }
        f6249a = jf1;
    }

    /* renamed from: a */
    public static XD0 m3436a(Class cls) {
        return f6249a.mo3768b(cls);
    }

    /* renamed from: b */
    public static InterfaceC14176zF0 m3437b(Class cls) {
        JF1 jf1 = f6249a;
        return jf1.mo3778l(jf1.mo3768b(cls), Collections.EMPTY_LIST, true);
    }

    /* renamed from: c */
    public static InterfaceC14176zF0 m3438c(GF0 gf0, GF0 gf02) {
        JF1 jf1 = f6249a;
        return jf1.mo3778l(jf1.mo3768b(Map.class), Arrays.asList(gf0, gf02), false);
    }

    /* renamed from: d */
    public static InterfaceC14176zF0 m3439d(Class cls) {
        JF1 jf1 = f6249a;
        return jf1.mo3778l(jf1.mo3768b(cls), Collections.EMPTY_LIST, false);
    }
}
