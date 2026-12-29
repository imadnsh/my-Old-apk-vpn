package p000;

/* renamed from: Vp0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9818Vp0 extends AbstractC10189aq0 {

    /* renamed from: k */
    public final short f16493k;

    /* renamed from: l */
    public final short f16494l;

    public C9818Vp0(short s, short s2) {
        this.f16493k = s;
        this.f16494l = s2;
        EnumC10352bq0 enumC10352bq0 = EnumC10352bq0.f22046b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9818Vp0)) {
            return false;
        }
        C9818Vp0 c9818Vp0 = (C9818Vp0) obj;
        return this.f16493k == c9818Vp0.f16493k && this.f16494l == c9818Vp0.f16494l;
    }

    public final int hashCode() {
        return Short.hashCode(this.f16494l) + (Short.hashCode(this.f16493k) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Echo(sequenceNumber=");
        sb.append((Object) C12779qi2.m33670a(this.f16493k));
        sb.append(", identifier=");
        return AbstractC8323vk.m35204o(sb, this.f16494l, ')');
    }
}
