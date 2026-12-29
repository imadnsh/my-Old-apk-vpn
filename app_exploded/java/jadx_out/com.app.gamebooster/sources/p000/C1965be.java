package p000;

/* renamed from: be */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1965be implements InterfaceC6642ge {

    /* renamed from: a */
    public final long f21900a;

    public C1965be(long j) {
        this.f21900a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1965be) && this.f21900a == ((C1965be) obj).f21900a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f21900a);
    }

    public final String toString() {
        return AbstractC8432xM.m35721g(new StringBuilder("BackgroundWarning(durationMs="), this.f21900a, ')');
    }
}
