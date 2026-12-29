package p000;

import java.util.Map;

/* renamed from: Ow0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9454Ow0 {

    /* renamed from: a */
    public final int f11264a;

    /* renamed from: b */
    public final int f11265b;

    /* renamed from: c */
    public final Map f11266c;

    public C9454Ow0(int i, int i2, Map map) {
        this.f11264a = i;
        this.f11265b = i2;
        this.f11266c = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9454Ow0)) {
            return false;
        }
        C9454Ow0 c9454Ow0 = (C9454Ow0) obj;
        return this.f11264a == c9454Ow0.f11264a && this.f11265b == c9454Ow0.f11265b && AbstractC10379bz0.m10859k(this.f11266c, c9454Ow0.f11266c);
    }

    public final int hashCode() {
        return this.f11266c.hashCode() + GD0.m2519a(this.f11265b, Integer.hashCode(this.f11264a) * 31, 31);
    }

    public final String toString() {
        return "InsertedViewInfo(mainViewId=" + this.f11264a + ", complexViewId=" + this.f11265b + ", children=" + this.f11266c + ')';
    }

    public /* synthetic */ C9454Ow0(int i, int i2, Map map, int i3) {
        this((i3 & 1) != 0 ? -1 : i, (i3 & 2) != 0 ? -1 : i2, (i3 & 4) != 0 ? C13157t00.f57499a : map);
    }
}
