package p000;

import com.ironsource.C5126m4;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class OK1 {

    /* renamed from: a */
    public final C1363UY f10818a;

    /* renamed from: b */
    public final SK1 f10819b;

    /* renamed from: c */
    public final MK1 f10820c;

    public OK1(C1363UY c1363uy, SK1 sk1, MK1 mk1) {
        AbstractC10379bz0.m10865q(c1363uy, "insets");
        AbstractC10379bz0.m10865q(sk1, C5126m4.a.f35779t);
        this.f10818a = c1363uy;
        this.f10819b = sk1;
        this.f10820c = mk1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OK1)) {
            return false;
        }
        OK1 ok1 = (OK1) obj;
        return AbstractC10379bz0.m10859k(this.f10818a, ok1.f10818a) && this.f10819b == ok1.f10819b && AbstractC10379bz0.m10859k(this.f10820c, ok1.f10820c);
    }

    public final int hashCode() {
        return this.f10820c.hashCode() + ((this.f10819b.hashCode() + (this.f10818a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SafeAreaViewLocalData(insets=" + this.f10818a + ", mode=" + this.f10819b + ", edges=" + this.f10820c + ")";
    }
}
