package p000;

/* renamed from: u12, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13325u12 implements InterfaceC9291Lv1 {

    /* renamed from: a */
    public final String f58155a;

    public C13325u12(String str) {
        this.f58155a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C13325u12) && AbstractC10379bz0.m10859k(this.f58155a, ((C13325u12) obj).f58155a);
    }

    @Override // p000.InterfaceC9291Lv1
    public final String getValue() {
        return this.f58155a;
    }

    public final int hashCode() {
        return this.f58155a.hashCode();
    }

    public final String toString() {
        return this.f58155a;
    }
}
