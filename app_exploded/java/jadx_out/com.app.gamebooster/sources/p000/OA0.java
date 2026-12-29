package p000;

import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class OA0 {

    /* renamed from: a */
    public final Sg2 f10706a;

    /* renamed from: b */
    public final PA0 f10707b;

    /* renamed from: c */
    public final boolean f10708c;

    /* renamed from: d */
    public final boolean f10709d;

    /* renamed from: e */
    public final Set f10710e;

    /* renamed from: f */
    public final KU1 f10711f;

    public OA0(Sg2 sg2, PA0 pa0, boolean z, boolean z2, Set set, KU1 ku1) {
        this.f10706a = sg2;
        this.f10707b = pa0;
        this.f10708c = z;
        this.f10709d = z2;
        this.f10710e = set;
        this.f10711f = ku1;
    }

    /* renamed from: a */
    public static OA0 m5181a(OA0 oa0, PA0 pa0, boolean z, Set set, KU1 ku1, int i) {
        Sg2 sg2 = oa0.f10706a;
        if ((i & 2) != 0) {
            pa0 = oa0.f10707b;
        }
        PA0 pa02 = pa0;
        if ((i & 4) != 0) {
            z = oa0.f10708c;
        }
        boolean z2 = z;
        boolean z3 = oa0.f10709d;
        if ((i & 16) != 0) {
            set = oa0.f10710e;
        }
        Set set2 = set;
        if ((i & 32) != 0) {
            ku1 = oa0.f10711f;
        }
        oa0.getClass();
        AbstractC10379bz0.m10865q(sg2, "howThisTypeIsUsed");
        AbstractC10379bz0.m10865q(pa02, "flexibility");
        return new OA0(sg2, pa02, z2, z3, set2, ku1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof OA0)) {
            return false;
        }
        OA0 oa0 = (OA0) obj;
        return AbstractC10379bz0.m10859k(oa0.f10711f, this.f10711f) && oa0.f10706a == this.f10706a && oa0.f10707b == this.f10707b && oa0.f10708c == this.f10708c && oa0.f10709d == this.f10709d;
    }

    public final int hashCode() {
        KU1 ku1 = this.f10711f;
        int hashCode = ku1 != null ? ku1.hashCode() : 0;
        int hashCode2 = this.f10706a.hashCode() + (hashCode * 31) + hashCode;
        int hashCode3 = this.f10707b.hashCode() + (hashCode2 * 31) + hashCode2;
        int i = (hashCode3 * 31) + (this.f10708c ? 1 : 0) + hashCode3;
        return (i * 31) + (this.f10709d ? 1 : 0) + i;
    }

    public final String toString() {
        return "JavaTypeAttributes(howThisTypeIsUsed=" + this.f10706a + ", flexibility=" + this.f10707b + ", isRaw=" + this.f10708c + ", isForAnnotationParameter=" + this.f10709d + ", visitedTypeParameters=" + this.f10710e + ", defaultType=" + this.f10711f + ')';
    }

    public /* synthetic */ OA0(Sg2 sg2, boolean z, boolean z2, Set set, int i) {
        this(sg2, PA0.f11382a, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? null : set, null);
    }
}
