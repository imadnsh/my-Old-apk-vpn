package p000;

/* renamed from: Xe1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9905Xe1 {

    /* renamed from: a */
    public final EnumC10941fS0 f17829a;

    /* renamed from: b */
    public final String f17830b;

    public C9905Xe1(EnumC10941fS0 enumC10941fS0, String str) {
        AbstractC10379bz0.m10865q(enumC10941fS0, "level");
        AbstractC10379bz0.m10865q(str, "entry");
        this.f17829a = enumC10941fS0;
        this.f17830b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9905Xe1)) {
            return false;
        }
        C9905Xe1 c9905Xe1 = (C9905Xe1) obj;
        return this.f17829a == c9905Xe1.f17829a && AbstractC10379bz0.m10859k(this.f17830b, c9905Xe1.f17830b);
    }

    public final int hashCode() {
        return this.f17830b.hashCode() + (this.f17829a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OneSignalLogEvent(level=");
        sb.append(this.f17829a);
        sb.append(", entry=");
        return GD0.m2531m(sb, this.f17830b, ')');
    }
}
