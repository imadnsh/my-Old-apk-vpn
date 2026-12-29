package p000;

/* renamed from: sH0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13041sH0 extends AbstractC12388oH0 {

    /* renamed from: a */
    public final byte f56839a;

    public C13041sH0(byte b) {
        this.f56839a = b;
    }

    @Override // p000.AbstractC12388oH0
    /* renamed from: a */
    public final Object mo29760a() {
        return new C13591vh2(this.f56839a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C13041sH0) && this.f56839a == ((C13041sH0) obj).f56839a;
    }

    public final int hashCode() {
        return Byte.hashCode(this.f56839a);
    }
}
