package p000;

/* renamed from: hf1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11299hf1 {

    /* renamed from: a */
    public final String f46430a;

    public C11299hf1(String str) {
        this.f46430a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C11299hf1) && AbstractC10379bz0.m10859k(this.f46430a, ((C11299hf1) obj).f46430a);
    }

    public final int hashCode() {
        return this.f46430a.hashCode();
    }

    public final String toString() {
        return GD0.m2531m(new StringBuilder("OpaqueKey(key="), this.f46430a, ')');
    }
}
