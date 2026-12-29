package p000;

import java.lang.reflect.Method;

/* renamed from: vx */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8337vx {

    /* renamed from: a */
    public final int f59412a;

    /* renamed from: b */
    public final Method f59413b;

    public C8337vx(Method method, int i) {
        this.f59412a = i;
        this.f59413b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8337vx)) {
            return false;
        }
        C8337vx c8337vx = (C8337vx) obj;
        return this.f59412a == c8337vx.f59412a && this.f59413b.getName().equals(c8337vx.f59413b.getName());
    }

    public final int hashCode() {
        return this.f59413b.getName().hashCode() + (this.f59412a * 31);
    }
}
