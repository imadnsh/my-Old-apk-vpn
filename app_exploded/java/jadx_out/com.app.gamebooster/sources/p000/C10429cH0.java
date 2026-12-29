package p000;

import java.util.Map;

/* renamed from: cH0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C10429cH0 {

    /* renamed from: a */
    public final String f22357a;

    /* renamed from: b */
    public final Map f22358b;

    public C10429cH0(String str, Map map) {
        AbstractC10379bz0.m10865q(str, "className");
        this.f22357a = str;
        this.f22358b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10429cH0)) {
            return false;
        }
        C10429cH0 c10429cH0 = (C10429cH0) obj;
        return AbstractC10379bz0.m10859k(this.f22357a, c10429cH0.f22357a) && AbstractC10379bz0.m10859k(this.f22358b, c10429cH0.f22358b);
    }

    public final int hashCode() {
        return this.f22358b.hashCode() + (this.f22357a.hashCode() * 31);
    }

    public final String toString() {
        return "@" + this.f22357a + '(' + AbstractC8207tz.m34802X0(AbstractC10949fW0.m29445r0(this.f22358b), null, null, null, C10.f1523m, 31) + ')';
    }
}
