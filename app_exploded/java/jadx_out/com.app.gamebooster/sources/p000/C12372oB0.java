package p000;

/* renamed from: oB0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12372oB0 {

    /* renamed from: a */
    public final Object f53824a;

    /* renamed from: b */
    public final Object f53825b;

    public C12372oB0(Object obj, Object obj2) {
        this.f53824a = obj;
        this.f53825b = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12372oB0)) {
            return false;
        }
        C12372oB0 c12372oB0 = (C12372oB0) obj;
        return AbstractC10379bz0.m10859k(this.f53824a, c12372oB0.f53824a) && AbstractC10379bz0.m10859k(this.f53825b, c12372oB0.f53825b);
    }

    public final int hashCode() {
        Object obj = this.f53824a;
        int i = 0;
        int ordinal = (obj instanceof Enum ? ((Enum) obj).ordinal() : obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.f53825b;
        if (obj2 instanceof Enum) {
            i = ((Enum) obj2).ordinal();
        } else if (obj2 != null) {
            i = obj2.hashCode();
        }
        return i + ordinal;
    }

    public final String toString() {
        return "JoinedKey(left=" + this.f53824a + ", right=" + this.f53825b + ')';
    }
}
