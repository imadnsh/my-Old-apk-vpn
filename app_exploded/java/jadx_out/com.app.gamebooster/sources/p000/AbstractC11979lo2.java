package p000;

import android.content.Context;
import java.lang.reflect.Method;
import java.util.HashMap;

/* renamed from: lo2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC11979lo2 {

    /* renamed from: e */
    public static final C11001fo2 f51845e;

    /* renamed from: f */
    public static final C11001fo2 f51846f;

    /* renamed from: g */
    public static final C11001fo2 f51847g;

    /* renamed from: h */
    public static final C11001fo2 f51848h;

    /* renamed from: a */
    public final String f51849a;

    /* renamed from: b */
    public final String f51850b;

    /* renamed from: c */
    public final Method f51851c;

    /* renamed from: d */
    public final Integer f51852d;

    static {
        HashMap hashMap = AbstractC12142mo2.f52755a;
        f51845e = new C11001fo2(2);
        f51846f = new C11001fo2(3);
        f51847g = new C11001fo2(1);
        f51848h = new C11001fo2(2);
    }

    public AbstractC11979lo2(InterfaceC13680wB1 interfaceC13680wB1, String str, Method method) {
        this.f51849a = interfaceC13680wB1.name();
        this.f51850b = "__default_type__".equals(interfaceC13680wB1.customType()) ? str : interfaceC13680wB1.customType();
        this.f51851c = method;
        this.f51852d = null;
    }

    /* renamed from: a */
    public abstract Object mo29842a(Context context, Object obj);

    public AbstractC11979lo2(InterfaceC13843xB1 interfaceC13843xB1, String str, Method method, int i) {
        this.f51849a = interfaceC13843xB1.names()[i];
        this.f51850b = "__default_type__".equals(interfaceC13843xB1.customType()) ? str : interfaceC13843xB1.customType();
        this.f51851c = method;
        this.f51852d = Integer.valueOf(i);
    }
}
