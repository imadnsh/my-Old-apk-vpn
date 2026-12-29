package p000;

import java.util.LinkedHashMap;

/* renamed from: o10, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12342o10 {

    /* renamed from: b */
    public static final C12342o10 f53704b = new C12342o10(new C10808ee2((J50) null, (OV1) null, (C8068rv) null, (AbstractC12776qh2) null, (LinkedHashMap) null, 127));

    /* renamed from: a */
    public final C10808ee2 f53705a;

    public C12342o10(C10808ee2 c10808ee2) {
        this.f53705a = c10808ee2;
    }

    /* renamed from: a */
    public final C12342o10 m32892a(C12342o10 c12342o10) {
        C10808ee2 c10808ee2 = c12342o10.f53705a;
        J50 j50 = c10808ee2.f44278a;
        C10808ee2 c10808ee22 = this.f53705a;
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
        return new C12342o10(new C10808ee2(j50, ov1, c8068rv, (AbstractC12776qh2) null, AbstractC10949fW0.m29441n0(c10808ee22.f44282e, c10808ee2.f44282e), 32));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C12342o10) && AbstractC10379bz0.m10859k(((C12342o10) obj).f53705a, this.f53705a);
    }

    public final int hashCode() {
        return this.f53705a.hashCode();
    }

    public final String toString() {
        if (equals(f53704b)) {
            return "EnterTransition.None";
        }
        StringBuilder sb = new StringBuilder("EnterTransition: \nFade - ");
        C10808ee2 c10808ee2 = this.f53705a;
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
        return sb.toString();
    }
}
