package p000;

/* renamed from: eq0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10842eq0 extends Uv2 {

    /* renamed from: g */
    public final short f44421g;

    /* renamed from: h */
    public final short f44422h;

    /* renamed from: i */
    public final EnumC12475oq0 f44423i = EnumC12475oq0.f54307b;

    public C10842eq0(short s, short s2) {
        this.f44421g = s;
        this.f44422h = s2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10842eq0)) {
            return false;
        }
        C10842eq0 c10842eq0 = (C10842eq0) obj;
        return this.f44421g == c10842eq0.f44421g && this.f44422h == c10842eq0.f44422h;
    }

    public final int hashCode() {
        return Short.hashCode(this.f44422h) + (Short.hashCode(this.f44421g) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Echo(sequenceNumber=");
        sb.append((Object) C12779qi2.m33670a(this.f44421g));
        sb.append(", identifier=");
        return AbstractC8323vk.m35204o(sb, this.f44422h, ')');
    }
}
