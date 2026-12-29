package p000;

import java.lang.reflect.Method;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Nj2 extends Qj2 {

    /* renamed from: b */
    public final /* synthetic */ Method f10408b;

    public Nj2(Method method) {
        this.f10408b = method;
    }

    @Override // p000.Qj2
    /* renamed from: a */
    public final Object mo4474a(Class cls) {
        String m30292e = C11437iV1.m30292e(cls);
        if (m30292e != null) {
            throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(m30292e));
        }
        return this.f10408b.invoke(null, cls, Object.class);
    }
}
