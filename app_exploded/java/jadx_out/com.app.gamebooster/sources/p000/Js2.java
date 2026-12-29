package p000;

import java.util.Calendar;
import java.util.List;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Js2 {

    /* renamed from: a */
    public final boolean f7481a;

    /* renamed from: b */
    public final boolean f7482b;

    /* renamed from: c */
    public final List f7483c;

    /* renamed from: d */
    public final int f7484d;

    /* renamed from: e */
    public final int f7485e;

    /* renamed from: f */
    public final int f7486f;

    /* renamed from: g */
    public final String f7487g;

    /* renamed from: h */
    public final String f7488h;

    /* renamed from: i */
    public final Map f7489i;

    public Js2(boolean z, boolean z2, List list, int i, int i2, int i3, String str, String str2, Map map) {
        AbstractC10379bz0.m10865q(map, "strings");
        this.f7481a = z;
        this.f7482b = z2;
        this.f7483c = list;
        this.f7484d = i;
        this.f7485e = i2;
        this.f7486f = i3;
        this.f7487g = str;
        this.f7488h = str2;
        this.f7489i = map;
    }

    /* renamed from: a */
    public final int m3919a() {
        String str = this.f7487g;
        if (!str.equals("")) {
            Calendar calendar = Calendar.getInstance();
            AbstractC10379bz0.m10864p(calendar, "getInstance(...)");
            if (!str.equals(Is2.m3688a(calendar))) {
                Calendar calendar2 = Calendar.getInstance();
                calendar2.add(6, -1);
                if (!str.equals(Is2.m3688a(calendar2))) {
                    return 0;
                }
            }
        }
        return this.f7484d;
    }

    /* renamed from: b */
    public final boolean m3920b() {
        String str = this.f7488h;
        if (str.length() <= 0) {
            return false;
        }
        Calendar calendar = Calendar.getInstance();
        AbstractC10379bz0.m10864p(calendar, "getInstance(...)");
        return str.equals(Is2.m3688a(calendar));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Js2)) {
            return false;
        }
        Js2 js2 = (Js2) obj;
        return this.f7481a == js2.f7481a && this.f7482b == js2.f7482b && AbstractC10379bz0.m10859k(this.f7483c, js2.f7483c) && this.f7484d == js2.f7484d && this.f7485e == js2.f7485e && this.f7486f == js2.f7486f && AbstractC10379bz0.m10859k(this.f7487g, js2.f7487g) && AbstractC10379bz0.m10859k(this.f7488h, js2.f7488h) && AbstractC10379bz0.m10859k(this.f7489i, js2.f7489i);
    }

    public final int hashCode() {
        return this.f7489i.hashCode() + AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(GD0.m2519a(this.f7486f, GD0.m2519a(this.f7485e, GD0.m2519a(this.f7484d, AbstractC13186t92.m34586d(AbstractC13186t92.m34587e(Boolean.hashCode(this.f7481a) * 31, 31, this.f7482b), 31, this.f7483c), 31), 31), 31), 31, this.f7487g), 31, this.f7488h);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WidgetData(enabled=");
        sb.append(this.f7481a);
        sb.append(", isLoggedIn=");
        sb.append(this.f7482b);
        sb.append(", recentGames=");
        sb.append(this.f7483c);
        sb.append(", dailyGGStreak=");
        sb.append(this.f7484d);
        sb.append(", dailyGGMaxStreak=");
        AbstractC0804Lz.m4601r(this.f7485e, this.f7486f, ", dailyGGTodayMinutes=", ", dailyGGDate=", sb);
        AbstractC8323vk.m35210u(sb, this.f7487g, ", dailyGGCompletedDate=", this.f7488h, ", strings=");
        sb.append(this.f7489i);
        sb.append(")");
        return sb.toString();
    }
}
