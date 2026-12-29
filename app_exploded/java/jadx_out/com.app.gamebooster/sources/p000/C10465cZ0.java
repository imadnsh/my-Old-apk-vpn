package p000;

/* renamed from: cZ0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10465cZ0 {

    /* renamed from: a */
    public final String f22603a;

    public C10465cZ0(String str) {
        this.f22603a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C10465cZ0) && AbstractC10379bz0.m10859k(this.f22603a, ((C10465cZ0) obj).f22603a);
    }

    public final int hashCode() {
        return this.f22603a.hashCode();
    }

    public final String toString() {
        return GD0.m2531m(new StringBuilder("MemberSignature(signature="), this.f22603a, ')');
    }
}
