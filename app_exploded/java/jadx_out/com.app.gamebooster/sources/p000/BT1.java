package p000;

import java.util.IdentityHashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class BT1 {

    /* renamed from: d */
    public static final IdentityHashMap f1083d = new IdentityHashMap();

    /* renamed from: a */
    public Object f1084a;

    /* renamed from: b */
    public int f1085b;

    /* renamed from: c */
    public final YH1 f1086c;

    public BT1(Object obj, YH1 yh1, boolean z) {
        obj.getClass();
        this.f1084a = obj;
        this.f1086c = yh1;
        this.f1085b = 1;
        if (z) {
            IdentityHashMap identityHashMap = f1083d;
            synchronized (identityHashMap) {
                try {
                    Integer num = (Integer) identityHashMap.get(obj);
                    if (num == null) {
                        identityHashMap.put(obj, 1);
                    } else {
                        identityHashMap.put(obj, Integer.valueOf(num.intValue() + 1));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* renamed from: a */
    public final synchronized Object m642a() {
        return this.f1084a;
    }
}
