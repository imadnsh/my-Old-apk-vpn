package p000;

/* renamed from: Sp0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9656Sp0 extends AbstractC10369bv2 {

    /* renamed from: k */
    public final short f14145k;

    /* renamed from: l */
    public final short f14146l;

    /* renamed from: m */
    public final EnumC10352bq0 f14147m = EnumC10352bq0.f22046b;

    public C9656Sp0(short s, short s2) {
        this.f14145k = s;
        this.f14146l = s2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9656Sp0)) {
            return false;
        }
        C9656Sp0 c9656Sp0 = (C9656Sp0) obj;
        return this.f14145k == c9656Sp0.f14145k && this.f14146l == c9656Sp0.f14146l;
    }

    public final int hashCode() {
        return Short.hashCode(this.f14146l) + (Short.hashCode(this.f14145k) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Echo(sequenceNumber=");
        sb.append((Object) C12779qi2.m33670a(this.f14145k));
        sb.append(", identifier=");
        return AbstractC8323vk.m35204o(sb, this.f14146l, ')');
    }
}
