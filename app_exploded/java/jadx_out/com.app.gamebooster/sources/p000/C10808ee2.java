package p000;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: ee2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10808ee2 {

    /* renamed from: a */
    public final J50 f44278a;

    /* renamed from: b */
    public final OV1 f44279b;

    /* renamed from: c */
    public final C8068rv f44280c;

    /* renamed from: d */
    public final boolean f44281d;

    /* renamed from: e */
    public final Map f44282e;

    public C10808ee2(J50 j50, OV1 ov1, C8068rv c8068rv, AbstractC12776qh2 abstractC12776qh2, boolean z, Map map) {
        this.f44278a = j50;
        this.f44279b = ov1;
        this.f44280c = c8068rv;
        this.f44281d = z;
        this.f44282e = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10808ee2)) {
            return false;
        }
        C10808ee2 c10808ee2 = (C10808ee2) obj;
        return AbstractC10379bz0.m10859k(this.f44278a, c10808ee2.f44278a) && AbstractC10379bz0.m10859k(this.f44279b, c10808ee2.f44279b) && AbstractC10379bz0.m10859k(this.f44280c, c10808ee2.f44280c) && AbstractC10379bz0.m10859k(null, null) && this.f44281d == c10808ee2.f44281d && AbstractC10379bz0.m10859k(this.f44282e, c10808ee2.f44282e);
    }

    public final int hashCode() {
        J50 j50 = this.f44278a;
        int hashCode = (j50 == null ? 0 : j50.hashCode()) * 31;
        OV1 ov1 = this.f44279b;
        int hashCode2 = (hashCode + (ov1 == null ? 0 : ov1.hashCode())) * 31;
        C8068rv c8068rv = this.f44280c;
        return this.f44282e.hashCode() + AbstractC13186t92.m34587e((((hashCode2 + (c8068rv == null ? 0 : c8068rv.hashCode())) * 31) + 0) * 961, 31, this.f44281d);
    }

    public final String toString() {
        return "TransitionData(fade=" + this.f44278a + ", slide=" + this.f44279b + ", changeSize=" + this.f44280c + ", scale=" + ((Object) null) + ", veil=null, hold=" + this.f44281d + ", effectsMap=" + this.f44282e + ')';
    }

    public /* synthetic */ C10808ee2(J50 j50, OV1 ov1, C8068rv c8068rv, AbstractC12776qh2 abstractC12776qh2, LinkedHashMap linkedHashMap, int i) {
        this((i & 1) != 0 ? null : j50, (i & 2) != 0 ? null : ov1, (i & 4) != 0 ? null : c8068rv, (i & 8) != 0 ? null : abstractC12776qh2, (i & 32) == 0, (i & 64) != 0 ? C13157t00.f57499a : linkedHashMap);
    }
}
