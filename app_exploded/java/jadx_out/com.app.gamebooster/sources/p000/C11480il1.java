package p000;

import java.util.Objects;

/* renamed from: il1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11480il1 {

    /* renamed from: a */
    public final Object f47299a;

    /* renamed from: b */
    public final Object f47300b;

    public C11480il1(Object obj, Object obj2) {
        this.f47299a = obj;
        this.f47300b = obj2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C11480il1)) {
            return false;
        }
        C11480il1 c11480il1 = (C11480il1) obj;
        return Objects.equals(c11480il1.f47299a, this.f47299a) && Objects.equals(c11480il1.f47300b, this.f47300b);
    }

    public final int hashCode() {
        Object obj = this.f47299a;
        int hashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f47300b;
        return (obj2 != null ? obj2.hashCode() : 0) ^ hashCode;
    }

    public final String toString() {
        return "Pair{" + this.f47299a + " " + this.f47300b + "}";
    }
}
