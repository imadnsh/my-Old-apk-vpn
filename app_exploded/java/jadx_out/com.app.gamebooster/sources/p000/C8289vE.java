package p000;

/* renamed from: vE */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8289vE extends AbstractC8355wE {

    /* renamed from: a */
    public final int f58921a;

    public C8289vE(int i) {
        this.f58921a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8289vE) && this.f58921a == ((C8289vE) obj).f58921a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f58921a);
    }

    public final String toString() {
        return AbstractC8323vk.m35204o(new StringBuilder("ConstraintsNotMet(reason="), this.f58921a, ')');
    }
}
