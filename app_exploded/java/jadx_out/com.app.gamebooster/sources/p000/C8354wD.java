package p000;

/* renamed from: wD */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8354wD {

    /* renamed from: a */
    public final String f59597a;

    /* renamed from: b */
    public final EnumC12693q81 f59598b;

    /* renamed from: c */
    public final String f59599c;

    public C8354wD(EnumC12693q81 enumC12693q81, String str, String str2) {
        this.f59597a = str;
        this.f59598b = enumC12693q81;
        this.f59599c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8354wD)) {
            return false;
        }
        C8354wD c8354wD = (C8354wD) obj;
        return AbstractC10379bz0.m10859k(this.f59597a, c8354wD.f59597a) && this.f59598b == c8354wD.f59598b && AbstractC10379bz0.m10859k(this.f59599c, c8354wD.f59599c);
    }

    public final int hashCode() {
        String str = this.f59597a;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        EnumC12693q81 enumC12693q81 = this.f59598b;
        int hashCode2 = (hashCode + (enumC12693q81 == null ? 0 : enumC12693q81.hashCode())) * 31;
        String str2 = this.f59599c;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConnectionMonitoring(connectionType=");
        sb.append(this.f59597a);
        sb.append(", connectionStatus=");
        sb.append(this.f59598b);
        sb.append(", connectionMessage=");
        return AbstractC0804Lz.m4595l(this.f59599c, ")", sb);
    }
}
