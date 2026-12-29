package p000;

import com.ironsource.C5126m4;
import com.safedk.android.analytics.brandsafety.C5626m;

/* renamed from: Q5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1074Q5 {

    /* renamed from: a */
    public int f12226a;

    /* renamed from: b */
    public int f12227b;

    /* renamed from: c */
    public Object f12228c;

    /* renamed from: d */
    public int f12229d;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof C1074Q5)) {
                return false;
            }
            C1074Q5 c1074q5 = (C1074Q5) obj;
            int i = this.f12226a;
            if (i != c1074q5.f12226a) {
                return false;
            }
            if (i != 8 || Math.abs(this.f12229d - this.f12227b) != 1 || this.f12229d != c1074q5.f12227b || this.f12227b != c1074q5.f12229d) {
                if (this.f12229d != c1074q5.f12229d || this.f12227b != c1074q5.f12227b) {
                    return false;
                }
                Object obj2 = this.f12228c;
                if (obj2 != null) {
                    if (!obj2.equals(c1074q5.f12228c)) {
                        return false;
                    }
                } else if (c1074q5.f12228c != null) {
                    return false;
                }
            }
        }
        return true;
    }

    public final int hashCode() {
        return (((this.f12226a * 31) + this.f12227b) * 31) + this.f12229d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(C5126m4.j.f36037d);
        int i = this.f12226a;
        sb.append(i != 1 ? i != 2 ? i != 4 ? i != 8 ? "??" : "mv" : "up" : "rm" : C5626m.f40476l);
        sb.append(",s:");
        sb.append(this.f12227b);
        sb.append("c:");
        sb.append(this.f12229d);
        sb.append(",p:");
        sb.append(this.f12228c);
        sb.append(C5126m4.j.f36039e);
        return sb.toString();
    }
}
