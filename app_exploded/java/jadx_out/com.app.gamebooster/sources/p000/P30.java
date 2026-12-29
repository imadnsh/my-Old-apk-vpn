package p000;

import java.util.LinkedHashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class P30 {

    /* renamed from: b */
    public static final P30 f11320b;

    /* renamed from: c */
    public static final P30 f11321c;

    /* renamed from: a */
    public final C10808ee2 f11322a;

    static {
        LinkedHashMap linkedHashMap = null;
        J50 j50 = null;
        OV1 ov1 = null;
        C8068rv c8068rv = null;
        AbstractC12776qh2 abstractC12776qh2 = null;
        f11320b = new P30(new C10808ee2(j50, ov1, c8068rv, abstractC12776qh2, linkedHashMap, 127));
        f11321c = new P30(new C10808ee2(j50, ov1, c8068rv, abstractC12776qh2, linkedHashMap, 95));
    }

    public P30(C10808ee2 c10808ee2) {
        this.f11322a = c10808ee2;
    }

    /* renamed from: a */
    public final P30 m5518a(P30 p30) {
        C10808ee2 c10808ee2 = p30.f11322a;
        J50 j50 = c10808ee2.f44278a;
        C10808ee2 c10808ee22 = this.f11322a;
        if (j50 == null) {
            j50 = c10808ee22.f44278a;
        }
        OV1 ov1 = c10808ee2.f44279b;
        if (ov1 == null) {
            ov1 = c10808ee22.f44279b;
        }
        C8068rv c8068rv = c10808ee2.f44280c;
        if (c8068rv == null) {
            c8068rv = c10808ee22.f44280c;
        }
        return new P30(new C10808ee2(j50, ov1, c8068rv, (AbstractC12776qh2) null, c10808ee2.f44281d || c10808ee22.f44281d, AbstractC10949fW0.m29441n0(c10808ee22.f44282e, c10808ee2.f44282e)));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof P30) && AbstractC10379bz0.m10859k(((P30) obj).f11322a, this.f11322a);
    }

    public final int hashCode() {
        return this.f11322a.hashCode();
    }

    public final String toString() {
        if (equals(f11320b)) {
            return "ExitTransition.None";
        }
        if (equals(f11321c)) {
            return "ExitTransition.KeepUntilTransitionsFinished";
        }
        StringBuilder sb = new StringBuilder("ExitTransition: \nFade - ");
        C10808ee2 c10808ee2 = this.f11322a;
        J50 j50 = c10808ee2.f44278a;
        sb.append(j50 != null ? j50.toString() : null);
        sb.append(",\nSlide - ");
        OV1 ov1 = c10808ee2.f44279b;
        sb.append(ov1 != null ? ov1.toString() : null);
        sb.append(",\nShrink - ");
        C8068rv c8068rv = c10808ee2.f44280c;
        sb.append(c8068rv != null ? c8068rv.toString() : null);
        sb.append(",\nScale - ");
        sb.append((String) null);
        sb.append(",\nKeepUntilTransitionsFinished - ");
        sb.append(c10808ee2.f44281d);
        return sb.toString();
    }
}
