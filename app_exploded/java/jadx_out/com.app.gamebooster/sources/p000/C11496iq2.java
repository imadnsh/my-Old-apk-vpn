package p000;

/* renamed from: iq2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11496iq2 {

    /* renamed from: a */
    public final int f49594a;

    /* renamed from: b */
    public final String f49595b;

    public C11496iq2(int i, String str) {
        this.f49594a = i;
        this.f49595b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11496iq2)) {
            return false;
        }
        C11496iq2 c11496iq2 = (C11496iq2) obj;
        return this.f49594a == c11496iq2.f49594a && AbstractC10379bz0.m10859k(this.f49595b, c11496iq2.f49595b);
    }

    public final int hashCode() {
        int hashCode = Integer.hashCode(this.f49594a) * 31;
        String str = this.f49595b;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "Status(code=" + this.f49594a + ", message=" + this.f49595b + ")";
    }
}
