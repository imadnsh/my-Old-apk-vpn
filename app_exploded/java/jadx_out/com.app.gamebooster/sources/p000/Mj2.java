package p000;

import java.lang.reflect.Method;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Mj2 extends Qj2 {

    /* renamed from: b */
    public final /* synthetic */ Method f9592b;

    /* renamed from: c */
    public final /* synthetic */ int f9593c;

    public Mj2(Method method, int i) {
        this.f9592b = method;
        this.f9593c = i;
    }

    @Override // p000.Qj2
    /* renamed from: a */
    public final Object mo4474a(Class cls) {
        String m30292e = C11437iV1.m30292e(cls);
        if (m30292e != null) {
            throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(m30292e));
        }
        return this.f9592b.invoke(null, cls, Integer.valueOf(this.f9593c));
    }
}
