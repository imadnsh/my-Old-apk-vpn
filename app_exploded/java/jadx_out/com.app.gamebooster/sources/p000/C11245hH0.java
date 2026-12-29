package p000;

/* renamed from: hH0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11245hH0 extends AbstractC12388oH0 {

    /* renamed from: a */
    public final byte f46205a;

    public C11245hH0(byte b) {
        this.f46205a = b;
    }

    @Override // p000.AbstractC12388oH0
    /* renamed from: a */
    public final Object mo29760a() {
        return Byte.valueOf(this.f46205a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C11245hH0) && this.f46205a == ((C11245hH0) obj).f46205a;
    }

    public final int hashCode() {
        return Byte.hashCode(this.f46205a);
    }
}
