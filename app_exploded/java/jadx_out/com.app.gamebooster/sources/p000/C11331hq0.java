package p000;

/* renamed from: hq0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11331hq0 extends AbstractC12309nq0 {

    /* renamed from: g */
    public final short f46620g;

    /* renamed from: h */
    public final short f46621h;

    public C11331hq0(short s, short s2) {
        this.f46620g = s;
        this.f46621h = s2;
        EnumC12475oq0 enumC12475oq0 = EnumC12475oq0.f54307b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11331hq0)) {
            return false;
        }
        C11331hq0 c11331hq0 = (C11331hq0) obj;
        return this.f46620g == c11331hq0.f46620g && this.f46621h == c11331hq0.f46621h;
    }

    public final int hashCode() {
        return Short.hashCode(this.f46621h) + (Short.hashCode(this.f46620g) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Echo(sequenceNumber=");
        sb.append((Object) C12779qi2.m33670a(this.f46620g));
        sb.append(", identifier=");
        return AbstractC8323vk.m35204o(sb, this.f46621h, ')');
    }
}
