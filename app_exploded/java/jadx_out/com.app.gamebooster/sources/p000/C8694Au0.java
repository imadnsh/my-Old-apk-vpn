package p000;

import java.util.ArrayList;

/* renamed from: Au0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8694Au0 implements InterfaceC12024m32 {

    /* renamed from: a */
    public final ArrayList f642a;

    public C8694Au0(ArrayList arrayList) {
        AbstractC8978Ga2.m2704l(!arrayList.isEmpty(), "List of suppliers is empty!");
        this.f642a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C8694Au0) {
            return C90.m1112y(this.f642a, ((C8694Au0) obj).f642a);
        }
        return false;
    }

    @Override // p000.InterfaceC12024m32
    public final Object get() {
        return new C14278zu0(this);
    }

    public final int hashCode() {
        return this.f642a.hashCode();
    }

    public final String toString() {
        C7473jU m1094j0 = C90.m1094j0(this);
        m1094j0.m31524f(this.f642a, "list");
        return m1094j0.toString();
    }
}
