package p000;

import java.lang.reflect.Method;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Lj2 extends Qj2 {

    /* renamed from: b */
    public final /* synthetic */ Method f8864b;

    /* renamed from: c */
    public final /* synthetic */ Object f8865c;

    public Lj2(Object obj, Method method) {
        this.f8864b = method;
        this.f8865c = obj;
    }

    @Override // p000.Qj2
    /* renamed from: a */
    public final Object mo4474a(Class cls) {
        String m30292e = C11437iV1.m30292e(cls);
        if (m30292e != null) {
            throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(m30292e));
        }
        return this.f8864b.invoke(this.f8865c, cls);
    }
}
