package p000;

/* renamed from: de */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6446de implements InterfaceC6642ge {

    /* renamed from: a */
    public final long f43493a;

    public C6446de(long j) {
        this.f43493a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6446de) && this.f43493a == ((C6446de) obj).f43493a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f43493a);
    }

    public final String toString() {
        return AbstractC8432xM.m35721g(new StringBuilder("ForegroundAnr(durationMs="), this.f43493a, ')');
    }
}
