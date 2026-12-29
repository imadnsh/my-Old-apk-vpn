package p000;

/* renamed from: iH0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11408iH0 extends AbstractC12388oH0 {

    /* renamed from: a */
    public final char f47024a;

    public C11408iH0(char c) {
        this.f47024a = c;
    }

    @Override // p000.AbstractC12388oH0
    /* renamed from: a */
    public final Object mo29760a() {
        return Character.valueOf(this.f47024a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C11408iH0) && this.f47024a == ((C11408iH0) obj).f47024a;
    }

    public final int hashCode() {
        return Character.hashCode(this.f47024a);
    }
}
