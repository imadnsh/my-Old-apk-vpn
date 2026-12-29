package p000;

/* renamed from: zm2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C14256zm2 implements InterfaceC8113sd {

    /* renamed from: a */
    public final String f62027a;

    public C14256zm2(String str) {
        this.f62027a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C14256zm2) {
            return AbstractC10379bz0.m10859k(this.f62027a, ((C14256zm2) obj).f62027a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f62027a.hashCode();
    }

    public final String toString() {
        return GD0.m2531m(new StringBuilder("VerbatimTtsAnnotation(verbatim="), this.f62027a, ')');
    }
}
