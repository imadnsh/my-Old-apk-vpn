package p000;

/* renamed from: gI */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6619gI {

    /* renamed from: a */
    public final String f45498a;

    /* renamed from: b */
    public final EI0 f45499b;

    /* JADX WARN: Multi-variable type inference failed */
    public C6619gI(String str, InterfaceC13254te0 interfaceC13254te0) {
        this.f45498a = str;
        this.f45499b = (EI0) interfaceC13254te0;
    }

    /* renamed from: a */
    public final String m29761a() {
        return this.f45498a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6619gI)) {
            return false;
        }
        C6619gI c6619gI = (C6619gI) obj;
        return AbstractC10379bz0.m10859k(this.f45498a, c6619gI.f45498a) && this.f45499b == c6619gI.f45499b;
    }

    public final int hashCode() {
        return this.f45499b.hashCode() + (this.f45498a.hashCode() * 31);
    }

    public final String toString() {
        return "CustomAccessibilityAction(label=" + this.f45498a + ", action=" + this.f45499b + ')';
    }
}
