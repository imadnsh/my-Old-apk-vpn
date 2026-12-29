package p000;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: ux */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8270ux {

    /* renamed from: a */
    public final HashMap f58729a = new HashMap();

    /* renamed from: b */
    public final HashMap f58730b;

    public C8270ux(HashMap hashMap) {
        this.f58730b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            EN0 en0 = (EN0) entry.getValue();
            List list = (List) this.f58729a.get(en0);
            if (list == null) {
                list = new ArrayList();
                this.f58729a.put(en0, list);
            }
            list.add((C8337vx) entry.getKey());
        }
    }

    /* renamed from: a */
    public static void m35012a(List list, XN0 xn0, EN0 en0, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                C8337vx c8337vx = (C8337vx) list.get(size);
                Method method = c8337vx.f59413b;
                try {
                    int i = c8337vx.f59412a;
                    if (i == 0) {
                        method.invoke(obj, null);
                    } else if (i == 1) {
                        method.invoke(obj, xn0);
                    } else if (i == 2) {
                        method.invoke(obj, xn0, en0);
                    }
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                } catch (InvocationTargetException e2) {
                    throw new RuntimeException("Failed to call observer method", e2.getCause());
                }
            }
        }
    }
}
